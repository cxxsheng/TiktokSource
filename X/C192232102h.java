package X;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.profile.panda.monitor.PandaMonitorClearDataExp;
import com.ss.android.ugc.aweme.profile.panda.monitor.PandaMonitorInitViewExp;
import com.ss.android.ugc.aweme.profile.panda.monitor.PandaMonitorLoadFullUserExp;
import com.ss.android.ugc.aweme.profile.panda.monitor.PandaMonitorLoadSimpleUserExp;
import com.ss.android.ugc.aweme.profile.panda.monitor.PandaPerformanceMonitor$reportEvent$2;
import java.util.HashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScopeKt;

/* renamed from: X.102h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C192232102h {
    public long LIZ;
    public long LIZIZ;
    public final HashMap<String, HashMap<String, Long>> LIZJ = MapsKt__MapsKt.hashMapOf(TuplesKt.to("panda_init_view", new HashMap()), TuplesKt.to("panda_load_simple_user", new HashMap()), TuplesKt.to("panda_load_full_user", new HashMap()), TuplesKt.to("panda_clear_data", new HashMap()));
    public final HashMap<String, Float> LIZLLL = MapsKt__MapsKt.hashMapOf(TuplesKt.to("panda_init_view", Float.valueOf(((Number) PandaMonitorInitViewExp.LIZ.getValue()).floatValue())), TuplesKt.to("panda_load_simple_user", Float.valueOf(((Number) PandaMonitorLoadSimpleUserExp.LIZ.getValue()).floatValue())), TuplesKt.to("panda_load_full_user", Float.valueOf(((Number) PandaMonitorLoadFullUserExp.LIZ.getValue()).floatValue())), TuplesKt.to("panda_clear_data", Float.valueOf(((Number) PandaMonitorClearDataExp.LIZ.getValue()).floatValue())));

    public final void LIZ(long j, String pageName, String pandaName, String funcName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(pandaName, "pandaName");
        Intrinsics.checkNotNullParameter(funcName, "funcName");
        if (this.LIZJ.get(funcName) == null) {
            this.LIZJ.put(funcName, new HashMap<>());
        }
        if (!Intrinsics.areEqual(pandaName, "Router")) {
            HashMap<String, Long> map = this.LIZJ.get(funcName);
            if (map == null) {
                return;
            }
            map.put(pandaName, Long.valueOf(j));
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(new C973950bLK(CoroutineExceptionHandler.Key))), null, null, new PandaPerformanceMonitor$reportEvent$2(this, funcName, pageName, j, null), 3, null);
    }
}
