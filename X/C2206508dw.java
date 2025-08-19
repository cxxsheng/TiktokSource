package X;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08dw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2206508dw extends FrameLayout {
    public static final /* synthetic */ int e = 0;
    public final RemoteImageView a;
    public final RemoteImageView b;
    public int c;
    public float d;

    public final float getCurrentAlpha() {
        return this.d;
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
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.l.ui.LiveBlurAnimView", "com_ss_android_ugc_aweme_live_ui_LiveBlurAnimView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2206508dw(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = 15;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        RemoteImageView remoteImageView = new RemoteImageView(context2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(remoteImageView, layoutParams);
        remoteImageView.setVisibility(0);
        remoteImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        this.a = remoteImageView;
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams2.gravity = 17;
        RemoteImageView remoteImageView2 = new RemoteImageView(context3);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(remoteImageView2, layoutParams2);
        remoteImageView2.setVisibility(0);
        remoteImageView2.setScaleType(ImageView.ScaleType.CENTER_CROP);
        this.b = remoteImageView2;
        addView(remoteImageView);
        addView(remoteImageView2);
    }
}
