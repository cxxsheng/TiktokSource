package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.TextureView;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ATM, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1ATM extends FrameLayout {
    public final C1ATN a;
    public TextureView b;

    public final TextureView getTextureView() {
        return this.b;
    }

    public final void setTextureView(TextureView textureView) {
        this.b = textureView;
    }

    public final void setDisplayMode(int i) {
        C1ATN c1atn = this.a;
        c1atn.LIZJ = i;
        c1atn.LIZ();
    }

    public final void setSurfaceTextureListener(TextureView.SurfaceTextureListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        TextureView textureView = this.b;
        if (textureView != null) {
            textureView.setSurfaceTextureListener(listener);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1ATM(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        C1ATN c1atn = new C1ATN();
        this.a = c1atn;
        TextureView textureView = new TextureView(context);
        this.b = textureView;
        addView(textureView, 0, new FrameLayout.LayoutParams(-1, -1, 17));
        c1atn.LIZLLL = this;
        c1atn.LIZ();
        c1atn.LJ = this.b;
        c1atn.LIZ();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.pla9.w.vi.VideoView", "com_ss_android_ugc_aweme_dsp_playpage_widget_video_VideoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.a.LIZ();
    }
}
