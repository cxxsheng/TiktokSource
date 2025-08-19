package X;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Gb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1365805Gb extends FrameLayout {
    public LivePlayerView a;

    public final LivePlayerView getPlayerView$livehybrid_impl_release() {
        return this.a;
    }

    public final void setPlayerView$livehybrid_impl_release(LivePlayerView livePlayerView) {
        this.a = livePlayerView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1365805Gb(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.ly.ui.LivePlayerContainer", "com_bytedance_android_live_lynx_ui_LivePlayerContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
