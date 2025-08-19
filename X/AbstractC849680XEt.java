package X;

import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarDataViewModel;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy;
import com.ss.android.ugc.aweme.sidebar.ILiteComponentLifeCycle;
import com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0XEt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public abstract class AbstractC849680XEt<Data> extends BaseSideBarCellComponent {
    public HomeSideBarDataViewModel p;
    public RecyclerView q;
    public final C849740XEz r;
    public final List<Data> s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f2432t;
    public ValueAnimator u;
    public ObjectAnimator v;
    public AnimatorSet w;

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public boolean LJIJJ() {
        return true;
    }

    public abstract void LJJJJZ(C849740XEz c849740XEz);

    public final boolean LJJJJLL() {
        if (this.h && this.f2432t) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public void LJJIIZI() {
        FragmentActivity activity = this.a.LIZ.getActivity();
        if (activity != null) {
            this.p = (HomeSideBarDataViewModel) ViewModelProviders.of(activity).get(HomeSideBarDataViewModel.class);
        }
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public void LJJIL() {
        LJJJJZ(this.r);
        RecyclerView recyclerView = this.q;
        if (recyclerView != null) {
            recyclerView.setAdapter(this.r);
        }
        this.r.a = this.s;
    }

    public final View LJJJJLI() {
        ViewParent parent;
        View viewLJJ = BaseSideBarCellComponent.LJJ(this);
        if (viewLJJ != null) {
            parent = viewLJJ.getParent();
        } else {
            parent = null;
        }
        if (!(parent instanceof View)) {
            return null;
        }
        return (View) parent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC849680XEt(C849860XFl sContext) {
        super(sContext);
        Intrinsics.checkNotNullParameter(sContext, "sContext");
        this.r = new C849740XEz();
        this.s = new ArrayList();
        this.f2432t = true;
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public View LJJIJIIJI(Bundle bundle, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final void LJJIJIL(ILiteComponentLifeCycle.ModuleVisibleChangeType type, String tabId) {
        Object parent;
        View view;
        Map<String, View> map;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        super.LJJIJIL(type, tabId);
        View view2 = this.k;
        if (view2 != null || ((map = this.j) != null && (view2 = (View) ((LinkedHashMap) map).get(tabId)) != null)) {
            parent = view2.getParent();
        } else {
            parent = null;
        }
        if (parent instanceof View) {
            view = (View) parent;
        } else {
            view = null;
        }
        LJJJLIIL(view, null);
    }

    public final void LJJJLIIL(View view, Boolean bool) {
        if (bool != null) {
            this.f2432t = bool.booleanValue();
        }
        if (view == null) {
            view = LJJJJLI();
        }
        if (LJJJJLL()) {
            if (view != null) {
                view.setVisibility(0);
            }
        } else {
            if (view == null) {
                return;
            }
            view.setVisibility(8);
        }
    }

    public final void LJJJJZI(int i, final ViewGroup viewGroup, final Function0 onAnimEnd) {
        Intrinsics.checkNotNullParameter(onAnimEnd, "onAnimEnd");
        AnimatorSet animatorSet = this.w;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        viewGroup.setAlpha(0.0f);
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = 0;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams);
        viewGroup.setVisibility(0);
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, DuxUnitExtensionKt.dp2px(i));
        this.u = valueAnimatorOfInt;
        if (valueAnimatorOfInt != null) {
            valueAnimatorOfInt.setInterpolator(new InterpolatorC849690XEu(0.25f, 0.1f, 0.25f, 0.1f));
            valueAnimatorOfInt.setDuration(350L);
            valueAnimatorOfInt.addUpdateListener(new AUListenerS189S0100000_1((Object) viewGroup, 260));
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroup, "alpha", 0.0f, 1.0f);
        this.v = objectAnimatorOfFloat;
        if (objectAnimatorOfFloat != null) {
            objectAnimatorOfFloat.setInterpolator(new InterpolatorC849690XEu(0.25f, 0.1f, 0.25f, 0.1f));
            objectAnimatorOfFloat.setDuration(350L);
            objectAnimatorOfFloat.setStartDelay(200L);
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.w = animatorSet2;
        animatorSet2.play(this.u).with(this.v);
        TimonTransmit.android_animation_Animator_addListener(animatorSet2, new Animator.AnimatorListener() { // from class: X.0XEs
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                ViewGroup.LayoutParams layoutParams2;
                Intrinsics.checkNotNullParameter(animation, "animation");
                ViewGroup viewGroup2 = viewGroup;
                if (viewGroup2 != null) {
                    layoutParams2 = viewGroup2.getLayoutParams();
                    if (layoutParams2 != null) {
                        layoutParams2.height = -2;
                    }
                } else {
                    layoutParams2 = null;
                }
                ViewGroup viewGroup3 = viewGroup;
                if (viewGroup3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup3, layoutParams2);
                }
                ViewGroup viewGroup4 = viewGroup;
                if (viewGroup4 != null) {
                    viewGroup4.requestLayout();
                }
                this.LJJJLIIL(null, null);
                onAnimEnd.invoke();
            }
        });
        animatorSet2.start();
    }

    public static View LJJJJL(Context context, ViewGroup viewGroup, boolean z, boolean z2) {
        Drawable drawable;
        int i;
        int i2;
        int i3;
        int i4;
        Intrinsics.checkNotNullParameter(context, "context");
        C0XOL c0xol = C0XOL.LIZIZ;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), c0xol.LJIL(z), viewGroup, false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.bxh);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            if (z2) {
                i4 = R.color.__res_0x7f060e17;
            } else {
                i4 = R.color.__res_0x7f060e1b;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i4));
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, c0xol.LJIIJJI());
        if (textView != null) {
            if (z2) {
                i3 = R.color.__res_0x7f060e04;
            } else {
                i3 = R.color.__res_0x7f060e05;
            }
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i3));
        }
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, c0xol.LJIJI());
        if (textView2 != null) {
            if (z2) {
                i2 = R.color.__res_0x7f060e22;
            } else {
                i2 = R.color.__res_0x7f060e23;
            }
            textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i2));
        }
        AppCompatImageView appCompatImageView = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, c0xol.LJIIJ());
        if (appCompatImageView != null && (drawable = ContextCompat.getDrawable(context, R.drawable.__res_0x7f082a00)) != null) {
            DrawableCompat.wrap(drawable);
            Drawable drawableMutate = drawable.mutate();
            Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
            if (z2) {
                i = R.color.__res_0x7f060098;
            } else {
                i = R.color.__res_0x7f06016f;
            }
            DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i));
            appCompatImageView.setImageDrawable(drawableMutate);
        }
        InterfaceC849980XFx largeModeManager = HomeSideBarServiceProxy.INSTANCE.getLargeModeManager();
        if (largeModeManager != null) {
            C829720WZz c829720WZzLIZIZ = largeModeManager.LIZIZ();
            largeModeManager.LIZ(textView, c829720WZzLIZIZ.LIZLLL());
            largeModeManager.LIZ(textView2, c829720WZzLIZIZ.LIZJ());
            largeModeManager.LJI(c829720WZzLIZIZ.LIZ(), appCompatImageView);
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
