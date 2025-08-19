package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.Surface;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13Hn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20027213Hn extends FrameLayout implements InterfaceC20094013d1 {
    public InterfaceC20026413Hf a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;

    @Override // X.InterfaceC20094013d1
    public final void LIZ() {
        this.e = false;
        this.d = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c = false;
    }

    @Override // X.InterfaceC20094013d1
    public final void LIZIZ() {
        this.e = true;
        this.d = false;
        if (this.f) {
            LIZJ();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.c = true;
        if (this.f) {
            LIZJ();
        }
    }

    public final void LIZJ() {
        InterfaceC20026413Hf interfaceC20026413Hf;
        if (this.e && this.c) {
            if (this.b || (interfaceC20026413Hf = this.a) == null) {
                return;
            }
            this.f = false;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Surface surface = interfaceC20026413Hf.getSurface();
            Intrinsics.checkNotNullParameter(surface, "surface");
            new WeakReference(context);
            InterfaceC20026313He interfaceC20026313He = C20026613Hh.LIZ;
            if (interfaceC20026313He != null) {
                interfaceC20026313He.setSurface(surface);
            }
            InterfaceC20026313He interfaceC20026313He2 = C20026613Hh.LIZ;
            if (interfaceC20026313He2 != null) {
                interfaceC20026313He2.resumePlayer();
            }
            this.b = true;
            return;
        }
        this.f = true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20027213Hn(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        System.currentTimeMillis();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.pit.sim13.vi.SharedVideoView", "com_ss_android_ugc_aweme_commercialize_pitaya_similar_video_SharedVideoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
