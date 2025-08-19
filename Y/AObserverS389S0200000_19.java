package Y;

import X.C816770VuC;
import android.os.Handler;
import androidx.lifecycle.Observer;
import com.ss.android.ugc.aweme.feed.mensa.core.MensaAsyncPresenter;
import com.ss.android.ugc.aweme.feed.mensa.core.MensaTransformEngine;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaContext;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBaseRecWordPresenter;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedLittleBellPresenter;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public class AObserverS389S0200000_19 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
        }
    }

    public static final void onChanged$1(AObserverS389S0200000_19 aObserverS389S0200000_19, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(((FeedItemFragmentVM) aObserverS389S0200000_19.l0).b.getValue(), Boolean.TRUE)) {
            ((FeedBottomBaseRecWordPresenter) aObserverS389S0200000_19.l1).LJLILLLLZI(true);
        }
    }

    public static final void onChanged$2(AObserverS389S0200000_19 aObserverS389S0200000_19, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(((FeedItemFragmentVM) aObserverS389S0200000_19.l0).b.getValue(), Boolean.TRUE)) {
            ((FeedBottomBaseRecWordPresenter) aObserverS389S0200000_19.l1).LJLILLLLZI(false);
        }
    }

    public static final void onChanged$3(AObserverS389S0200000_19 aObserverS389S0200000_19, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            FeedLittleBellPresenter feedLittleBellPresenter = (FeedLittleBellPresenter) aObserverS389S0200000_19.l0;
            VideoItemParams videoItemParams = (VideoItemParams) aObserverS389S0200000_19.l1;
            feedLittleBellPresenter.getClass();
            C816770VuC.LIZLLL(feedLittleBellPresenter, videoItemParams);
        }
    }

    public static final void onChanged$0(AObserverS389S0200000_19 aObserverS389S0200000_19, Object obj) {
        final Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((Boolean) it.getFirst()).booleanValue() && ((Number) it.getSecond()).intValue() > 0) {
            Handler handlerLIZIZ = QExecutor.INSTANCE.LIZIZ();
            final FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) aObserverS389S0200000_19.l0;
            final MensaAsyncPresenter mensaAsyncPresenter = (MensaAsyncPresenter) aObserverS389S0200000_19.l1;
            handlerLIZIZ.post(new Runnable() { // from class: X.19TA
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (C1354880lFj.LIZ(feedItemFragmentVM)) {
                        MensaContext mensaContext = mensaAsyncPresenter.v;
                        if (mensaContext == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mensaContext");
                            mensaContext = null;
                        }
                        C1318760kJT dataCenter = mensaContext.getDataCenter();
                        if (dataCenter != null) {
                            dataCenter.bl1(Boolean.TRUE, "ocr_pile_avoid");
                        }
                        MensaContext mensaContext2 = mensaAsyncPresenter.v;
                        if (mensaContext2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mensaContext");
                            mensaContext2 = null;
                        }
                        C1318760kJT dataCenter2 = mensaContext2.getDataCenter();
                        if (dataCenter2 != null) {
                            dataCenter2.bl1(it.getSecond(), "ocr_pile_avoid_max_lines");
                        }
                        MensaTransformEngine mensaTransformEngineLJJL = mensaAsyncPresenter.LJJL();
                        MensaContext mensaContext3 = mensaAsyncPresenter.v;
                        if (mensaContext3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mensaContext");
                            mensaContext3 = null;
                        }
                        mensaTransformEngineLJJL.LIZJ("desc_pile_avoid", mensaContext3, null);
                    }
                }
            });
        }
    }

    public AObserverS389S0200000_19(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj2;
        this.l1 = obj;
    }
}
