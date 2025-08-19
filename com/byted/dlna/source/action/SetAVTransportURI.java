package com.byted.dlna.source.action;

import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.byted.cast.common.CastLogger;
import com.byted.cast.common.CastMonitor;
import com.byted.cast.common.CommandExecuteStatus;
import com.byted.cast.common.ContextManager;
import com.byted.cast.common.TeaEventTrack;
import com.byted.cast.common.bean.MediaAssetBean;
import com.byted.cast.linkcommon.cybergarage.upnp.Action;
import com.byted.cast.linkcommon.cybergarage.upnp.ActionList;
import com.byted.cast.linkcommon.cybergarage.upnp.Device;
import com.byted.cast.linkcommon.cybergarage.upnp.DeviceList;
import com.byted.cast.linkcommon.cybergarage.upnp.Service;
import com.byted.cast.linkcommon.cybergarage.upnp.ServiceList;
import com.byted.cast.linkcommon.cybergarage.upnp.UPnPStatus;
import com.byted.dlna.source.api.DLNAPlayerInfo;
import com.byted.dlna.source.api.DLNAServiceInfo;
import com.byted.dlna.source.bean.SetAvTransportURIInfo;
import com.byted.dlna.source.utils.Utils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.cast.sourcecommon.monitor.SourceMonitor;
import com.xiaomi.mipush.sdk.Constants;
import java.io.ByteArrayOutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Iterator;
import java.util.regex.Matcher;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.json.JSONException;
import org.json.JSONObject;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/* loaded from: classes43.dex */
public class SetAVTransportURI extends AVTransportAction {
    public final MediaAssetBean dlnaMediaAssetBean;
    public boolean isRedirectUrl;
    public final boolean isVCast;
    public final String localFilePath;
    public ContextManager.CastContext mCastContext;
    public final String mConnectId;
    public CastLogger mLogger;
    public CastMonitor mMonitor;
    public DLNAServiceInfo mServiceInfo;
    public SourceMonitor mSourceMonitor;
    public TeaEventTrack mTeaEventTrack;
    public final int mediaType;
    public int retryCount;
    public String url;

    private void trackDeviceIsNull() throws JSONException {
        this.mMonitor.sendSourceEvent("BDDLNA_Play_Failure_Info", "BDDLNA failed due to no device", this.mConnectId);
        this.mSourceMonitor.LIZLLL(getCurrentDeviceInfo(), "BDDLNA failed due to no device", 22500002, this.mConnectId, false);
        this.mSourceMonitor.LIZLLL(getDeviceInfoAndPlayerInfo("", ""), "BDDLNA failed due to no device", 22500002, this.mConnectId, true);
    }

    private HashMap<String, String> getCurrentDeviceInfo() {
        HashMap<String, String> map = new HashMap<>();
        map.put("url", this.url);
        Device device = this.device;
        if (device == null) {
            DLNAServiceInfo dLNAServiceInfo = this.mServiceInfo;
            if (dLNAServiceInfo != null) {
                map.put("manufacture", dLNAServiceInfo.manufacture);
                map.put("friendlyName", this.mServiceInfo.name);
            }
            return map;
        }
        map.put("manufacture", device.getManufacture());
        map.put("friendlyName", this.device.getFriendlyName());
        map.put("location", this.device.getLocation());
        return map;
    }

    public void requestRedirectUrl() {
        HttpURLConnection httpURLConnection;
        try {
            try {
                httpURLConnection = (HttpURLConnection) GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(new URL(this.url));
                try {
                    httpURLConnection.setConnectTimeout(5000);
                    httpURLConnection.setInstanceFollowRedirects(false);
                    httpURLConnection.connect();
                    if (GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(httpURLConnection) == 302) {
                        this.url = httpURLConnection.getHeaderField("Location");
                        CastLogger castLogger = this.mLogger;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("requestRedirectUrl url: ");
                        sb.append(this.url);
                        castLogger.d("SetAVTransportURI", StringBuilderCache.release(sb));
                    }
                } catch (Exception e) {
                    e = e;
                    CastLogger castLogger2 = this.mLogger;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("requestRedirectUrl Exception: ");
                    sb2.append(e.getMessage());
                    castLogger2.d("SetAVTransportURI", StringBuilderCache.release(sb2));
                }
            } finally {
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
            }
        } catch (Exception e2) {
            e = e2;
            httpURLConnection = null;
        }
    }

    private CommandExecuteStatus trackActionIsNull() throws JSONException {
        String absoluteURL;
        String uRLBase;
        String location;
        this.mLogger.d("SetAVTransportURI", "BDDLNA failed due to null SetAVTransportURI action");
        this.mMonitor.sendSourceEvent("BDDLNA_Play_Failure_Info", "BDDLNA failed due to null SetAVTransportURI action", this.mConnectId);
        if (this.service == null) {
            return null;
        }
        CommandExecuteStatus commandExecuteStatus = new CommandExecuteStatus();
        if (this.service.getServiceData().getSCPDNode() == null) {
            String scpdurl = this.service.getSCPDURL();
            Device rootDevice = this.service.getRootDevice();
            if (rootDevice == null) {
                absoluteURL = "";
                uRLBase = "";
                location = "";
            } else {
                uRLBase = rootDevice.getURLBase();
                location = rootDevice.getLocation();
                absoluteURL = rootDevice.getAbsoluteURL(scpdurl);
            }
            SourceMonitor sourceMonitor = this.mSourceMonitor;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("location is ");
            sb.append(location);
            sb.append(", urlBase is ");
            sb.append(uRLBase);
            sb.append(", scpdUrl is ");
            sb.append(scpdurl);
            sb.append(", absoluteUrl is ");
            sb.append(absoluteURL);
            sourceMonitor.LIZLLL(getCurrentDeviceInfo(), StringBuilderCache.release(sb), 22520000, this.mConnectId, false);
            this.mSourceMonitor.LIZLLL(getDeviceInfoAndPlayerInfo("", absoluteURL), "BDDLNA failed due to null scpd", 22520000, this.mConnectId, true);
            commandExecuteStatus.setPlayErrorCode(22520000);
            commandExecuteStatus.setDescription("BDDLNA failed due to null scpd");
            return commandExecuteStatus;
        }
        ActionList actionList = this.service.getActionList();
        if (actionList.isEmpty()) {
            this.mSourceMonitor.LIZLLL(getCurrentDeviceInfo(), "BDDLNA failed due to null action list", 22520001, this.mConnectId, false);
            this.mSourceMonitor.LIZLLL(getDeviceInfoAndPlayerInfo("", ""), "BDDLNA failed due to null action list", 22520001, this.mConnectId, true);
            commandExecuteStatus.setPlayErrorCode(22520001);
            commandExecuteStatus.setDescription("BDDLNA failed due to null action list");
            return commandExecuteStatus;
        }
        StringBuilder sb2 = new StringBuilder("ActionList:[");
        int size = actionList.size();
        for (int i = 0; i < size; i++) {
            Action action = actionList.getAction(i);
            if (action != null) {
                sb2.append(action.getName());
                sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
        }
        sb2.append("]");
        SourceMonitor sourceMonitor2 = this.mSourceMonitor;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("BDDLNA failed due to null SetAVTransportURI action");
        sb3.append((Object) sb2);
        sourceMonitor2.LIZLLL(getCurrentDeviceInfo(), StringBuilderCache.release(sb3), 22520002, this.mConnectId, false);
        this.mSourceMonitor.LIZLLL(getDeviceInfoAndPlayerInfo(sb2.toString(), ""), "BDDLNA failed due to null SetAVTransportURI action", 22520002, this.mConnectId, true);
        commandExecuteStatus.setPlayErrorCode(22520002);
        commandExecuteStatus.setDescription("BDDLNA failed due to null SetAVTransportURI action");
        return commandExecuteStatus;
    }

    private CommandExecuteStatus trackServiceIsNull() throws JSONException {
        this.mLogger.d("SetAVTransportURI", "BDDLNA failed due to null AVTransport service");
        this.mMonitor.sendSourceEvent("BDDLNA_Play_Failure_Info", "BDDLNA failed due to null AVTransport service", this.mConnectId);
        if (this.device == null) {
            return null;
        }
        CommandExecuteStatus commandExecuteStatus = new CommandExecuteStatus();
        String serviceTypeAndId = this.device.getServiceTypeAndId();
        ServiceList serviceList = this.device.getServiceList();
        DeviceList deviceList = this.device.getDeviceList();
        if (!serviceList.isEmpty() && !deviceList.isEmpty()) {
            SourceMonitor sourceMonitor = this.mSourceMonitor;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("BDDLNA failed due to AVTransport service is not in service and device list");
            sb.append(serviceTypeAndId);
            sourceMonitor.LIZLLL(getCurrentDeviceInfo(), StringBuilderCache.release(sb), 22510003, this.mConnectId, false);
            this.mSourceMonitor.LIZLLL(getDeviceInfoAndPlayerInfo(serviceTypeAndId, ""), "BDDLNA failed due to AVTransport service is not in service and device list", 22510003, this.mConnectId, true);
            commandExecuteStatus.setPlayErrorCode(22510003);
            commandExecuteStatus.setDescription("BDDLNA failed due to AVTransport service is not in service and device list");
            return commandExecuteStatus;
        }
        if (!serviceList.isEmpty()) {
            SourceMonitor sourceMonitor2 = this.mSourceMonitor;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("BDDLNA failed due to AVTransport service is not in service list");
            sb2.append(serviceTypeAndId);
            sourceMonitor2.LIZLLL(getCurrentDeviceInfo(), StringBuilderCache.release(sb2), 22510001, this.mConnectId, false);
            this.mSourceMonitor.LIZLLL(getDeviceInfoAndPlayerInfo(serviceTypeAndId, ""), "BDDLNA failed due to AVTransport service is not in service list", 22510001, this.mConnectId, true);
            commandExecuteStatus.setPlayErrorCode(22510001);
            commandExecuteStatus.setDescription("BDDLNA failed due to AVTransport service is not in service list");
            return commandExecuteStatus;
        }
        if (!deviceList.isEmpty()) {
            SourceMonitor sourceMonitor3 = this.mSourceMonitor;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("BDDLNA failed due to AVTransport service is not in device list");
            sb3.append(serviceTypeAndId);
            sourceMonitor3.LIZLLL(getCurrentDeviceInfo(), StringBuilderCache.release(sb3), 22510002, this.mConnectId, false);
            this.mSourceMonitor.LIZLLL(getDeviceInfoAndPlayerInfo(serviceTypeAndId, ""), "BDDLNA failed due to AVTransport service is not in device list", 22510002, this.mConnectId, true);
            commandExecuteStatus.setPlayErrorCode(22510002);
            commandExecuteStatus.setDescription("BDDLNA failed due to AVTransport service is not in device list");
            return commandExecuteStatus;
        }
        SourceMonitor sourceMonitor4 = this.mSourceMonitor;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("BDDLNA failed due to null AVTransport service");
        sb4.append(serviceTypeAndId);
        sourceMonitor4.LIZLLL(getCurrentDeviceInfo(), StringBuilderCache.release(sb4), 22510000, this.mConnectId, false);
        this.mSourceMonitor.LIZLLL(getDeviceInfoAndPlayerInfo(serviceTypeAndId, ""), "BDDLNA failed due to null AVTransport service", 22510000, this.mConnectId, true);
        commandExecuteStatus.setPlayErrorCode(22510000);
        commandExecuteStatus.setDescription("BDDLNA failed due to null AVTransport service");
        return commandExecuteStatus;
    }

    private boolean checkShouldSendStop(String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        byte[] bArrDecode = Base64.decode("5b2T6LSd", 0);
        if (bArrDecode != null && bArrDecode.length > 0) {
            str2 = new String(bArrDecode);
        } else {
            str2 = "unknown";
        }
        if (!str.contains(str2) && !str.contains("dangbei") && !str.contains("xianshiguang") && !str.contains("MGTV")) {
            return true;
        }
        this.mLogger.d("SetAVTransportURI", "checkShouldSendStop return false");
        return false;
    }

    private void fillAction(Action action) {
        String vCastUrlByType;
        if (this.retryCount == 0) {
            if (this.isVCast) {
                vCastUrlByType = getVCastUrlByType(Boolean.TRUE);
            } else {
                vCastUrlByType = this.url;
            }
        } else if (this.isVCast) {
            vCastUrlByType = getVCastUrlByType(Boolean.FALSE);
        } else {
            vCastUrlByType = this.url;
        }
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fillAction castUrl");
        sb.append(vCastUrlByType);
        castLogger.i("SetAVTransportURI", StringBuilderCache.release(sb));
        action.setArgumentValue("CurrentURI", vCastUrlByType);
        action.setArgumentValue("CurrentURIMetaData", toStringFromDoc(createDIDLNode(vCastUrlByType)));
        action.setArgumentValue("InstanceID", "0");
    }

    private String getVCastUrlByType(Boolean bool) {
        String strGroup;
        if (bool.booleanValue()) {
            return this.url.split("\\?")[0];
        }
        Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("(\\d)[^:]*").matcher(this.url);
        if (matcher.find()) {
            strGroup = matcher.group();
        } else {
            strGroup = "";
        }
        String[] strArrSplit = this.url.split("\\?")[1].split("&");
        String str = strArrSplit[0].split("=")[1];
        String str2 = strArrSplit[1].split("=")[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("http://");
        sb.append(strGroup);
        sb.append(Constants.COLON_SEPARATOR);
        sb.append(str);
        sb.append("/");
        sb.append(str2);
        return StringBuilderCache.release(sb);
    }

    public String toStringFromDoc(Document document) throws TransformerException, IllegalArgumentException {
        String string;
        try {
            Transformer transformerNewTransformer = TransformerFactory.newInstance().newTransformer();
            transformerNewTransformer.setOutputProperty("omit-xml-declaration", "yes");
            DOMSource dOMSource = new DOMSource(document);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            transformerNewTransformer.transform(dOMSource, new StreamResult(byteArrayOutputStream));
            string = byteArrayOutputStream.toString();
        } catch (Exception e) {
            e.printStackTrace();
            string = "";
        }
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("toStringFromDoc : ");
        sb.append(string);
        castLogger.d("SetAVTransportURI", StringBuilderCache.release(sb));
        return string;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004f  */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v12, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v13, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private android.util.Pair<java.lang.String, java.lang.Long> getFileInfo(boolean r10) throws java.lang.Throwable {
        /*
            r9 = this;
            java.lang.String r5 = "SetAVTransportURI"
            r4 = 0
            if (r10 == 0) goto L3a
            java.io.File r6 = new java.io.File
            java.lang.String r0 = ""
            r6.<init>(r0)
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Exception -> L1b
            r0 = 26
            if (r1 < r0) goto L35
            java.nio.file.Path r0 = r6.toPath()     // Catch: java.lang.Exception -> L1b
            java.lang.String r4 = java.nio.file.Files.probeContentType(r0)     // Catch: java.lang.Exception -> L1b
            goto L35
        L1b:
            r3 = move-exception
            com.byted.cast.common.CastLogger r2 = r9.mLogger
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "path getFileMimeType error Exception: "
            r1.append(r0)
            java.lang.String r0 = r3.getMessage()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.e(r5, r0)
        L35:
            long r1 = r6.length()
            goto L49
        L3a:
            int r0 = r9.retryCount
            r1 = 0
            if (r0 <= 0) goto L49
            boolean r0 = r9.isVCast
            if (r0 == 0) goto L5a
            java.lang.String r4 = "video/mp4"
            r1 = 1073741824(0x40000000, double:5.304989477E-315)
        L49:
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 == 0) goto L51
            java.lang.String r4 = "*"
        L51:
            java.lang.Long r0 = java.lang.Long.valueOf(r1)
            android.util.Pair r0 = android.util.Pair.create(r4, r0)
            return r0
        L5a:
            java.net.URL r3 = new java.net.URL     // Catch: java.lang.Exception -> L94 java.lang.Throwable -> Lb9
            java.lang.String r0 = r9.url     // Catch: java.lang.Exception -> L94 java.lang.Throwable -> Lb9
            r3.<init>(r0)     // Catch: java.lang.Exception -> L94 java.lang.Throwable -> Lb9
            java.net.URLConnection r6 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(r3)     // Catch: java.lang.Exception -> L94 java.lang.Throwable -> Lb9
            java.net.HttpURLConnection r6 = (java.net.HttpURLConnection) r6     // Catch: java.lang.Exception -> L94 java.lang.Throwable -> Lb9
            r0 = 1000(0x3e8, float:1.401E-42)
            r6.setConnectTimeout(r0)     // Catch: java.lang.Exception -> L90 java.lang.Throwable -> Lb6
            r6.connect()     // Catch: java.lang.Exception -> L90 java.lang.Throwable -> Lb6
            java.lang.String r4 = r6.getContentType()     // Catch: java.lang.Exception -> L90 java.lang.Throwable -> Lb6
            int r0 = r6.getContentLength()     // Catch: java.lang.Exception -> L90 java.lang.Throwable -> Lb6
            long r1 = (long) r0     // Catch: java.lang.Exception -> L90 java.lang.Throwable -> Lb6
        */
        //  java.lang.String r0 = ".*/[^;]*"
        /*
            java.util.regex.Pattern r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(r0)     // Catch: java.lang.Exception -> L90 java.lang.Throwable -> Lb6
            java.util.regex.Matcher r3 = r0.matcher(r4)     // Catch: java.lang.Exception -> L90 java.lang.Throwable -> Lb6
            boolean r0 = r3.find()     // Catch: java.lang.Exception -> L90 java.lang.Throwable -> Lb6
            if (r0 == 0) goto L8c
            java.lang.String r4 = r3.group()     // Catch: java.lang.Exception -> L90 java.lang.Throwable -> Lb6
        L8c:
            r6.disconnect()
            goto L49
        L90:
            r7 = move-exception
            r8 = r4
            r4 = r6
            goto L96
        L94:
            r7 = move-exception
            r8 = r4
        L96:
            com.byted.cast.common.CastLogger r6 = r9.mLogger     // Catch: java.lang.Throwable -> Lb9
            java.lang.StringBuilder r3 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Lb9
            java.lang.String r0 = "fileUrl getFileMimeType error Exception: "
            r3.append(r0)     // Catch: java.lang.Throwable -> Lb9
            java.lang.String r0 = r7.getMessage()     // Catch: java.lang.Throwable -> Lb9
            r3.append(r0)     // Catch: java.lang.Throwable -> Lb9
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r3)     // Catch: java.lang.Throwable -> Lb9
            r6.e(r5, r0)     // Catch: java.lang.Throwable -> Lb9
            if (r4 == 0) goto Lb4
            r4.disconnect()
        Lb4:
            r4 = r8
            goto L49
        Lb6:
            r0 = move-exception
            r4 = r6
            goto Lba
        Lb9:
            r0 = move-exception
        Lba:
            if (r4 == 0) goto Lbf
            r4.disconnect()
        Lbf:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byted.dlna.source.action.SetAVTransportURI.getFileInfo(boolean):android.util.Pair");
    }

    private CommandExecuteStatus trackRequestFail(Action action) throws JSONException {
        if (action == null) {
            return null;
        }
        CommandExecuteStatus commandExecuteStatus = action.getCommandExecuteStatus();
        if (commandExecuteStatus != null && commandExecuteStatus.getPlayErrorCode() != 0 && !TextUtils.isEmpty(commandExecuteStatus.getException())) {
            SourceMonitor sourceMonitor = this.mSourceMonitor;
            int playErrorCode = commandExecuteStatus.getPlayErrorCode();
            sourceMonitor.LIZLLL(getCurrentDeviceInfo(), commandExecuteStatus.getException(), playErrorCode, this.mConnectId, false);
            SourceMonitor sourceMonitor2 = this.mSourceMonitor;
            int playErrorCode2 = commandExecuteStatus.getPlayErrorCode();
            sourceMonitor2.LIZLLL(getDeviceInfoAndPlayerInfo(commandExecuteStatus.getException(), ""), commandExecuteStatus.getDescription(), playErrorCode2, this.mConnectId, true);
            return commandExecuteStatus;
        }
        CommandExecuteStatus commandExecuteStatus2 = new CommandExecuteStatus();
        UPnPStatus controlStatus = action.getControlStatus();
        if (controlStatus != null && controlStatus.getCode() != 0 && !TextUtils.isEmpty(controlStatus.getDescription())) {
            SourceMonitor sourceMonitor3 = this.mSourceMonitor;
            int code = controlStatus.getCode() + 22550000;
            sourceMonitor3.LIZLLL(getCurrentDeviceInfo(), controlStatus.getDescription(), code, this.mConnectId, false);
            SourceMonitor sourceMonitor4 = this.mSourceMonitor;
            int code2 = controlStatus.getCode() + 22550000;
            sourceMonitor4.LIZLLL(getDeviceInfoAndPlayerInfo(controlStatus.getDescription(), ""), controlStatus.getDescription(), code2, this.mConnectId, true);
            commandExecuteStatus2.setPlayErrorCode(controlStatus.getCode() + 22550000);
            commandExecuteStatus2.setDescription("upnp error");
            commandExecuteStatus2.setUpnpError(true);
            return commandExecuteStatus2;
        }
        UPnPStatus status = action.getStatus();
        if (status != null) {
            SourceMonitor sourceMonitor5 = this.mSourceMonitor;
            int code3 = status.getCode() + 22540000;
            sourceMonitor5.LIZLLL(getCurrentDeviceInfo(), status.getDescription(), code3, this.mConnectId, false);
            SourceMonitor sourceMonitor6 = this.mSourceMonitor;
            int code4 = status.getCode() + 22550000;
            sourceMonitor6.LIZLLL(getDeviceInfoAndPlayerInfo(status.getDescription(), ""), status.getDescription(), code4, this.mConnectId, true);
            commandExecuteStatus2.setPlayErrorCode(status.getCode() + 22540000);
            commandExecuteStatus2.setDescription("http error");
        }
        return commandExecuteStatus2;
    }

    private Document createDIDLNode(String str) throws Throwable {
        boolean z;
        DocumentBuilderFactory documentBuilderFactoryNewInstance = DocumentBuilderFactory.newInstance();
        try {
            documentBuilderFactoryNewInstance.setFeature("http://javax.xml.XMLConstants/feature/secure-processing", true);
        } catch (ParserConfigurationException e) {
            e.printStackTrace();
        }
        Document documentNewDocument = null;
        try {
            documentNewDocument = documentBuilderFactoryNewInstance.newDocumentBuilder().newDocument();
            documentNewDocument.setXmlStandalone(false);
            Element elementCreateElement = documentNewDocument.createElement("DIDL-Lite");
            elementCreateElement.setAttribute("xmlns", "urn:schemas-upnp-org:metadata-1-0/DIDL-Lite/");
            elementCreateElement.setAttribute("xmlns:upnp", "urn:schemas-upnp-org:metadata-1-0/upnp/");
            elementCreateElement.setAttribute("xmlns:dc", "http://purl.org/dc/elements/1.1/");
            elementCreateElement.setAttribute("xmlns:sec", "http://www.sec.co.kr/");
            Element elementCreateElement2 = documentNewDocument.createElement("item");
            Element elementCreateElement3 = documentNewDocument.createElement("res");
            Element elementCreateElement4 = documentNewDocument.createElement("upnp:class");
            elementCreateElement3.setTextContent(str);
            if (!TextUtils.isEmpty("")) {
                z = true;
            } else {
                z = false;
            }
            Pair<String, Long> fileInfo = getFileInfo(z);
            String str2 = (String) fileInfo.first;
            int i = this.mediaType;
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            elementCreateElement4.setTextContent("object.item.articleItem");
                            if (TextUtils.equals("*", str2)) {
                                str2 = "text/html";
                            }
                        }
                    } else {
                        elementCreateElement4.setTextContent("object.item.imageItem");
                        if (TextUtils.equals("*", str2)) {
                            str2 = "image/*";
                        }
                    }
                } else {
                    elementCreateElement4.setTextContent("object.item.audioItem.musicTrack");
                    if (TextUtils.equals("*", str2)) {
                        str2 = "audio/*";
                    }
                }
            } else {
                elementCreateElement4.setTextContent("object.item.videoItem");
                if (TextUtils.equals("*", str2)) {
                    str2 = "video/*";
                }
            }
            elementCreateElement3.setAttribute("protocolInfo", String.format("http-get:*:%s:DLNA.ORG_OP=01;DLNA.ORG_FLAGS=01700000000000000000000000000000", str2));
            long jLongValue = ((Long) fileInfo.second).longValue();
            if (jLongValue != 0) {
                elementCreateElement3.setAttribute("size", String.valueOf(jLongValue));
            }
            elementCreateElement2.setAttribute("id", this.mMonitor.sourceConnectID);
            elementCreateElement2.setAttribute("parentID", String.format("%s", str2));
            elementCreateElement2.setAttribute("restricted", ProfileManager.VERSION);
            MediaAssetBean mediaAssetBean = this.dlnaMediaAssetBean;
            if (mediaAssetBean != null) {
                JSONObject jSONObjectEncode = mediaAssetBean.encode();
                Iterator<String> itKeys = jSONObjectEncode.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    String str3 = (String) jSONObjectEncode.get(next);
                    if (!TextUtils.equals("null", str3)) {
                        Element elementCreateElement5 = documentNewDocument.createElement(next);
                        if (TextUtils.equals("dc:title", next)) {
                            elementCreateElement5.setTextContent(Utils.filterEmoji(str3));
                        } else {
                            elementCreateElement5.setTextContent(str3);
                        }
                        elementCreateElement2.appendChild(elementCreateElement5);
                    }
                }
                String customDlnaXmlElement = this.dlnaMediaAssetBean.getCustomDlnaXmlElement();
                if (!TextUtils.isEmpty(customDlnaXmlElement)) {
                    try {
                        JSONObject jSONObject = new JSONObject(customDlnaXmlElement);
                        Iterator<String> itKeys2 = jSONObject.keys();
                        while (itKeys2.hasNext()) {
                            String next2 = itKeys2.next();
                            String str4 = (String) jSONObject.get(next2);
                            if (!"null".equals(str4)) {
                                Element elementCreateElement6 = documentNewDocument.createElement(next2);
                                elementCreateElement6.setTextContent(str4);
                                elementCreateElement2.appendChild(elementCreateElement6);
                            }
                        }
                    } catch (JSONException e2) {
                        e2.printStackTrace();
                    }
                }
            } else {
                Element elementCreateElement7 = documentNewDocument.createElement("dc:title");
                Element elementCreateElement8 = documentNewDocument.createElement("upnp:artist");
                Element elementCreateElement9 = documentNewDocument.createElement("dc:creator");
                elementCreateElement7.setTextContent("ByteCast Dlna");
                elementCreateElement8.setTextContent("ByteDance");
                elementCreateElement9.setTextContent("ByteDance");
                elementCreateElement2.appendChild(elementCreateElement7);
                elementCreateElement2.appendChild(elementCreateElement8);
                elementCreateElement2.appendChild(elementCreateElement9);
            }
            elementCreateElement2.appendChild(elementCreateElement4);
            elementCreateElement2.appendChild(elementCreateElement3);
            elementCreateElement.appendChild(elementCreateElement2);
            documentNewDocument.appendChild(elementCreateElement);
            return documentNewDocument;
        } catch (Exception e3) {
            e3.printStackTrace();
            return documentNewDocument;
        }
    }

    @Override // com.byted.dlna.source.action.BaseAction
    public SetAvTransportURIInfo execute(Service service) throws JSONException {
        boolean zPostControlAction;
        Device device = this.device;
        if (device == null) {
            trackDeviceIsNull();
            SetAvTransportURIInfo setAvTransportURIInfo = new SetAvTransportURIInfo();
            setAvTransportURIInfo.setSuccess(false);
            setAvTransportURIInfo.setCommandExecuteStatus(new CommandExecuteStatus(22500002, "BDDLNA failed due to no device", "BDDLNA failed due to no device"));
            return setAvTransportURIInfo;
        }
        if (service == null) {
            CommandExecuteStatus commandExecuteStatusTrackServiceIsNull = trackServiceIsNull();
            SetAvTransportURIInfo setAvTransportURIInfo2 = new SetAvTransportURIInfo();
            setAvTransportURIInfo2.setSuccess(false);
            setAvTransportURIInfo2.setCommandExecuteStatus(commandExecuteStatusTrackServiceIsNull);
            return setAvTransportURIInfo2;
        }
        if (checkShouldSendStop(device.getManufacture())) {
            new Stop(this.device).execute();
        }
        Action action = service.getAction("SetAVTransportURI");
        if (action == null) {
            CommandExecuteStatus commandExecuteStatusTrackActionIsNull = trackActionIsNull();
            SetAvTransportURIInfo setAvTransportURIInfo3 = new SetAvTransportURIInfo();
            setAvTransportURIInfo3.setSuccess(false);
            setAvTransportURIInfo3.setCommandExecuteStatus(commandExecuteStatusTrackActionIsNull);
            return setAvTransportURIInfo3;
        }
        while (true) {
            CastLogger castLogger = this.mLogger;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("action.postControlAction try Count: ");
            sb.append(this.retryCount);
            castLogger.d("SetAVTransportURI", StringBuilderCache.release(sb));
            if (this.isRedirectUrl) {
                requestRedirectUrl();
            }
            fillAction(action);
            zPostControlAction = action.postControlAction();
            if (!zPostControlAction) {
                UPnPStatus controlStatus = action.getControlStatus();
                if (controlStatus != null && controlStatus.getCode() != 0 && !TextUtils.isEmpty(controlStatus.getDescription()) && controlStatus.getCode() == 716 && !this.isRedirectUrl) {
                    requestRedirectUrl();
                    fillAction(action);
                    zPostControlAction = action.postControlAction();
                    this.mLogger.d("SetAVTransportURI", "action.postControlAction 716 retry");
                    break;
                }
                CommandExecuteStatus commandExecuteStatus = action.getCommandExecuteStatus();
                if (commandExecuteStatus != null && (commandExecuteStatus.getPlayErrorCode() == 22530000 || commandExecuteStatus.getPlayErrorCode() == 22530001)) {
                    fillAction(action);
                    try {
                        URL url = new URL(this.device.getLocation());
                        zPostControlAction = action.postControlAction(url.getHost(), url.getPort());
                    } catch (MalformedURLException e) {
                        CastLogger castLogger2 = this.mLogger;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("MalformedURLException e : ");
                        sb2.append(e.getLocalizedMessage());
                        castLogger2.d("SetAVTransportURI", StringBuilderCache.release(sb2));
                    }
                }
                int i = this.retryCount + 1;
                this.retryCount = i;
                if (!zPostControlAction) {
                    break;
                    break;
                }
                break;
            }
            int i2 = this.retryCount + 1;
            this.retryCount = i2;
            if (!zPostControlAction || i2 >= 2) {
                break;
            }
        }
        SetAvTransportURIInfo setAvTransportURIInfo4 = new SetAvTransportURIInfo();
        if (zPostControlAction) {
            setAvTransportURIInfo4.setSuccess(true);
            return setAvTransportURIInfo4;
        }
        CommandExecuteStatus commandExecuteStatusTrackRequestFail = trackRequestFail(action);
        setAvTransportURIInfo4.setSuccess(false);
        setAvTransportURIInfo4.setCommandExecuteStatus(commandExecuteStatusTrackRequestFail);
        return setAvTransportURIInfo4;
    }

    private HashMap<String, String> getDeviceInfoAndPlayerInfo(String str, String str2) {
        HashMap<String, String> map = new HashMap<>();
        Device device = this.device;
        if (device != null) {
            map.putAll(device.getDeviceMap());
        }
        if (!TextUtils.isEmpty(str2)) {
            map.put("absolute_url", str2);
        }
        map.put("cast_url", this.url);
        map.put("err_exception", str);
        return map;
    }

    public SetAVTransportURI(ContextManager.CastContext castContext, Device device, DLNAPlayerInfo dLNAPlayerInfo, String str) {
        super(device);
        this.localFilePath = "";
        this.url = dLNAPlayerInfo.getUrl();
        this.mediaType = dLNAPlayerInfo.getType();
        this.dlnaMediaAssetBean = dLNAPlayerInfo.getDlnaMediaAssetBean();
        this.mConnectId = str;
        this.mCastContext = castContext;
        this.mServiceInfo = dLNAPlayerInfo.getDevice();
        this.isRedirectUrl = dLNAPlayerInfo.isRedirectUrl();
        this.mMonitor = ContextManager.getMonitor(this.mCastContext);
        this.mLogger = ContextManager.getLogger(this.mCastContext);
        this.mTeaEventTrack = ContextManager.getTeaEventTrack(this.mCastContext);
        this.mSourceMonitor = SourceMonitor.getSourceMonitor(castContext);
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("this.url =  : ");
        sb.append(this.url);
        sb.append(" this.localFilePath =  : ");
        sb.append("");
        castLogger.d("SetAVTransportURI", StringBuilderCache.release(sb));
        this.isVCast = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("rtmp://.*?hport=.*&hhost=").matcher(this.url).find();
    }
}
