package X;

import Y.AObjectS158S0100000_20;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelLazy;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.classroom.player.seekbar.presenter.BaseEPSeekbarPresenter;
import com.bytedance.ies.ugc.aweme.classroom.player.seekbar.view.EPSeekBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0WvQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C843010WvQ extends BaseEPSeekbarPresenter {
    public EPSeekBar d;
    public final ViewModelLazy e = new ViewModelLazy(Reflection.getOrCreateKotlinClass(C842660Wur.class), new ALambdaS851S0100000_20((QPresenter) this, 202), AFLambdaS318S0000000_20.get$arr$(85), 0);
    public final ViewModelLazy f = new ViewModelLazy(Reflection.getOrCreateKotlinClass(C843710WwY.class), new ALambdaS851S0100000_20((QPresenter) this, CameraPositionSearchWaitTime.DEFAULT), AFLambdaS318S0000000_20.get$arr$(82), 0);
    public Long g = 0L;
    public final AObjectS158S0100000_20 h = new AObjectS158S0100000_20(this, 145);
    public final AObjectS158S0100000_20 i = new AObjectS158S0100000_20(this, 146);

    public final C842660Wur V() {
        return (C842660Wur) this.e.getValue();
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.player.seekbar.presenter.BaseEPSeekbarPresenter
    public final void U(InterfaceC843090WvY interfaceC843090WvY) {
        EPSeekBar ePSeekBar;
        LifecycleOwner activity;
        C09B9<C842350WuM> c09b9;
        LifecycleOwner activity2;
        C09B9<C842350WuM> c09b92;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ff8);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof EPSeekBar) {
            ePSeekBar = (EPSeekBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        } else {
            ePSeekBar = null;
        }
        this.d = ePSeekBar;
        C843040WvT c843040WvTT = T();
        if (c843040WvTT != null && (c09b92 = c843040WvTT.a) != null) {
            c09b92.removeObserver(this.i);
        }
        C843040WvT c843040WvTT2 = T();
        if (c843040WvTT2 != null && (c09b9 = c843040WvTT2.a) != null) {
            Fragment fragment = getQContext().getUiManager().getFragment();
            if (fragment == null || (activity2 = fragment.getViewLifecycleOwner()) == null) {
                activity2 = QPresenterKt.getActivity(this);
            }
            c09b9.observe(activity2, this.i);
        }
        V().b.removeObserver(this.h);
        QLiveData<MotionEvent> qLiveData = V().b;
        Fragment fragment2 = getQContext().getUiManager().getFragment();
        if (fragment2 == null || (activity = fragment2.getViewLifecycleOwner()) == null) {
            activity = QPresenterKt.getActivity(this);
        }
        qLiveData.observe(activity, this.h);
    }
}
