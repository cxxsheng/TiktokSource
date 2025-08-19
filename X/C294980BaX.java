package X;

import android.content.Context;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.config.LIVE_AUDIO_LIVE_WEBP;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.bytedance.android.livesdkapi.depend.model.live.audio.VoiceLiveTheme;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BaX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C294980BaX extends ConstraintLayout implements InterfaceC1443860nZF {
    public final HSImageView a;
    public final HSImageView b;
    public final ConstraintLayout.LayoutParams c;
    public boolean d;

    public final boolean getHasEffect() {
        return this.d;
    }

    public /* synthetic */ C294980BaX(Context context) {
        this(context, null, 0);
    }

    @Override // X.InterfaceC1443860nZF
    public final void LLLLLLLZIL(ImageModel imageModel) {
        if (imageModel == null) {
            this.a.setController(null);
        } else {
            ImageLoader.LJFF(this.a, imageModel);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro.v.AvatarWithAudioEffectView", "com_bytedance_android_live_broadcast_view_AvatarWithAudioEffectView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setHasEffect(boolean z) {
        this.d = z;
        if (z) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a, this.c);
            this.b.setVisibility(0);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a, new ConstraintLayout.LayoutParams(-1, -1));
            this.b.setVisibility(8);
        }
    }

    @Override // X.InterfaceC1443860nZF
    public final void LLFF(IVoiceLiveTheme iVoiceLiveTheme) {
        if (iVoiceLiveTheme == null) {
            this.b.setController(null);
            return;
        }
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        if (!iVoiceLiveTheme.isUgcImage() && VoiceLiveTheme.isImageModelValid(iVoiceLiveTheme.getEffectAvatarTalk())) {
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests(LiveImageUtils.LIZIZ(-1, iVoiceLiveTheme.getEffectAvatarTalk()));
        } else {
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(Uri.parse(LIVE_AUDIO_LIVE_WEBP.INSTANCE.getValue()));
        }
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
        this.b.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C294980BaX(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3869, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.avatar);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        HSImageView hSImageView = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.a = hSImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.bd0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        ViewGroup.LayoutParams layoutParams = hSImageView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        this.c = (ConstraintLayout.LayoutParams) layoutParams;
        this.d = true;
    }
}
