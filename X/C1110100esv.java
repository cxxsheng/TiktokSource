package X;

import android.os.SystemClock;
import com.bytedance.android.ug.legacy.FeedCountsComponentFactory;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.routemonitor.RouteMonitor;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0esv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1110100esv implements InterfaceC1254380idd {
    public static final C1110100esv a = new C1110100esv();
    public static final ConcurrentHashMap<String, String> b = new ConcurrentHashMap<>();

    @Override // X.InterfaceC1254380idd
    public final boolean LIZLLL(String str) {
        return Intrinsics.areEqual(str, "popview_show");
    }

    @Override // X.InterfaceC1254380idd
    public void onEvent(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        int i;
        if (Intrinsics.areEqual(str, "popview_show") && jSONObject != null) {
            try {
                String strOptString = jSONObject.optString("id", "");
                String strOptString2 = jSONObject.optString("type", "");
                Intrinsics.checkNotNull(strOptString);
                int i2 = 0;
                if (strOptString.length() > 0) {
                    Intrinsics.checkNotNull(strOptString2);
                    if (strOptString2.length() > 0) {
                        if (!Intrinsics.areEqual(strOptString2, "begin")) {
                            ConcurrentHashMap<String, String> concurrentHashMap = b;
                            jSONObject.put("session_id", concurrentHashMap.get(strOptString));
                            concurrentHashMap.remove(strOptString);
                        } else {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(DeviceidManager.INSTANCE.tryGetDeviceId());
                            sb.append('_');
                            sb.append(strOptString);
                            sb.append('_');
                            sb.append(System.currentTimeMillis());
                            String strRelease = StringBuilderCache.release(sb);
                            b.put(strOptString, strRelease);
                            jSONObject.put("session_id", strRelease);
                        }
                    }
                }
                jSONObject.put("cold_launch_times", String.valueOf(C842503Au.LIZ));
                jSONObject.put("cold_launch_time", String.valueOf((SystemClock.uptimeMillis() - RouteMonitor.LJJJJLL().LIZJ()) / 1000));
                C784502vA c784502vA = FeedCountsComponentFactory.a;
                if (c784502vA != null) {
                    i2 = c784502vA.LIZIZ;
                }
                jSONObject.put("feed_vv_count", String.valueOf(i2));
                C784502vA c784502vA2 = FeedCountsComponentFactory.a;
                if (c784502vA2 != null) {
                    i = c784502vA2.LIZ;
                } else {
                    i = -1;
                }
                jSONObject.put("all_vv_count", String.valueOf(i + 1));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.ug.leg.use55.pop17", "oe", "java/lang/Throwable", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(th);
            }
        }
    }
}
