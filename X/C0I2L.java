package X;

import X.C997103oM;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.AppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.profilesdk.snapboost.ClassList;
import com.bytedance.common.profilesdk.snapboost.SnapBoost;
import com.bytedance.common.profilesdk.util.Logger;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.anr.AnrManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.property.IndependentCameraRecordSnapBoost;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0I2L, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I2L extends AbstractC2314041FbD {
    public static volatile boolean LIZJ;

    public C0I2L() {
        super(0);
    }

    @Override // X.AbstractC2314041FbD
    public final int LIZ() {
        int i = IndependentCameraRecordSnapBoost.LIZ;
        return ((Number) IndependentCameraRecordSnapBoost.LJIIIZ.getValue()).intValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    @Override // X.AbstractC2314041FbD
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(final int r20) {
        /*
            Method dump skipped, instructions count: 243
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0I2L.LIZIZ(int):void");
    }

    public final void LIZLLL(ClassList classList, C0I2P c0i2p) throws Exception {
        if (!SnapBoost.versionSupport() || !SnapBoost.hasInited()) {
            c0i2p.LIZ(new ClassList.PreloadResult(-2, -2));
        }
        List<String> classNames = classList.getClassNames();
        Intrinsics.checkNotNullExpressionValue(classNames, "getClassNames(...)");
        if (!classNames.isEmpty()) {
            LIZJ(classNames, 0, ABManager.getInstance().getIntValue(true, "record_snap_scatter_number", 31744, LivePhotoEditExperiments.DEFAULT), ABManager.getInstance().getLongValue(true, "record_snap_scatter_interval_time", 31744, 100L), new Integer[]{0, 0}, c0i2p);
        } else {
            c0i2p.LIZ(ClassList.PreloadResult.EMPTY);
        }
    }

    public static void LJ(final String str, final int i, final ClassList.PreloadResult preloadResult, final long j, final String str2, final int i2) {
        CreativeMonitorExperiment.LJII("tool_performance_record_snap_boost", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.performance.record.RecordSnapBoostTask$report$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                int loadedCount;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("type", str);
                creativeMobEvent.appendParam("profile_result", i);
                ClassList.PreloadResult preloadResult2 = preloadResult;
                int notFoundCount = -1;
                if (preloadResult2 != null) {
                    loadedCount = preloadResult2.getLoadedCount();
                } else {
                    loadedCount = -1;
                }
                creativeMobEvent.appendParam("load_success_count", loadedCount);
                ClassList.PreloadResult preloadResult3 = preloadResult;
                if (preloadResult3 != null) {
                    notFoundCount = preloadResult3.getNotFoundCount();
                }
                creativeMobEvent.appendParam("load_not_found_count", notFoundCount);
                creativeMobEvent.appendParam("duration", j);
                creativeMobEvent.appendParam("error_msg", str2);
                creativeMobEvent.appendParam("trigger_type", i2);
                creativeMobEvent.appendParam("launch_to_finish_ms", (int) (System.currentTimeMillis() - C997103oM.LIZ.LJIIIIZZ));
                return Unit.INSTANCE;
            }
        });
    }

    public final void LIZJ(final List<String> list, final int i, final int i2, final long j, final Integer[] numArr, final C0I2P c0i2p) throws Exception {
        if (list.isEmpty()) {
            return;
        }
        if (i >= list.size()) {
            c0i2p.LIZ(new ClassList.PreloadResult(numArr[0].intValue(), numArr[1].intValue()));
            AnrManager.getInstance().unRegisterListener(C2314001Fb9.LJI);
            return;
        }
        if (!C2314001Fb9.LJFF) {
            int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(i2 + i, list.size());
            for (int i3 = i; i3 < iCoerceAtMost; i3++) {
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(list.get(i3), false, AppContext.getContext().getClassLoader());
                    numArr[0] = Integer.valueOf(numArr[0].intValue() + 1);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pe.rec.rec25", "precla", "java/lang/Throwable", ProfileManager.VERSION);
                    numArr[1] = Integer.valueOf(numArr[1].intValue() + 1);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("LoadClasses: class not found ");
                    sb.append(list.get(i3));
                    Logger.d(StringBuilderCache.release(sb));
                }
            }
            ThreadPoolHelper.getScheduledExecutor().schedule(new Runnable() { // from class: X.0I2M
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws Exception {
                    C0I2L c0i2l = this.a;
                    List<String> list2 = list;
                    int i4 = i;
                    int i5 = i2;
                    c0i2l.LIZJ(list2, i4 + i5, i5, j, numArr, c0i2p);
                }
            }, j, TimeUnit.MILLISECONDS);
            return;
        }
        AnrManager.getInstance().unRegisterListener(C2314001Fb9.LJI);
        throw new Exception("CameraPreloadExit");
    }
}
