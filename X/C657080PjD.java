package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livesdk.chatroom.interact.LiveVideoClient$CC;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.avframework.livestreamv2.core.LiveCore;
import defpackage.v2;
import javax.microedition.khronos.egl.EGLContext;

/* renamed from: X.0PjD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C657080PjD extends View implements InterfaceC316240CLb, InterfaceC314190CDe, C0C8Q, InterfaceC657090PjE, InterfaceC637850OtI {
    public final InterfaceC639450Ovs a;
    public EGLContext b;

    @Override // X.C0C8Q
    public final void F() {
    }

    @Override // X.C0C8Q
    public final /* synthetic */ void F8(String str, String str2) {
        LiveVideoClient$CC.$default$onRadioEffectChange(this, str, str2);
    }

    @Override // X.InterfaceC657090PjE
    public final void LIZ() {
    }

    @Override // X.C0C8Q
    public final void pause() {
    }

    @Override // X.C0C8Q
    public final /* synthetic */ void r7(String str, String str2) {
        LiveVideoClient$CC.$default$onSpeaking(this, str, str2);
    }

    @Override // X.InterfaceC316240CLb
    public final void release() {
    }

    @Override // X.C0C8Q
    public final void resume() {
    }

    @Override // X.InterfaceC314190CDe
    public void setOutputFormat(int i) {
    }

    @Override // X.InterfaceC316240CLb
    public InterfaceC639450Ovs getLiveStream() {
        return this.a;
    }

    @Override // X.InterfaceC316240CLb
    public LiveCore getLiveCore() {
        return this.a.getLiveCore();
    }

    @Override // X.InterfaceC316240CLb
    public final Client LJLJJL(C641020OyP c641020OyP) {
        return this.a.LJLJJL(c641020OyP);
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro.w.LinkInRoomRadioView", "com_bytedance_android_live_broadcast_widget_LinkInRoomRadioView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public C657080PjD(Context context, InterfaceC639450Ovs interfaceC639450Ovs) {
        super(context, null);
        this.a = interfaceC639450Ovs;
    }

    @Override // X.InterfaceC316240CLb
    public final void LJZL(boolean z, String str) {
        InterfaceC639450Ovs interfaceC639450Ovs = this.a;
        if (!HeliosOptimize.shouldSkip(9200014, interfaceC639450Ovs)) {
            Object[] objArr = {Boolean.valueOf(z), str};
            if (!HeliosOptimize.shouldSkip(9200014, interfaceC639450Ovs, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(ZLjava/lang/String;)V");
                extraInfo.setHashTokenValue(-23219888);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(9200014, "com/bytedance/android/live/pushstream/ILiveStream", "setAudioMute", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        interfaceC639450Ovs.LJZL(z, str);
    }

    @Override // X.InterfaceC637850OtI
    public final void LIZIZ(int i, int i2, int i3, int i4, long j, EGLContext eGLContext) {
        if (this.a == null) {
            return;
        }
        EGLContext eGLContext2 = this.b;
        if (eGLContext2 != null) {
            eGLContext2.equals(eGLContext);
        }
        this.b = eGLContext;
        this.a.D(i, i3, i4, j);
    }
}
