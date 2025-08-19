package com.bytedance.android.livesdk.floatview;

import X.C1621630sBy;
import X.C1IRS;
import X.C913070Zl8;
import X.C913080Zl9;
import X.C914380ZnF;
import X.InterfaceC913090ZlA;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.floatview.NewVideoInnerFloatManager;
import com.bytedance.android.livesdk.widget.roundcorner.RoundCornerFrameLayout;
import com.bytedance.android.livesdkapi.model.InnerContextEntity;
import com.bytedance.android.livesdkapi.view.IVideoFloatManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes16.dex */
public final class NewVideoInnerFloatManager$setVideoFloatManagerListener$1 implements InterfaceC913090ZlA {
    public final /* synthetic */ NewVideoInnerFloatManager LIZ;

    @Override // X.InterfaceC913090ZlA
    public final void LIZ(int i, int i2) {
    }

    @Override // X.InterfaceC913090ZlA
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
    }

    @Override // X.InterfaceC913090ZlA
    public final void onShow() {
        NewVideoInnerFloatManager.LJIJ(this.LIZ.LIZJ, NewVideoInnerFloatManager.ActionType.SHOW, false);
    }

    @Override // X.InterfaceC913090ZlA
    public final void LIZJ() {
        FrameLayout frameLayoutLIZIZ;
        NewVideoInnerFloatManager newVideoInnerFloatManager = this.LIZ;
        VideoFloatWindowView videoFloatWindowView = newVideoInnerFloatManager.LIZ;
        if (videoFloatWindowView != null) {
            InnerContextEntity containContext = videoFloatWindowView.getContainContext();
            if (containContext != null) {
                frameLayoutLIZIZ = containContext.LIZIZ();
            } else {
                frameLayoutLIZIZ = null;
            }
            newVideoInnerFloatManager.LIZLLL(frameLayoutLIZIZ);
        }
        this.LIZ.LIZJ();
        this.LIZ.LJ = 0;
        C914380ZnF.LIZIZ = null;
    }

    @Override // X.InterfaceC913090ZlA
    public final void onClose() {
        FrameLayout frameLayoutLIZIZ;
        NewVideoInnerFloatManager newVideoInnerFloatManager = this.LIZ;
        VideoFloatWindowView videoFloatWindowView = newVideoInnerFloatManager.LIZ;
        if (videoFloatWindowView != null) {
            InnerContextEntity containContext = videoFloatWindowView.getContainContext();
            if (containContext != null) {
                frameLayoutLIZIZ = containContext.LIZIZ();
            } else {
                frameLayoutLIZIZ = null;
            }
            newVideoInnerFloatManager.LIZLLL(frameLayoutLIZIZ);
        }
        if (new SSettingKey<Boolean>() { // from class: X.0OnZ
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            this.LIZ.LJIILLIIL();
        }
        NewVideoInnerFloatManager newVideoInnerFloatManager2 = this.LIZ;
        newVideoInnerFloatManager2.LJ = 4;
        NewVideoInnerFloatManager.LJIJ(newVideoInnerFloatManager2.LIZJ, NewVideoInnerFloatManager.ActionType.CLOSE, true);
        C914380ZnF.LIZIZ = null;
    }

    @Override // X.InterfaceC913090ZlA
    public final void onReturnClick() {
        FrameLayout frameLayoutLIZIZ;
        NewVideoInnerFloatManager newVideoInnerFloatManager = this.LIZ;
        VideoFloatWindowView videoFloatWindowView = newVideoInnerFloatManager.LIZ;
        if (videoFloatWindowView != null) {
            InnerContextEntity containContext = videoFloatWindowView.getContainContext();
            if (containContext != null) {
                frameLayoutLIZIZ = containContext.LIZIZ();
            } else {
                frameLayoutLIZIZ = null;
            }
            newVideoInnerFloatManager.LIZLLL(frameLayoutLIZIZ);
        }
        this.LIZ.LJFF();
        this.LIZ.LIZJ();
        NewVideoInnerFloatManager.LJIJ(this.LIZ.LIZJ, NewVideoInnerFloatManager.ActionType.RETURNCLICK, false);
    }

    @Override // X.InterfaceC913090ZlA
    public final void onClick() throws Resources.NotFoundException {
        String string;
        InnerContextEntity.InnerFloatExtra innerFloatExtra;
        InnerContextEntity.UserCustomJump userCustomJump;
        InnerContextEntity.InnerFloatExtra innerFloatExtra2;
        InnerContextEntity.UserCustomJump userCustomJump2;
        Function0<Boolean> function0;
        InnerContextEntity.InnerFloatExtra innerFloatExtra3;
        InnerContextEntity.UserCustomJump userCustomJump3;
        Function0<Boolean> function02;
        InnerContextEntity.InnerFloatExtra innerFloatExtra4;
        InnerContextEntity.UserCustomJump userCustomJump4;
        boolean z;
        final int iLJJII;
        InnerContextEntity.UserCustomJump userCustomJump5;
        InnerContextEntity.UserCustomJump userCustomJump6;
        NewVideoInnerFloatManager newVideoInnerFloatManager = this.LIZ;
        newVideoInnerFloatManager.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("userCustomJump = ");
        InnerContextEntity.InnerFloatExtra innerFloatExtra5 = newVideoInnerFloatManager.LJIIIIZZ;
        C913080Zl9 c913080Zl9 = null;
        if (innerFloatExtra5 != null && (userCustomJump6 = innerFloatExtra5.getUserCustomJump()) != null) {
            string = userCustomJump6.toString();
        } else {
            string = null;
        }
        sb.append(string);
        ALogger.i("FloatViewSmoothEnter", StringBuilderCache.release(sb));
        if (C1IRS.LIZIZ().LIZIZ() && (innerFloatExtra = newVideoInnerFloatManager.LJIIIIZZ) != null && (userCustomJump = innerFloatExtra.getUserCustomJump()) != null && userCustomJump.LIZ && (innerFloatExtra2 = newVideoInnerFloatManager.LJIIIIZZ) != null && (userCustomJump2 = innerFloatExtra2.getUserCustomJump()) != null && (function0 = userCustomJump2.LIZLLL) != null && function0.invoke().booleanValue() && (innerFloatExtra3 = newVideoInnerFloatManager.LJIIIIZZ) != null && (userCustomJump3 = innerFloatExtra3.getUserCustomJump()) != null && (function02 = userCustomJump3.LIZIZ) != null && function02.invoke().booleanValue() && (innerFloatExtra4 = newVideoInnerFloatManager.LJIIIIZZ) != null && (userCustomJump4 = innerFloatExtra4.getUserCustomJump()) != null && userCustomJump4.LIZJ != null) {
            NewVideoInnerFloatManager newVideoInnerFloatManager2 = this.LIZ;
            VideoFloatWindowView videoFloatWindowView = newVideoInnerFloatManager2.LIZ;
            if (videoFloatWindowView != null) {
                InnerContextEntity.InnerFloatExtra innerFloatExtra6 = newVideoInnerFloatManager2.LJIIIIZZ;
                if (innerFloatExtra6 != null && (userCustomJump5 = innerFloatExtra6.getUserCustomJump()) != null && userCustomJump5.LJ) {
                    z = true;
                } else {
                    z = false;
                }
                ALambdaS853S0100000_22 aLambdaS853S0100000_22 = new ALambdaS853S0100000_22(this, 391);
                videoFloatWindowView.F = null;
                FrameLayout videoContainer = videoFloatWindowView.getVideoContainer();
                if (videoContainer != null) {
                    c913080Zl9 = new C913080Zl9(videoFloatWindowView, videoContainer, z);
                }
                videoFloatWindowView.F = c913080Zl9;
                if (c913080Zl9 == null) {
                    aLambdaS853S0100000_22.invoke();
                }
                final C913080Zl9 c913080Zl92 = videoFloatWindowView.F;
                if (c913080Zl92 != null) {
                    final ALambdaS853S0100000_22 aLambdaS853S0100000_222 = new ALambdaS853S0100000_22(aLambdaS853S0100000_22, (Function0<Boolean>) 392);
                    Animator animator = c913080Zl92.LJFF;
                    if (animator != null && animator.isRunning()) {
                        return;
                    }
                    c913080Zl92.LIZLLL = new C913070Zl8(LayoutParamExtensionsKt.LJFF(c913080Zl92.LIZIZ), LayoutParamExtensionsKt.LJII(c913080Zl92.LIZIZ), LayoutParamExtensionsKt.LJI(c913080Zl92.LIZIZ), LayoutParamExtensionsKt.LJ(c913080Zl92.LIZIZ));
                    RoundCornerFrameLayout floatContentRootView = c913080Zl92.LIZ.getFloatContentRootView();
                    if (floatContentRootView != null) {
                        c913080Zl92.LJ = new C913070Zl8(LayoutParamExtensionsKt.LJFF(floatContentRootView), LayoutParamExtensionsKt.LJII(floatContentRootView), LayoutParamExtensionsKt.LJI(floatContentRootView), LayoutParamExtensionsKt.LJ(floatContentRootView));
                        LayoutParamExtensionsKt.LJIIL(floatContentRootView, 0);
                        LayoutParamExtensionsKt.LJIILJJIL(0, floatContentRootView);
                        LayoutParamExtensionsKt.LJIILIIL(floatContentRootView, 0);
                        LayoutParamExtensionsKt.LJIIJJI(floatContentRootView, 0);
                        floatContentRootView.updateRadius(0, 0, 0, 0);
                    }
                    FrameLayout floatEdge = c913080Zl92.LIZ.getFloatEdge();
                    if (floatEdge != null) {
                        floatEdge.setVisibility(8);
                    }
                    View closeView = c913080Zl92.LIZ.getCloseView();
                    if (closeView != null) {
                        closeView.setVisibility(8);
                    }
                    View muteView = c913080Zl92.LIZ.getMuteView();
                    if (muteView != null) {
                        muteView.setVisibility(8);
                    }
                    int width = c913080Zl92.LIZIZ.getWidth();
                    int height = c913080Zl92.LIZIZ.getHeight();
                    final int width2 = c913080Zl92.LIZ.getWidth();
                    int height2 = c913080Zl92.LIZ.getHeight();
                    if (c913080Zl92.LIZJ) {
                        iLJJII = 0;
                    } else {
                        iLJJII = C1621630sBy.LJJII();
                    }
                    final int i = height2 - iLJJII;
                    final double d = width / height;
                    int left = c913080Zl92.LIZIZ.getLeft();
                    int top = c913080Zl92.LIZIZ.getTop();
                    int width3 = (c913080Zl92.LIZ.getWidth() - c913080Zl92.LIZIZ.getLeft()) - c913080Zl92.LIZIZ.getWidth();
                    int height3 = (c913080Zl92.LIZ.getHeight() - c913080Zl92.LIZIZ.getTop()) - c913080Zl92.LIZIZ.getHeight();
                    LayoutParamExtensionsKt.LJIIL(c913080Zl92.LIZIZ, left);
                    LayoutParamExtensionsKt.LJIILJJIL(top, c913080Zl92.LIZIZ);
                    LayoutParamExtensionsKt.LJIILIIL(c913080Zl92.LIZIZ, width3);
                    LayoutParamExtensionsKt.LJIIJJI(c913080Zl92.LIZIZ, height3);
                    final double d2 = left / (left + width3);
                    final double d3 = height3 / ((top + height3) - iLJJII);
                    ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(height, i);
                    valueAnimatorOfInt.setDuration(300L);
                    valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0ZlX
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator it) {
                            Integer num;
                            int i2;
                            Intrinsics.checkNotNullParameter(it, "it");
                            Object animatedValue = it.getAnimatedValue();
                            if ((animatedValue instanceof Integer) && (num = (Integer) animatedValue) != null) {
                                int iIntValue = num.intValue();
                                int i3 = (int) (iIntValue * d);
                                LayoutParamExtensionsKt.LJIILL(c913080Zl92.LIZIZ, i3);
                                LayoutParamExtensionsKt.LJIIJ(c913080Zl92.LIZIZ, iIntValue);
                                int i4 = width2;
                                if (i4 - i3 >= 0) {
                                    i2 = i4 - i3;
                                } else {
                                    i2 = 0;
                                }
                                int i5 = i - iIntValue;
                                int i6 = (int) (i2 * d2);
                                int i7 = (int) (i5 * d3);
                                int i8 = (i5 - i7) + iLJJII;
                                LayoutParamExtensionsKt.LJIIL(c913080Zl92.LIZIZ, i6);
                                LayoutParamExtensionsKt.LJIILJJIL(i8, c913080Zl92.LIZIZ);
                                LayoutParamExtensionsKt.LJIILIIL(c913080Zl92.LIZIZ, i2 - i6);
                                LayoutParamExtensionsKt.LJIIJJI(c913080Zl92.LIZIZ, i7);
                            }
                        }
                    });
                    TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new AnimatorListenerAdapter() { // from class: X.03ak
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            super.onAnimationEnd(animation);
                            aLambdaS853S0100000_222.invoke();
                        }
                    });
                    valueAnimatorOfInt.start();
                    c913080Zl92.LJFF = valueAnimatorOfInt;
                    return;
                }
                return;
            }
            return;
        }
        LJFF(false);
    }

    public NewVideoInnerFloatManager$setVideoFloatManagerListener$1(NewVideoInnerFloatManager newVideoInnerFloatManager) {
        this.LIZ = newVideoInnerFloatManager;
    }

    @Override // X.InterfaceC913090ZlA
    public final void onMuteButtonClick(boolean z) {
        NewVideoInnerFloatManager.LJIJ(this.LIZ.LIZJ, NewVideoInnerFloatManager.ActionType.MUTECLICK, z);
        InnerContextEntity.InnerFloatExtra innerFloatExtra = this.LIZ.LJIIIIZZ;
        if (innerFloatExtra != null) {
            innerFloatExtra.setMute(z);
        }
    }

    @Override // X.InterfaceC913090ZlA
    public final void LIZLLL(View releasedChild) {
        Intrinsics.checkNotNullParameter(releasedChild, "releasedChild");
        Iterator it = ((ArrayList) this.LIZ.LIZJ).iterator();
        while (it.hasNext()) {
            IVideoFloatManager.VideoFloatManagerListener videoFloatManagerListener = (IVideoFloatManager.VideoFloatManagerListener) it.next();
            if (videoFloatManagerListener != null) {
                videoFloatManagerListener.LJI();
            }
        }
    }

    @Override // X.InterfaceC913090ZlA
    public final void LJ(View changedView) {
        Intrinsics.checkNotNullParameter(changedView, "changedView");
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(changedView, iArr);
        Iterator it = ((ArrayList) this.LIZ.LIZJ).iterator();
        while (it.hasNext()) {
            IVideoFloatManager.VideoFloatManagerListener videoFloatManagerListener = (IVideoFloatManager.VideoFloatManagerListener) it.next();
            if (videoFloatManagerListener != null) {
                videoFloatManagerListener.LJJIJLIJ(iArr[0], iArr[1], changedView.getMeasuredWidth(), changedView.getMeasuredHeight());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:152:0x0265  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(boolean r16) {
        /*
            Method dump skipped, instructions count: 677
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.floatview.NewVideoInnerFloatManager$setVideoFloatManagerListener$1.LJFF(boolean):void");
    }

    @Override // X.InterfaceC913090ZlA
    public final void LIZIZ(int i, int i2, int i3, int i4) {
        Iterator it = ((ArrayList) this.LIZ.LIZJ).iterator();
        while (it.hasNext()) {
            IVideoFloatManager.VideoFloatManagerListener videoFloatManagerListener = (IVideoFloatManager.VideoFloatManagerListener) it.next();
            if (videoFloatManagerListener != null) {
                videoFloatManagerListener.LIZIZ(i, i2, i3, i4);
            }
        }
    }
}
