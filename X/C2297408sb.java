package X;

import Y.ACListenerS18S0200000_4;
import Y.AObjectS144S0100000_4;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08sb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2297408sb extends LandscapeFragmentBasePresenter {
    public ConstraintLayout u;
    public final ConstraintSet v;
    public final ConstraintSet w;
    public InterfaceC2302008tL x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2297408sb(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.v = new ConstraintSet();
        this.w = new ConstraintSet();
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLFZ(View view, QModel qModel) {
        Intrinsics.checkNotNullParameter(view, "view");
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        this.u = constraintLayout;
        this.v.clone(constraintLayout);
        this.w.clone(this.u);
        this.w.connect(R.id.s19, 1, R.id._0xb_res_0x7f0aaf25, 2);
        this.w.connect(R.id.s19, 2, 0, 2);
        LLJZIJLIL().V2.observe(getQContext().lifecycleOwner(), new C2280108po(new ALambdaS888S0100000_4(this, 438)));
        View view2 = getQuery().find(R.id._0xb_res_0x7f0aaf25).view();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS18S0200000_4(view2, this, 227));
        LLJLLL().x.observe(getQContext().lifecycleOwner(), new AObjectS144S0100000_4(this, 117));
    }
}
