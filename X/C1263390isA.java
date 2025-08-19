package X;

import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0isA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1263390isA {
    public static final HashMap<String, Long> LIZ = new HashMap<>();
    public static boolean LIZIZ = false;
    public static String LIZJ;
    public static boolean LIZLLL;

    public static void LIZ(String str) {
        if (!LIZLLL) {
            return;
        }
        if (TextUtils.equals(str, "stage_drag")) {
            LIZIZ = true;
        }
        if (!LIZIZ) {
            return;
        }
        LIZ.put(str, Long.valueOf(SystemClock.uptimeMillis()));
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(" begin");
        StringBuilderCache.release(sb);
    }

    public static void LIZIZ(String str) {
        if (!LIZLLL || !LIZIZ) {
            return;
        }
        if (TextUtils.equals(str, "page_populate")) {
            LIZIZ = false;
        }
        HashMap<String, Long> map = LIZ;
        Long l = map.get(str);
        if (l != null && l.longValue() != 0) {
            long jUptimeMillis = SystemClock.uptimeMillis() - l.longValue();
            map.put(str, Long.valueOf(jUptimeMillis));
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(" end ");
            sb.append(jUptimeMillis);
            StringBuilderCache.release(sb);
        } else {
            map.put(str, -1L);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append(" end ");
            sb2.append(-1L);
            StringBuilderCache.release(sb2);
        }
        if (!LIZIZ && LIZLLL) {
            final HashMap map2 = new HashMap();
            map2.putAll(map);
            Iterator<String> it = map.keySet().iterator();
            while (it.hasNext()) {
                LIZ.put(it.next(), 0L);
            }
            String strLIZIZ = C1263410isC.LIZ().LIZIZ();
            if (strLIZIZ != null && StringsKt__StringsKt.contains$default((CharSequence) strLIZIZ, (CharSequence) "tea", false, 2, (Object) null)) {
                C0H2B.LJI().post(new Runnable() { // from class: X.0is6
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            C1289540jYL c1289540jYL = new C1289540jYL();
                            c1289540jYL.LIZIZ(Scene.SCENE_SERVICE, C1263390isA.LIZJ);
                            c1289540jYL.LIZ(Long.valueOf(C1263420isD.LIZ()), "app_time");
                            C1289540jYL c1289540jYL2 = new C1289540jYL();
                            for (String str2 : map2.keySet()) {
                                Long l2 = (Long) map2.get(str2);
                                if (l2 == null) {
                                    c1289540jYL2.LIZ(-3L, str2);
                                } else if (l2.longValue() > ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                                    c1289540jYL2.LIZ(-2L, str2);
                                } else {
                                    c1289540jYL2.LIZ(l2, str2);
                                }
                            }
                            c1289540jYL.LIZIZ("data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(c1289540jYL2.LIZJ()));
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("ui_core_method_report", c1289540jYL.LIZJ(), "com.ss.android.ugc.aweme.fps.SlideMonitor", "com.ss.android.ugc.aweme.fps.SlideMonitor$1", "run", "()V", "0");
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fp.SlideMonitor$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
            String strLIZIZ2 = C1263410isC.LIZ().LIZIZ();
            if (strLIZIZ2 != null && StringsKt__StringsKt.contains$default((CharSequence) strLIZIZ2, (CharSequence) "slardar", false, 2, (Object) null)) {
                LegoExecutor.INSTANCE.workExecutor(false).execute(new Runnable() { // from class: X.0is7
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put(Scene.SCENE_SERVICE, C1263390isA.LIZJ);
                            jSONObject.put("app_time", C1263420isD.LIZ());
                            JSONObject jSONObject2 = new JSONObject();
                            for (String str2 : map2.keySet()) {
                                Long l2 = (Long) map2.get(str2);
                                if (l2 == null) {
                                    jSONObject2.put(str2, -3L);
                                } else if (l2.longValue() > ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                                    jSONObject2.put(str2, -2L);
                                } else {
                                    jSONObject2.put(str2, l2);
                                }
                            }
                            ApmAgent.monitorEvent("ui_core_method_report", jSONObject, jSONObject2, null);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fp.SlideMonitor$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
        }
    }
}
