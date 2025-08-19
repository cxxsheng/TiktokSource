package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* renamed from: X.11UL, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11UL {
    public volatile boolean LIZ;
    public final ConcurrentHashMap<Long, C11UM> LIZIZ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<Long, C11Z4> LIZJ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<Long, C11Z1> LIZLLL = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<Long, C11XA> LJ = new ConcurrentHashMap<>();

    public final C11UM LIZJ(long j) {
        return this.LIZIZ.get(Long.valueOf(j));
    }

    public final C11XA LJII(int i) {
        for (C11XA c11xa : this.LJ.values()) {
            if (c11xa != null && c11xa.LJFF == i) {
                return c11xa;
            }
        }
        return null;
    }

    public final synchronized void LJIIJJI(C11XA c11xa) {
        if (c11xa == null) {
            return;
        }
        this.LJ.put(Long.valueOf(c11xa.LIZ.LIZ), c11xa);
        C11L4.LIZ.LIZJ(c11xa);
    }

    public final C11UM LIZLLL(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        for (C11UM c11um : this.LIZIZ.values()) {
            if (c11um != null && str.equals(c11um.getPackageName())) {
                return c11um;
            }
        }
        return null;
    }

    public final C11UM LJ(String str) {
        if (!TextUtils.isEmpty(str)) {
            for (C11UM c11um : this.LIZIZ.values()) {
                if (c11um != null && str.equals(c11um.getDownloadUrl())) {
                    return c11um;
                }
            }
            return null;
        }
        return null;
    }

    public final C11XA LJIIIIZZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        for (C11XA c11xa : this.LJ.values()) {
            if (c11xa != null && str.equals(c11xa.LIZ.LJFF)) {
                return c11xa;
            }
        }
        return null;
    }

    public final C11XA LJIIIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        for (C11XA c11xa : this.LJ.values()) {
            if (c11xa != null && str.equals(c11xa.LIZ.LJJJJL)) {
                return c11xa;
            }
        }
        return null;
    }

    public final C11XA LJIIJ(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        for (C11XA c11xa : this.LJ.values()) {
            if (c11xa != null && str.equals(c11xa.LIZ.LJIIJ)) {
                return c11xa;
            }
        }
        return null;
    }

    public final C11XA LJFF(long j) {
        C11XA c11xa = this.LJ.get(Long.valueOf(j));
        C11UI c11ui = (C11UI) LIZJ(j);
        if (c11ui == null) {
            return null;
        }
        C11XF c11xf = (C11XF) this.LIZJ.get(Long.valueOf(j));
        boolean z = true;
        if (c11xf == null) {
            c11xf = new C11PC().LIZ;
            c11xf.LJIIZILJ = true;
        }
        C11XE c11xe = (C11XE) this.LIZLLL.get(Long.valueOf(j));
        if (c11xe == null) {
            c11xe = new C11PB().LIZ;
            c11xe.LJIIZILJ = true;
        }
        if (c11xa == null) {
            return new C11XA(c11ui, c11xf, c11xe, 0);
        }
        c11xa.LIZ = c11ui;
        C11PA c11pa = (C11PA) C19565611Zz.LIZ(C11PA.class);
        if (c11pa == null || c11pa.getTTDownloaderAdSettings().optInt("enable_controller_event_config_update_opt", 1) != 1) {
            z = false;
        }
        if (!c11xe.LJIIZILJ && z) {
            c11xa.LIZJ = c11xe;
        }
        if (c11xf.LJIIZILJ || !z) {
            return c11xa;
        }
        c11xa.LIZIZ = c11xf;
        return c11xa;
    }

    public final synchronized void LJIIL(List<C11XA> list) {
        C11L3 c11l3 = C11L4.LIZ;
        if (!((ArrayList) list).isEmpty()) {
            ArrayList arrayList = new ArrayList();
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                C11XA c11xa = (C11XA) it.next();
                if (c11xa != null) {
                    arrayList.add(String.valueOf(c11xa.LIZ.LIZ));
                }
            }
            if (!arrayList.isEmpty()) {
                C11L7.LIZ.LIZJ(new C11L6(c11l3, arrayList), true);
            }
        }
        Iterator it2 = ((ArrayList) list).iterator();
        while (it2.hasNext()) {
            this.LJ.remove(Long.valueOf(((C11XA) it2.next()).LIZ.LIZ));
        }
    }

    public final C11XA LJI(DownloadInfo downloadInfo) {
        if (downloadInfo == null) {
            return null;
        }
        for (C11XA c11xa : this.LJ.values()) {
            if (c11xa != null && c11xa.LJFF == downloadInfo.getId()) {
                return c11xa;
            }
        }
        if (!TextUtils.isEmpty(downloadInfo.getExtra())) {
            try {
                long jLJ = C11UP.LJ(new JSONObject(downloadInfo.getExtra()), MiPushMessage.KEY_EXTRA);
                if (jLJ != 0) {
                    for (C11XA c11xa2 : this.LJ.values()) {
                        if (c11xa2 != null && c11xa2.LIZ.LIZ == jLJ) {
                            return c11xa2;
                        }
                    }
                    C1303280juV.LIZ.getClass();
                    C19555011Vx.LJ(true, true, "getNativeModelByInfo");
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.do.add1.mo.ModelManager", "getNativeModelByInfo", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        for (C11XA c11xa3 : this.LJ.values()) {
            if (c11xa3 != null && TextUtils.equals(c11xa3.LIZ.LJIIJ, downloadInfo.getUrl())) {
                return c11xa3;
            }
        }
        return null;
    }

    public final Map<Long, C11XA> LIZIZ(String str, String str2) {
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            for (C11XA c11xa : this.LJ.values()) {
                if (c11xa != null && TextUtils.equals(c11xa.LIZ.LJIIJ, str)) {
                    C11UI c11ui = c11xa.LIZ;
                    c11ui.LJFF = str2;
                    map.put(Long.valueOf(c11ui.LIZ), c11xa);
                }
            }
        }
        return map;
    }

    public final void LIZ(C11UM c11um, int i) {
        String packageName;
        String logExtra;
        String filePath;
        String name;
        String appIcon;
        String complianceData;
        int callScene;
        if (c11um == null) {
            return;
        }
        C11UM c11um2 = this.LIZIZ.get(Long.valueOf(c11um.getId()));
        if (c11um2 != null) {
            ConcurrentHashMap<Long, C11UM> concurrentHashMap = this.LIZIZ;
            Long lValueOf = Long.valueOf(c11um.getId());
            if (c11um instanceof C11UI) {
                C11UI c11ui = (C11UI) c11um;
                try {
                    if (TextUtils.isEmpty(c11um.getPackageName())) {
                        packageName = c11um2.getPackageName();
                    } else {
                        packageName = c11um.getPackageName();
                    }
                    c11ui.LJFF = packageName;
                    if (TextUtils.isEmpty(c11um.getLogExtra())) {
                        logExtra = c11um2.getLogExtra();
                    } else {
                        logExtra = c11um.getLogExtra();
                    }
                    c11ui.LJ = logExtra;
                    if (TextUtils.isEmpty(c11um.getFilePath())) {
                        filePath = c11um2.getFilePath();
                    } else {
                        filePath = c11um.getFilePath();
                    }
                    c11ui.LJIJJLI = filePath;
                    if (C11YS.LJIILJJIL(c11um2) && (c11um.getCallScene() == 9 || c11um.getCallScene() == 10)) {
                        c11ui.LJIIIZ = C11UP.LIZLLL(c11um2.getExtra(), c11um.getExtra());
                    }
                    if (c11um2.getCallScene() != 9 && c11um2.getCallScene() != 10) {
                        if (c11um.getCallScene() == 0) {
                            callScene = c11um2.getCallScene();
                        } else {
                            callScene = c11um.getCallScene();
                        }
                        c11ui.LJJIJIL = callScene;
                    }
                    if (TextUtils.isEmpty(c11um.getName())) {
                        name = c11um2.getName();
                    } else {
                        name = c11um.getName();
                    }
                    c11ui.LJIILIIL = name;
                    if (TextUtils.isEmpty(c11um.getAppIcon())) {
                        appIcon = c11um2.getAppIcon();
                    } else {
                        appIcon = c11um.getAppIcon();
                    }
                    c11ui.LJI = appIcon;
                    if (!TextUtils.isEmpty(c11um.getComplianceData()) && !TextUtils.isEmpty(c11um2.getComplianceData())) {
                        if (c11ui.LJJJJIZL && (c11um2 instanceof C11UI) && !((C11UI) c11um2).LJJJJIZL) {
                            c11ui.LJJJJI = c11um2.getComplianceData();
                            c11ui.LJJJJIZL = false;
                        }
                    } else {
                        if (TextUtils.isEmpty(c11um.getComplianceData())) {
                            complianceData = c11um2.getComplianceData();
                        } else {
                            complianceData = c11um.getComplianceData();
                        }
                        c11ui.LJJJJI = complianceData;
                        c11ui.LJJJJIZL = false;
                    }
                    if (c11um2.distinctDir()) {
                        c11ui.LJJIJIIJI = true;
                    }
                    if (C11YS.LJIILJJIL(c11um) && C11X4.LJIIL(c11ui).optInt("enable_skip_set_download_model", 0) == 1 && i == 0 && c11um2.getExtra() != null) {
                        c11ui.LJIIIZ = c11um2.getExtra();
                    }
                    C11UK deepLink = c11um.getDeepLink();
                    C11UK deepLink2 = c11um2.getDeepLink();
                    if (deepLink == null) {
                        deepLink = deepLink2;
                    } else if (deepLink2 != null) {
                        if (TextUtils.isEmpty(deepLink.LIZJ)) {
                            deepLink.LIZJ = deepLink2.LIZJ;
                        }
                        if (TextUtils.isEmpty(deepLink.LIZIZ)) {
                            deepLink.LIZIZ = deepLink2.LIZIZ;
                        }
                        if (TextUtils.isEmpty(deepLink.LIZ)) {
                            deepLink.LIZ = deepLink2.LIZ;
                        }
                    }
                    c11ui.LJII = deepLink;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.g.do.add1.mo.ModelManager", "generateDownloadModel", "java/lang/Exception", ProfileManager.VERSION);
                    C11XO.LIZJ().monitorException(e, "generateDownloadModel");
                }
                c11um = c11ui;
            }
            concurrentHashMap.put(lValueOf, c11um);
            return;
        }
        this.LIZIZ.put(Long.valueOf(c11um.getId()), c11um);
        if (c11um.getDeepLink() != null) {
            C11UK deepLink3 = c11um.getDeepLink();
            c11um.getId();
            deepLink3.getClass();
            c11um.getDeepLink().LIZ = c11um.getPackageName();
        }
    }
}
