package X;

import android.view.MotionEvent;
import android.view.SurfaceView;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livesdk.chatroom.interact.LiveVideoClient$CC;
import com.bytedance.android.livesdk.config.KtvRoomGuestVideoConfig;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.avframework.livestreamv2.core.LiveCore;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.0Pn6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C659490Pn6 extends SurfaceView implements InterfaceC316240CLb, C0CDJ {
    public InterfaceC672830QKo a;
    public final AbstractC659440Pn1 b;
    public InterfaceC639450Ovs c;
    public boolean d;
    public Disposable e;
    public final Set<InterfaceC670570QBw> f;
    public C0QCN g;
    public final KtvRoomGuestVideoConfig h;

    public static void LIZ(InterfaceC639450Ovs interfaceC639450Ovs) {
        if (HeliosOptimize.shouldSkip(9200004, interfaceC639450Ovs)) {
            interfaceC639450Ovs.resume("voice room video view");
            return;
        }
        Object[] objArr = {"voice room video view"};
        if (HeliosOptimize.shouldSkip(9200004, interfaceC639450Ovs, objArr)) {
            interfaceC639450Ovs.resume("voice room video view");
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)V");
        extraInfo.setHashTokenValue(1874464737);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(9200004, "com/bytedance/android/live/pushstream/ILiveStream", "resume", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        interfaceC639450Ovs.resume("voice room video view");
    }

    @Override // X.C0C8Q
    public final void F() {
    }

    @Override // X.C0C8Q
    public final /* synthetic */ void F8(String str, String str2) {
        LiveVideoClient$CC.$default$onRadioEffectChange(this, str, str2);
    }

    @Override // X.C0C8Q
    public final /* synthetic */ void r7(String str, String str2) {
        LiveVideoClient$CC.$default$onSpeaking(this, str, str2);
    }

    @Override // X.InterfaceC316240CLb
    public InterfaceC639450Ovs getLiveStream() {
        return this.c;
    }

    @Override // X.InterfaceC316240CLb
    public LiveCore getLiveCore() {
        InterfaceC639450Ovs interfaceC639450Ovs = this.c;
        if (interfaceC639450Ovs != null) {
            return interfaceC639450Ovs.getLiveCore();
        }
        return null;
    }

    @Override // android.view.SurfaceView, android.view.View
    public final void onDetachedFromWindow() {
        this.b.LJ();
        super.onDetachedFromWindow();
    }

    @Override // X.C0CDJ
    public final void K1() {
        Disposable disposable = this.e;
        if (disposable != null && !disposable.isDisposed()) {
            this.e.dispose();
        }
        LiveEffectContext.LJIIIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZ().release(false);
        super.onDetachedFromWindow();
        Disposable disposable2 = this.e;
        if (disposable2 != null && !disposable2.isDisposed()) {
            this.e.dispose();
        }
        this.c = null;
        ((HashSet) this.f).clear();
    }

    @Override // X.C0C8Q
    public final void pause() {
        try {
            this.b.LJ();
            this.c.pause("voice chat link view release");
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.w.voi3", "pau", "java/lang/NullPointerException", ProfileManager.VERSION);
            ALogger.stacktrace(6, "VoiceRoomVideoView", e.getStackTrace());
        }
    }

    @Override // X.C0C8Q
    public final void resume() {
        try {
            this.b.LJFF();
            LIZ(this.c);
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.w.voi3", "res3", "java/lang/NullPointerException", ProfileManager.VERSION);
            ALogger.stacktrace(6, "VoiceRoomVideoView", e.getStackTrace());
        }
    }

    @Override // android.view.SurfaceView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        AbstractC659440Pn1 abstractC659440Pn1 = this.b;
        if (abstractC659440Pn1 != null) {
            abstractC659440Pn1.LJFF();
        }
        InterfaceC639450Ovs interfaceC639450Ovs = this.c;
        if (interfaceC639450Ovs != null) {
            if (!HeliosOptimize.shouldSkip(9200004, interfaceC639450Ovs)) {
                Object[] objArr = {"voice room video view"};
                if (!HeliosOptimize.shouldSkip(9200004, interfaceC639450Ovs, objArr)) {
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)V");
                    extraInfo.setHashTokenValue(-1547909182);
                    extraInfo.psm = 0;
                    if (heliosApiHook.preInvoke(9200004, "com/bytedance/android/live/pushstream/ILiveStream", "resume", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
                        return;
                    }
                }
            }
            interfaceC639450Ovs.resume("voice room video view");
        }
    }

    @Override // X.InterfaceC316240CLb
    public final void release() {
        Disposable disposable = this.e;
        if (disposable != null && !disposable.isDisposed()) {
            this.e.dispose();
        }
        LiveEffectContext.LJIIIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZ().release(false);
        this.b.LJ();
        this.b.LIZJ();
        super.onDetachedFromWindow();
        Disposable disposable2 = this.e;
        if (disposable2 != null && !disposable2.isDisposed()) {
            this.e.dispose();
        }
        this.c = null;
        ((HashSet) this.f).clear();
    }

    @Override // X.InterfaceC316240CLb
    public final Client LJLJJL(C641020OyP c641020OyP) {
        return this.c.LJLJJL(c641020OyP);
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro.w.voi3", "com_bytedance_android_live_broadcast_widget_VoiceRoomVideoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC316240CLb
    public final void LJZL(boolean z, String str) {
        InterfaceC639450Ovs interfaceC639450Ovs = this.c;
        if (!HeliosOptimize.shouldSkip(9200014, interfaceC639450Ovs)) {
            Object[] objArr = {Boolean.valueOf(z), str};
            if (!HeliosOptimize.shouldSkip(9200014, interfaceC639450Ovs, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(ZLjava/lang/String;)V");
                extraInfo.setHashTokenValue(872035093);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(9200014, "com/bytedance/android/live/pushstream/ILiveStream", "setAudioMute", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        interfaceC639450Ovs.LJZL(z, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C659490Pn6(android.content.Context r10, java.lang.String r11) {
        /*
            Method dump skipped, instructions count: 320
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C659490Pn6.<init>(android.content.Context, java.lang.String):void");
    }
}
