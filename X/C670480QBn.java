package X;

import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.SurfaceView;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService;
import com.bytedance.android.live.broadcast.link.effect.LinkEffectHelper;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.effect.api.ILiveEffectComposerManager;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.interact.LiveVideoClient$CC;
import com.bytedance.android.livesdk.config.LIVE_ANONYMOUS_PAID_LINK_MIC;
import com.bytedance.android.livesdk.config.link.VideoCameraABUtils;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.avframework.livestreamv2.core.LiveCore;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: X.0QBn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C670480QBn extends SurfaceView implements C0C8Q, InterfaceC313390CAc, InterfaceC2381661I4z {
    public int a;
    public final AbstractC659440Pn1 b;
    public final InterfaceC639450Ovs c;
    public boolean d;
    public Disposable e;
    public boolean f;
    public final C670500QBp g;
    public final Set<InterfaceC670570QBw> h;
    public C0QCN i;
    public boolean j;
    public boolean k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public long f2011m;
    public final C0PL2 n;
    public HandlerThreadC658950PmE o;
    public final C657560Pjz p;
    public C2381611I4u q;
    public C1439710nSY r;
    public long s;

    /* renamed from: t, reason: collision with root package name */
    public String f2012t;

    public static void LIZ(InterfaceC639450Ovs interfaceC639450Ovs, int i) {
        if (HeliosOptimize.shouldSkip(9200011, interfaceC639450Ovs)) {
            interfaceC639450Ovs.switchVideoCapture(i);
            return;
        }
        Object[] objArr = {Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(9200011, interfaceC639450Ovs, objArr)) {
            interfaceC639450Ovs.switchVideoCapture(i);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(I)V");
        extraInfo.setHashTokenValue(-1173848718);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(9200011, "com/bytedance/android/live/pushstream/ILiveStream", "switchVideoCapture", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        interfaceC639450Ovs.switchVideoCapture(i);
    }

    public static void LIZIZ(InterfaceC639450Ovs interfaceC639450Ovs) {
        if (HeliosOptimize.shouldSkip(9200012, interfaceC639450Ovs)) {
            interfaceC639450Ovs.LJJJJL("video talk link view");
            return;
        }
        Object[] objArr = {"video talk link view"};
        if (HeliosOptimize.shouldSkip(9200012, interfaceC639450Ovs, objArr)) {
            interfaceC639450Ovs.LJJJJL("video talk link view");
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)V");
        extraInfo.setHashTokenValue(-1502034857);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(9200012, "com/bytedance/android/live/pushstream/ILiveStream", "startAudioCapture", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        interfaceC639450Ovs.LJJJJL("video talk link view");
    }

    @Override // X.C0C8Q
    public final /* synthetic */ void F8(String str, String str2) {
        LiveVideoClient$CC.$default$onRadioEffectChange(this, str, str2);
    }

    @Override // X.InterfaceC313390CAc
    public final void Qf() {
        this.k = false;
    }

    @Override // X.InterfaceC313390CAc
    public final void U0() {
        this.f = false;
    }

    @Override // X.InterfaceC313390CAc
    public SurfaceView getSurfaceView() {
        return this;
    }

    @Override // X.InterfaceC2381661I4z
    public final void q4() {
    }

    @Override // X.C0C8Q
    public final /* synthetic */ void r7(String str, String str2) {
        LiveVideoClient$CC.$default$onSpeaking(this, str, str2);
    }

    @Override // X.InterfaceC313390CAc
    public final boolean LJJJLL() {
        return this.k;
    }

    @Override // X.InterfaceC313390CAc
    public final boolean U4() {
        return this.j;
    }

    @Override // X.InterfaceC2381661I4z
    public InterfaceC639450Ovs getILiveStream() {
        return this.c;
    }

    @Override // X.InterfaceC313390CAc, X.InterfaceC316240CLb
    public InterfaceC639450Ovs getLiveStream() {
        return this.c;
    }

    @Override // X.InterfaceC313390CAc
    public int getVideoCapture() {
        return this.a;
    }

    @Override // X.InterfaceC313390CAc
    public final boolean xe() {
        return this.f;
    }

    @Override // X.InterfaceC313390CAc
    public final void LLIFFJFJJ() {
        C670500QBp c670500QBp = this.g;
        if (c670500QBp != null) {
            c670500QBp.LIZ();
        }
    }

    @Override // X.InterfaceC316240CLb
    public LiveCore getLiveCore() {
        return this.c.getLiveCore();
    }

    @Override // X.C0C8Q
    public final void F() {
        HandlerThreadC658950PmE handlerThreadC658950PmE = this.o;
        if (handlerThreadC658950PmE != null && handlerThreadC658950PmE.f1973m != null) {
            handlerThreadC658950PmE.LJFF(null, null);
            handlerThreadC658950PmE.f1973m.sendEmptyMessage(234);
        }
    }

    @Override // X.InterfaceC2381661I4z
    public final void LJJJZ() {
        InterfaceC670560QBv interfaceC670560QBv = (InterfaceC670560QBv) ((IMiddlewareBroadcastService) ServiceManager.getService(IBroadcastService.class)).linkEffectHelper();
        if (interfaceC670560QBv != null) {
            interfaceC670560QBv.LIZJ().LIZ().LJJJZ();
        }
    }

    @Override // X.C0C8Q
    public final void pause() {
        AbstractC659440Pn1 abstractC659440Pn1 = this.b;
        if (abstractC659440Pn1 != null) {
            abstractC659440Pn1.LJ();
        }
        InterfaceC639450Ovs interfaceC639450Ovs = this.c;
        if (interfaceC639450Ovs != null) {
            interfaceC639450Ovs.pause("video talk link view");
        }
    }

    public final boolean LIZJ() {
        if (((ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)).getPkServiceExternal() != null && ((ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)).getPkServiceExternal().LJFF() == 1) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC313390CAc
    public final void U() {
        C670500QBp c670500QBp = this.g;
        if (c670500QBp != null) {
            ILiveEffectComposerManager iLiveEffectComposerManagerLIZ = c670500QBp.LIZ.LIZ();
            Iterator it = ((ArrayList) c670500QBp.LIZIZ).iterator();
            while (it.hasNext()) {
                C670530QBs c670530QBs = (C670530QBs) it.next();
                iLiveEffectComposerManagerLIZ.LLLZIL(C1431860nFt.LJIIIIZZ, c670530QBs.LIZ, c670530QBs.LIZIZ, c670530QBs.LIZJ, ILiveEffectComposerManager.EffectInstanceType.DEFAULT, null);
            }
        }
    }

    @Override // X.InterfaceC313390CAc
    public long getCameraDuration() {
        if (this.k && this.f2011m > 0) {
            this.l = (this.l + System.currentTimeMillis()) - this.f2011m;
            this.f2011m = System.currentTimeMillis();
        }
        return this.l;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x007a  */
    @Override // X.InterfaceC313390CAc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void W3() {
        /*
            r11 = this;
            X.0Ovs r7 = r11.c
            if (r7 == 0) goto L69
            r3 = 9200011(0x8c618b, float:1.2891961E-38)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7)
            r2 = 5
            if (r0 != 0) goto L7a
            r0 = 1
            java.lang.Object[] r8 = new java.lang.Object[r0]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            r1 = 0
            r8[r1] = r0
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7, r8)
            if (r0 != 0) goto L7a
            com.bytedance.helios.statichook.api.HeliosApiHook r3 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r3.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r10 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(I)V"
            r10.<init>(r1, r0)
            r0 = 847254936(0x32801598, float:1.4910981E-8)
            r10.setHashTokenValue(r0)
            r10.psm = r1
            r4 = 9200011(0x8c618b, float:1.2891961E-38)
            java.lang.String r5 = "com/bytedance/android/live/pushstream/ILiveStream"
            java.lang.String r6 = "switchVideoCapture"
            java.lang.String r9 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r3.preInvoke(r4, r5, r6, r7, r8, r9, r10)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto L7a
        L45:
            com.ss.avframework.utils.TEBundle r2 = new com.ss.avframework.utils.TEBundle
            r2.<init>()
            java.lang.String r1 = "videoCaptureWidth"
            r0 = 240(0xf0, float:3.36E-43)
            r2.setInt(r1, r0)
            java.lang.String r1 = "videoCaptureHeight"
            r0 = 320(0x140, float:4.48E-43)
            r2.setInt(r1, r0)
            X.0Ovs r0 = r11.c
            com.ss.avframework.livestreamv2.core.LiveCore r0 = r0.getLiveCore()
            if (r0 == 0) goto L69
            X.0Ovs r0 = r11.c
            com.ss.avframework.livestreamv2.core.LiveCore r0 = r0.getLiveCore()
            r0.updateSdkParams(r2)
        L69:
            X.0PmE r2 = new X.0PmE
            com.ss.avframework.livestreamv2.core.LiveCore r1 = r11.getLiveCore()
            X.0Pjz r0 = r11.p
            r2.<init>(r1, r0)
            r11.o = r2
            com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy.start(r2)
            return
        L7a:
            r7.switchVideoCapture(r2)
            goto L45
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C670480QBn.W3():void");
    }

    @Override // X.InterfaceC313390CAc
    public final void closeCamera() {
        if (!this.k) {
            return;
        }
        if (this.f2011m > 0) {
            this.l = (this.l + System.currentTimeMillis()) - this.f2011m;
        }
        this.k = false;
        LIZLLL(false);
        InterfaceC639450Ovs interfaceC639450Ovs = this.c;
        int i = this.a;
        if (!HeliosOptimize.shouldSkip(9200011, interfaceC639450Ovs)) {
            Object[] objArr = {Integer.valueOf(i)};
            if (!HeliosOptimize.shouldSkip(9200011, interfaceC639450Ovs, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(I)V");
                extraInfo.setHashTokenValue(2050004652);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(9200011, "com/bytedance/android/live/pushstream/ILiveStream", "switchVideoCapture", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        interfaceC639450Ovs.switchVideoCapture(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0073  */
    @Override // X.InterfaceC313390CAc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void lb() {
        /*
            r10 = this;
            X.0Ovs r6 = r10.c
            if (r6 == 0) goto L68
            r2 = 9200011(0x8c618b, float:1.2891961E-38)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6)
            r1 = 0
            if (r0 != 0) goto L73
            r0 = 1
            java.lang.Object[] r7 = new java.lang.Object[r0]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            r7[r1] = r0
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6, r7)
            if (r0 != 0) goto L73
            com.bytedance.helios.statichook.api.HeliosApiHook r2 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r2.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r9 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(I)V"
            r9.<init>(r1, r0)
            r0 = 1974541816(0x75b11df8, float:4.490451E32)
            r9.setHashTokenValue(r0)
            r9.psm = r1
            r3 = 9200011(0x8c618b, float:1.2891961E-38)
            java.lang.String r4 = "com/bytedance/android/live/pushstream/ILiveStream"
            java.lang.String r5 = "switchVideoCapture"
            java.lang.String r8 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r2.preInvoke(r3, r4, r5, r6, r7, r8, r9)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto L73
        L44:
            com.ss.avframework.utils.TEBundle r2 = new com.ss.avframework.utils.TEBundle
            r2.<init>()
            java.lang.String r1 = "videoCaptureWidth"
            r0 = 720(0x2d0, float:1.009E-42)
            r2.setInt(r1, r0)
            java.lang.String r1 = "videoCaptureHeight"
            r0 = 1280(0x500, float:1.794E-42)
            r2.setInt(r1, r0)
            X.0Ovs r0 = r10.c
            com.ss.avframework.livestreamv2.core.LiveCore r0 = r0.getLiveCore()
            if (r0 == 0) goto L68
            X.0Ovs r0 = r10.c
            com.ss.avframework.livestreamv2.core.LiveCore r0 = r0.getLiveCore()
            r0.updateSdkParams(r2)
        L68:
            X.0PmE r0 = r10.o
            if (r0 == 0) goto L72
            r0.quitSafely()
            r0 = 0
            r10.o = r0
        L72:
            return
        L73:
            r6.switchVideoCapture(r1)
            goto L44
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C670480QBn.lb():void");
    }

    @Override // X.C0C8Q, X.InterfaceC316240CLb
    public final void release() {
        Disposable disposable = this.e;
        if (disposable != null && !disposable.isDisposed()) {
            this.e.dispose();
        }
        if (VideoCameraABUtils.canOpenEffect()) {
            LinkEffectHelper linkEffectHelperLJ = LinkEffectHelper.LJ();
            linkEffectHelperLJ.LIZJ().LIZ().LLLLZLL(linkEffectHelperLJ.LIZIZ);
            linkEffectHelperLJ.LIZJ().LIZ().release(false);
        }
        this.b.LJ();
        this.b.LIZJ();
        this.c.pause("video talk link view release");
        this.c.release();
        onDetachedFromWindow();
        Disposable disposable2 = this.e;
        if (disposable2 != null && !disposable2.isDisposed()) {
            this.e.dispose();
        }
        ((HashSet) this.h).clear();
        C2381611I4u c2381611I4u = this.q;
        if (c2381611I4u != null) {
            c2381611I4u.LJI();
        }
        C1439710nSY c1439710nSY = this.r;
        if (c1439710nSY != null) {
            c1439710nSY.LIZLLL();
            this.r = null;
        }
    }

    @Override // X.C0C8Q
    public final void resume() {
        AbstractC659440Pn1 abstractC659440Pn1 = this.b;
        if (abstractC659440Pn1 != null) {
            abstractC659440Pn1.LJFF();
        }
        InterfaceC639450Ovs interfaceC639450Ovs = this.c;
        if (interfaceC639450Ovs != null) {
            if (!HeliosOptimize.shouldSkip(9200004, interfaceC639450Ovs)) {
                Object[] objArr = {"video talk link view"};
                if (!HeliosOptimize.shouldSkip(9200004, interfaceC639450Ovs, objArr)) {
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)V");
                    extraInfo.setHashTokenValue(1418341276);
                    extraInfo.psm = 0;
                    if (heliosApiHook.preInvoke(9200004, "com/bytedance/android/live/pushstream/ILiveStream", "resume", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
                        return;
                    }
                }
            }
            interfaceC639450Ovs.resume("video talk link view");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0045  */
    @Override // X.InterfaceC313390CAc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void startVideoCapture() {
        /*
            r10 = this;
            X.0Ovs r6 = r10.c
            if (r6 == 0) goto L44
            r2 = 9200009(0x8c6189, float:1.2891958E-38)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6)
            if (r0 != 0) goto L45
            r1 = 0
            java.lang.Object[] r7 = new java.lang.Object[r1]
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6, r7)
            if (r0 != 0) goto L45
            com.bytedance.helios.statichook.api.HeliosApiHook r2 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r2.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r9 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "()V"
            r9.<init>(r1, r0)
            r0 = -723561668(0xffffffffd4df533c, float:-7.6733932E12)
            r9.setHashTokenValue(r0)
            r9.psm = r1
            r3 = 9200009(0x8c6189, float:1.2891958E-38)
            java.lang.String r4 = "com/bytedance/android/live/pushstream/ILiveStream"
            java.lang.String r5 = "startVideoCapture"
            java.lang.String r8 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r2.preInvoke(r3, r4, r5, r6, r7, r8, r9)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto L45
        L3d:
            int r0 = r10.a
            if (r0 == 0) goto L44
            r0 = 1
            r10.f = r0
        L44:
            return
        L45:
            r6.startVideoCapture()
            goto L3d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C670480QBn.startVideoCapture():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0040  */
    @Override // X.InterfaceC313390CAc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void stopVideoCapture() {
        /*
            r10 = this;
            X.0Ovs r6 = r10.c
            if (r6 == 0) goto L3f
            r2 = 9200010(0x8c618a, float:1.289196E-38)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6)
            r1 = 0
            if (r0 != 0) goto L40
            java.lang.Object[] r7 = new java.lang.Object[r1]
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6, r7)
            if (r0 != 0) goto L40
            com.bytedance.helios.statichook.api.HeliosApiHook r2 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r2.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r9 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "()V"
            r9.<init>(r1, r0)
            r0 = 44181212(0x2a226dc, float:2.3826065E-37)
            r9.setHashTokenValue(r0)
            r9.psm = r1
            r3 = 9200010(0x8c618a, float:1.289196E-38)
            java.lang.String r4 = "com/bytedance/android/live/pushstream/ILiveStream"
            java.lang.String r5 = "stopVideoCapture"
            java.lang.String r8 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r2.preInvoke(r3, r4, r5, r6, r7, r8, r9)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto L40
        L3d:
            r10.f = r1
        L3f:
            return
        L40:
            r6.stopVideoCapture()
            goto L3d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C670480QBn.stopVideoCapture():void");
    }

    @Override // X.InterfaceC313390CAc
    public final void switchCamera() {
        if (this.k) {
            this.a = 1;
            LIZLLL(true);
            InterfaceC639450Ovs interfaceC639450Ovs = this.c;
            if (!HeliosOptimize.shouldSkip(9200011, interfaceC639450Ovs)) {
                Object[] objArr = new Object[0];
                if (!HeliosOptimize.shouldSkip(9200011, interfaceC639450Ovs, objArr)) {
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "()V");
                    extraInfo.setHashTokenValue(-1175088408);
                    extraInfo.psm = 0;
                    if (heliosApiHook.preInvoke(9200011, "com/bytedance/android/live/pushstream/ILiveStream", "switchVideoCapture", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
                        return;
                    }
                }
            }
            interfaceC639450Ovs.M();
        }
    }

    private ImageModel getImageModel() {
        List arrayList;
        ImageModel avatarThumb;
        if (LIVE_ANONYMOUS_PAID_LINK_MIC.INSTANCE.getValue().booleanValue()) {
            if (ServiceManager.getService(IInteractService.class) != null && ((IInteractService) ServiceManager.getService(IInteractService.class)).paidLinkMicContext() != null && ((IInteractService) ServiceManager.getService(IInteractService.class)).paidLinkMicContext().HA0() != null) {
                return (ImageModel) ((IInteractService) ServiceManager.getService(IInteractService.class)).paidLinkMicContext().HA0();
            }
            if (((IInteractService) ServiceManager.getService(IInteractService.class)).getLinkUserInfoCenter() != null) {
                arrayList = ModelXCastToKt.castToRealModelList(((IInteractService) ServiceManager.getService(IInteractService.class)).getLinkUserInfoCenter().getOnlineUserList());
            } else {
                arrayList = new ArrayList();
            }
            if (C311760C3v.LIZIZ(arrayList)) {
                int size = arrayList.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        break;
                    }
                    if (arrayList.get(i) != null && ((LinkPlayerInfo) arrayList.get(i)).getUser() != null && ((LinkPlayerInfo) arrayList.get(i)).getUser().isAnonymous() && TextUtils.equals(((LinkPlayerInfo) arrayList.get(i)).getUser().getIdString(), ((IUserService) ServiceManager.getService(IUserService.class)).user().getCurrentUserIdStr())) {
                        ImageModel imageModel = (ImageModel) ModelXCastToKt.toModel(((LinkPlayerInfo) arrayList.get(i)).getUser().getAvatarThumb());
                        if (imageModel != null) {
                            return imageModel;
                        }
                    } else {
                        i++;
                    }
                }
            }
            RoomContext roomContextVo1 = RoomContext.vo1();
            if (roomContextVo1 != null && roomContextVo1.getUser() != null && roomContextVo1.getUser().getValue() != null && (avatarThumb = roomContextVo1.getUser().getValue().getAvatarThumb()) != null) {
                return avatarThumb;
            }
            return ((IUserService) ServiceManager.getService(IUserService.class)).user().getCurrentUser().getAvatarThumb();
        }
        return ((IUserService) ServiceManager.getService(IUserService.class)).user().getCurrentUser().getAvatarThumb();
    }

    @Override // X.InterfaceC313390CAc
    public void setBeautyPreviewStatus(boolean z) {
        this.j = z;
    }

    @Override // android.view.SurfaceView, android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
    }

    @Override // X.InterfaceC316240CLb
    public final Client LJLJJL(C641020OyP c641020OyP) {
        return this.c.LJLJJL(c641020OyP);
    }

    @Override // X.InterfaceC313390CAc
    public final void bb(C314800CFn c314800CFn) {
        ((HashSet) this.h).add(c314800CFn);
    }

    public final void LIZLLL(boolean z) {
        C0PL2 c0pl2 = this.n;
        if (c0pl2 != null) {
            this.a = c0pl2.a2(z);
        }
    }

    @Override // X.InterfaceC2381661I4z
    public final void LLJJIJIIJIL(InterfaceC671050QDs interfaceC671050QDs) {
        InterfaceC670560QBv interfaceC670560QBv = (InterfaceC670560QBv) ((IMiddlewareBroadcastService) ServiceManager.getService(IBroadcastService.class)).linkEffectHelper();
        if (interfaceC670560QBv != null) {
            interfaceC670560QBv.LIZJ().LIZ().LLJJIJIIJIL(interfaceC671050QDs);
        }
    }

    @Override // X.InterfaceC2381661I4z
    public final void LLLLJ(InterfaceC671050QDs interfaceC671050QDs) {
        InterfaceC670560QBv interfaceC670560QBv = (InterfaceC670560QBv) ((IMiddlewareBroadcastService) ServiceManager.getService(IBroadcastService.class)).linkEffectHelper();
        if (interfaceC670560QBv != null) {
            interfaceC670560QBv.LIZJ().LIZ().LLLLJ(interfaceC671050QDs);
        }
    }

    @Override // X.InterfaceC2381661I4z
    public final void Z5(Sticker sticker) {
        InterfaceC670560QBv interfaceC670560QBv = (InterfaceC670560QBv) ((IMiddlewareBroadcastService) ServiceManager.getService(IBroadcastService.class)).linkEffectHelper();
        if (interfaceC670560QBv != null) {
            interfaceC670560QBv.LIZJ().LIZ().removeCurrentSticker("effect_interact_gift_pk_env", sticker, "VideoTalkLinkView_finishPlayPKEnv");
        }
    }

    @Override // X.InterfaceC313390CAc
    public final void Z9(String str) {
        HandlerThreadC658950PmE handlerThreadC658950PmE = this.o;
        if (handlerThreadC658950PmE != null) {
            handlerThreadC658950PmE.b.LIZ = str;
            handlerThreadC658950PmE.LJ();
        } else {
            this.f2012t = str;
            this.p.LIZ = str;
        }
    }

    @Override // X.InterfaceC2381661I4z
    public final void of(ILiveEffectComposerManager.EffectInstanceType effectInstanceType) {
        String str;
        InterfaceC670560QBv interfaceC670560QBv = (InterfaceC670560QBv) ((IMiddlewareBroadcastService) ServiceManager.getService(IBroadcastService.class)).linkEffectHelper();
        if (interfaceC670560QBv != null) {
            if (effectInstanceType == ILiveEffectComposerManager.EffectInstanceType.RENDER_FILTER) {
                str = "effect_interact_gift";
            } else {
                str = "effect_interact_gift_special";
            }
            interfaceC670560QBv.LIZJ().LIZ().removeCurrentPanelSticker(str, "VideoTalkLinkView_finishPlayStickerGift");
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro.w.vid183", "com_bytedance_android_live_broadcast_widget_VideoTalkLinkView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0047  */
    @Override // X.InterfaceC313390CAc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setVideoCapture(int r11) {
        /*
            r10 = this;
            X.0Ovs r6 = r10.c
            if (r6 == 0) goto L46
            r2 = 9200011(0x8c618b, float:1.2891961E-38)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6)
            if (r0 != 0) goto L47
            r0 = 1
            java.lang.Object[] r7 = new java.lang.Object[r0]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r11)
            r1 = 0
            r7[r1] = r0
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6, r7)
            if (r0 != 0) goto L47
            com.bytedance.helios.statichook.api.HeliosApiHook r2 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r2.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r9 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(I)V"
            r9.<init>(r1, r0)
            r0 = 1001715189(0x3bb4f5f5, float:0.0055224844)
            r9.setHashTokenValue(r0)
            r9.psm = r1
            r3 = 9200011(0x8c618b, float:1.2891961E-38)
            java.lang.String r4 = "com/bytedance/android/live/pushstream/ILiveStream"
            java.lang.String r5 = "switchVideoCapture"
            java.lang.String r8 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r2.preInvoke(r3, r4, r5, r6, r7, r8, r9)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto L47
        L44:
            r10.a = r11
        L46:
            return
        L47:
            r6.switchVideoCapture(r11)
            goto L44
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C670480QBn.setVideoCapture(int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0094  */
    @Override // X.InterfaceC313390CAc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void openCamera(int r14) {
        /*
            r13 = this;
            boolean r0 = r13.k
            if (r0 == 0) goto L5
            return
        L5:
            long r0 = java.lang.System.currentTimeMillis()
            r13.f2011m = r0
            r3 = 1
            r13.k = r3
            if (r14 != 0) goto L98
            r13.LIZLLL(r3)
        L13:
            X.0Ovs r9 = r13.c
            int r4 = r13.a
            r5 = 9200011(0x8c618b, float:1.2891961E-38)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r5, r9)
            r2 = -2068151241(0xffffffff84ba8437, float:-4.384981E-36)
            r1 = 0
            if (r0 != 0) goto L94
            java.lang.Object[] r10 = new java.lang.Object[r3]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            r10[r1] = r0
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r5, r9, r10)
            if (r0 != 0) goto L94
            com.bytedance.helios.statichook.api.HeliosApiHook r5 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r5.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r12 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(I)V"
            r12.<init>(r1, r0)
            r12.setHashTokenValue(r2)
            r12.psm = r1
            r6 = 9200011(0x8c618b, float:1.2891961E-38)
            java.lang.String r7 = "com/bytedance/android/live/pushstream/ILiveStream"
            java.lang.String r8 = "switchVideoCapture"
            java.lang.String r11 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r5.preInvoke(r6, r7, r8, r9, r10, r11, r12)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto L94
        L56:
            boolean r0 = r13.f
            if (r0 != 0) goto L93
            r13.f = r3
            X.0Ovs r7 = r13.c
            r3 = 9200009(0x8c6189, float:1.2891958E-38)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7)
            if (r0 != 0) goto L9c
            java.lang.Object[] r8 = new java.lang.Object[r1]
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7, r8)
            if (r0 != 0) goto L9c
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
            if (r0 == 0) goto L9c
        L93:
            return
        L94:
            r9.switchVideoCapture(r4)
            goto L56
        L98:
            r13.a = r14
            goto L13
        L9c:
            r7.startVideoCapture()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C670480QBn.openCamera(int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0090  */
    @Override // X.InterfaceC313390CAc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void switchCamera(boolean r19) {
        /*
            Method dump skipped, instructions count: 382
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C670480QBn.switchCamera(boolean):void");
    }

    @Override // X.InterfaceC2381661I4z
    public final void R4(ILiveEffectComposerManager.EffectInstanceType effectInstanceType, Sticker sticker) {
        String str;
        InterfaceC670560QBv interfaceC670560QBv = (InterfaceC670560QBv) ((IMiddlewareBroadcastService) ServiceManager.getService(IBroadcastService.class)).linkEffectHelper();
        if (interfaceC670560QBv != null) {
            if (effectInstanceType == ILiveEffectComposerManager.EffectInstanceType.RENDER_FILTER) {
                str = "effect_interact_gift";
            } else {
                str = "effect_gift";
            }
            if (sticker != null) {
                interfaceC670560QBv.LIZJ().LIZ().removeCurrentSticker(str, sticker, "VideoTalkLinkView_finishPlayStickerGift");
            } else {
                interfaceC670560QBv.LIZJ().LIZ().removeCurrentPanelSticker(str, "VideoTalkLinkView_finishPlayStickerGift");
            }
        }
    }

    @Override // X.InterfaceC2381661I4z
    public final void V9(Sticker sticker, ILiveEffectComposerManager.EffectInstanceType effectInstanceType) {
        InterfaceC670560QBv interfaceC670560QBv = (InterfaceC670560QBv) ((IMiddlewareBroadcastService) ServiceManager.getService(IBroadcastService.class)).linkEffectHelper();
        if (interfaceC670560QBv != null) {
            interfaceC670560QBv.LIZJ().LIZ().LLLZZIL("effect_interact_gift_pk_env", sticker, "VideoTalkLinkView_startPlayPKEnv", null, null, ILiveEffectComposerManager.EffectInstanceType.DEFAULT);
        }
    }

    @Override // X.InterfaceC316240CLb
    public final void LJZL(boolean z, String str) {
        InterfaceC639450Ovs interfaceC639450Ovs = this.c;
        if (!HeliosOptimize.shouldSkip(9200014, interfaceC639450Ovs)) {
            Object[] objArr = {Boolean.valueOf(z), str};
            if (!HeliosOptimize.shouldSkip(9200014, interfaceC639450Ovs, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(ZLjava/lang/String;)V");
                extraInfo.setHashTokenValue(415911632);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(9200014, "com/bytedance/android/live/pushstream/ILiveStream", "setAudioMute", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        interfaceC639450Ovs.LJZL(z, str);
    }

    @Override // X.InterfaceC2381661I4z
    public final void P4(Sticker sticker, ILiveEffectComposerManager.EffectInstanceType effectInstanceType) {
        String str;
        InterfaceC670560QBv interfaceC670560QBv = (InterfaceC670560QBv) ((IMiddlewareBroadcastService) ServiceManager.getService(IBroadcastService.class)).linkEffectHelper();
        long jLongValue = C04UX.LIZ.getValue().longValue();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = jCurrentTimeMillis - this.s;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startPlayStickerGift, currentTime: ");
        sb.append(jCurrentTimeMillis);
        sb.append(", lastTime: ");
        sb.append(this.s);
        sb.append(", targetInterval: ");
        sb.append(jLongValue);
        sb.append(", interval: ");
        sb.append(j);
        ALogger.i("VideoTalkLinkView", StringBuilderCache.release(sb));
        if (interfaceC670560QBv != null && j >= jLongValue) {
            this.s = jCurrentTimeMillis;
            if (effectInstanceType == ILiveEffectComposerManager.EffectInstanceType.RENDER_FILTER) {
                str = "effect_interact_gift";
            } else {
                str = "effect_interact_gift_special";
            }
            interfaceC670560QBv.LIZJ().LIZ().LLLZZIL(str, sticker, "VideoTalkLinkView_startPlayStickerGift", null, null, effectInstanceType);
        }
    }

    @Override // X.InterfaceC2381661I4z
    public final void Zd(Sticker sticker, ILiveEffectComposerManager.EffectInstanceType effectInstanceType) {
        String str;
        InterfaceC670560QBv interfaceC670560QBv = (InterfaceC670560QBv) ((IMiddlewareBroadcastService) ServiceManager.getService(IBroadcastService.class)).linkEffectHelper();
        long jLongValue = C04UX.LIZ.getValue().longValue();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = jCurrentTimeMillis - this.s;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startPlayStickerGift, currentTime: ");
        sb.append(jCurrentTimeMillis);
        sb.append(", lastTime: ");
        sb.append(this.s);
        sb.append(", targetInterval: ");
        sb.append(jLongValue);
        sb.append(", interval: ");
        sb.append(j);
        ALogger.i("VideoTalkLinkView", StringBuilderCache.release(sb));
        if (interfaceC670560QBv != null && j >= jLongValue) {
            this.s = jCurrentTimeMillis;
            if (effectInstanceType == ILiveEffectComposerManager.EffectInstanceType.RENDER_FILTER) {
                str = "effect_interact_gift";
            } else {
                str = "effect_gift";
            }
            interfaceC670560QBv.LIZJ().LIZ().LLLZZIL(str, sticker, "VideoTalkLinkView_startPlayStickerGift", null, null, effectInstanceType);
        }
    }

    @Override // X.InterfaceC2381661I4z
    public final void LLJILLL(C638600OuV c638600OuV, ILiveEffectComposerManager.EffectInstanceType effectInstanceType, String str) {
        InterfaceC670560QBv interfaceC670560QBv = (InterfaceC670560QBv) ((IMiddlewareBroadcastService) ServiceManager.getService(IBroadcastService.class)).linkEffectHelper();
        if (interfaceC670560QBv != null) {
            interfaceC670560QBv.LIZJ().LIZ().LLJILLL(c638600OuV, effectInstanceType, str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x02d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C670480QBn(android.content.Context r14, java.lang.String r15, java.lang.Boolean r16, java.lang.Boolean r17, java.lang.Boolean r18, X.C0PL2 r19) {
        /*
            Method dump skipped, instructions count: 809
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C670480QBn.<init>(android.content.Context, java.lang.String, java.lang.Boolean, java.lang.Boolean, java.lang.Boolean, X.0PL2):void");
    }
}
