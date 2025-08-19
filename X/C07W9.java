package X;

import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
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

/* renamed from: X.07W9, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07W9 extends ConstraintLayout implements C07TW {
    public final TextView a;
    public final TextView b;
    public final View c;
    public final View d;
    public final BlurImageView e;

    @Override // X.C07TW
    public final boolean isShowing() {
        if (getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final String getLogTag() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PaidReplayLogTag ReplaySearchBlockView");
        sb.append(hashCode());
        return StringBuilderCache.release(sb);
    }

    @Override // X.C07TW
    public final void hide() {
        ALogger.i(getLogTag(), "hiding view");
        BlurImageView blurImageView = this.e;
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

    public /* synthetic */ C07W9(Context context) {
        this(context, null, 0);
    }

    @Override // X.C07TW
    public final void LJLJLLL(FrameLayout container) {
        Intrinsics.checkNotNullParameter(container, "container");
        ALogger.i(getLogTag(), "add view to container");
        ViewGroup viewGroupLJFF = UtilityKotlinExtentionsKt.LJFF(this);
        if (viewGroupLJFF != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroupLJFF, this);
        }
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rep2.pai3.ReplaySearchBlockView", "com_bytedance_android_livesdk_chatroom_replay_paid_ReplaySearchBlockView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C07TW
    public final void l0(final int i, final Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        BlurImageView blurImageView = this.e;
        if (blurImageView != null) {
            TimonTransmit.android_view_View_post(blurImageView, new Runnable() { // from class: X.07WC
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
                    BlurImageView blurImageView3 = this.a.e;
                    if (blurImageView3 != null && blurImageView3.getWidth() > 0 && (blurImageView2 = this.a.e) != null && blurImageView2.getHeight() > 0) {
                        BlurImageView blurImageView4 = this.a.e;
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
                    BlurImageView blurImageView5 = this.a.e;
                    if (blurImageView5 != null) {
                        blurImageView5.requestLayout();
                    }
                    this.a.l0(i2 - 1, bitmap);
                }
            });
        }
    }

    @Override // X.C07TW
    public final void LLIIIL(Function0<Unit> onShowAction, Function0<Unit> onClickAction) {
        Intrinsics.checkNotNullParameter(onShowAction, "onShowAction");
        Intrinsics.checkNotNullParameter(onClickAction, "onClickAction");
        ALogger.i(getLogTag(), "showing block view");
        UtilityKotlinExtentionsKt.LJIIIZ(this);
        TextView textView = this.b;
        if (textView != null) {
            UtilityKotlinExtentionsKt.LJIIIZ(textView);
        }
        TextView textView2 = this.a;
        if (textView2 != null) {
            textView2.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11ad8d));
        }
        View view = this.c;
        if (view != null) {
            UtilityKotlinExtentionsKt.LJIIIZ(view);
        }
        View view2 = this.d;
        if (view2 != null) {
            UtilityKotlinExtentionsKt.LJII(view2);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS16S0200000_2(this, onClickAction, 109));
        onShowAction.invoke();
    }

    @Override // X.C07TW
    public final void LLIIL(Function0<Unit> onShowAction, Function0<Unit> onClickAction) {
        Intrinsics.checkNotNullParameter(onShowAction, "onShowAction");
        Intrinsics.checkNotNullParameter(onClickAction, "onClickAction");
        ALogger.i(getLogTag(), "showing delivery view");
        UtilityKotlinExtentionsKt.LJIIIZ(this);
        TextView textView = this.b;
        if (textView != null) {
            UtilityKotlinExtentionsKt.LJII(textView);
        }
        TextView textView2 = this.a;
        if (textView2 != null) {
            textView2.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11adab));
        }
        View view = this.c;
        if (view != null) {
            UtilityKotlinExtentionsKt.LJII(view);
        }
        View view2 = this.d;
        if (view2 != null) {
            UtilityKotlinExtentionsKt.LJIIIZ(view2);
        }
        View view3 = this.d;
        if (view3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS16S0200000_2(this, onClickAction, 110));
        }
        onShowAction.invoke();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C07W9(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        View.inflate(context, R.layout.__res_0x7f0d40f7, this);
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.v08);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.v0__res_0x7f0a9017);
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.v0g);
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fvr);
        this.e = (BlurImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.v0d);
        UtilityKotlinExtentionsKt.LJII(this);
    }
}
