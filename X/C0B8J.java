package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.feedback.RoomCardStruct;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.widget.HSImageView;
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
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0B8J, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0B8J extends FrameLayout implements InterfaceC915280Zoh {
    public final TextView a;
    public final TextView b;
    public final HSImageView c;
    public final HSImageView d;
    public final LivePlayerView e;
    public ILivePlayerClient f;
    public RoomCardStruct g;

    @Override // X.InterfaceC915280Zoh
    public View getView() {
        return this;
    }

    @Override // X.InterfaceC915280Zoh
    public RoomCardStruct getRoomInfo() {
        return this.g;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ILivePlayerClient iLivePlayerClient = this.f;
        if (iLivePlayerClient != null) {
            iLivePlayerClient.release();
        }
    }

    @Override // X.InterfaceC915280Zoh
    public final void stopPreview() {
        ILivePlayerClient iLivePlayerClient = this.f;
        if (iLivePlayerClient != null && iLivePlayerClient.isPlaying()) {
            iLivePlayerClient.stop();
            this.c.setVisibility(0);
        }
    }

    @Override // X.InterfaceC915280Zoh
    public final void startPreview() {
        RoomCardStruct roomCardStruct = this.g;
        Room room = null;
        if (roomCardStruct != null) {
            room = roomCardStruct.room;
        }
        ILivePlayerClient iLivePlayerClient = this.f;
        if ((iLivePlayerClient != null && iLivePlayerClient.isPlaying()) || room == null) {
            return;
        }
        try {
            this.f = this.e.getClient();
            LivePlayerView livePlayerView = this.e;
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
            ILivePlayerClient iLivePlayerClient2 = this.f;
            if (iLivePlayerClient2 == null) {
                return;
            }
            iLivePlayerClient2.stream(liveRequestBuild, new ALambdaS886S0100000_2(this, 124));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.fee2.v.pre2.lar10", "innpl", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // X.InterfaceC915280Zoh
    public final void LIZ(final Function0<Unit> onFinish) {
        Intrinsics.checkNotNullParameter(onFinish, "onFinish");
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(200L);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.03kw
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                onFinish.invoke();
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation, boolean z) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationStart(animation, z);
            }
        });
        objectAnimatorOfFloat.start();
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.fee2.v.pre2.lar10", "com_bytedance_android_livesdk_feedback_view_preview_LargeCardPreviewView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0B8J(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        FrameLayout.inflate(context, R.layout.__res_0x7f0d4234, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.title);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.uvg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.a = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.uhu);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.iel);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.e = (LivePlayerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ile);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.d = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
    }

    @Override // X.InterfaceC915280Zoh
    public final void LIZIZ(final Function0<Unit> onFinish) {
        Intrinsics.checkNotNullParameter(onFinish, "onFinish");
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "scaleX", 0.9f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, "scaleY", 0.9f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this, "alpha", 0.7f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(300L);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.03kx
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                onFinish.invoke();
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation, boolean z) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationStart(animation, z);
            }
        });
        animatorSet.playTogether(objectAnimatorOfFloat3, objectAnimatorOfFloat, objectAnimatorOfFloat2);
        animatorSet.start();
    }

    @Override // X.InterfaceC915280Zoh
    public final void LIZJ(RoomCardStruct room) {
        ImageModel cover;
        ImageModel cover2;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(room, "room");
        this.g = room;
        HSImageView hSImageView = this.c;
        Room room2 = room.room;
        if (room2 != null) {
            cover = room2.getCover();
        } else {
            cover = null;
        }
        ImageLoader.LJFF(hSImageView, cover);
        HSImageView hSImageView2 = this.d;
        Room room3 = room.room;
        if (room3 != null) {
            cover2 = room3.getCover();
        } else {
            cover2 = null;
        }
        ImageLoader.LJIIIZ(hSImageView2, cover2, new LiveBlurProcessor(5, 1.0f, null));
        TextView textView = this.b;
        RoomCardStruct roomCardStruct = this.g;
        String str3 = "";
        if (roomCardStruct == null || (str = roomCardStruct.title) == null) {
            str = "";
        }
        textView.setText(str);
        TextView textView2 = this.a;
        RoomCardStruct roomCardStruct2 = this.g;
        if (roomCardStruct2 != null && (str2 = roomCardStruct2.subTitle) != null) {
            str3 = str2;
        }
        textView2.setText(str3);
    }
}
