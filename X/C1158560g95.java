package X;

import android.text.TextUtils;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.sdkmonitor.SDKMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.bytedance.ug.sdk.luckycat.impl.utils.LuckyCatALogHelper;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0g95, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1158560g95 {
    public static final CopyOnWriteArrayList<C1158570g96> LIZ = new CopyOnWriteArrayList<>();
    public static volatile boolean LIZIZ = false;

    public static void LIZ() {
        if (!LIZIZ) {
            return;
        }
        CopyOnWriteArrayList<C1158570g96> copyOnWriteArrayList = LIZ;
        synchronized (copyOnWriteArrayList) {
            LIZIZ = false;
            if (copyOnWriteArrayList.size() <= 0) {
                return;
            }
            Iterator<C1158570g96> it = copyOnWriteArrayList.iterator();
            if (it == null) {
                return;
            }
            while (it.hasNext()) {
                LIZJ(it.next());
            }
            LIZ.clear();
        }
    }

    public static void LIZJ(C1158570g96 c1158570g96) {
        if (c1158570g96 == null) {
            return;
        }
        try {
            if (LuckyCatConfigManager.getInstance().isDebug()) {
                JSONObject jSONObject = c1158570g96.LJFF;
                JSONObject jSONObject2 = c1158570g96.LIZIZ;
                JSONObject jSONObject3 = c1158570g96.LIZJ;
                JSONObject jSONObject4 = c1158570g96.LJ;
                if (jSONObject2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                }
                if (jSONObject3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3);
                }
                if (jSONObject != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                }
                if (jSONObject4 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject4);
                }
                LuckyCatConfigManager.getInstance().getDeviceId();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.im.mo.Monitor", "printMonitorEvent", "java/lang/Throwable", ProfileManager.VERSION);
            th.getMessage();
        }
        try {
            ApmAgent.monitorStatusAndEvent(c1158570g96.LIZ, c1158570g96.LIZLLL, C451001iT.LIZ(c1158570g96.LIZIZ), C451001iT.LIZ(c1158570g96.LIZJ), C451001iT.LIZ(c1158570g96.LJ));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.mo.Monitor", "onMonitorEvent", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("apm agent monitor error, e=");
            sb.append(e.getLocalizedMessage());
            C1160410gC4.LIZIZ("luckycat_monitor", StringBuilderCache.release(sb));
        }
        String str = c1158570g96.LIZ;
        JSONObject jSONObjectLIZ = C451001iT.LIZ(c1158570g96.LIZIZ);
        JSONObject jSONObjectLIZ2 = C451001iT.LIZ(c1158570g96.LIZJ);
        JSONObject jSONObjectLIZ3 = C451001iT.LIZ(c1158570g96.LJ);
        if (C1158530g92.LIZIZ && C1158530g92.LIZ != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[Monitor] ");
            sb2.append(str);
            sb2.append(", ");
            sb2.append(jSONObjectLIZ);
            sb2.append(", ");
            sb2.append(jSONObjectLIZ2);
            sb2.append(", ");
            sb2.append(jSONObjectLIZ3);
            String strRelease = StringBuilderCache.release(sb2);
            LuckyCatALogHelper.LJI.getClass();
            LuckyCatALogHelper.LIZ(2, "SlardarSDKMonitor", strRelease);
            if (!TextUtils.isEmpty(str)) {
                SDKMonitor sDKMonitor = C1158530g92.LIZ;
                if (sDKMonitor == null) {
                    Intrinsics.throwNpe();
                }
                sDKMonitor.monitorEvent(str, jSONObjectLIZ, jSONObjectLIZ2, jSONObjectLIZ3);
            }
        }
    }

    public static void onMonitorEvent(String str, int i, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4) {
        C1158570g96 c1158570g96 = new C1158570g96();
        c1158570g96.LIZ = str;
        c1158570g96.LIZLLL = i;
        c1158570g96.LIZIZ = jSONObject2;
        c1158570g96.LJFF = jSONObject;
        c1158570g96.LJ = jSONObject4;
        c1158570g96.LIZJ = jSONObject3;
        if (TextUtils.isEmpty(LuckyCatConfigManager.getInstance().getDeviceId())) {
            LIZ.add(c1158570g96);
            LIZIZ = true;
        } else {
            LIZJ(c1158570g96);
            LIZ();
        }
    }

    public static void LIZIZ(WebView webView, String str, String str2, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, int i) {
        LuckyCatConfigManager.getInstance().hybirdReport(webView, str, str2, jSONObject, jSONObject2, jSONObject3, i);
        if (!LuckyCatConfigManager.getInstance().isDebug()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LuckyCatSdkHybirdMonitor:");
        sb.append(str2);
        StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("url: ");
        sb2.append(str);
        sb2.append(", category: ");
        sb2.append(jSONObject);
        sb2.append(", metric: ");
        sb2.append(jSONObject2);
        sb2.append(", logExtra: ");
        sb2.append(jSONObject3);
        sb2.append(", sampleLevel : ");
        sb2.append(i);
        StringBuilderCache.release(sb2);
    }
}
