package com.bytedance.android.ec.store.view;

import X.C0XNL;
import X.C613500Nv7;
import X.InterfaceC20268914Cm;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.DimensUtilKt;
import com.bytedance.android.ec.store.common.uiext.AnimationProvider;
import com.bytedance.android.ec.store.view.ECShopVideoView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.widget.ecvideoplayer.ECVideoPlayer;
import com.bytedance.android.shopping.widget.ecvideoplayer.ECVideoView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.ttvideoengine.utils.Error;
import defpackage.v2;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;

/* loaded from: classes7.dex */
public final class ECRemoteVideoView extends ECShopVideoView {
    public final ECVideoView c;

    @Override // com.bytedance.android.ec.store.view.ECShopVideoView
    public SimpleDraweeView getCoverView() {
        return null;
    }

    @Override // com.bytedance.android.ec.store.view.ECShopVideoView
    public ECVideoView getVideoView() {
        return this.c;
    }

    @Override // com.bytedance.android.ec.store.view.ECShopVideoView
    public void setCoverUrl(String coverUrl) {
        Intrinsics.checkNotNullParameter(coverUrl, "coverUrl");
        this.c.setCoverUrl(coverUrl);
    }

    @Override // com.bytedance.android.ec.store.view.ECShopVideoView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.sto.v.ECRemoteVideoView", "com_bytedance_android_ec_store_view_ECRemoteVideoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.android.ec.store.view.ECShopVideoView
    public void setScaleType(ECShopVideoView.ScaleType scaleType) {
        Intrinsics.checkNotNullParameter(scaleType, "scaleType");
        int i = C613500Nv7.LIZ[scaleType.ordinal()];
        if (i != 1) {
            if (i == 2) {
                this.c.setScaleType(1);
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        this.c.setScaleType(0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECRemoteVideoView(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        ECVideoView eCVideoView = new ECVideoView(context, null, 6);
        eCVideoView.setOnVideoViewListener(new InterfaceC20268914Cm() { // from class: X.0O69
            @Override // X.InterfaceC20268814Cl
            public final void onBuffering() {
            }

            @Override // X.InterfaceC20268814Cl
            public final void onError(Error error) {
            }

            @Override // X.InterfaceC20268814Cl
            public final void onIdle() {
            }

            @Override // X.InterfaceC20268814Cl
            public final void onPaused() {
            }

            @Override // X.InterfaceC20268814Cl
            public final void onPlayCompleted() {
            }

            @Override // X.InterfaceC20268814Cl
            public final void onPlaying() {
            }

            @Override // X.InterfaceC20268814Cl
            public final void onPreparing() {
            }

            @Override // X.InterfaceC20268814Cl
            public final void onProgressUpdate(int i, int i2) {
            }

            @Override // X.InterfaceC20268814Cl
            public final void onRelease() {
            }

            @Override // X.InterfaceC20268814Cl
            public final void onRenderStart() {
            }

            @Override // X.InterfaceC20268814Cl
            public final void onVideoSizeChanged(int i, int i2) {
            }

            @Override // X.InterfaceC20268914Cm
            public final void LLII(ECVideoPlayer player) {
                Intrinsics.checkNotNullParameter(player, "player");
            }

            @Override // X.InterfaceC20268914Cm
            public final void LLLZI(ECVideoPlayer player) {
                Intrinsics.checkNotNullParameter(player, "player");
            }

            @Override // X.InterfaceC20268914Cm
            public final void LL(int i) {
                Animation animation;
                if (i == 0) {
                    this.a.getPlayNotificationView().setVisibility(0);
                } else {
                    final SimpleDraweeView playNotificationView = this.a.getPlayNotificationView();
                    Intrinsics.checkNotNullParameter(playNotificationView, "<this>");
                    playNotificationView.clearAnimation();
                    AnimationSet animationSet = new AnimationSet(true);
                    animationSet.setDuration(200L);
                    Integer[] numArr = C0O6A.LIZ;
                    int i2 = 0;
                    do {
                        int iIntValue = numArr[i2].intValue();
                        if ((iIntValue & 1) == iIntValue) {
                            Map<Integer, KFunction<Animation>> map = AnimationProvider.LIZ;
                            KFunction<Animation> kFunction = AnimationProvider.LIZ.get(Integer.valueOf(iIntValue));
                            if (kFunction != null) {
                                animation = (Animation) ((Function1) kFunction).invoke(Boolean.FALSE);
                            } else {
                                animation = null;
                            }
                            animationSet.addAnimation(animation);
                        }
                        i2++;
                    } while (i2 < 3);
                    playNotificationView.setVisibility(0);
                    playNotificationView.startAnimation(animationSet);
                    final int i3 = 8;
                    animationSet.setAnimationListener(new Animation.AnimationListener() { // from class: X.0O6B
                        @Override // android.view.animation.Animation.AnimationListener
                        public final void onAnimationRepeat(Animation animation2) {
                        }

                        @Override // android.view.animation.Animation.AnimationListener
                        public final void onAnimationStart(Animation animation2) {
                        }

                        @Override // android.view.animation.Animation.AnimationListener
                        public final void onAnimationEnd(Animation animation2) {
                            playNotificationView.setVisibility(i3);
                        }
                    });
                }
                this.a.getAwemeVideoListener();
            }
        });
        SimpleDraweeView coverView = eCVideoView.getCoverView();
        if (coverView != null) {
            coverView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E8E8E9"));
        }
        this.c = eCVideoView;
        addView(getVideoView(), new FrameLayout.LayoutParams(-1, -1));
        SimpleDraweeView coverView2 = getCoverView();
        if (coverView2 != null) {
            addView(coverView2, new FrameLayout.LayoutParams(-1, -1));
        }
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(this.a, new int[]{R.attr.__res_0x7f040997, R.attr.__res_0x7f040998, R.attr.__res_0x7f040999});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        float dpFloat = DimensUtilKt.getDpFloat(72);
        float dimension = typedArrayObtainStyledAttributes.getDimension(2, dpFloat);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(1, dpFloat);
        int i = typedArrayObtainStyledAttributes.getInt(0, R.drawable.__res_0x7f081a8e);
        View view = this.b;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) dimension, (int) dimension2);
        layoutParams.gravity = 17;
        addView(view, layoutParams);
        this.b.setActualImageResource(i);
        typedArrayObtainStyledAttributes.recycle();
        setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
    }
}
