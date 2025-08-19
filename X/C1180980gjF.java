package X;

import Y.ACListenerS40S0100000_2;
import Y.ACListenerS43S0100000_6;
import Y.AUListenerS193S0100000_6;
import Y.AUListenerS211S0100000_26;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.PopupWindow;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.DampReboundEdgeEffectFactory;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.lancet.view.PopupWindowLeakHelper;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0gjF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1180980gjF extends PopupWindow {
    public static final /* synthetic */ int LJIJI = 0;
    public final Context LIZ;
    public final InterfaceC1181090gjQ LIZIZ;
    public final InterfaceC1178310gew LIZJ;
    public final InterfaceC1179690ghA LIZLLL;
    public View LJ;
    public View LJFF;
    public boolean LJI;
    public boolean LJII;
    public ViewGroup LJIIIIZZ;
    public ViewGroup LJIIIZ;
    public boolean LJIIJ;
    public final int LJIIJJI;
    public final int LJIIL;
    public int LJIILIIL;
    public C0B8B LJIILJJIL;
    public boolean LJIILL;
    public WeakReference<View> LJIILLIIL;
    public Animator LJIIZILJ;
    public Animator LJIJ;

    public final void LJ() {
        View viewLIZLLL = this.LIZLLL.LIZLLL(this.LIZ, this.LIZIZ);
        setContentView(viewLIZLLL);
        setWidth(-1);
        setHeight(-1);
        setBackgroundDrawable(new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.LIZ.getResources(), R.color.Transparent)));
        setOutsideTouchable(true);
        this.LIZLLL.LIZJ();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZLLL, R.id.zl2);
        this.LJFF = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 4604));
        }
        this.LIZLLL.LJFF();
        this.LJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZLLL, R.id.in5);
        this.LJIIIIZZ = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZLLL, R.id.vq7);
        if (this.LIZLLL instanceof C1178350gf0) {
            int measuredHeight = 0;
            if (C1175930gb6.LIZ()) {
                ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZLLL, R.id.bpb);
                this.LJIIIZ = viewGroup;
                if (viewGroup != null) {
                    viewGroup.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(536870912, Integer.MIN_VALUE));
                }
                ViewGroup viewGroup2 = this.LJIIIZ;
                if (viewGroup2 != null) {
                    measuredHeight = viewGroup2.getMeasuredHeight();
                }
                this.LJIILIIL = measuredHeight;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZLLL, R.id.bpq);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS43S0100000_6(this, 642));
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZLLL, R.id.be9);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ACListenerS40S0100000_2(this, 4605));
                return;
            }
            this.LJIILIIL = 0;
        }
    }

    @Override // android.widget.PopupWindow
    public final void dismiss() {
        int height;
        int height2;
        ViewGroup viewGroup;
        final View view;
        WeakReference<View> weakReference = this.LJIILLIIL;
        if (weakReference != null && (view = weakReference.get()) != null) {
            TimonTransmit.android_view_View_postOnAnimation(view, new Runnable() { // from class: X.0gjG
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    view.setClickable(true);
                }
            });
        }
        if (this.LJI) {
            return;
        }
        Animator animator = this.LJIJ;
        if (animator != null) {
            animator.cancel();
        }
        Animator animator2 = this.LJIIZILJ;
        if (animator2 != null) {
            animator2.cancel();
        }
        if (C1175930gb6.LIZ() && (viewGroup = this.LJIIIZ) != null) {
            viewGroup.setVisibility(8);
        }
        int[] iArr = new int[2];
        if (C1175930gb6.LIZ()) {
            View view2 = this.LJ;
            if (view2 != null) {
                height2 = view2.getHeight();
            } else {
                height2 = 0;
            }
            height = LIZLLL(height2);
        } else {
            View view3 = this.LJ;
            if (view3 != null) {
                height = view3.getHeight();
            } else {
                height = 0;
            }
        }
        iArr[0] = height;
        iArr[1] = 0;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(iArr);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS211S0100000_26(this, 43));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new Animator.AnimatorListener() { // from class: X.0gjE
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LJI(-2);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LJI = true;
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                C1180980gjF c1180980gjF = this.a;
                if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && C1261570ipE.LIZIZ()) {
                    C851540XLx.LIZ(c1180980gjF);
                }
                C1180980gjF.LIZ(c1180980gjF);
                C1180980gjF c1180980gjF2 = this.a;
                c1180980gjF2.LJI = false;
                c1180980gjF2.LJII = false;
                c1180980gjF2.LJI(-2);
            }
        });
        valueAnimatorOfInt.setDuration(100L);
        valueAnimatorOfInt.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfInt.start();
        this.LJIIZILJ = valueAnimatorOfInt;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.5f, 0.0f);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS193S0100000_6(this, 23));
        valueAnimatorOfFloat.setDuration(100L);
        valueAnimatorOfFloat.start();
    }

    public static void LIZ(C1180980gjF c1180980gjF) {
        super.dismiss();
    }

    public final void LJFF(Object... data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZLLL.LIZ(data);
        final ViewGroup viewGroup = this.LJIIIIZZ;
        if (viewGroup != null) {
            TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: X.0gh9
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
                    int height = 0;
                    if (C1175930gb6.LIZ()) {
                        C1180980gjF c1180980gjF = this;
                        View view = c1180980gjF.LJ;
                        if (view != null) {
                            height = view.getHeight();
                        }
                        height = c1180980gjF.LIZLLL(height);
                    } else {
                        View view2 = this.LJ;
                        if (view2 != null) {
                            height = view2.getHeight();
                        }
                    }
                    layoutParams.height = height;
                    ViewGroup viewGroup2 = this.LJIIIIZZ;
                    Intrinsics.checkNotNull(viewGroup2);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup2, layoutParams);
                }
            });
        }
    }

    public final void LJI(int i) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup viewGroup = this.LJIIIIZZ;
        if (viewGroup != null && (layoutParams = viewGroup.getLayoutParams()) != null) {
            layoutParams.height = i;
        }
        ViewGroup viewGroup2 = this.LJIIIIZZ;
        if (viewGroup2 != null) {
            viewGroup2.requestLayout();
        }
    }

    public final int LIZLLL(int i) {
        int i2 = this.LJIIL;
        int i3 = this.LJIILIIL;
        if (i < i2 - i3) {
            i = i2 - i3;
        }
        int i4 = this.LJIIJJI;
        if (i > i4 - i3) {
            int i5 = i4 - i3;
            if (!this.LJIILL) {
                this.LJIILL = true;
                View view = this.LJ;
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
                ((RecyclerView) view).setEdgeEffectFactory(new DampReboundEdgeEffectFactory());
            }
            return i5;
        }
        if (this.LJIILL) {
            this.LJIILL = false;
            View view2 = this.LJ;
            Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
            ((RecyclerView) view2).setEdgeEffectFactory(new RecyclerView.EdgeEffectFactory());
        }
        return i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1180980gjF(Context context, C1179550ggw itemClickListener, InterfaceC1178310gew interfaceC1178310gew, C1178350gf0 contentView) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemClickListener, "itemClickListener");
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        this.LIZ = context;
        this.LIZIZ = itemClickListener;
        this.LIZJ = interfaceC1178310gew;
        this.LIZLLL = contentView;
        this.LJIIJJI = (int) (UIUtils.getScreenHeight(context) * 0.6d);
        this.LJIIL = UnitUtils.dp2px(200.0d);
        LJ();
    }

    @Override // android.widget.PopupWindow
    public final void showAsDropDown(View view, int i, int i2, int i3) {
        View view2;
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZIZ(this, view, i, i2, i3);
        } else {
            ModalEventMonitor.record(2, C1180980gjF.class.getName());
            if (C1261570ipE.LIZIZ()) {
                C851540XLx.LIZIZ(this, view);
            }
            LIZIZ(this, view, i, i2, i3);
            PopupWindowLeakHelper.INSTANCE.tryRegisterPopupOwner(this);
        }
        WeakReference<View> weakReference = this.LJIILLIIL;
        if (weakReference != null && (view2 = weakReference.get()) != null) {
            view2.setClickable(false);
        }
    }

    @Override // android.widget.PopupWindow
    public final void showAtLocation(View view, int i, int i2, int i3) {
        View view2;
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZJ(this, view, i, i2, i3);
        } else {
            ModalEventMonitor.record(2, C1180980gjF.class.getName());
            if (C1261570ipE.LIZIZ()) {
                C851540XLx.LIZJ(this, view);
            }
            LIZJ(this, view, i, i2, i3);
            PopupWindowLeakHelper.INSTANCE.tryRegisterPopupOwner(this);
        }
        WeakReference<View> weakReference = this.LJIILLIIL;
        if (weakReference != null && (view2 = weakReference.get()) != null) {
            view2.setClickable(false);
        }
    }

    public static void LIZIZ(PopupWindow popupWindow, View view, int i, int i2, int i3) {
        Intrinsics.checkNotNull(popupWindow, "null cannot be cast to non-null type android.widget.PopupWindow");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToPopupWindow(popupWindow);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToPopupWindow(popupWindow);
        }
        super.showAsDropDown(view, i, i2, i3);
        C1254800ieJ.LIZ(popupWindow);
        TeenInnerServiceProxy.INSTANCE.monitorPopupWindowShow(popupWindow, view);
    }

    public static void LIZJ(PopupWindow popupWindow, View view, int i, int i2, int i3) {
        Intrinsics.checkNotNull(popupWindow, "null cannot be cast to non-null type android.widget.PopupWindow");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToPopupWindow(popupWindow);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToPopupWindow(popupWindow);
        }
        super.showAtLocation(view, i, i2, i3);
        C1254800ieJ.LIZ(popupWindow);
        TeenInnerServiceProxy.INSTANCE.monitorPopupWindowShow(popupWindow, view);
    }
}
