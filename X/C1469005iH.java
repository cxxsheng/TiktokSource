package X;

import android.view.MotionEvent;
import android.view.TextureView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* renamed from: X.05iH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1469005iH extends TextureView {
    private final String getInstanceTag() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("textureView#");
        sb.append(hashCode());
        sb.append(" tag=null");
        return StringBuilderCache.release(sb);
    }

    @Override // android.view.TextureView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAttachedToWindow ");
        sb.append(getInstanceTag());
        C1822560xQ3.LIZLLL(xrRtcLogger, null, null, StringBuilderCache.release(sb), 1);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDetachedFromWindow ");
        sb.append(getInstanceTag());
        C1822560xQ3.LIZLLL(xrRtcLogger, null, null, StringBuilderCache.release(sb), 1);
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
                CatcherTrace.reportThrowable(e, "c.b.a.x.w.XrTextureView", "com_bytedance_android_xr_widget_XrTextureView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
