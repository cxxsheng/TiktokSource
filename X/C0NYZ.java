package X;

import Y.ACListenerS51S0100000_14;
import Y.AObjectS152S0100000_14;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.widget.ECLottieAnimationView;
import com.bytedance.android.shopping.store.home.presenter.ECShopBasePresenter;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NYZ, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NYZ extends ECShopBasePresenter {
    public Boolean A;
    public int B;
    public SimpleDraweeView r;
    public ImageView s;

    /* renamed from: t, reason: collision with root package name */
    public ImageView f1853t;
    public TextView u;
    public ECLottieAnimationView v;
    public Boolean w;
    public boolean x;
    public boolean y;
    public Boolean z;

    public final void M0() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int iJ0 = J0();
        if (iJ0 == this.B) {
            return;
        }
        this.B = iJ0;
        SimpleDraweeView simpleDraweeView = this.r;
        if (simpleDraweeView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("promotionBackground");
            simpleDraweeView = null;
        }
        ViewGroup.LayoutParams layoutParams = simpleDraweeView.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = this.B;
        }
        ViewGroup.LayoutParams layoutParams2 = simpleDraweeView.getLayoutParams();
        if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
            marginLayoutParams.topMargin = -y0();
        }
        simpleDraweeView.requestLayout();
    }

    public final void Q0() {
        String string;
        TextView textView = this.u;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textView");
            textView = null;
        }
        if (X()) {
            string = ResUtilKt.getString(R.string.__res_0x7f112955);
        } else {
            string = ResUtilKt.getString(R.string.__res_0x7f112951);
        }
        textView.setText(string);
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x016d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void R0() {
        /*
            Method dump skipped, instructions count: 371
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0NYZ.R0():void");
    }

    public C0NYZ(Fragment fragment) {
        super(fragment);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        this.r = (SimpleDraweeView) getQuery().find(R.id.g__).view();
        this.s = (ImageView) getQuery().find(R.id.g___res_0x7f0a32fb).view();
        this.f1853t = (ImageView) getQuery().find(R.id.g___res_0x7f0a32fe).view();
        TextView textView = (TextView) getQuery().find(R.id.g_a_res_0x7f0a32ff).view();
        this.u = textView;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textView");
            textView = null;
        }
        textView.setTextSize(2, 12.0f);
        this.v = (ECLottieAnimationView) getQuery().find(R.id.g_9).view();
        View view = getView();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = w0();
        }
        view.requestLayout();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getView(), new ACListenerS51S0100000_14(this, 20));
        d0().v2.LIZIZ(i0(), new AObjectS152S0100000_14(this, 129), false);
        d0().C1.LIZIZ(i0(), new AObjectS152S0100000_14(this, 130), false);
        d0().C.LIZIZ(i0(), new AObjectS152S0100000_14(this, 131), false);
        d0().f7288m.LIZIZ(i0(), new AObjectS152S0100000_14(this, 132), false);
        d0().w.LIZIZ(i0(), new AObjectS152S0100000_14(this, 133), false);
        d0().n4.LIZJ(i0(), new AObjectS152S0100000_14(this, 134));
    }
}
