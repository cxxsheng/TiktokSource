package X;

import Y.ACListenerS43S0100000_6;
import Y.AObjectS146S0100000_6;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import android.widget.ImageView;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BC9, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BC9 extends RecyclerView.ViewHolder implements InterfaceC1742710vLG {
    public static final /* synthetic */ int n = 0;
    public final LifecycleOwner a;
    public final C1742520vKx b;
    public final View c;
    public final InterfaceC286970B6m d;
    public final ImageView e;
    public final RemoteImageView f;
    public final DmtTextView g;
    public final DmtTextView h;
    public final ImageView i;
    public final ImageView j;
    public C1742240vKV k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public final AObjectS146S0100000_6 f1388m;

    @Override // X.InterfaceC1742710vLG
    public final void LLIIZ(int i) {
        this.l = i;
        if (i == 1) {
            this.e.setVisibility(8);
            this.j.setVisibility(8);
            this.i.setVisibility(0);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.e, "translationX", UIUtils.dip2Px(this.itemView.getContext(), 40.0f), 0.0f);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f, "translationX", UIUtils.dip2Px(this.itemView.getContext(), 36.0f), 0.0f);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.g, "translationX", UIUtils.dip2Px(this.itemView.getContext(), 36.0f), 0.0f);
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.h, "translationX", UIUtils.dip2Px(this.itemView.getContext(), 36.0f), 0.0f);
            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(this.i, "alpha", 0.0f, 1.0f);
            ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(this.j, "translationX", -UIUtils.dip2Px(this.itemView.getContext(), 44.0f), 0.0f);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4, objectAnimatorOfFloat5, objectAnimatorOfFloat6);
            animatorSet.setDuration(250L);
            animatorSet.setInterpolator(new InterpolatorC699100RNp(0.32f, 0.94f, 0.6f, 1.0f));
            animatorSet.start();
            return;
        }
        this.e.setVisibility(0);
        this.j.setVisibility(0);
        this.i.setVisibility(8);
        ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(this.e, "translationX", -UIUtils.dip2Px(this.itemView.getContext(), 40.0f), 0.0f);
        ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(this.f, "translationX", -UIUtils.dip2Px(this.itemView.getContext(), 36.0f), 0.0f);
        ObjectAnimator objectAnimatorOfFloat9 = ObjectAnimator.ofFloat(this.g, "translationX", -UIUtils.dip2Px(this.itemView.getContext(), 36.0f), 0.0f);
        ObjectAnimator objectAnimatorOfFloat10 = ObjectAnimator.ofFloat(this.h, "translationX", -UIUtils.dip2Px(this.itemView.getContext(), 36.0f), 0.0f);
        ObjectAnimator objectAnimatorOfFloat11 = ObjectAnimator.ofFloat(this.i, "alpha", 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat12 = ObjectAnimator.ofFloat(this.j, "translationX", UIUtils.dip2Px(this.itemView.getContext(), 44.0f), 0.0f);
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(objectAnimatorOfFloat7, objectAnimatorOfFloat8, objectAnimatorOfFloat9, objectAnimatorOfFloat10, objectAnimatorOfFloat11, objectAnimatorOfFloat12);
        animatorSet2.setDuration(250L);
        animatorSet2.setInterpolator(new InterpolatorC699100RNp(0.32f, 0.94f, 0.6f, 1.0f));
        animatorSet2.start();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0BC9(LifecycleOwner lifecycleOwner, C1742520vKx viewModel, View rootView, InterfaceC286970B6m listener) {
        super(rootView);
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = lifecycleOwner;
        this.b = viewModel;
        this.c = rootView;
        this.d = listener;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.fu__res_0x7f0a2a0b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.e = imageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.fca);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.f = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.v53);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.g = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.v5x);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.h = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.arrow);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.i = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.fn7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.j = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        this.l = 1;
        this.f1388m = new AObjectS146S0100000_6(this, 152);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS43S0100000_6(this, 653));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS43S0100000_6(this, 654));
    }
}
