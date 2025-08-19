package X;

import android.animation.ObjectAnimator;
import android.view.View;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.fragment.app.Fragment;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08ta, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2303508ta extends LandscapeFragmentBasePresenter {
    public LottieAnimationView u;
    public LinearLayoutCompat v;
    public DuxTextView w;
    public ObjectAnimator x;

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLI() {
        this.k = false;
        LLLIILIL();
    }

    public final void LLLIILIL() {
        ObjectAnimator objectAnimator = this.x;
        if (objectAnimator != null && objectAnimator.isRunning()) {
            ObjectAnimator objectAnimator2 = this.x;
            if (objectAnimator2 != null) {
                objectAnimator2.cancel();
            }
            this.x = null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2303508ta(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLFZ(View view, QModel qModel) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.v = (LinearLayoutCompat) getQuery().find(R.id.ro5).view();
        this.u = (LottieAnimationView) getQuery().find(R.id.ro4).view();
        this.w = (DuxTextView) getQuery().find(R.id.ro6).view();
        LottieAnimationView lottieAnimationView = this.u;
        if (lottieAnimationView != null) {
            lottieAnimationView.setRepeatCount(-1);
        }
        LinearLayoutCompat linearLayoutCompat = this.v;
        if (linearLayoutCompat != null) {
            linearLayoutCompat.setVisibility(8);
        }
        AhaUtil.Companion.getClass();
        String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f115567);
        if (strLJFF == null) {
            strLJFF = "";
        }
        DuxTextView duxTextView = this.w;
        if (duxTextView != null) {
            duxTextView.setText(strLJFF);
        }
        LinearLayoutCompat linearLayoutCompat2 = this.v;
        if (linearLayoutCompat2 != null) {
            linearLayoutCompat2.setVisibility(8);
        }
        LLJZIJLIL().I.observe(getQContext().lifecycleOwner(), new C869303Lc(new ALambdaS888S0100000_4(this, 503)));
    }
}
