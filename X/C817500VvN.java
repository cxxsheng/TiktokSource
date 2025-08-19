package X;

import X.C1025120cfr;
import android.text.TextUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.feed.adapter.AsyncQUIManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.playlet.experiment.SeriesInnerFirstFrameOptimizeExperiment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VvN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C817500VvN extends AsyncQUIManager {
    public final C817510VvO LJIILIIL = new C817510VvO();

    public final void LJII() {
        if (TextUtils.equals(this.LIZJ, "playlet") && SeriesInnerFirstFrameOptimizeExperiment.LIZ().LJFF()) {
            C817510VvO c817510VvO = this.LJIILIIL;
            QmiHandler.removeCallbacksAndMessages2(c817510VvO.LIZLLL, null);
            c817510VvO.LIZJ = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.AsyncQUIManager
    public final boolean LIZLLL() {
        if (TextUtils.equals(this.LIZJ, "playlet")) {
            if (SeriesInnerFirstFrameOptimizeExperiment.LIZ().LJFF() && this.LJI == SeriesInnerFirstFrameOptimizeExperiment.LIZ().LIZ()) {
                return true;
            }
            return false;
        }
        return super.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.feed.adapter.AsyncQUIManager
    public final <T extends QUIModule> void LJI(Class<T> moduleClass) {
        Intrinsics.checkNotNullParameter(moduleClass, "moduleClass");
        if (TextUtils.equals(this.LIZJ, "playlet") && SeriesInnerFirstFrameOptimizeExperiment.LIZ().LJFF()) {
            C817510VvO c817510VvO = this.LJIILIIL;
            QmiHandler.removeCallbacksAndMessages2(c817510VvO.LIZLLL, null);
            c817510VvO.LIZJ = null;
        }
        super.LJI(moduleClass);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.0VvP, java.lang.Runnable] */
    @Override // com.ss.android.ugc.aweme.feed.adapter.AsyncQUIManager
    public final void LIZIZ(final Class moduleClass, final VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(moduleClass, "moduleClass");
        if (TextUtils.equals(this.LIZJ, "playlet")) {
            final C817510VvO c817510VvO = this.LJIILIIL;
            String simpleName = moduleClass.getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            Aweme aweme = null;
            if ((videoItemParams instanceof VideoItemParams) && videoItemParams != null) {
                aweme = videoItemParams.getAweme();
            }
            final Function0<Unit> function0 = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.playlet.optimize.PlayletAsyncQUIManager$bindDelay$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    C1025120cfr c1025120cfr;
                    QModel qModel = videoItemParams;
                    if (!(qModel instanceof VideoItemParams) || ((c1025120cfr = ((VideoItemParams) qModel).feedItemFragment) != null && c1025120cfr.getActivity() != null)) {
                        this.LJ();
                        this.LIZ.bind(moduleClass, videoItemParams);
                        Set<Pair<QUIManager, Class<? extends QUIModule>>> set = this.LIZLLL.get();
                        if (set != null) {
                            set.add(new Pair<>(this.LIZ, moduleClass));
                        }
                    }
                    return Unit.INSTANCE;
                }
            };
            c817510VvO.getClass();
            if (!TextUtils.equals(simpleName, "FeedRootModule")) {
                function0.invoke();
                return;
            }
            if (c817510VvO.LIZIZ) {
                function0.invoke();
                return;
            }
            c817510VvO.LIZIZ = true;
            C1697760uAl c1697760uAl = C1697760uAl.LIZIZ;
            if ((c1697760uAl.LJIIL(aweme) && !c1697760uAl.LJIILLIIL(aweme) && !c1697760uAl.LJIIIZ(aweme) && !c1697760uAl.LJI(aweme)) || C1694520u5X.LIZIZ.LJ(aweme) || C1691500u0f.LIZIZ.LJIIIIZZ(aweme) || C1692490u2G.LIZIZ.LJII(aweme)) {
                function0.invoke();
                return;
            }
            ?? r5 = new Runnable() { // from class: X.0VvP
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C817510VvO c817510VvO2 = c817510VvO;
                    if (c817510VvO2.LIZ) {
                        return;
                    }
                    c817510VvO2.LIZ = true;
                    c817510VvO2.LIZJ = null;
                    function0.invoke();
                }
            };
            c817510VvO.LIZJ = r5;
            long j = c817510VvO.LJ;
            if (j == 0) {
                r5.run();
                return;
            } else {
                c817510VvO.LIZLLL.postDelayed(r5, j);
                return;
            }
        }
        super.LIZIZ(moduleClass, videoItemParams);
    }
}
