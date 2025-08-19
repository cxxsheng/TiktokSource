package X;

import android.content.Context;
import android.opengl.GLSurfaceView;
import android.view.MotionEvent;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.pushstream.IPushStreamService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livesdk.chatroom.interact.LiveVideoClient$CC;
import com.bytedance.android.livesdk.config.LINK_AUDIO_CONFIG;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.avframework.livestreamv2.core.LiveCore;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Map;
import javax.microedition.khronos.egl.EGLContext;

/* renamed from: X.0Pjx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C657540Pjx extends GLSurfaceView implements InterfaceC314190CDe, InterfaceC316240CLb, C0C8Q, InterfaceC657090PjE, InterfaceC637850OtI {
    public static final int e = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070c27);
    public static final int f = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070c26);
    public AsyncContext _async_context;
    public final InterfaceC639450Ovs a;
    public final C657110PjG b;
    public HandlerThreadC658950PmE c;
    public EGLContext d;

    public static void LIZJ(InterfaceC639450Ovs interfaceC639450Ovs) {
        if (HeliosOptimize.shouldSkip(9200012, interfaceC639450Ovs)) {
            interfaceC639450Ovs.LJJJJL("voice chat link view");
            return;
        }
        Object[] objArr = {"voice chat link view"};
        if (HeliosOptimize.shouldSkip(9200012, interfaceC639450Ovs, objArr)) {
            interfaceC639450Ovs.LJJJJL("voice chat link view");
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)V");
        extraInfo.setHashTokenValue(-2017939070);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(9200012, "com/bytedance/android/live/pushstream/ILiveStream", "startAudioCapture", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        interfaceC639450Ovs.LJJJJL("voice chat link view");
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
        return this.a;
    }

    @Override // X.InterfaceC316240CLb
    public LiveCore getLiveCore() {
        return this.a.getLiveCore();
    }

    @Override // X.C0C8Q, X.InterfaceC316240CLb
    public final void release() {
        HandlerThreadC658950PmE handlerThreadC658950PmE = this.c;
        if (handlerThreadC658950PmE != null) {
            handlerThreadC658950PmE.quitSafely();
        }
    }

    @Override // X.C0C8Q
    public final void pause() {
        onPause();
        this.a.pause("voice chat link view");
    }

    @Override // X.C0C8Q
    public final void F() {
        HandlerThreadC658950PmE handlerThreadC658950PmE = this.c;
        if (handlerThreadC658950PmE != null && handlerThreadC658950PmE.f1973m != null) {
            handlerThreadC658950PmE.LJFF(null, null);
            handlerThreadC658950PmE.f1973m.sendEmptyMessage(234);
        }
    }

    @Override // X.InterfaceC657090PjE
    public final void LIZ() {
        C657560Pjz c657560Pjz = new C657560Pjz();
        ImageModel avatarThumb = ((IUserService) ServiceManager.getService(IUserService.class)).user().getCurrentUser().getAvatarThumb();
        if (avatarThumb != null && avatarThumb.getUrls() != null && avatarThumb.getUrls().size() > 0) {
            c657560Pjz.LIZ = avatarThumb.getUrls().get(0);
        }
        c657560Pjz.LIZJ = getHeight();
        c657560Pjz.LIZIZ = getWidth();
        HandlerThreadC658950PmE handlerThreadC658950PmE = new HandlerThreadC658950PmE(getLiveCore(), c657560Pjz);
        this.c = handlerThreadC658950PmE;
        ThreadMethodProxy.start(handlerThreadC658950PmE);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x004b  */
    @Override // android.opengl.GLSurfaceView, android.view.SurfaceView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDetachedFromWindow() {
        /*
            r10 = this;
            X.0Ovs r6 = r10.a
            r2 = 9200010(0x8c618a, float:1.289196E-38)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6)
            if (r0 != 0) goto L4b
            r1 = 0
            java.lang.Object[] r7 = new java.lang.Object[r1]
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6, r7)
            if (r0 != 0) goto L4b
            com.bytedance.helios.statichook.api.HeliosApiHook r2 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r2.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r9 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "()V"
            r9.<init>(r1, r0)
            r0 = 1066586581(0x3f92d1d5, float:1.1470286)
            r9.setHashTokenValue(r0)
            r9.psm = r1
            r3 = 9200010(0x8c618a, float:1.289196E-38)
            java.lang.String r4 = "com/bytedance/android/live/pushstream/ILiveStream"
            java.lang.String r5 = "stopVideoCapture"
            java.lang.String r8 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r2.preInvoke(r3, r4, r5, r6, r7, r8, r9)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto L4b
        L3b:
            X.0Ovs r1 = r10.a
            java.lang.String r0 = "voice chat link view release"
            r1.pause(r0)
            X.0Ovs r0 = r10.a
            r0.release()
            super.onDetachedFromWindow()
            return
        L4b:
            r6.stopVideoCapture()
            goto L3b
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C657540Pjx.onDetachedFromWindow():void");
    }

    @Override // X.C0C8Q
    public final void resume() {
        onResume();
        InterfaceC639450Ovs interfaceC639450Ovs = this.a;
        if (!HeliosOptimize.shouldSkip(9200004, interfaceC639450Ovs)) {
            Object[] objArr = {"voice chat link view"};
            if (!HeliosOptimize.shouldSkip(9200004, interfaceC639450Ovs, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)V");
                extraInfo.setHashTokenValue(2137632887);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(9200004, "com/bytedance/android/live/pushstream/ILiveStream", "resume", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        interfaceC639450Ovs.resume("voice chat link view");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x007b  */
    @Override // android.opengl.GLSurfaceView, android.view.SurfaceView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onAttachedToWindow() {
        /*
            r12 = this;
            super.onAttachedToWindow()
            X.0Ovs r8 = r12.a
            r4 = 9200004(0x8c6184, float:1.2891951E-38)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r8)
            r2 = -1284741032(0xffffffffb36c6858, float:-5.5042932E-8)
            r1 = 0
            java.lang.String r3 = "voice chat link view"
            if (r0 != 0) goto L7b
            r0 = 1
            java.lang.Object[] r9 = new java.lang.Object[r0]
            r9[r1] = r3
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r8, r9)
            if (r0 != 0) goto L7b
            com.bytedance.helios.statichook.api.HeliosApiHook r4 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r4.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r11 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Ljava/lang/String;)V"
            r11.<init>(r1, r0)
            r11.setHashTokenValue(r2)
            r11.psm = r1
            r5 = 9200004(0x8c6184, float:1.2891951E-38)
            java.lang.String r6 = "com/bytedance/android/live/pushstream/ILiveStream"
            java.lang.String r7 = "resume"
            java.lang.String r10 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r4.preInvoke(r5, r6, r7, r8, r9, r10, r11)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto L7b
        L43:
            X.0Ovs r7 = r12.a
            r3 = 9200009(0x8c6189, float:1.2891958E-38)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7)
            if (r0 != 0) goto L7f
            java.lang.Object[] r8 = new java.lang.Object[r1]
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7, r8)
            if (r0 != 0) goto L7f
            com.bytedance.helios.statichook.api.HeliosApiHook r3 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r3.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r10 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "()V"
            r10.<init>(r1, r0)
            r10.setHashTokenValue(r2)
            r10.psm = r1
            r4 = 9200009(0x8c6189, float:1.2891958E-38)
            java.lang.String r5 = "com/bytedance/android/live/pushstream/ILiveStream"
            java.lang.String r6 = "startVideoCapture"
            java.lang.String r9 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r3.preInvoke(r4, r5, r6, r7, r8, r9, r10)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto L7f
            return
        L7b:
            r8.resume(r3)
            goto L43
        L7f:
            r7.startVideoCapture()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C657540Pjx.onAttachedToWindow():void");
    }

    @Override // X.InterfaceC316240CLb
    public final Client LJLJJL(C641020OyP c641020OyP) {
        return this.a.LJLJJL(c641020OyP);
    }

    @Override // X.InterfaceC314190CDe
    public void setOutputFormat(int i) {
        C657110PjG c657110PjG = this.b;
        c657110PjG.getClass();
        if (i != 36197 && i != 3553) {
            throw new RuntimeException("format is not support");
        }
        c657110PjG.o = i;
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
                CatcherTrace.reportThrowable(e2, "c.b.a.l.bro.w.lin38", "com_bytedance_android_live_broadcast_widget_LinkInRoomAudioView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C657540Pjx(Context context) {
        super(context, null);
        C626870Oba c626870Oba = null;
        String strValueOf = String.valueOf(4);
        C657110PjG c657110PjG = new C657110PjG(this);
        this.b = c657110PjG;
        c657110PjG.l = this;
        synchronized (c657110PjG) {
            if (c657110PjG.n == null) {
                c657110PjG.n = new ArrayList();
            }
            ((ArrayList) c657110PjG.n).add(this);
        }
        Map<String, ? extends String> value = LINK_AUDIO_CONFIG.INSTANCE.getValue();
        if (value != null) {
            try {
                if (value.containsKey(strValueOf)) {
                    c626870Oba = new C626870Oba(value.get(strValueOf));
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.l.bro.w.lin38", "<i", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("LinkInRoomAudioView", e2);
            }
        }
        C630620Ohd c630620Ohd = new C630620Ohd(getContext());
        c630620Ohd.LJIL = C1621630sBy.LJJIII(R.string.__res_0x7f11b062);
        c630620Ohd.LJJIIZ = new C1449060nhd();
        c630620Ohd.LJIJJ = new C657550Pjy();
        c630620Ohd.LJJIIZI = new C657570Pk0();
        int i = e;
        int i2 = f;
        c630620Ohd.LJJIJL = i;
        c630620Ohd.LJJIJLIJ = i2;
        c630620Ohd.LJIIIZ = i2;
        c630620Ohd.LJIIIIZZ = i;
        c630620Ohd.LJIJ = 4;
        c630620Ohd.LJIJI = 5;
        c630620Ohd.LJIILJJIL = -1L;
        if (c626870Oba != null && c626870Oba.LIZ >= 0) {
            c630620Ohd.LJJJIL = c626870Oba;
        }
        InterfaceC639450Ovs interfaceC639450OvsCreateLiveStreamWithConfig = ((IPushStreamService) ServiceManager.getService(IPushStreamService.class)).createLiveStreamWithConfig(c630620Ohd.LIZ());
        this.a = interfaceC639450OvsCreateLiveStreamWithConfig;
        if (c626870Oba != null && c626870Oba.LIZ == 1) {
            LIZJ(interfaceC639450OvsCreateLiveStreamWithConfig);
        } else {
            if (!C631070OiM.LIZ.getValue().booleanValue()) {
                return;
            }
            LIZJ(interfaceC639450OvsCreateLiveStreamWithConfig);
        }
    }

    @Override // X.InterfaceC316240CLb
    public final void LJZL(boolean z, String str) {
        InterfaceC639450Ovs interfaceC639450Ovs = this.a;
        if (!HeliosOptimize.shouldSkip(9200014, interfaceC639450Ovs)) {
            Object[] objArr = {Boolean.valueOf(z), str};
            if (!HeliosOptimize.shouldSkip(9200014, interfaceC639450Ovs, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(ZLjava/lang/String;)V");
                extraInfo.setHashTokenValue(1135203243);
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
        EGLContext eGLContext2 = this.d;
        if (eGLContext2 != null) {
            eGLContext2.equals(eGLContext);
        }
        this.d = eGLContext;
        this.a.D(i, i3, i4, j);
    }
}
