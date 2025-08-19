package X;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.monitor.webview.ITTLiveWebViewMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppbrandHostConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1GXR, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GXR implements InterfaceC1482320oZH {
    public final ITTLiveWebViewMonitor LIZ;

    public C1GXR(ITTLiveWebViewMonitor iTTLiveWebViewMonitor) {
        this.LIZ = iTTLiveWebViewMonitor;
    }

    public static void LIZIZ(C2338241GXz c2338241GXz) throws JSONException {
        String str;
        String host;
        String path = "";
        if (c2338241GXz == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = c2338241GXz.LIZLLL;
        if (jSONObject2 != null) {
            C1GVX.LJII(jSONObject, "client_category", jSONObject2);
        }
        JSONObject jSONObject3 = c2338241GXz.LJ;
        if (jSONObject3 != null) {
            C1GVX.LJII(jSONObject, "client_metric", jSONObject3);
        }
        JSONObject jSONObject4 = c2338241GXz.LJFF;
        if (jSONObject4 != null) {
            C1GVX.LJIIIIZZ(jSONObject4, "event_name", c2338241GXz.LIZJ);
            C1GVX.LJII(jSONObject, "client_extra", c2338241GXz.LJFF);
        }
        JSONObject jSONObject5 = c2338241GXz.LJI;
        if (jSONObject5 != null) {
            C1GVX.LJII(jSONObject, "client_timing", jSONObject5);
        }
        if (c2338241GXz.LJIIIZ) {
            str = "samplecustom";
        } else {
            str = "newcustom";
        }
        String str2 = c2338241GXz.LIZ;
        C1GVX.LJIIIIZZ(jSONObject, "url", str2);
        if (str2 != null) {
            try {
                host = Uri.parse(str2).getHost();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.mon.uti.url2", "ghos", "java/lang/Exception", ProfileManager.VERSION);
                host = "";
            }
            C1GVX.LJIIIIZZ(jSONObject, "host", host);
            try {
                path = Uri.parse(str2).getPath();
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.mon.uti.url2", "gpat", "java/lang/Exception", ProfileManager.VERSION);
            }
            C1GVX.LJIIIIZZ(jSONObject, AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, path);
        }
        C1GVX.LJIIIIZZ(jSONObject, "ev_type", "custom");
        C1GVX.LIZ(jSONObject, c2338241GXz.LJII);
        if (!TextUtils.isEmpty(c2338241GXz.LJIIIIZZ)) {
            C1GVX.LJIIIIZZ(jSONObject, "virtual_aid", c2338241GXz.LJIIIIZZ);
        }
        ITTLiveWebViewMonitor iTTLiveWebViewMonitor = c2338241GXz.LJIIJ;
        String str3 = c2338241GXz.LIZIZ;
        try {
            if (iTTLiveWebViewMonitor != null) {
                LIZJ(iTTLiveWebViewMonitor, jSONObject, str, "", str3, false);
                return;
            }
            throw new NullPointerException("monitor should not be null");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon.DataMonitor", "monitorCustom", "java/lang/Throwable", ProfileManager.VERSION);
            C2337581GVl.LIZ();
        }
    }

    public static void LIZ(C1GY6 c1gy6, ITTLiveWebViewMonitor iTTLiveWebViewMonitor) {
        boolean z;
        try {
            if (c1gy6 != null) {
                if (iTTLiveWebViewMonitor != null) {
                    JSONObject jSONObject = new JSONObject();
                    C1GVX.LJIIIIZZ(jSONObject, "event_type", c1gy6.getNativeInfo().LIZ);
                    if (c1gy6.getNativeBase() != null) {
                        C1GVX.LJII(jSONObject, "nativeBase", c1gy6.getNativeBase().toJsonObject());
                    }
                    if (c1gy6.getNativeInfo() != null) {
                        C1GVX.LJII(jSONObject, "nativeInfo", c1gy6.getNativeInfo().toJsonObject());
                    }
                    if (c1gy6.getJsInfo() != null) {
                        C1GVX.LJII(jSONObject, "jsInfo", c1gy6.getJsInfo());
                    }
                    if (c1gy6.getJsBase() != null) {
                        C1GVX.LJII(jSONObject, "jsBase", c1gy6.getJsBase());
                    }
                    if (c1gy6.getContainerBase() != null) {
                        C1GVX.LJII(jSONObject, "containerBase", c1gy6.getContainerBase().toJsonObject());
                    }
                    if (c1gy6.getContainerInfo() != null) {
                        C1GVX.LJII(jSONObject, "containerInfo", c1gy6.getContainerInfo().toJsonObject());
                    }
                    if (!"jsbPerf".equals(c1gy6.getEventType())) {
                        z = true;
                    } else {
                        z = false;
                    }
                    LIZJ(iTTLiveWebViewMonitor, jSONObject, c1gy6.getEventType(), c1gy6.getContainerType(), c1gy6.getBiz(), z);
                    return;
                }
                throw new NullPointerException("monitor should not be null");
            }
            throw new NullPointerException("data should not be null");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon.DataMonitor", "mo", "java/lang/Throwable", ProfileManager.VERSION);
            C2337581GVl.LIZ();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(com.bytedance.android.monitor.webview.ITTLiveWebViewMonitor r10, org.json.JSONObject r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 352
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1GXR.LIZJ(com.bytedance.android.monitor.webview.ITTLiveWebViewMonitor, org.json.JSONObject, java.lang.String, java.lang.String, java.lang.String, boolean):void");
    }
}
