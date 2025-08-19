package X;

import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.view.BlurImageView;
import com.bytedance.android.livesdk.chatroom.vs_base.util.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.07W7, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07W7 extends ConstraintLayout implements C07TW {
    public final boolean a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final BlurImageView f;

    public final boolean getAdaptLargeFont() {
        return this.a;
    }

    @Override // X.C07TW
    public final boolean isShowing() {
        if (getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final String getLogTag() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PaidReplayLogTag ReplayLVideoTheaterBlockView");
        sb.append(hashCode());
        return StringBuilderCache.release(sb);
    }

    @Override // X.C07TW
    public final void hide() {
        ALogger.i(getLogTag(), "hiding view");
        BlurImageView blurImageView = this.f;
        if (blurImageView != null) {
            blurImageView.setBackground((Drawable) null);
        }
        UtilityKotlinExtentionsKt.LJII(this);
    }

    @Override // X.C07TW
    public final void release() {
        ALogger.i(getLogTag(), "remove from container");
        ViewGroup viewGroupLJFF = UtilityKotlinExtentionsKt.LJFF(this);
        if (viewGroupLJFF != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroupLJFF, this);
        }
    }

    public final void D1() {
        if (!this.a) {
            return;
        }
        TextView textView = this.b;
        if (textView != null) {
            textView.setTextSize(2, 15.0f);
        }
        TextView textView2 = this.c;
        if (textView2 != null) {
            textView2.setTextSize(2, 12.0f);
        }
        TextView textView3 = this.e;
        if (textView3 != null) {
            textView3.setTextSize(2, 16.0f);
        }
        TextView textView4 = this.d;
        if (textView4 != null) {
            textView4.setTextSize(2, 14.0f);
        }
    }

    @Override // X.C07TW
    public final void LJLJLLL(FrameLayout container) {
        Intrinsics.checkNotNullParameter(container, "container");
        ALogger.i(getLogTag(), "add view to container");
        ViewGroup viewGroupLJFF = UtilityKotlinExtentionsKt.LJFF(this);
        if (viewGroupLJFF != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroupLJFF, this);
        }
        D1();
        container.addView(this);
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rep2.pai3.ReplayLVideoTheaterBlockView", "com_bytedance_android_livesdk_chatroom_replay_paid_ReplayLVideoTheaterBlockView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C07TW
    public final void l0(final int i, final Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        BlurImageView blurImageView = this.f;
        if (blurImageView != null) {
            TimonTransmit.android_view_View_post(blurImageView, new Runnable() { // from class: X.07WA
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    BlurImageView blurImageView2;
                    String logTag = this.a.getLogTag();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("blur size: width ");
                    sb.append(this.a.getWidth());
                    sb.append(", height ");
                    sb.append(this.a.getHeight());
                    ALogger.i(logTag, StringBuilderCache.release(sb));
                    BlurImageView blurImageView3 = this.a.f;
                    if (blurImageView3 != null && blurImageView3.getWidth() > 0 && (blurImageView2 = this.a.f) != null && blurImageView2.getHeight() > 0) {
                        BlurImageView blurImageView4 = this.a.f;
                        if (blurImageView4 != null) {
                            blurImageView4.setBackground(bitmap);
                            return;
                        }
                        return;
                    }
                    int i2 = i;
                    if (i2 > 3) {
                        i2 = 3;
                    } else if (i2 <= 0) {
                        return;
                    }
                    BlurImageView blurImageView5 = this.a.f;
                    if (blurImageView5 != null) {
                        blurImageView5.requestLayout();
                    }
                    this.a.l0(i2 - 1, bitmap);
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C07W7(Context context, boolean z) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = z;
        View.inflate(context, R.layout.__res_0x7f0d40e9, this);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.v08);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.v0__res_0x7f0a9017);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.v0g);
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fvr);
        this.f = (BlurImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.v0d);
        UtilityKotlinExtentionsKt.LJII(this);
        D1();
    }

    @Override // X.C07TW
    public final void LLIIIL(Function0<Unit> onShowAction, Function0<Unit> onClickAction) {
        Intrinsics.checkNotNullParameter(onShowAction, "onShowAction");
        Intrinsics.checkNotNullParameter(onClickAction, "onClickAction");
        ALogger.i(getLogTag(), "showing block view");
        UtilityKotlinExtentionsKt.LJIIIZ(this);
        TextView textView = this.c;
        if (textView != null) {
            UtilityKotlinExtentionsKt.LJIIIZ(textView);
        }
        TextView textView2 = this.b;
        if (textView2 != null) {
            textView2.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11ad8d));
        }
        TextView textView3 = this.d;
        if (textView3 != null) {
            UtilityKotlinExtentionsKt.LJIIIZ(textView3);
        }
        TextView textView4 = this.e;
        if (textView4 != null) {
            UtilityKotlinExtentionsKt.LJII(textView4);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS16S0200000_2(this, onClickAction, 105));
        onShowAction.invoke();
    }

    @Override // X.C07TW
    public final void LLIIL(Function0<Unit> onShowAction, Function0<Unit> onClickAction) {
        Intrinsics.checkNotNullParameter(onShowAction, "onShowAction");
        Intrinsics.checkNotNullParameter(onClickAction, "onClickAction");
        ALogger.i(getLogTag(), "showing delivery view");
        UtilityKotlinExtentionsKt.LJIIIZ(this);
        TextView textView = this.c;
        if (textView != null) {
            UtilityKotlinExtentionsKt.LJII(textView);
        }
        TextView textView2 = this.b;
        if (textView2 != null) {
            textView2.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11adab));
        }
        TextView textView3 = this.d;
        if (textView3 != null) {
            UtilityKotlinExtentionsKt.LJII(textView3);
        }
        TextView textView4 = this.e;
        if (textView4 != null) {
            UtilityKotlinExtentionsKt.LJIIIZ(textView4);
        }
        TextView textView5 = this.e;
        if (textView5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView5, new ACListenerS16S0200000_2(this, onClickAction, 106));
        }
        onShowAction.invoke();
    }
}
