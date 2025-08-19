package X;

import android.text.TextUtils;
import com.byted.cast.common.CastLogger;
import com.byted.cast.common.CastMonitor;
import com.byted.cast.common.ContextManager;
import com.byted.cast.common.source.ServiceInfo;
import com.byted.cast.common.source.ServiceInfoOrigin;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.1BbD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2212121BbD {
    public final CastMonitor LIZ;
    public final CastLogger LIZIZ;
    public final List<C2212261BbR> LIZJ;
    public final List<C2212251BbQ> LIZLLL;
    public final List<String> LJ;
    public final List<String> LJFF;
    public ServiceInfo LJI;

    public C2212121BbD() {
        throw null;
    }

    public final List<ServiceInfo> LIZLLL() {
        ArrayList arrayList = new ArrayList();
        Iterator it = ((CopyOnWriteArrayList) this.LIZJ).iterator();
        while (true) {
            int i = 1;
            if (!it.hasNext()) {
                break;
            }
            C2212261BbR c2212261BbR = (C2212261BbR) it.next();
            CastLogger castLogger = this.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("wrapper : ");
            sb.append(c2212261BbR);
            castLogger.d("ServiceInfoManager", StringBuilderCache.release(sb));
            if ("ChromeCast".equals(c2212261BbR.LIZJ)) {
                CastLogger castLogger2 = this.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("serviceInfo : ");
                sb2.append(c2212261BbR.LJ);
                castLogger2.d("ServiceInfoManager", StringBuilderCache.release(sb2));
                arrayList.add(c2212261BbR.LJ);
            } else {
                Iterator it2 = arrayList.iterator();
                boolean z = false;
                while (it2.hasNext()) {
                    ServiceInfo serviceInfo = (ServiceInfo) it2.next();
                    if (serviceInfo != null) {
                        if (TextUtils.equals(c2212261BbR.LIZ, serviceInfo.ip) && c2212261BbR.LIZLLL == serviceInfo.port) {
                            this.LIZIZ.d("ServiceInfoManager", "isSameDevice ip&port same,return true!");
                        } else if (!TextUtils.isEmpty(c2212261BbR.LIZJ) && !TextUtils.isEmpty(serviceInfo.protocols)) {
                            if (TextUtils.equals(c2212261BbR.LIZJ, "BDDLNA") && serviceInfo.protocols.contains("BDDLNA")) {
                                if (!TextUtils.equals(c2212261BbR.LIZ, serviceInfo.ip) || !TextUtils.equals(c2212261BbR.LIZIZ, serviceInfo.name) || !TextUtils.equals(serviceInfo.serviceIdentifierUDN, c2212261BbR.LJ.serviceIdentifierUDN)) {
                                }
                            } else if (!TextUtils.equals(c2212261BbR.LIZ, serviceInfo.ip) || !TextUtils.equals(c2212261BbR.LIZIZ, serviceInfo.name)) {
                            }
                        } else {
                            CastLogger castLogger3 = this.LIZIZ;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("isSameDevice type is empty, return false ! type is ");
                            sb3.append(c2212261BbR.LIZJ);
                            sb3.append(" protocols is ");
                            sb3.append(serviceInfo.protocols);
                            castLogger3.d("ServiceInfoManager", StringBuilderCache.release(sb3));
                        }
                        String str = serviceInfo.protocols;
                        String str2 = c2212261BbR.LIZJ;
                        if (!TextUtils.isEmpty(str) && !str.contains(str2)) {
                            String[] strArrSplit = str.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                            if (strArrSplit.length >= i) {
                                Iterator<String> it3 = this.LJ.iterator();
                                while (true) {
                                    if (!it3.hasNext()) {
                                        break;
                                    }
                                    String next = it3.next();
                                    if (TextUtils.equals(next, strArrSplit[0])) {
                                        break;
                                    }
                                    if (TextUtils.equals(next, str2)) {
                                        CastLogger castLogger4 = this.LIZIZ;
                                        StringBuilder sb4 = StringBuilderCache.get();
                                        sb4.append("handle data set higher priority protocol port:");
                                        sb4.append(c2212261BbR.LIZLLL);
                                        sb4.append(",service info port:");
                                        sb4.append(serviceInfo.port);
                                        castLogger4.d("ServiceInfoManager", StringBuilderCache.release(sb4));
                                        serviceInfo.port = c2212261BbR.LIZLLL;
                                        break;
                                    }
                                }
                            }
                        }
                        if (TextUtils.isEmpty(serviceInfo.protocols) || !serviceInfo.protocols.contains(c2212261BbR.LIZJ)) {
                            String strRelease = serviceInfo.protocols;
                            String str3 = c2212261BbR.LIZJ;
                            if (TextUtils.isEmpty(strRelease)) {
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append(str3);
                                sb5.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                strRelease = StringBuilderCache.release(sb5);
                            } else if (!strRelease.contains(str3)) {
                                if (!this.LJ.contains(str3) && !strRelease.contains(str3)) {
                                    if (strRelease.endsWith(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
                                        StringBuilder sb6 = StringBuilderCache.get();
                                        sb6.append(strRelease);
                                        sb6.append(str3);
                                        sb6.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                        strRelease = StringBuilderCache.release(sb6);
                                    } else {
                                        StringBuilder sb7 = StringBuilderCache.get();
                                        sb7.append(strRelease);
                                        sb7.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                        sb7.append(str3);
                                        sb7.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                        strRelease = StringBuilderCache.release(sb7);
                                    }
                                } else {
                                    String[] strArrSplit2 = strRelease.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                    int length = strArrSplit2.length + 1;
                                    String[] strArr = new String[length];
                                    int i2 = 0;
                                    while (i2 < strArrSplit2.length) {
                                        int i3 = i2 + 1;
                                        strArr[i3] = strArrSplit2[i2];
                                        i2 = i3;
                                    }
                                    int i4 = 1;
                                    while (i4 < length) {
                                        if (this.LJ.contains(strArr[i4]) && this.LJ.indexOf(strArr[i4]) < this.LJ.indexOf(str3)) {
                                            strArr[i4 - 1] = strArr[i4];
                                            i4++;
                                        } else {
                                            strArr[i4 - 1] = str3;
                                            break;
                                        }
                                    }
                                    strArr[i4 - 1] = str3;
                                    strRelease = "";
                                    for (int i5 = 0; i5 < length; i5++) {
                                        String str4 = strArr[i5];
                                        StringBuilder sb8 = StringBuilderCache.get();
                                        sb8.append(strRelease);
                                        sb8.append(str4);
                                        sb8.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                        strRelease = StringBuilderCache.release(sb8);
                                    }
                                    CastLogger castLogger5 = this.LIZIZ;
                                    StringBuilder sb9 = StringBuilderCache.get();
                                    sb9.append("get sorted protocols:");
                                    sb9.append(strRelease);
                                    castLogger5.d("ServiceInfoManager", StringBuilderCache.release(sb9));
                                }
                            }
                            serviceInfo.protocols = strRelease;
                            CastLogger castLogger6 = this.LIZIZ;
                            StringBuilder sb10 = StringBuilderCache.get();
                            sb10.append(" serviceInfo.protocols  : ");
                            sb10.append(serviceInfo.protocols);
                            castLogger6.d("ServiceInfoManager", StringBuilderCache.release(sb10));
                        }
                        if (TextUtils.equals(c2212261BbR.LIZJ, "LeLink")) {
                            ServiceInfo serviceInfo2 = c2212261BbR.LJ;
                            serviceInfo.types = serviceInfo2.types;
                            serviceInfo.browseLeLinkExtras = serviceInfo2.browseLeLinkExtras;
                        } else if (TextUtils.equals(c2212261BbR.LIZJ, "BDLink")) {
                            ServiceInfo serviceInfo3 = c2212261BbR.LJ;
                            serviceInfo.data = serviceInfo3.data;
                            serviceInfo.width = serviceInfo3.width;
                            serviceInfo.height = serviceInfo3.height;
                            serviceInfo.deviceID = serviceInfo3.deviceID;
                            serviceInfo.setSupportPing(serviceInfo3.isSupportPing());
                            serviceInfo.setSupportDetect(c2212261BbR.LJ.isSupportDetect());
                            CastLogger castLogger7 = this.LIZIZ;
                            StringBuilder sb11 = StringBuilderCache.get();
                            sb11.append("serviceInfo.protocols:");
                            sb11.append(serviceInfo.protocols);
                            castLogger7.i("ServiceInfoManager", StringBuilderCache.release(sb11));
                        } else if (TextUtils.equals(c2212261BbR.LIZJ, "ByteLink")) {
                            ServiceInfo serviceInfo4 = c2212261BbR.LJ;
                            serviceInfo.data = serviceInfo4.data;
                            serviceInfo.portMirror = serviceInfo4.portMirror;
                            serviceInfo.portInvite = serviceInfo4.portInvite;
                            serviceInfo.width = serviceInfo4.width;
                            serviceInfo.height = serviceInfo4.height;
                            serviceInfo.fps = serviceInfo4.fps;
                            serviceInfo.features = serviceInfo4.features;
                            serviceInfo.deviceID = serviceInfo4.deviceID;
                            serviceInfo.firewall = serviceInfo4.firewall;
                            serviceInfo.bitrate = serviceInfo4.bitrate;
                            serviceInfo.micScale = serviceInfo4.micScale;
                            serviceInfo.audioSource = serviceInfo4.audioSource;
                            serviceInfo.serverMode = serviceInfo4.serverMode;
                            serviceInfo.landscape = serviceInfo4.landscape;
                            serviceInfo.sinkPC = serviceInfo4.sinkPC;
                        } else if (!TextUtils.equals(c2212261BbR.LIZJ, "BDDLNA") && !TextUtils.equals(c2212261BbR.LIZJ, "DIAL")) {
                            if (TextUtils.equals(c2212261BbR.LIZJ, "SmartView")) {
                                serviceInfo.smartViewService = c2212261BbR.LJ.smartViewService;
                            }
                        } else {
                            ServiceInfo serviceInfo5 = c2212261BbR.LJ;
                            serviceInfo.manufacture = serviceInfo5.manufacture;
                            if (!TextUtils.isEmpty(serviceInfo5.data)) {
                                serviceInfo.data = c2212261BbR.LJ.data;
                            }
                        }
                        serviceInfo.serviceIdentifierUDN = c2212261BbR.LJ.serviceIdentifierUDN;
                        if (TextUtils.isEmpty(serviceInfo.dialServerUrl)) {
                            serviceInfo.dialServerUrl = c2212261BbR.LJ.dialServerUrl;
                        }
                        serviceInfo.deviceParams.putAll(c2212261BbR.LJ.deviceParams);
                        z = true;
                    }
                    i = 1;
                }
                if (!z && c2212261BbR.LJ != null) {
                    CastLogger castLogger8 = this.LIZIZ;
                    StringBuilder sb12 = StringBuilderCache.get();
                    sb12.append("serviceInfo : ");
                    sb12.append(c2212261BbR.LJ);
                    castLogger8.d("ServiceInfoManager", StringBuilderCache.release(sb12));
                    arrayList.add(c2212261BbR.LJ.deepCopy());
                }
            }
        }
        Iterator it4 = arrayList.iterator();
        while (it4.hasNext()) {
            ServiceInfo serviceInfo6 = (ServiceInfo) it4.next();
            CastLogger castLogger9 = this.LIZIZ;
            StringBuilder sb13 = StringBuilderCache.get();
            sb13.append("service : ");
            sb13.append(serviceInfo6);
            castLogger9.d("ServiceInfoManager", StringBuilderCache.release(sb13));
            String[] strArrSplit3 = serviceInfo6.protocols.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
            for (int i6 = 0; i6 < strArrSplit3.length; i6++) {
                if (!this.LJ.contains(strArrSplit3[i6]) && !this.LJFF.contains(strArrSplit3[i6])) {
                    strArrSplit3[i6] = "";
                }
            }
            serviceInfo6.protocols = "";
            for (int i7 = 0; i7 < strArrSplit3.length; i7++) {
                if (!TextUtils.isEmpty(strArrSplit3[i7])) {
                    StringBuilder sb14 = StringBuilderCache.get();
                    sb14.append(serviceInfo6.protocols);
                    sb14.append(strArrSplit3[i7]);
                    sb14.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    serviceInfo6.protocols = StringBuilderCache.release(sb14);
                }
            }
        }
        List<C2212251BbQ> list = this.LIZLLL;
        if (list != null && !((CopyOnWriteArrayList) list).isEmpty()) {
            Iterator it5 = ((CopyOnWriteArrayList) this.LIZLLL).iterator();
            while (it5.hasNext()) {
                C2212261BbR c2212261BbR2 = (C2212261BbR) it5.next();
                Iterator it6 = arrayList.iterator();
                boolean z2 = false;
                while (it6.hasNext()) {
                    ServiceInfo serviceInfo7 = (ServiceInfo) it6.next();
                    if (TextUtils.equals(serviceInfo7.name, c2212261BbR2.LIZIZ)) {
                        StringBuilder sb15 = StringBuilderCache.get();
                        sb15.append(serviceInfo7.protocols);
                        sb15.append("WIFIP2P,");
                        serviceInfo7.protocols = StringBuilderCache.release(sb15);
                        z2 = true;
                    }
                }
                if (!z2) {
                    arrayList.add(c2212261BbR2.LJ);
                }
            }
        }
        return arrayList;
    }

    public final C2212261BbR LIZJ(ServiceInfo serviceInfo) {
        synchronized (this) {
            if (serviceInfo == null) {
                this.LIZIZ.w("ServiceInfoManager", "serviceInfo is null");
                return null;
            }
            List<String> list = this.LJ;
            if (list != null && list.size() != 0) {
                if (this.LJI != null) {
                    C2212261BbR c2212261BbR = new C2212261BbR();
                    ServiceInfo serviceInfo2 = this.LJI;
                    c2212261BbR.LJ = serviceInfo2;
                    String str = serviceInfo2.protocols;
                    if (str == null) {
                        return c2212261BbR;
                    }
                    if (str.contains("BDLink")) {
                        c2212261BbR.LIZJ = "BDLink";
                    } else if (this.LJI.protocols.contains("BDCloud")) {
                        c2212261BbR.LIZJ = "BDCloud";
                        c2212261BbR.LJ.isSupportPlayList = serviceInfo.isSupportPlayList;
                    } else if (this.LJI.protocols.contains("ChromeCast")) {
                        c2212261BbR.LIZJ = "ChromeCast";
                    } else if (this.LJI.protocols.contains("SmartView")) {
                        c2212261BbR.LIZJ = "SmartView";
                    } else if (this.LJI.protocols.contains("DIAL")) {
                        c2212261BbR.LIZJ = "DIAL";
                    }
                    return c2212261BbR;
                }
                ArrayList arrayList = new ArrayList();
                Iterator it = ((CopyOnWriteArrayList) this.LIZJ).iterator();
                while (it.hasNext()) {
                    C2212261BbR c2212261BbR2 = (C2212261BbR) it.next();
                    if (TextUtils.equals(c2212261BbR2.LIZ, serviceInfo.ip) && TextUtils.equals(c2212261BbR2.LIZIZ, serviceInfo.name)) {
                        arrayList.add(c2212261BbR2);
                    }
                }
                for (String str2 : this.LJ) {
                    if (!TextUtils.isEmpty(serviceInfo.protocols) && serviceInfo.protocols.contains(str2)) {
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            C2212261BbR c2212261BbR3 = (C2212261BbR) it2.next();
                            if (TextUtils.equals(c2212261BbR3.LIZJ, str2) && c2212261BbR3.LIZLLL == serviceInfo.port) {
                                return c2212261BbR3;
                            }
                        }
                    }
                }
                for (String str3 : this.LJ) {
                    if (!TextUtils.isEmpty(serviceInfo.protocols) && serviceInfo.protocols.contains(str3)) {
                        Iterator it3 = arrayList.iterator();
                        while (it3.hasNext()) {
                            C2212261BbR c2212261BbR4 = (C2212261BbR) it3.next();
                            if (TextUtils.equals(c2212261BbR4.LIZJ, str3)) {
                                return c2212261BbR4;
                            }
                        }
                    }
                }
                if (this.LJ.contains("BDDLNA") && !TextUtils.isEmpty(serviceInfo.protocols) && serviceInfo.protocols.contains("BDDLNA")) {
                    Iterator it4 = ((CopyOnWriteArrayList) this.LIZJ).iterator();
                    while (it4.hasNext()) {
                        C2212261BbR c2212261BbR5 = (C2212261BbR) it4.next();
                        if (TextUtils.equals(c2212261BbR5.LJ.serviceIdentifierUDN, serviceInfo.serviceIdentifierUDN)) {
                            return c2212261BbR5;
                        }
                    }
                }
                CastMonitor castMonitor = this.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("play we cannot find device, linkProtocols : ");
                sb.append(this.LJ);
                sb.append(", alllist : ");
                sb.append(this.LIZJ);
                sb.append(",serviceInfo:");
                sb.append(serviceInfo);
                castMonitor.sendSourceEvent("ByteCast_Play_Failure_Info", StringBuilderCache.release(sb), serviceInfo.connectID);
                return null;
            }
            CastMonitor castMonitor2 = this.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("play we cannot find device, linkProtocols : ");
            sb2.append(this.LJ);
            sb2.append(",serviceInfo:");
            sb2.append(serviceInfo);
            castMonitor2.sendSourceEvent("ByteCast_Play_Failure_Info", StringBuilderCache.release(sb2), serviceInfo.connectID);
            return null;
        }
    }

    public final void LIZIZ(int i, String str) {
        CastLogger castLogger = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clearData, code: ");
        sb.append(i);
        sb.append(", type: ");
        sb.append(str);
        castLogger.d("ServiceInfoManager", StringBuilderCache.release(sb));
        if (!TextUtils.equals(str, "BDLink") && !TextUtils.equals(str, "ByteLink")) {
            ArrayList arrayList = new ArrayList();
            Iterator it = ((CopyOnWriteArrayList) this.LIZJ).iterator();
            while (it.hasNext()) {
                C2212261BbR c2212261BbR = (C2212261BbR) it.next();
                if (TextUtils.equals(c2212261BbR.LIZJ, str)) {
                    arrayList.add(c2212261BbR);
                }
            }
            ((CopyOnWriteArrayList) this.LIZJ).removeAll(arrayList);
        } else {
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = ((CopyOnWriteArrayList) this.LIZJ).iterator();
            while (it2.hasNext()) {
                C2212261BbR c2212261BbR2 = (C2212261BbR) it2.next();
                if (TextUtils.equals(c2212261BbR2.LIZJ, str)) {
                    ServiceInfoOrigin originFrom = c2212261BbR2.LJ.getOriginFrom();
                    originFrom.clearOriginBit(i, str);
                    if (originFrom.isEmpty()) {
                        arrayList2.add(c2212261BbR2);
                    }
                }
            }
            ((CopyOnWriteArrayList) this.LIZJ).removeAll(arrayList2);
        }
        if (TextUtils.equals("WIFIP2P", str) && i != 5 && i != 7 && i != 8) {
            ArrayList arrayList3 = new ArrayList();
            Iterator it3 = ((CopyOnWriteArrayList) this.LIZLLL).iterator();
            while (it3.hasNext()) {
                arrayList3.add(it3.next());
            }
            ((CopyOnWriteArrayList) this.LIZLLL).removeAll(arrayList3);
        }
    }

    public final List<ServiceInfo> LJ(int i, String str, List<ServiceInfo> list) {
        List<ServiceInfo> listLIZLLL;
        ArrayList arrayList = new ArrayList();
        if (i != 2) {
            synchronized (C2212121BbD.class) {
                LIZIZ(i, str);
                LIZ(i, str, list);
                listLIZLLL = LIZLLL();
            }
            return listLIZLLL;
        }
        return arrayList;
    }

    public C2212121BbD(ContextManager.CastContext castContext, List<String> list, List<String> list2) {
        this.LIZJ = new CopyOnWriteArrayList();
        this.LIZLLL = new CopyOnWriteArrayList();
        this.LJ = list;
        this.LJFF = list2;
        this.LIZ = ContextManager.getMonitor(castContext);
        this.LIZIZ = ContextManager.getLogger(castContext);
    }

    public final void LIZ(int i, String str, List<ServiceInfo> list) {
        CastLogger castLogger = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addData, link :");
        sb.append(this.LJ);
        sb.append(", mirror:");
        sb.append(this.LJFF);
        castLogger.i("ServiceInfoManager", StringBuilderCache.release(sb));
        for (ServiceInfo serviceInfo : list) {
            CastLogger castLogger2 = this.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("addData, code: ");
            sb2.append(i);
            sb2.append(", type: ");
            sb2.append(str);
            sb2.append(", serviceInfo: ");
            sb2.append(serviceInfo);
            castLogger2.d("ServiceInfoManager", StringBuilderCache.release(sb2));
            if ((TextUtils.isEmpty(serviceInfo.protocols) || !serviceInfo.protocols.contains(str)) && ((TextUtils.equals(str, "BDLink") && this.LJ.contains("BDLink")) || !TextUtils.equals(str, "BDLink"))) {
                if (this.LJ.contains(str) && serviceInfo.deviceParams.containsKey("com.ss.cast:sink-bdlink")) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(serviceInfo.protocols);
                    sb3.append(str);
                    sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    serviceInfo.protocols = StringBuilderCache.release(sb3);
                    CastLogger castLogger3 = this.LIZIZ;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("addData, type:");
                    sb4.append(str);
                    sb4.append(", protocols:");
                    sb4.append(serviceInfo.protocols);
                    castLogger3.i("ServiceInfoManager", StringBuilderCache.release(sb4));
                } else if (this.LJ.contains(str) && !TextUtils.equals("BDLink", str)) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append(serviceInfo.protocols);
                    sb5.append(str);
                    sb5.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    serviceInfo.protocols = StringBuilderCache.release(sb5);
                    CastLogger castLogger4 = this.LIZIZ;
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("addData, type:");
                    sb6.append(str);
                    sb6.append(", protocols:");
                    sb6.append(serviceInfo.protocols);
                    castLogger4.i("ServiceInfoManager", StringBuilderCache.release(sb6));
                }
            }
            String str2 = serviceInfo.ip;
            int i2 = serviceInfo.port;
            String str3 = serviceInfo.name;
            if (!"ChromeCast".equals(str) && !"DIAL".equals(str) && !"WebOSTV".contains(str) && !"SmartView".contains(str)) {
                if (!TextUtils.isEmpty(str2)) {
                    Iterator it = ((CopyOnWriteArrayList) this.LIZJ).iterator();
                    while (it.hasNext()) {
                        C2212261BbR c2212261BbR = (C2212261BbR) it.next();
                        if (!TextUtils.isEmpty(c2212261BbR.LIZIZ) && !TextUtils.isEmpty(c2212261BbR.LIZJ) && str2.equals(c2212261BbR.LIZ) && c2212261BbR.LIZLLL == i2 && c2212261BbR.LIZIZ.equals(str3) && c2212261BbR.LIZJ.equals(str)) {
                            c2212261BbR.LJ.getOriginFrom().setOriginBit(i, str);
                            break;
                        }
                    }
                }
            }
            serviceInfo.getOriginFrom().setOriginBit(i, str);
            C2212261BbR c2212261BbR2 = new C2212261BbR();
            c2212261BbR2.LIZ = serviceInfo.ip;
            c2212261BbR2.LIZIZ = serviceInfo.name;
            c2212261BbR2.LIZJ = str;
            c2212261BbR2.LJ = serviceInfo;
            c2212261BbR2.LIZLLL = serviceInfo.port;
            ((CopyOnWriteArrayList) this.LIZJ).add(c2212261BbR2);
        }
    }
}
