package X;

import android.view.MotionEvent;
import android.view.Surface;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.widget.ecvideoplayer.ECVideoPlayer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ttvideoengine.utils.Error;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13wo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20216713wo extends FrameLayout implements InterfaceC20268814Cl {
    public TextView a;
    public TextView b;
    public ECVideoPlayer c;
    public TextView d;
    public TextView e;
    public TextView f;

    @Override // X.InterfaceC20268814Cl
    public final void onPlayCompleted() {
    }

    @Override // X.InterfaceC20268814Cl
    public final void onRenderStart() {
    }

    @Override // X.InterfaceC20268814Cl
    public final void onVideoSizeChanged(int i, int i2) {
    }

    public final ECVideoPlayer getEcPlayer() {
        return this.c;
    }

    public final TextView getEcVideoViewTV() {
        return this.f;
    }

    public final TextView getPlayerExecutorTV() {
        return this.a;
    }

    public final TextView getPlayerStatusTV() {
        return this.b;
    }

    public final TextView getProgressTV() {
        return this.d;
    }

    public final TextView getSurfaceTV() {
        return this.e;
    }

    @Override // X.InterfaceC20268814Cl
    public final void onBuffering() {
        TextView textView = this.b;
        if (textView != null) {
            textView.setText("PlayerStatus:Buffering");
        }
    }

    @Override // X.InterfaceC20268814Cl
    public final void onIdle() {
        TextView textView = this.b;
        if (textView != null) {
            textView.setText("PlayerStatus:Idle");
        }
    }

    @Override // X.InterfaceC20268814Cl
    public final void onPaused() {
        TextView textView = this.b;
        if (textView != null) {
            textView.setText("PlayerStatus:Paused");
        }
    }

    @Override // X.InterfaceC20268814Cl
    public final void onPlaying() {
        TextView textView = this.b;
        if (textView != null) {
            textView.setText("PlayerStatus:Playing");
        }
    }

    @Override // X.InterfaceC20268814Cl
    public final void onPreparing() {
        TextView textView = this.b;
        if (textView != null) {
            textView.setText("PlayerStatus:Preparing");
        }
    }

    @Override // X.InterfaceC20268814Cl
    public final void onRelease() {
        TextView textView = this.b;
        if (textView != null) {
            textView.setText("PlayerStatus:Release");
        }
    }

    public final void setEcPlayer(ECVideoPlayer eCVideoPlayer) {
        this.c = eCVideoPlayer;
    }

    public final void setEcVideoViewTV(TextView textView) {
        this.f = textView;
    }

    public final void setPlayerExecutorTV(TextView textView) {
        this.a = textView;
    }

    public final void setPlayerStatusTV(TextView textView) {
        this.b = textView;
    }

    public final void setProgressTV(TextView textView) {
        this.d = textView;
    }

    public final void setSurfaceTV(TextView textView) {
        this.e = textView;
    }

    public final void LIZ(Surface surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        TextView textView = this.e;
        if (textView != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("surface:");
            sb.append(surface.hashCode());
            textView.setText(StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC20268814Cl
    public final void onError(Error error) {
        Integer numValueOf;
        TextView textView = this.b;
        if (textView != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PlayerStatus:ERROR code= ");
            if (error != null) {
                numValueOf = Integer.valueOf(error.code);
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            textView.setText(StringBuilderCache.release(sb));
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.w.ecvideoplayer.PlayerDebugView", "com_bytedance_android_shopping_widget_ecvideoplayer_PlayerDebugView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setPlayer(ECVideoPlayer ecVideoPlayer) {
        Intrinsics.checkNotNullParameter(ecVideoPlayer, "ecVideoPlayer");
        TextView textView = this.b;
        if (textView != null) {
            textView.setText("PlayerStatus:None");
        }
        TextView textView2 = this.a;
        if (textView2 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PlayerExecutor:");
            sb.append(ecVideoPlayer.c.hashCode());
            textView2.setText(StringBuilderCache.release(sb));
        }
        TextView textView3 = this.f;
        if (textView3 != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ECVideoView:");
            sb2.append(getParent().hashCode());
            textView3.setText(StringBuilderCache.release(sb2));
        }
        this.c = ecVideoPlayer;
        ecVideoPlayer.LIZ(this);
    }

    @Override // X.InterfaceC20268814Cl
    public final void onProgressUpdate(int i, int i2) {
        TextView textView = this.d;
        if (textView != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Progress:");
            sb.append(i);
            sb.append('/');
            sb.append(i2);
            textView.setText(StringBuilderCache.release(sb));
        }
    }
}
