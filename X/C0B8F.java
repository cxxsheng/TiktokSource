package X;

import Y.ACListenerS40S0100000_2;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.feedback.RoomCardStruct;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.feedback.view.preview.FeedbackLikeView;
import com.bytedance.android.livesdk.utils.LiveBlurProcessor;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0B8F, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0B8F extends FrameLayout implements C0B8K {
    public final RoomCardStruct a;
    public final C0B8I b;
    public final ViewGroup c;
    public final ViewGroup d;
    public final HSImageView e;
    public final FeedbackLikeView f;
    public final LivePlayerView g;
    public ILivePlayerClient h;

    public View getView() {
        return this;
    }

    public final C0B8I getListener() {
        return this.b;
    }

    public final RoomCardStruct getRoomCardStruct() {
        return this.a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ILivePlayerClient iLivePlayerClient = this.h;
        if (iLivePlayerClient != null) {
            iLivePlayerClient.release();
        }
    }

    @Override // X.C0B8K
    public final void stopPreview() {
        ILivePlayerClient iLivePlayerClient = this.h;
        if (iLivePlayerClient != null && iLivePlayerClient.isPlaying()) {
            iLivePlayerClient.stop();
            final HSImageView hSImageView = this.e;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(hSImageView, "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat.setDuration(200L);
            TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0B8G
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation, boolean z) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationStart(animation, z);
                    hSImageView.setAlpha(0.0f);
                    hSImageView.setVisibility(0);
                }
            });
            objectAnimatorOfFloat.start();
        }
    }

    @Override // X.C0B8K
    public final void startPreview() {
        Room room = this.a.room;
        if (room != null) {
            ILivePlayerClient iLivePlayerClient = this.h;
            if (iLivePlayerClient != null && iLivePlayerClient.isPlaying()) {
                return;
            }
            try {
                this.h = this.g.getClient();
                LivePlayerView livePlayerView = this.g;
                String idStr = room.getIdStr();
                Intrinsics.checkNotNullExpressionValue(idStr, "<get-idStr>(...)");
                livePlayerView.updateIdentifier(idStr);
                LiveRequest.Builder builder = new LiveRequest.Builder();
                String multiStreamData = room.getMultiStreamData();
                Intrinsics.checkNotNullExpressionValue(multiStreamData, "getMultiStreamData(...)");
                builder.streamData(multiStreamData);
                String resolution = C283020AwL.LIZ(room);
                builder.getClass();
                Intrinsics.checkNotNullParameter(resolution, "resolution");
                builder.LIZIZ = resolution;
                LiveMode streamType = room.getStreamType();
                Intrinsics.checkNotNullExpressionValue(streamType, "getStreamType(...)");
                builder.LIZJ(C0ZTC.LIZ(streamType));
                builder.LJI = true;
                builder.mute(true);
                LiveRequest liveRequestBuild = builder.build();
                ILivePlayerClient iLivePlayerClient2 = this.h;
                if (iLivePlayerClient2 == null) {
                    return;
                }
                iLivePlayerClient2.stream(liveRequestBuild, new ALambdaS886S0100000_2(this, 125));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.fee2.v.pre2.sma82", "innpl", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.fee2.v.pre2.sma82", "com_bytedance_android_livesdk_feedback_view_preview_SmallPreviewItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0B8F(Context context, RoomCardStruct roomCardStruct, C0B8I c0b8i) {
        ImageModel cover;
        ImageModel cover2;
        Drawable drawableLJIIJJI;
        ViewGroup.LayoutParams layoutParams;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(roomCardStruct, "roomCardStruct");
        this.a = roomCardStruct;
        this.b = c0b8i;
        FrameLayout.inflate(context, R.layout.__res_0x7f0d4236, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.root_view);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.c = viewGroup;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d0e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        ViewGroup viewGroup2 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.d = viewGroup2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.title);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.uvg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        TextView textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.uhu);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        HSImageView hSImageView = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.e = hSImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ile);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        HSImageView hSImageView2 = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.iel);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        LivePlayerView livePlayerView = (LivePlayerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        this.g = livePlayerView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.osl);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        FeedbackLikeView feedbackLikeView = (FeedbackLikeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        this.f = feedbackLikeView;
        livePlayerView.setScaleType(2);
        Room room = roomCardStruct.room;
        if (room != null) {
            cover = room.getCover();
        } else {
            cover = null;
        }
        ImageLoader.LJFF(hSImageView, cover);
        Room room2 = roomCardStruct.room;
        if (room2 != null) {
            cover2 = room2.getCover();
        } else {
            cover2 = null;
        }
        ImageLoader.LJIIIZ(hSImageView2, cover2, new LiveBlurProcessor(5, 1.0f, null));
        String str = roomCardStruct.title;
        textView.setText(str == null ? "" : str);
        String str2 = roomCardStruct.subTitle;
        textView2.setText(str2 != null ? str2 : "");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup2, new ACListenerS40S0100000_2(this, 693));
        boolean zIsLike = roomCardStruct.isLike();
        feedbackLikeView.c = zIsLike;
        View view = feedbackLikeView.a;
        if (zIsLike) {
            drawableLJIIJJI = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086967);
        } else {
            drawableLJIIJJI = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086969);
        }
        view.setBackground(drawableLJIIJJI);
        feedbackLikeView.setLikeClickListener(new InterfaceC1378305Kw() { // from class: X.0B8H
            @Override // X.InterfaceC1378305Kw
            public final void LIZ(boolean z) {
                if (z) {
                    C0B8I listener = this.LIZ.getListener();
                    if (listener != null) {
                        listener.LIZ(this.LIZ.getRoomCardStruct());
                        return;
                    }
                    return;
                }
                C0B8I listener2 = this.LIZ.getListener();
                if (listener2 == null) {
                    return;
                }
                listener2.LIZIZ(this.LIZ.getRoomCardStruct());
            }
        });
        Pair<Float, Float> pairLIZ = C915430Zow.LIZ(0.7609756f, UtilityKotlinExtentionsKt.LJIIIZ(236), UtilityKotlinExtentionsKt.LJIIIZ(48));
        if (viewGroup != null && (layoutParams = viewGroup.getLayoutParams()) != null) {
            layoutParams.width = ((int) pairLIZ.getFirst().floatValue()) / 2;
            layoutParams.height = ((int) pairLIZ.getSecond().floatValue()) / 2;
            if (viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams);
            }
        }
    }
}
