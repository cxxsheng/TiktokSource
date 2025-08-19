package X;

import Y.AUListenerS205S0100000_20;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.PopupWindow;
import com.GlobalProxyLancet;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.popviewmanager.PopViewState;
import com.bytedance.ies.popviewmanager.SimpleCustomPopViewTask;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.sidebar.entrance.anim.SideBarEntryAnimFailReason;
import com.ss.android.ugc.aweme.sidebar.entrance.anim.popview.SideBarEntryAnimTrigger;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0XUG, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XUG extends SimpleCustomPopViewTask {
    public C0XUI a;
    public C0XT8 b;

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    @Override // X.AbstractC19821912aE, X.C11DT
    public final boolean canShowWithOtherTriggerPop() {
        return false;
    }

    @Override // X.AbstractC19821912aE
    public final void dismiss() {
        super.dismiss();
        C0XT8 c0xt8 = this.b;
        if (c0xt8 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(c0xt8);
        }
    }

    @Override // X.AbstractC856610XcG
    public final void onPopViewStateChanged(PopViewState fromState, PopViewState toState) {
        C0XUI c0xui;
        Intrinsics.checkNotNullParameter(fromState, "fromState");
        Intrinsics.checkNotNullParameter(toState, "toState");
        super.onPopViewStateChanged(fromState, toState);
        if (toState == PopViewState.ON_FAILED && fromState != toState && (c0xui = this.a) != null) {
            c0xui.LIZ(SideBarEntryAnimFailReason.UNKNOWN);
        }
    }

    @Override // X.InterfaceC19820312Zy
    public final void showPopView(C112J context, C856600XcF wrapper) {
        View bubbleAnchorView;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        SideBarEntryAnimTrigger sideBarEntryAnimTrigger = SideBarEntryAnimTrigger.LIZ;
        sideBarEntryAnimTrigger.getClass();
        C0XUH c0xuh = (C0XUH) PopViewManager.LIZLLL(C0LNW.LIZ(sideBarEntryAnimTrigger));
        if (c0xuh == null) {
            wrapper.LIZJ();
            ALog.e("SideBarEntryAnimPopViewTask", "inject data is null!");
            return;
        }
        C0XUI c0xui = new C0XUI(wrapper, c0xuh.LIZJ, this);
        this.a = c0xui;
        final C0XT8 c0xt8 = new C0XT8(context.LIZ, c0xuh.LIZ);
        Bitmap bitmap = c0xuh.LIZIZ;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        c0xt8.LIZ.setImageBitmap(bitmap);
        c0xt8.LIZIZ = true;
        c0xt8.LIZLLL = c0xui;
        this.b = c0xt8;
        c0xt8.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: X.0XUK
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                C0XUI c0xui2 = this.a.a;
                if (c0xui2 != null) {
                    c0xui2.onShowEnd();
                }
            }
        });
        if (!c0xt8.LIZIZ) {
            ALog.e("SideBarEntryAnimPopover", "must set image before!");
            InterfaceC852270XOs interfaceC852270XOs = c0xt8.LIZLLL;
            if (interfaceC852270XOs != null) {
                interfaceC852270XOs.LIZ(SideBarEntryAnimFailReason.UNKNOWN);
                return;
            }
            return;
        }
        C0XF5 homeSideBarEntranceAbility = EzHomePage.INSTANCE.getHomeSideBarEntranceAbility();
        if (homeSideBarEntranceAbility != null && (bubbleAnchorView = homeSideBarEntranceAbility.getBubbleAnchorView()) != null) {
            c0xt8.getContentView().setAlpha(0.0f);
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(bubbleAnchorView, iArr);
            c0xt8.LJI = iArr[0] + ((int) C085A.LIZIZ(6));
            int iLIZIZ = iArr[1] + ((int) C085A.LIZIZ(50));
            c0xt8.LJII = iLIZIZ;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(c0xt8, bubbleAnchorView, 0, c0xt8.LJI, iLIZIZ);
            AnimatorSet animatorSet = new AnimatorSet();
            c0xt8.LIZJ = animatorSet;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setStartDelay(1000L);
            valueAnimatorOfFloat.setDuration(320L);
            valueAnimatorOfFloat.setInterpolator(new TimeInterpolator() { // from class: X.0XUL
                @Override // android.animation.TimeInterpolator
                public final float getInterpolation(float f) {
                    float f2 = f * 2.0f;
                    if (f2 < 1.0f) {
                        return 0.5f * f2 * f2 * f2;
                    }
                    float f3 = f2 - 2;
                    return (0.5f * f3 * f3 * f3) + 1;
                }
            });
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS205S0100000_20(c0xt8, 99));
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.7f);
            valueAnimatorOfFloat2.setDuration(200L);
            valueAnimatorOfFloat2.setInterpolator(new TimeInterpolator() { // from class: X.0XUL
                @Override // android.animation.TimeInterpolator
                public final float getInterpolation(float f) {
                    float f2 = f * 2.0f;
                    if (f2 < 1.0f) {
                        return 0.5f * f2 * f2 * f2;
                    }
                    float f3 = f2 - 2;
                    return (0.5f * f3 * f3 * f3) + 1;
                }
            });
            valueAnimatorOfFloat2.addUpdateListener(new AUListenerS205S0100000_20(c0xt8, 100));
            ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.7f, 1.0f);
            valueAnimatorOfFloat3.setStartDelay(200L);
            valueAnimatorOfFloat3.setDuration(800L);
            valueAnimatorOfFloat3.setInterpolator(new C0XUJ(0.5f));
            valueAnimatorOfFloat3.addUpdateListener(new AUListenerS205S0100000_20(c0xt8, 98));
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(c0xt8.getContentView(), "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat.setDuration(200L);
            objectAnimatorOfFloat.setInterpolator(new TimeInterpolator() { // from class: X.0XUL
                @Override // android.animation.TimeInterpolator
                public final float getInterpolation(float f) {
                    float f2 = f * 2.0f;
                    if (f2 < 1.0f) {
                        return 0.5f * f2 * f2 * f2;
                    }
                    float f3 = f2 - 2;
                    return (0.5f * f3 * f3 * f3) + 1;
                }
            });
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(c0xt8.getContentView(), "alpha", 1.0f, 0.0f);
            objectAnimatorOfFloat2.setStartDelay(1000L);
            objectAnimatorOfFloat2.setDuration(320L);
            objectAnimatorOfFloat2.setInterpolator(new TimeInterpolator() { // from class: X.0XUL
                @Override // android.animation.TimeInterpolator
                public final float getInterpolation(float f) {
                    float f2 = f * 2.0f;
                    if (f2 < 1.0f) {
                        return 0.5f * f2 * f2 * f2;
                    }
                    float f3 = f2 - 2;
                    return (0.5f * f3 * f3 * f3) + 1;
                }
            });
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(bubbleAnchorView, "scaleX", 1.0f, 0.5f);
            objectAnimatorOfFloat3.setStartDelay(1000L);
            objectAnimatorOfFloat3.setDuration(200L);
            objectAnimatorOfFloat3.setInterpolator(new TimeInterpolator() { // from class: X.0XUL
                @Override // android.animation.TimeInterpolator
                public final float getInterpolation(float f) {
                    float f2 = f * 2.0f;
                    if (f2 < 1.0f) {
                        return 0.5f * f2 * f2 * f2;
                    }
                    float f3 = f2 - 2;
                    return (0.5f * f3 * f3 * f3) + 1;
                }
            });
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(bubbleAnchorView, "scaleY", 1.0f, 0.5f);
            objectAnimatorOfFloat4.setStartDelay(1000L);
            objectAnimatorOfFloat4.setDuration(200L);
            objectAnimatorOfFloat4.setInterpolator(new TimeInterpolator() { // from class: X.0XUL
                @Override // android.animation.TimeInterpolator
                public final float getInterpolation(float f) {
                    float f2 = f * 2.0f;
                    if (f2 < 1.0f) {
                        return 0.5f * f2 * f2 * f2;
                    }
                    float f3 = f2 - 2;
                    return (0.5f * f3 * f3 * f3) + 1;
                }
            });
            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(bubbleAnchorView, "scaleX", 0.5f, 1.0f);
            objectAnimatorOfFloat5.setStartDelay(1200L);
            objectAnimatorOfFloat5.setDuration(800L);
            objectAnimatorOfFloat5.setInterpolator(new C0XUJ(0.5f));
            ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(bubbleAnchorView, "scaleY", 0.5f, 1.0f);
            objectAnimatorOfFloat6.setStartDelay(1200L);
            objectAnimatorOfFloat6.setDuration(800L);
            objectAnimatorOfFloat6.setInterpolator(new C0XUJ(0.5f));
            animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat3, valueAnimatorOfFloat2, objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4, objectAnimatorOfFloat5, objectAnimatorOfFloat6);
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0XT7
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationCancel(animation);
                    c0xt8.LJ = true;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationStart(animation);
                    InterfaceC852270XOs interfaceC852270XOs2 = c0xt8.LIZLLL;
                    if (interfaceC852270XOs2 != null) {
                        interfaceC852270XOs2.onShowStart();
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    C0XT8 c0xt82 = c0xt8;
                    if (c0xt82.LJ) {
                        InterfaceC852270XOs interfaceC852270XOs2 = c0xt82.LIZLLL;
                        if (interfaceC852270XOs2 != null) {
                            interfaceC852270XOs2.onShowCancel();
                        }
                    } else {
                        InterfaceC852270XOs interfaceC852270XOs3 = c0xt82.LIZLLL;
                        if (interfaceC852270XOs3 != null) {
                            interfaceC852270XOs3.onShowEnd();
                        }
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(c0xt8);
                }
            });
            animatorSet.start();
            return;
        }
        ALog.e("SideBarEntryAnimPopover", "can't get sidebar entrance view");
        InterfaceC852270XOs interfaceC852270XOs2 = c0xt8.LIZLLL;
        if (interfaceC852270XOs2 == null) {
            return;
        }
        interfaceC852270XOs2.LIZ(SideBarEntryAnimFailReason.UNKNOWN);
    }
}
