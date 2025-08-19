package X;

import android.content.Context;
import android.os.Handler;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ComponentActivity;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.bottombar.utils.LeftBottomBarHelper;
import com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.presenter.CommonYellowBarPresenter;
import com.ss.android.ugc.aweme.hotspot.yellowbar.qversion.utils.YellowBarUtil;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0Vg1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class RunnableC807980Vg1 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ CommonYellowBarPresenter a;

    public RunnableC807980Vg1(CommonYellowBarPresenter commonYellowBarPresenter) {
        this.a = commonYellowBarPresenter;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ComponentActivity componentActivity;
        View viewLJJIJIL = this.a.getQuery().LJJIJIL();
        if (viewLJJIJIL != null && viewLJJIJIL.getVisibility() == 0) {
            Handler handlerLIZIZ = QExecutor.INSTANCE.LIZIZ();
            final CommonYellowBarPresenter commonYellowBarPresenter = this.a;
            handlerLIZIZ.post(new Runnable() { // from class: X.0kMT
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    CommonYellowBarPresenter commonYellowBarPresenter2 = commonYellowBarPresenter;
                    YellowBarUtil.LIZJ(false, commonYellowBarPresenter2.h, commonYellowBarPresenter2.j, commonYellowBarPresenter2.LJJIJIL());
                    String strLIZLLL = LeftBottomBarHelper.LIZLLL(commonYellowBarPresenter.LJJIJIIJIL());
                    CommonYellowBarPresenter commonYellowBarPresenter3 = commonYellowBarPresenter;
                    YellowBarUtil.LIZIZ(strLIZLLL, commonYellowBarPresenter3.h, commonYellowBarPresenter3.i);
                }
            });
        }
        Context context = this.a.getQContext().context();
        if ((context instanceof AppCompatActivity) && (componentActivity = (ComponentActivity) context) != null) {
            componentActivity.getLifecycle().addObserver(this.a);
        }
    }
}
