package X;

import android.content.Context;
import android.content.res.Configuration;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.videoshop.context.VideoContext;
import com.ss.android.videoshop.log.tracer.LogTracer;
import com.ss.android.videoshop.log.tracer.PathID;
import defpackage.v2;

/* renamed from: X.1G3i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2330271G3i extends View {
    public VideoContext a;

    public C2330271G3i(Context context) {
        super(context);
    }

    public final void setVideoContext(VideoContext videoContext) {
        this.a = videoContext;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        VideoContext videoContext = this.a;
        if (videoContext != null) {
            videoContext.onInternalConfigurationChanged(configuration);
        }
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        VideoContext videoContext = this.a;
        if (videoContext != null) {
            videoContext.onWindowFocusChanged(z);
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
                CatcherTrace.reportThrowable(e, "c.s.a.videoshop.con5.HelperView", "com_ss_android_videoshop_context_HelperView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public void setKeepScreenOn(boolean z) {
        VideoContext videoContext;
        C2330251G3g c2330251G3gLIZIZ;
        if (getKeepScreenOn() != z && (videoContext = this.a) != null && (c2330251G3gLIZIZ = C2330251G3g.LIZIZ("KeepScreenOn", PathID.KEEP_SCREEN, 6)) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append(z);
            c2330251G3gLIZIZ.LIZ("keep", StringBuilderCache.release(sb));
            LogTracer.INS.addTrace(videoContext.getPlayEntity(), c2330251G3gLIZIZ);
        }
        super.setKeepScreenOn(z);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("keep_screen_on:");
        sb2.append(String.valueOf(z));
        sb2.append(" hash:");
        sb2.append(hashCode());
        StringBuilderCache.release(sb2);
    }
}
