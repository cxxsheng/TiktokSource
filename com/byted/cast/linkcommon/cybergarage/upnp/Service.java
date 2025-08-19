package com.byted.cast.linkcommon.cybergarage.upnp;

import android.text.TextUtils;
import com.byted.cast.common.ContextManager;
import com.byted.cast.common.utils.DLNAOptionUtils;
import com.byted.cast.linkcommon.cybergarage.http.HTTP;
import com.byted.cast.linkcommon.cybergarage.upnp.control.ActionListener;
import com.byted.cast.linkcommon.cybergarage.upnp.control.QueryListener;
import com.byted.cast.linkcommon.cybergarage.upnp.device.InvalidDescriptionException;
import com.byted.cast.linkcommon.cybergarage.upnp.device.ST;
import com.byted.cast.linkcommon.cybergarage.upnp.event.NotifyRequest;
import com.byted.cast.linkcommon.cybergarage.upnp.event.Subscriber;
import com.byted.cast.linkcommon.cybergarage.upnp.event.SubscriberList;
import com.byted.cast.linkcommon.cybergarage.upnp.ssdp.SSDPNotifyRequest;
import com.byted.cast.linkcommon.cybergarage.upnp.ssdp.SSDPNotifySocket;
import com.byted.cast.linkcommon.cybergarage.upnp.ssdp.SSDPPacket;
import com.byted.cast.linkcommon.cybergarage.upnp.xml.ServiceData;
import com.byted.cast.linkcommon.cybergarage.util.Mutex;
import com.byted.cast.linkcommon.cybergarage.util.StringUtil;
import com.byted.cast.linkcommon.cybergarage.xml.Node;
import com.byted.cast.linkcommon.cybergarage.xml.ParserException;
import com.byted.cast.linkcommon.cybergarage.xml.ParserType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.io.InputStream;
import java.net.URL;
import java.util.Iterator;

/* loaded from: classes43.dex */
public class Service {
    public ContextManager.CastContext mCastContext;
    public Mutex mutex;
    public Node serviceNode;
    public Object userData;

    public Node getServiceNode() {
        return this.serviceNode;
    }

    public Object getUserData() {
        return this.userData;
    }

    private String getNotifyServiceTypeNT() {
        return getServiceType();
    }

    public boolean isSubscribed() {
        return hasSID();
    }

    public void lock() {
        this.mutex.lock();
    }

    public void unlock() {
        this.mutex.unlock();
    }

    private Node getRootNode() {
        return getServiceNode().getRootNode();
    }

    public void clearSID() {
        setSID("");
        setTimeout(0L);
    }

    public int getConfigId() {
        Node sCPDNode = getSCPDNode();
        if (sCPDNode == null) {
            return 0;
        }
        return sCPDNode.getAttributeIntegerValue("configId");
    }

    public String getControlURL() {
        return getServiceNode().getNodeValue("controlURL");
    }

    public String getDescriptionURL() {
        return getServiceData().getDescriptionURL();
    }

    public Device getDevice() {
        return new Device(getRootNode(), getDeviceNode());
    }

    public String getEventSubURL() {
        return getServiceNode().getNodeValue("eventSubURL");
    }

    public Device getRootDevice() {
        return getDevice().getRootDevice();
    }

    public String getSCPDURL() {
        return getServiceNode().getNodeValue("SCPDURL");
    }

    public String getSID() {
        return getServiceData().getSID();
    }

    public String getServiceID() {
        return getServiceNode().getNodeValue("serviceId");
    }

    public String getServiceType() {
        return getServiceNode().getNodeValue("serviceType");
    }

    public SubscriberList getSubscriberList() {
        return getServiceData().getSubscriberList();
    }

    public long getTimeout() {
        return getServiceData().getTimeout();
    }

    public boolean hasSID() {
        return StringUtil.hasData(getSID());
    }

    public boolean isSCPDNodeRequestSuccess() {
        if (getDeviceOfflineSCPDNode() == null && retryGetSCPDNode() == null) {
            return false;
        }
        return true;
    }

    private Node getDeviceNode() {
        Node parentNode = getServiceNode().getParentNode();
        if (parentNode == null) {
            return null;
        }
        return parentNode.getParentNode();
    }

    private String getNotifyServiceTypeUSN() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getDevice().getUDN());
        sb.append("::");
        sb.append(getServiceType());
        return StringBuilderCache.release(sb);
    }

    public ServiceData getServiceData() {
        Node serviceNode = getServiceNode();
        ServiceData serviceData = (ServiceData) serviceNode.getUserData();
        if (serviceData == null) {
            ServiceData serviceData2 = new ServiceData();
            serviceNode.setUserData(serviceData2);
            serviceData2.setNode(serviceNode);
            return serviceData2;
        }
        return serviceData;
    }

    public void notifyAllStateVariables() {
        ServiceStateTable serviceStateTable = getServiceStateTable();
        int size = serviceStateTable.size();
        for (int i = 0; i < size; i++) {
            StateVariable stateVariable = serviceStateTable.getStateVariable(i);
            if (stateVariable.isSendEvents()) {
                notify(stateVariable);
            }
        }
    }

    public void updateConfigId() {
        Node sCPDNode = getSCPDNode();
        if (sCPDNode == null) {
            return;
        }
        sCPDNode.setAttribute("configId", UPnP.caluculateConfigId(sCPDNode.toString()));
    }

    public ActionList getActionList() {
        Node node;
        ActionList actionList = new ActionList();
        Node sCPDNode = getSCPDNode();
        if ((sCPDNode == null && (sCPDNode = retryGetSCPDNode()) == null) || (node = sCPDNode.getNode("actionList")) == null) {
            return actionList;
        }
        int nNodes = node.getNNodes();
        for (int i = 0; i < nNodes; i++) {
            Node node2 = node.getNode(i);
            if (Action.isActionNode(node2)) {
                actionList.add(new Action(this.mCastContext, this.serviceNode, node2));
            }
        }
        return actionList;
    }

    public ServiceStateTable getServiceStateTable() {
        Node node;
        ServiceStateTable serviceStateTable = new ServiceStateTable();
        Node sCPDNode = getSCPDNode();
        if (sCPDNode == null || (node = sCPDNode.getNode("serviceStateTable")) == null) {
            return serviceStateTable;
        }
        Node serviceNode = getServiceNode();
        int nNodes = node.getNNodes();
        for (int i = 0; i < nNodes; i++) {
            Node node2 = node.getNode(i);
            if (StateVariable.isStateVariableNode(node2)) {
                serviceStateTable.add(new StateVariable(this.mCastContext, serviceNode, node2));
            }
        }
        return serviceStateTable;
    }

    private Node getDeviceOfflineSCPDNode() {
        URL url;
        Device rootDevice = getRootDevice();
        if (rootDevice == null) {
            return null;
        }
        String scpdurl = getSCPDURL();
        String descriptionFilePath = rootDevice.getDescriptionFilePath();
        if (descriptionFilePath != null) {
            File file = new File(descriptionFilePath.concat(scpdurl));
            if (file.exists()) {
                try {
                    Node sCPDNode = getSCPDNode(file);
                    if (sCPDNode != null) {
                        return sCPDNode;
                    }
                } catch (ParserException unused) {
                }
            }
        }
        try {
            try {
                url = new URL(rootDevice.getAbsoluteURL(scpdurl));
            } catch (ParserException unused2) {
            }
        } catch (Exception e) {
            e.printStackTrace();
            url = null;
        }
        Node sCPDNode2 = getSCPDNode(url, true);
        if (sCPDNode2 != null) {
            return sCPDNode2;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(rootDevice.getDescriptionFilePath());
        sb.append(HTTP.toRelativeURL(scpdurl));
        try {
            return getSCPDNode(new File(StringBuilderCache.release(sb)));
        } catch (Exception unused3) {
            return null;
        }
    }

    public byte[] getSCPDData() {
        Node sCPDNode = getSCPDNode();
        if (sCPDNode == null) {
            return new byte[0];
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append("<?xml version=\"1.0\" encoding=\"utf-8\"?>");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append("\n");
        String strRelease2 = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strRelease2);
        sb3.append(sCPDNode.toString());
        return StringBuilderCache.release(sb3).getBytes();
    }

    public Node getSCPDNode() {
        URL url;
        ServiceData serviceData = getServiceData();
        Node sCPDNode = serviceData.getSCPDNode();
        if (sCPDNode != null) {
            return sCPDNode;
        }
        Device rootDevice = getRootDevice();
        if (rootDevice == null) {
            return null;
        }
        String scpdurl = getSCPDURL();
        String descriptionFilePath = rootDevice.getDescriptionFilePath();
        if (descriptionFilePath != null) {
            File file = new File(descriptionFilePath.concat(scpdurl));
            if (file.exists()) {
                try {
                    Node sCPDNode2 = getSCPDNode(file);
                    if (sCPDNode2 != null) {
                        serviceData.setSCPDNode(sCPDNode2);
                        return sCPDNode2;
                    }
                } catch (ParserException e) {
                    e.printStackTrace();
                }
            }
        }
        try {
            try {
                url = new URL(rootDevice.getAbsoluteURL(scpdurl));
            } catch (ParserException e2) {
                e2.printStackTrace();
            }
        } catch (Exception e3) {
            e3.printStackTrace();
            url = null;
        }
        Node sCPDNode3 = getSCPDNode(url, false);
        if (sCPDNode3 != null) {
            serviceData.setSCPDNode(sCPDNode3);
            return sCPDNode3;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(rootDevice.getDescriptionFilePath());
        sb.append(HTTP.toRelativeURL(scpdurl));
        try {
            return getSCPDNode(new File(StringBuilderCache.release(sb)));
        } catch (Exception e4) {
            e4.printStackTrace();
            return null;
        }
    }

    public Node retryGetSCPDNode() {
        URL url;
        ServiceData serviceData = getServiceData();
        Node sCPDNode = serviceData.getSCPDNode();
        if (sCPDNode != null) {
            return sCPDNode;
        }
        Device rootDevice = getRootDevice();
        if (rootDevice == null) {
            return null;
        }
        String scpdurl = getSCPDURL();
        String descriptionFilePath = rootDevice.getDescriptionFilePath();
        if (descriptionFilePath != null) {
            File file = new File(descriptionFilePath.concat(scpdurl));
            if (file.exists()) {
                try {
                    sCPDNode = getSCPDNode(file);
                } catch (ParserException unused) {
                }
                if (sCPDNode != null) {
                    serviceData.setSCPDNode(sCPDNode);
                    return sCPDNode;
                }
            }
        }
        try {
            url = new URL(rootDevice.retryGetAbsoluteURL(scpdurl));
        } catch (Exception unused2) {
            url = null;
        }
        try {
            Node sCPDNode2 = getSCPDNode(url, false);
            if (sCPDNode2 != null) {
                serviceData.setSCPDNode(sCPDNode2);
                return sCPDNode2;
            }
        } catch (ParserException unused3) {
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(rootDevice.getDescriptionFilePath());
        sb.append(HTTP.toRelativeURL(scpdurl));
        try {
            return getSCPDNode(new File(StringBuilderCache.release(sb)));
        } catch (Exception unused4) {
            return null;
        }
    }

    public void setUserData(Object obj) {
        this.userData = obj;
    }

    public void addSubscriber(Subscriber subscriber) {
        getSubscriberList().add(subscriber);
    }

    public void removeSubscriber(Subscriber subscriber) {
        getSubscriberList().remove(subscriber);
    }

    public void setDescriptionURL(String str) {
        getServiceData().setDescriptionURL(str);
    }

    public void setSID(String str) {
        getServiceData().setSID(str);
    }

    public void setTimeout(long j) {
        getServiceData().setTimeout(j);
    }

    private Node getSCPDNode(File file) {
        return UPnP.getXMLParser(this.mCastContext).parse(file);
    }

    public static boolean isServiceNode(Node node) {
        return "service".equals(node.getName());
    }

    public boolean hasStateVariable(String str) {
        if (getStateVariable(str) != null) {
            return true;
        }
        return false;
    }

    public boolean isControlURL(String str) {
        return isURL(getControlURL(), str);
    }

    public boolean isEventSubURL(String str) {
        return isURL(getEventSubURL(), str);
    }

    public boolean isSCPDURL(String str) {
        return isURL(getSCPDURL(), str);
    }

    public void setControlURL(String str) {
        getServiceNode().setNode("controlURL", str);
    }

    public void setEventSubURL(String str) {
        getServiceNode().setNode("eventSubURL", str);
    }

    public void setSCPDURL(String str) {
        getServiceNode().setNode("SCPDURL", str);
    }

    public void setServiceID(String str) {
        getServiceNode().setNode("serviceId", str);
    }

    public void setServiceType(String str) {
        getServiceNode().setNode("serviceType", str);
    }

    public boolean loadSCPD(File file) {
        Node node = UPnP.getXMLParser(this.mCastContext).parse(file);
        if (node == null) {
            return false;
        }
        getServiceData().setSCPDNode(node);
        return true;
    }

    public void setActionListener(ActionListener actionListener) {
        ActionList actionList = getActionList();
        int size = actionList.size();
        for (int i = 0; i < size; i++) {
            actionList.getAction(i).setActionListener(actionListener);
        }
    }

    public void setQueryListener(QueryListener queryListener) {
        ServiceStateTable serviceStateTable = getServiceStateTable();
        int size = serviceStateTable.size();
        for (int i = 0; i < size; i++) {
            serviceStateTable.getStateVariable(i).setQueryListener(queryListener);
        }
    }

    public void addAction(Action action) {
        Iterator it = action.getArgumentList().iterator();
        while (it.hasNext()) {
            ((Argument) it.next()).setService(this);
        }
        Node sCPDNode = getSCPDNode();
        Node node = sCPDNode.getNode("actionList");
        if (node == null) {
            node = new Node("actionList");
            sCPDNode.addNode(node);
        }
        node.addNode(action.getActionNode());
    }

    public void addStateVariable(StateVariable stateVariable) {
        Node node = getSCPDNode().getNode("serviceStateTable");
        if (node == null) {
            node = new Node("serviceStateTable");
            getSCPDNode().addNode(node);
        }
        stateVariable.setServiceNode(getServiceNode());
        node.addNode(stateVariable.getStateVariableNode());
    }

    public void byebye(String str) {
        String notifyServiceTypeNT = getNotifyServiceTypeNT();
        String notifyServiceTypeUSN = getNotifyServiceTypeUSN();
        SSDPNotifyRequest sSDPNotifyRequest = new SSDPNotifyRequest(this.mCastContext);
        sSDPNotifyRequest.setNTS("ssdp:byebye");
        sSDPNotifyRequest.setNT(notifyServiceTypeNT);
        sSDPNotifyRequest.setUSN(notifyServiceTypeUSN);
        SSDPNotifySocket sSDPNotifySocket = new SSDPNotifySocket(this.mCastContext);
        Device.notifyWait();
        sSDPNotifySocket.post(sSDPNotifyRequest, str, 0);
    }

    public Action getAction(String str) {
        ActionList actionList = getActionList();
        int size = actionList.size();
        for (int i = 0; i < size; i++) {
            Action action = actionList.getAction(i);
            String name = action.getName();
            if (name != null && name.equals(str)) {
                return action;
            }
        }
        return null;
    }

    public StateVariable getStateVariable(String str) {
        ServiceStateTable serviceStateTable = getServiceStateTable();
        int size = serviceStateTable.size();
        for (int i = 0; i < size; i++) {
            StateVariable stateVariable = serviceStateTable.getStateVariable(i);
            String name = stateVariable.getName();
            if (name != null && name.equals(str)) {
                return stateVariable;
            }
        }
        return null;
    }

    public Subscriber getSubscriber(String str) {
        String sid;
        SubscriberList subscriberList = getSubscriberList();
        int size = subscriberList.size();
        for (int i = 0; i < size; i++) {
            Subscriber subscriber = subscriberList.getSubscriber(i);
            if (subscriber != null && (sid = subscriber.getSID()) != null && sid.equals(str)) {
                return subscriber;
            }
        }
        return null;
    }

    public boolean isService(String str) {
        if (str == null) {
            return false;
        }
        if (!TextUtils.isEmpty(getServiceType()) && getServiceType().contains(str)) {
            return true;
        }
        if (TextUtils.isEmpty(getServiceID()) || !getServiceID().contains(str)) {
            return false;
        }
        return true;
    }

    public boolean loadSCPD(InputStream inputStream) {
        Node node = UPnP.getXMLParser(this.mCastContext).parse(inputStream);
        if (node == null) {
            return false;
        }
        getServiceData().setSCPDNode(node);
        return true;
    }

    public Service(ContextManager.CastContext castContext) {
        this(castContext, new Node("service"));
        Node node = new Node("specVersion");
        Node node2 = new Node("major");
        node2.setValue(ProfileManager.VERSION);
        node.addNode(node2);
        Node node3 = new Node("minor");
        node3.setValue("0");
        node.addNode(node3);
        Node node4 = new Node("scpd");
        node4.addAttribute("xmlns", "urn:schemas-upnp-org:service-1-0");
        node4.addNode(node);
        getServiceData().setSCPDNode(node4);
    }

    public void announce(String str) {
        String locationURL = getRootDevice().getLocationURL(str);
        String notifyServiceTypeNT = getNotifyServiceTypeNT();
        String notifyServiceTypeUSN = getNotifyServiceTypeUSN();
        if (!DLNAOptionUtils.isEnableDlnaSinkCustomizedService(null) && !TextUtils.isEmpty(notifyServiceTypeNT) && notifyServiceTypeNT.contains("urn:schemas-upnp-org:service:CustomizedService")) {
            return;
        }
        Device device = getDevice();
        SSDPNotifyRequest sSDPNotifyRequest = new SSDPNotifyRequest(this.mCastContext);
        sSDPNotifyRequest.setServer(UPnP.getServerName());
        sSDPNotifyRequest.setLeaseTime(device.getLeaseTime());
        sSDPNotifyRequest.setLocation(locationURL);
        sSDPNotifyRequest.setNTS("ssdp:alive");
        sSDPNotifyRequest.setNT(notifyServiceTypeNT);
        sSDPNotifyRequest.setUSN(notifyServiceTypeUSN);
        if (DLNAOptionUtils.isEnableDlnaSinkCustomizedService(this.mCastContext)) {
            sSDPNotifyRequest.setPrivateService(4);
        }
        SSDPNotifySocket sSDPNotifySocket = new SSDPNotifySocket(this.mCastContext);
        Device.notifyWait();
        sSDPNotifySocket.post(sSDPNotifyRequest, str, 0);
    }

    public boolean loadSCPD(String str) throws InvalidDescriptionException {
        try {
            Node node = UPnP.getXMLParser(this.mCastContext).parse(str);
            if (node == null) {
                return false;
            }
            getServiceData().setSCPDNode(node);
            return true;
        } catch (ParserException e) {
            throw new InvalidDescriptionException(e);
        }
    }

    public void notify(StateVariable stateVariable) {
        SubscriberList subscriberList = getSubscriberList();
        int size = subscriberList.size();
        Subscriber[] subscriberArr = new Subscriber[size];
        for (int i = 0; i < size; i++) {
            subscriberArr[i] = subscriberList.getSubscriber(i);
        }
        for (int i2 = 0; i2 < size; i2++) {
            Subscriber subscriber = subscriberArr[i2];
            if (subscriber != null && subscriber.isExpired()) {
                removeSubscriber(subscriber);
            }
        }
        int size2 = subscriberList.size();
        Subscriber[] subscriberArr2 = new Subscriber[size2];
        for (int i3 = 0; i3 < size2; i3++) {
            subscriberArr2[i3] = subscriberList.getSubscriber(i3);
        }
        for (int i4 = 0; i4 < size2; i4++) {
            Subscriber subscriber2 = subscriberArr2[i4];
            if (subscriber2 != null) {
                notify(subscriber2, stateVariable);
            }
        }
    }

    public boolean serviceSearchResponse(SSDPPacket sSDPPacket) {
        String st = sSDPPacket.getST();
        if (st == null) {
            return false;
        }
        Device device = getDevice();
        String notifyServiceTypeNT = getNotifyServiceTypeNT();
        String notifyServiceTypeUSN = getNotifyServiceTypeUSN();
        if (!DLNAOptionUtils.isEnableDlnaSinkCustomizedService(null) && !TextUtils.isEmpty(notifyServiceTypeNT) && notifyServiceTypeNT.contains("urn:schemas-upnp-org:service:CustomizedService")) {
            return false;
        }
        if (ST.isAllDevice(st)) {
            device.postSearchResponse(sSDPPacket, notifyServiceTypeNT, notifyServiceTypeUSN);
        } else if (ST.isURNService(st)) {
            String serviceType = getServiceType();
            if (st.equals(serviceType)) {
                device.postSearchResponse(sSDPPacket, serviceType, notifyServiceTypeUSN);
                return true;
            }
        }
        return true;
    }

    public Service(ContextManager.CastContext castContext, Node node) {
        this.mutex = new Mutex();
        this.userData = null;
        this.serviceNode = node;
        this.mCastContext = castContext;
    }

    private Node getSCPDNode(URL url, boolean z) {
        return UPnP.getXMLParser(this.mCastContext).parse(url, ParserType.SERVICE, z);
    }

    private boolean isURL(String str, String str2) {
        if (str == null || str2 == null || (!str2.equals(str) && !str2.equals(HTTP.toRelativeURL(str, false)))) {
            return false;
        }
        return true;
    }

    private boolean notify(Subscriber subscriber, StateVariable stateVariable) {
        String name = stateVariable.getName();
        String value = stateVariable.getValue();
        String deliveryHost = subscriber.getDeliveryHost();
        int deliveryPort = subscriber.getDeliveryPort();
        NotifyRequest notifyRequest = new NotifyRequest(this.mCastContext);
        notifyRequest.setRequest(subscriber, name, value);
        if (!notifyRequest.post(deliveryHost, deliveryPort).isSuccessful()) {
            return false;
        }
        subscriber.incrementNotifyCount();
        return true;
    }
}
