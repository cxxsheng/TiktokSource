package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.ec.host.api.player.PlayListener;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv4.video.base.BasePdVideoView;
import com.bytedance.android.ui.base.widget.round.BackgroundDrawable;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cq4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C330090Cq4 extends FrameLayout implements PlayListener {
    public final TextView a;
    public final ECDraweeView b;
    public final BasePdVideoView c;

    @Override // com.bytedance.android.ec.host.api.player.PlayListener
    public final void onCallCompleted() {
        PlayListener.DefaultImpls.onCallCompleted(this);
    }

    @Override // com.bytedance.android.ec.host.api.player.PlayListener
    public final void onBuffering(boolean z) {
        PlayListener.DefaultImpls.onBuffering(this, z);
    }

    @Override // com.bytedance.android.ec.host.api.player.PlayListener
    public final void onPlayCompleted(String str) {
        PlayListener.DefaultImpls.onPlayCompleted(this, str);
    }

    @Override // com.bytedance.android.ec.host.api.player.PlayListener
    public final void onPlayCompletedFirstTime(String str) {
        PlayListener.DefaultImpls.onPlayCompletedFirstTime(this, str);
    }

    @Override // com.bytedance.android.ec.host.api.player.PlayListener
    public final void onPlayPrepare(String str) {
        PlayListener.DefaultImpls.onPlayPrepare(this, str);
    }

    @Override // com.bytedance.android.ec.host.api.player.PlayListener
    public final void onPlayProgressChange(float f) {
        PlayListener.DefaultImpls.onPlayProgressChange(this, f);
    }

    @Override // com.bytedance.android.ec.host.api.player.PlayListener
    public final void onRenderFirstFrame(String str) {
        this.b.setVisibility(8);
    }

    @Override // com.bytedance.android.ec.host.api.player.PlayListener
    public final void onResumePlay(String str) {
        this.b.setVisibility(8);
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.com7.MoreVideoFrameLayout", "com_bytedance_android_shopping_anchorv4_components_MoreVideoFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C330090Cq4(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        int iLIZ = C357840Dtj.LIZ(2);
        setPadding(iLIZ, iLIZ, iLIZ, 0);
        BackgroundDrawable backgroundDrawable = new BackgroundDrawable(context, null, true);
        backgroundDrawable.setCornerRadius(C357840Dtj.LIZ(Float.valueOf(12.0f)));
        backgroundDrawable.setBgColor(-1056964609);
        backgroundDrawable.setStrokeColor(-1);
        backgroundDrawable.setStrokeWidth(C357840Dtj.LIZ(1));
        backgroundDrawable.invalidate();
        setBackground(backgroundDrawable);
        int iLIZ2 = C357840Dtj.LIZ(66);
        BasePdVideoView basePdVideoView = new BasePdVideoView(context, null);
        this.c = basePdVideoView;
        C337470D4s.LJI(basePdVideoView, true, 10.0f, 10.0f, 10.0f, 10.0f);
        addView(basePdVideoView, new FrameLayout.LayoutParams(iLIZ2, iLIZ2));
        ECDraweeView eCDraweeView = new ECDraweeView(context, null, 0);
        this.b = eCDraweeView;
        C337470D4s.LJI(eCDraweeView, true, 10.0f, 10.0f, 10.0f, 10.0f);
        addView(eCDraweeView, new FrameLayout.LayoutParams(iLIZ2, iLIZ2));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setGravity(17);
        ResourceHelper.Companion companion = ResourceHelper.Companion;
        textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, companion.getDrawable(context, R.drawable.__res_0x7f080442), (Drawable) null);
        textView.setTextColor(companion.getColor(context, R.color.__res_0x7f061928));
        C337470D4s.LJIIIIZZ(10, textView);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, C357840Dtj.LIZ(24));
        layoutParams.topMargin = iLIZ2;
        layoutParams.gravity = 1;
        addView(textView, layoutParams);
    }

    @Override // com.bytedance.android.ec.host.api.player.PlayListener
    public final void onPlayFailed(String str, String str2) {
        PlayListener.DefaultImpls.onPlayFailed(this, str, str2);
    }

    @Override // com.bytedance.android.ec.host.api.player.PlayListener
    public final void onRetryOnError(String str, String str2) {
        PlayListener.DefaultImpls.onRetryOnError(this, str, str2);
    }

    @Override // com.bytedance.android.ec.host.api.player.PlayListener
    public final void onPausePlay(String str, boolean z) {
        if (!z) {
            this.b.setVisibility(0);
        }
    }
}
