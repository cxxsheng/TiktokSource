package X;

import android.content.Context;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.base.LLog;
import defpackage.v2;

/* renamed from: X.1Gsx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2350521Gsx extends C2350491Gsu implements InterfaceC2350631Gt8 {
    public volatile boolean g;

    @Override // X.InterfaceC2350631Gt8
    public final void LIZ() {
    }

    @Override // X.InterfaceC2350631Gt8
    public final void onVideoPlay() {
    }

    @Override // X.InterfaceC2350631Gt8
    public final void onVideoSizeChanged(int i, int i2) {
    }

    @Override // X.InterfaceC2350631Gt8
    public final void onSeek() {
        InterfaceC2350661GtB interfaceC2350661GtB = this.e;
        if (interfaceC2350661GtB != null) {
            interfaceC2350661GtB.onSeek();
        }
    }

    public final void LJFF() {
        if (!LIZIZ()) {
            return;
        }
        C2350571Gt2 c2350571Gt2 = this.b;
        if (!c2350571Gt2.f4927m) {
            return;
        }
        if (c2350571Gt2.LIZLLL() && !this.b.q) {
            return;
        }
        C2350571Gt2 c2350571Gt22 = this.b;
        if (!c2350571Gt22.l) {
            c2350571Gt22.LJI(true);
        }
        if (c2350571Gt22.a == null) {
            LLog.i("VideoController", "VideoEngine not initialized");
        } else {
            c2350571Gt22.a.play();
        }
        if (!this.g) {
            this.g = true;
        }
    }

    public C2350521Gsx(Context context) {
        super(context);
    }

    @Override // X.C2350491Gsu, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.ly.med.v.AudioMediaView", "com_bytedance_lynx_media_view_AudioMediaView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C2350491Gsu
    public final void LJ(C2350551Gt0 c2350551Gt0, InterfaceC2350621Gt7 interfaceC2350621Gt7) {
        super.LJ(c2350551Gt0, interfaceC2350621Gt7);
        C2350571Gt2 c2350571Gt2 = this.b;
        if (c2350571Gt2 != null) {
            c2350571Gt2.j = this;
        }
    }
}
