package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.AppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.profilesdk.snapboost.ClassList;
import com.bytedance.common.profilesdk.snapboost.SnapBoost;
import com.bytedance.common.profilesdk.util.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.anr.AnrManager;
import com.ss.android.ugc.aweme.experiment.ClassPreloadScatterInterval;
import com.ss.android.ugc.aweme.experiment.ClassPreloadScatterNum;
import com.ss.android.ugc.aweme.experiment.ClassPreloadTaskAnrExp;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0I2R, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I2R {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(ClassList classList) {
        Intrinsics.checkNotNullParameter(classList, "classList");
        if (SnapBoost.versionSupport() && SnapBoost.hasInited()) {
            List<String> classNames = classList.getClassNames();
            Intrinsics.checkNotNullExpressionValue(classNames, "getClassNames(...)");
            if (!classNames.isEmpty()) {
                C0I2U c0i2u = new C0I2U();
                if (((Boolean) ClassPreloadTaskAnrExp.LIZ.getValue()).booleanValue()) {
                    AnrManager.getInstance().registerListener(c0i2u.LIZIZ);
                }
                LIZ(classNames, 0, ((Number) ClassPreloadScatterNum.LIZ.getValue()).intValue(), ((Number) ClassPreloadScatterInterval.LIZ.getValue()).longValue(), c0i2u);
            }
        }
    }

    public static void LIZ(final List list, final int i, final int i2, final long j, final C0I2U c0i2u) throws Exception {
        if (c0i2u.LIZ) {
            if (((Boolean) ClassPreloadTaskAnrExp.LIZ.getValue()).booleanValue()) {
                AnrManager.getInstance().unRegisterListener(c0i2u.LIZIZ);
            }
            throw new Exception("ClassPreloadExit");
        }
        int i3 = i2 + i;
        int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(i3, list.size());
        for (int i4 = i; i4 < iCoerceAtMost; i4++) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName((String) list.get(i4), false, AppContext.getContext().getClassLoader());
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.ClassPreloadTaskScatterExp", "loadClasses", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("LoadClasses: class not found ");
                sb.append((String) list.get(i4));
                Logger.d(StringBuilderCache.release(sb));
            }
        }
        if (i3 >= list.size()) {
            if (((Boolean) ClassPreloadTaskAnrExp.LIZ.getValue()).booleanValue()) {
                AnrManager.getInstance().unRegisterListener(c0i2u.LIZIZ);
                return;
            }
            return;
        }
        ThreadPoolHelper.getScheduledExecutor().schedule(new Runnable() { // from class: X.0I2S
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws Exception {
                List<String> list2 = list;
                int i5 = i;
                int i6 = i2;
                C0I2R.LIZ(list2, i5 + i6, i6, j, c0i2u);
            }
        }, j, TimeUnit.MILLISECONDS);
    }
}
