package X;

import android.app.Activity;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.bytedance.nita.api.NitaSchdulerType;
import com.bytedance.nita.view.NitaViewFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import com.ss.android.ugc.aweme.playlet.experiment.SeriesInnerFirstFrameOptimizeExperiment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u7n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1695920u7n {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ() {
        if (!SeriesInnerFirstFrameOptimizeExperiment.LIZ().LIZJ()) {
            return;
        }
        Nita nita = Nita.INSTANCE;
        if (nita.hasNitaView("SeriesInnerNitaView")) {
            Nita.LJIIZILJ("SeriesInnerNitaView");
        }
        nita.addNitaView(new AbsGlobalNitaView() { // from class: X.0u7s
            @Override // com.bytedance.nita.api.INitaView
            public final int theme() {
                return R.style.__res_0x7f1200b0;
            }

            @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
            public final String viewTag() {
                return "SeriesInnerNitaView";
            }

            @Override // com.bytedance.nita.api.INitaView
            public final NitaSchdulerType schdulerType() {
                return NitaSchdulerType.AT_ONCE;
            }

            @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
            public final NitaViewFactory viewFactory() {
                return C934170aJA.LIZ;
            }

            @Override // com.bytedance.nita.api.INitaView
            public final int[] layoutResIds() {
                return new int[]{R.layout.__res_0x7f0d0b17, R.layout.__res_0x7f0d0b26, R.layout.__res_0x7f0d285e, R.layout.__res_0x7f0d2845, R.layout.__res_0x7f0d0b48};
            }
        });
        ALog.i("SeriesDetailNitaViewManager", "preloadSeriesInnerView");
        nita.preCreateView("SeriesInnerNitaView", 1, null);
    }

    public static View LIZ(Activity activity, int i, final String layoutIdStr) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(layoutIdStr, "layoutIdStr");
        Object obj = null;
        if (!SeriesInnerFirstFrameOptimizeExperiment.LIZ().LIZJ() || activity == null) {
            return null;
        }
        try {
            Nita nita = Nita.INSTANCE;
            nita.getClass();
            if (Nita.LJIIJJI(i, null, "SeriesInnerNitaView")) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getPreloadSeriesInnerView, layoutId: ");
                sb.append(layoutIdStr);
                ALog.i("SeriesDetailNitaViewManager", StringBuilderCache.release(sb));
                objCreateFailure = AbsGlobalNitaView.getReuseViewWithActvity$default((AbsGlobalNitaView) nita.getNitaView("SeriesInnerNitaView"), i, activity, false, 4, null);
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pla2.opt.ser41", "gpreser2innv", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        final View view = (View) obj;
        QExecutor.INSTANCE.LIZIZ().post(new Runnable() { // from class: X.0f8G
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                boolean z;
                String str;
                String str2 = layoutIdStr;
                if (view != null) {
                    z = true;
                } else {
                    z = false;
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("layout_id", str2);
                if (z) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                eventMapBuilderNewBuilder.appendParam("is_hit_cache", str);
                C1697090u9g.LJIILJJIL("playlet", "playlet_nita_view_access_monitor", eventMapBuilderNewBuilder.builder(), null, null);
            }
        });
        return view;
    }
}
