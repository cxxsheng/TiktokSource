package Y;

import X.C1361720lQl;
import android.view.View;
import androidx.lifecycle.Observer;
import com.bytedance.locallife.dito.core.DitoFragment;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedComponentSizeReportPresenter;
import com.ss.android.ugc.aweme.pad_impl.homepage.grid.PadHomepageGridServiceImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public class AObserverS396S0200000_29 implements Observer {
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
            case 4:
                onChanged$4(this, obj);
                break;
            case 5:
                onChanged$5(this, obj);
                break;
        }
    }

    public static final void onChanged$0(AObserverS396S0200000_29 aObserverS396S0200000_29, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C1361720lQl.LIZ((DitoFragment) aObserverS396S0200000_29.l0);
        ((Function0) aObserverS396S0200000_29.l1).invoke();
    }

    public static final void onChanged$1(AObserverS396S0200000_29 aObserverS396S0200000_29, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = ((FeedComponentSizeReportPresenter) aObserverS396S0200000_29.l0).getView();
        final FeedComponentSizeReportPresenter feedComponentSizeReportPresenter = (FeedComponentSizeReportPresenter) aObserverS396S0200000_29.l0;
        final VideoItemParams videoItemParams = (VideoItemParams) aObserverS396S0200000_29.l1;
        TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0lzX
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:68:0x024d  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 647
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1383280lzX.run():void");
            }
        }, 100L);
    }

    public static final void onChanged$2(AObserverS396S0200000_29 aObserverS396S0200000_29, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((Function1) aObserverS396S0200000_29.l0).invoke(Integer.valueOf(((PadHomepageGridServiceImpl) aObserverS396S0200000_29.l1).LJI()));
        }
    }

    public static final void onChanged$3(AObserverS396S0200000_29 aObserverS396S0200000_29, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((Function1) aObserverS396S0200000_29.l0).invoke(Integer.valueOf(((PadHomepageGridServiceImpl) aObserverS396S0200000_29.l1).LJI()));
    }

    public static final void onChanged$4(AObserverS396S0200000_29 aObserverS396S0200000_29, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((Function1) aObserverS396S0200000_29.l0).invoke(Integer.valueOf(((PadHomepageGridServiceImpl) aObserverS396S0200000_29.l1).LJI()));
        }
    }

    public static final void onChanged$5(AObserverS396S0200000_29 aObserverS396S0200000_29, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((Function1) aObserverS396S0200000_29.l0).invoke(Integer.valueOf(((PadHomepageGridServiceImpl) aObserverS396S0200000_29.l1).LJI()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AObserverS396S0200000_29(Object obj, DitoFragment ditoFragment, Function0<Unit> function0) {
        this.$t = function0;
        this.l0 = obj;
        this.l1 = ditoFragment;
    }
}
