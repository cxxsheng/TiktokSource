package X;

import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.SurfaceView;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.broadcast.link.effect.LinkEffectHelper;
import com.bytedance.android.live.broadcast.stream.capture.effect.StickerEffectHandler;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.effect.api.ILiveEffectComposerManager;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livesdk.config.LIVE_ANONYMOUS_PAID_LINK_MIC;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.avframework.livestreamv2.core.LiveCore;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: X.0QBo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C670490QBo extends SurfaceView implements C0C78, C0C8Q, InterfaceC2381661I4z {
    public InterfaceC672830QKo a;
    public final AbstractC659440Pn1 b;
    public final InterfaceC639450Ovs c;
    public boolean d;
    public Disposable e;
    public boolean f;
    public boolean g;
    public HandlerThreadC658950PmE h;
    public C2381611I4u i;
    public C1439710nSY j;
    public final C670500QBp k;
    public C0QCN l;

    /* renamed from: m, reason: collision with root package name */
    public final C657560Pjz f2013m;
    public long n;
    public long o;

    public static void LIZIZ(InterfaceC639450Ovs interfaceC639450Ovs) {
        if (HeliosOptimize.shouldSkip(9200012, interfaceC639450Ovs)) {
            interfaceC639450Ovs.LJJJJL("video link view");
            return;
        }
        Object[] objArr = {"video link view"};
        if (HeliosOptimize.shouldSkip(9200012, interfaceC639450Ovs, objArr)) {
            interfaceC639450Ovs.LJJJJL("video link view");
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)V");
        extraInfo.setHashTokenValue(-1496536642);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(9200012, "com/bytedance/android/live/pushstream/ILiveStream", "startAudioCapture", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        interfaceC639450Ovs.LJJJJL("video link view");
    }

    public static void LIZJ(InterfaceC639450Ovs interfaceC639450Ovs, int i) {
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
        extraInfo.setHashTokenValue(-1853055664);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(9200011, "com/bytedance/android/live/pushstream/ILiveStream", "switchVideoCapture", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        interfaceC639450Ovs.switchVideoCapture(i);
    }

    public static void LIZLLL(InterfaceC639450Ovs interfaceC639450Ovs) {
        if (HeliosOptimize.shouldSkip(9200004, interfaceC639450Ovs)) {
            interfaceC639450Ovs.resume("video link view");
            return;
        }
        Object[] objArr = {"video link view"};
        if (HeliosOptimize.shouldSkip(9200004, interfaceC639450Ovs, objArr)) {
            interfaceC639450Ovs.resume("video link view");
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)V");
        extraInfo.setHashTokenValue(700703940);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(9200004, "com/bytedance/android/live/pushstream/ILiveStream", "resume", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        interfaceC639450Ovs.resume("video link view");
    }

    @Override // X.C0C78
    public final void closeCamera() {
    }

    @Override // X.C0C78
    public SurfaceView getSurfaceView() {
        return this;
    }

    @Override // X.InterfaceC2381661I4z
    public final void q4() {
    }

    @Override // X.C0C78
    public final boolean LJJJLL() {
        return this.g;
    }

    @Override // X.InterfaceC2381661I4z
    public InterfaceC639450Ovs getILiveStream() {
        return this.c;
    }

    @Override // X.InterfaceC316240CLb
    public InterfaceC639450Ovs getLiveStream() {
        return this.c;
    }

    @Override // X.C0C78
    public final void LLIFFJFJJ() {
        C670500QBp c670500QBp = this.k;
        if (c670500QBp != null) {
            c670500QBp.LIZ();
        }
    }

    @Override // X.InterfaceC316240CLb
    public LiveCore getLiveCore() {
        return this.c.getLiveCore();
    }

    private LiveEffectContextFactoryDelegate$Type getEffectType() {
        if (LJFF()) {
            return LiveEffectContextFactoryDelegate$Type.LINK;
        }
        return LiveEffectContextFactoryDelegate$Type.DEFAULT;
    }

    @Override // X.InterfaceC2381661I4z
    public final void LJJJZ() {
        LiveEffectContext.LJIIIZ(getEffectType()).LIZ().LJJJZ();
    }

    @Override // X.C0C8Q
    public final void F() {
        HandlerThreadC658950PmE handlerThreadC658950PmE = this.h;
        if (handlerThreadC658950PmE != null && handlerThreadC658950PmE.f1973m != null) {
            handlerThreadC658950PmE.LJFF(null, null);
            handlerThreadC658950PmE.f1973m.sendEmptyMessage(234);
        }
    }

    public final boolean LJFF() {
        if (((ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)).getPkServiceExternal().LJFF() == 1) {
            return true;
        }
        return false;
    }

    @Override // X.C0C78
    public long getCameraDuration() {
        if (this.g && this.o > 0) {
            this.n = (this.n + System.currentTimeMillis()) - this.o;
            this.o = System.currentTimeMillis();
        }
        return this.n;
    }

    @Override // X.C0C8Q
    public final void pause() {
        try {
            this.b.LJ();
            this.c.pause("video link view");
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.w.lin7", "pau", "java/lang/NullPointerException", ProfileManager.VERSION);
            ALogger.stacktrace(6, "LinkVideo2View", e.getStackTrace());
        }
    }

    @Override // X.C0C8Q
    public final void resume() {
        try {
            this.b.LJFF();
            LIZLLL(this.c);
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.w.lin7", "res3", "java/lang/NullPointerException", ProfileManager.VERSION);
            ALogger.stacktrace(6, "LinkVideo2View", e.getStackTrace());
        }
    }

    @Override // X.InterfaceC316240CLb
    public final void release() {
        Disposable disposable = this.e;
        if (disposable != null && !disposable.isDisposed()) {
            this.e.dispose();
        }
        LiveEffectContext.LJIIIZ(getEffectType()).LIZ().release(false);
        this.b.LJ();
        this.b.LIZJ();
        this.c.pause("video link view release");
        this.c.release();
        Disposable disposable2 = this.e;
        if (disposable2 != null && !disposable2.isDisposed()) {
            this.e.dispose();
        }
        C2381611I4u c2381611I4u = this.i;
        if (c2381611I4u != null) {
            c2381611I4u.LJI();
        }
        C1439710nSY c1439710nSY = this.j;
        if (c1439710nSY != null) {
            c1439710nSY.LIZLLL();
            this.j = null;
        }
    }

    public final void LJ() {
        C0QCN c0qcn = this.l;
        if (c0qcn == null) {
            ALogger.e("LinkVideo2View", "COMPOSER INIT : fail for that broadcastEffectService is null.");
            return;
        }
        if (this.d) {
            return;
        }
        this.d = true;
        if (this.a == null) {
            StickerEffectHandler stickerEffectHandlerLLIIZ = c0qcn.LLIIZ();
            this.a = stickerEffectHandlerLLIIZ;
            ((C637810OtE) this.b).LIZLLL(stickerEffectHandlerLLIIZ);
        }
        if (LJFF()) {
            LinkEffectHelper.LJ().LIZLLL(this.b);
        }
        InterfaceC672830QKo interfaceC672830QKo = this.a;
        ALogger.d("LinkVideo2View", "COMPOSER INIT : initializing config");
        if (this.l == null) {
            ALogger.e("LinkVideo2View", "COMPOSER INIT : fail for that broadcastEffectService is null.");
        } else {
            LiveEffectContextFactoryDelegate$Type effectType = getEffectType();
            List<String> list = LiveEffectContext.LJII;
            ILiveEffectComposerManager iLiveEffectComposerManagerLIZ = C1435400nLb.LIZ(effectType).LIZ();
            C1433350nII c1433350nII = new C1433350nII();
            c1433350nII.LIZJ = this.l.LLIL(interfaceC672830QKo);
            c1433350nII.LIZ = Arrays.asList(C1431860nFt.LJIIIIZZ, C1431860nFt.LIZIZ, "beauty", C1431860nFt.LIZJ, C1431860nFt.LJIIJ);
            iLiveEffectComposerManagerLIZ.LLLLZIL(new C1433580nIf(c1433350nII));
        }
        this.b.b = new InterfaceC637860OtJ() { // from class: X.0QBu
            @Override // X.InterfaceC637860OtJ
            public final void onMessageReceived(int i, int i2, int i3, String str) {
                LiveEffectContext.LJIIIZ(this.LIZ.getEffectType()).LIZ().LLLLLIL(new C638600OuV(i, i2, i3, str), ILiveEffectComposerManager.EffectInstanceType.DEFAULT);
            }
        };
        LiveEffectContextFactoryDelegate$Type effectType2 = getEffectType();
        List<String> list2 = LiveEffectContext.LJII;
        C1435400nLb.LIZ(effectType2).LIZIZ().LJIIIZ().LIZIZ();
        C1434340nJt c1434340nJtLIZIZ = C1435400nLb.LIZ(getEffectType()).LIZIZ().LIZIZ();
        String str = C1431860nFt.LJIIIIZZ;
        c1434340nJtLIZIZ.getClass();
        c1434340nJtLIZIZ.LIZJ(null, str, false);
    }

    private ImageModel getImageModel() {
        List arrayList;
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
            return ((IUserService) ServiceManager.getService(IUserService.class)).user().getCurrentUser().getAvatarThumb();
        }
        return ((IUserService) ServiceManager.getService(IUserService.class)).user().getCurrentUser().getAvatarThumb();
    }

    @Override // X.InterfaceC316240CLb
    public final Client LJLJJL(C641020OyP c641020OyP) {
        return this.c.LJLJJL(c641020OyP);
    }

    @Override // X.InterfaceC2381661I4z
    public final void LLJJIJIIJIL(InterfaceC671050QDs interfaceC671050QDs) {
        LiveEffectContext.LJIIIZ(getEffectType()).LIZ().LLJJIJIIJIL(interfaceC671050QDs);
    }

    @Override // X.InterfaceC2381661I4z
    public final void LLLLJ(InterfaceC671050QDs interfaceC671050QDs) {
        LiveEffectContext.LJIIIZ(getEffectType()).LIZ().LLLLJ(interfaceC671050QDs);
    }

    @Override // X.InterfaceC2381661I4z
    public final void Z5(Sticker sticker) {
        LiveEffectContextFactoryDelegate$Type effectType = getEffectType();
        List<String> list = LiveEffectContext.LJII;
        C1435400nLb.LIZ(effectType).LIZ().removeCurrentSticker("effect_interact_gift_pk_env", sticker, "LinkVideo2View_finishPlayPKEnv");
    }

    @Override // X.InterfaceC2381661I4z
    public final void of(ILiveEffectComposerManager.EffectInstanceType effectInstanceType) {
        String str;
        if (effectInstanceType == ILiveEffectComposerManager.EffectInstanceType.RENDER_FILTER) {
            str = "effect_interact_gift";
        } else {
            str = "effect_interact_gift_special";
        }
        LiveEffectContext.LJIIIZ(getEffectType()).LIZ().removeCurrentPanelSticker(str, "LinkVideo2View_finishPlayStickerGift");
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro.w.lin7", "com_bytedance_android_live_broadcast_widget_LinkVideo2View_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x008b  */
    @Override // X.C0C78
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void openCamera(int r13) {
        /*
            r12 = this;
            boolean r0 = r12.g
            if (r0 == 0) goto L5
            return
        L5:
            long r0 = java.lang.System.currentTimeMillis()
            r12.o = r0
            X.0Ovs r8 = r12.c
            r4 = 9200011(0x8c618b, float:1.2891961E-38)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r8)
            r3 = 1
            r2 = 1509178719(0x59f43d5f, float:8.5934216E15)
            r1 = 0
            if (r0 != 0) goto L8b
            java.lang.Object[] r9 = new java.lang.Object[r3]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r9[r1] = r0
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r8, r9)
            if (r0 != 0) goto L8b
            com.bytedance.helios.statichook.api.HeliosApiHook r4 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r4.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r11 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(I)V"
            r11.<init>(r1, r0)
            r11.setHashTokenValue(r2)
            r11.psm = r1
            r5 = 9200011(0x8c618b, float:1.2891961E-38)
            java.lang.String r6 = "com/bytedance/android/live/pushstream/ILiveStream"
            java.lang.String r7 = "switchVideoCapture"
            java.lang.String r10 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r4.preInvoke(r5, r6, r7, r8, r9, r10, r11)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto L8b
        L4d:
            boolean r0 = r12.f
            if (r0 != 0) goto L8a
            r12.f = r3
            X.0Ovs r7 = r12.c
            r3 = 9200009(0x8c6189, float:1.2891958E-38)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7)
            if (r0 != 0) goto L8f
            java.lang.Object[] r8 = new java.lang.Object[r1]
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7, r8)
            if (r0 != 0) goto L8f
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
            if (r0 == 0) goto L8f
        L8a:
            return
        L8b:
            r8.switchVideoCapture(r3)
            goto L4d
        L8f:
            r7.startVideoCapture()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C670490QBo.openCamera(int):void");
    }

    @Override // X.C0C8Q
    public final void F8(String str, String str2) {
        HandlerThreadC658950PmE handlerThreadC658950PmE = this.h;
        if (handlerThreadC658950PmE != null) {
            handlerThreadC658950PmE.LJFF(str, str2);
        }
    }

    @Override // X.InterfaceC2381661I4z
    public final void V9(Sticker sticker, ILiveEffectComposerManager.EffectInstanceType effectInstanceType) {
        LiveEffectContextFactoryDelegate$Type effectType = getEffectType();
        List<String> list = LiveEffectContext.LJII;
        C1435400nLb.LIZ(effectType).LIZ().LLLZZIL("effect_interact_gift_pk_env", sticker, "LinkVideo2View_startPlayPKEnv", null, null, ILiveEffectComposerManager.EffectInstanceType.DEFAULT);
    }

    @Override // X.C0C8Q
    public final void r7(String str, String str2) {
        HandlerThreadC658950PmE handlerThreadC658950PmE = this.h;
        if (handlerThreadC658950PmE != null && handlerThreadC658950PmE.f1973m != null) {
            if (!TextUtils.equals(str, handlerThreadC658950PmE.p)) {
                handlerThreadC658950PmE.p = str;
                handlerThreadC658950PmE.LJFF(str, str2);
            }
            handlerThreadC658950PmE.f1973m.sendEmptyMessage(234);
        }
    }

    @Override // X.InterfaceC2381661I4z
    public final void P4(Sticker sticker, ILiveEffectComposerManager.EffectInstanceType effectInstanceType) {
        String str;
        if (effectInstanceType == ILiveEffectComposerManager.EffectInstanceType.RENDER_FILTER) {
            str = "effect_interact_gift";
        } else {
            str = "effect_interact_gift_special";
        }
        LiveEffectContextFactoryDelegate$Type effectType = getEffectType();
        List<String> list = LiveEffectContext.LJII;
        C1435400nLb.LIZ(effectType).LIZ().LLLZZIL(str, sticker, "LinkVideo2View_startPlayStickerGift", null, null, effectInstanceType);
    }

    @Override // X.InterfaceC2381661I4z
    public final void R4(ILiveEffectComposerManager.EffectInstanceType effectInstanceType, Sticker sticker) {
        String str;
        if (effectInstanceType == ILiveEffectComposerManager.EffectInstanceType.RENDER_FILTER) {
            str = "effect_interact_gift";
        } else {
            str = "effect_gift";
        }
        if (sticker != null) {
            LiveEffectContext.LJIIIZ(getEffectType()).LIZ().removeCurrentSticker(str, sticker, "LinkVideo2View_finishPlayStickerGift");
        } else {
            LiveEffectContext.LJIIIZ(getEffectType()).LIZ().removeCurrentPanelSticker(str, "LinkVideo2View_finishPlayStickerGift");
        }
    }

    @Override // X.InterfaceC2381661I4z
    public final void Zd(Sticker sticker, ILiveEffectComposerManager.EffectInstanceType effectInstanceType) {
        String str;
        if (effectInstanceType == ILiveEffectComposerManager.EffectInstanceType.RENDER_FILTER) {
            str = "effect_interact_gift";
        } else {
            str = "effect_gift";
        }
        if (effectInstanceType == ILiveEffectComposerManager.EffectInstanceType.SPECIAL) {
            str = "effect_interact_gift_special";
        }
        LiveEffectContextFactoryDelegate$Type effectType = getEffectType();
        List<String> list = LiveEffectContext.LJII;
        C1435400nLb.LIZ(effectType).LIZ().LLLZZIL(str, sticker, "LinkVideo2View_startPlayStickerGift", null, null, effectInstanceType);
    }

    @Override // X.InterfaceC316240CLb
    public final void LJZL(boolean z, String str) {
        InterfaceC639450Ovs interfaceC639450Ovs = this.c;
        if (!HeliosOptimize.shouldSkip(9200014, interfaceC639450Ovs)) {
            Object[] objArr = {Boolean.valueOf(z), str};
            if (!HeliosOptimize.shouldSkip(9200014, interfaceC639450Ovs, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(ZLjava/lang/String;)V");
                extraInfo.setHashTokenValue(-301725704);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(9200014, "com/bytedance/android/live/pushstream/ILiveStream", "setAudioMute", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        interfaceC639450Ovs.LJZL(z, str);
    }

    @Override // X.C0C78
    public final void switchCamera(boolean z, boolean z2) {
        int i;
        PluginProperty<Integer> pluginProperty = LiveInfraPluginProperties.INTERACT_AUDIENCE_OPENED_CAMERA;
        int i2 = 2;
        if (z) {
            i = 1;
        } else {
            i = 2;
        }
        Integer numValueOf = Integer.valueOf(i);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, numValueOf);
        boolean z3 = this.g;
        if (z == z3) {
            this.b.LJIIIZ();
            return;
        }
        if (z3) {
            if (this.o > 0) {
                this.n = (this.n + System.currentTimeMillis()) - this.o;
            }
        } else {
            this.o = System.currentTimeMillis();
        }
        this.g = z;
        if (z) {
            InterfaceC639450Ovs interfaceC639450Ovs = this.c;
            if (!z2) {
                i2 = 1;
            }
            LIZJ(interfaceC639450Ovs, i2);
            this.h.quitSafely();
            this.f = true;
            this.h = null;
            if (LJFF()) {
                LinkEffectHelper.LJ().LIZLLL(this.b);
                return;
            }
            return;
        }
        LIZJ(this.c, 5);
        this.f = false;
        HandlerThreadC658950PmE handlerThreadC658950PmE = new HandlerThreadC658950PmE(getLiveCore(), this.f2013m);
        this.h = handlerThreadC658950PmE;
        ThreadMethodProxy.start(handlerThreadC658950PmE);
        LLIFFJFJJ();
        if (!LJFF()) {
            return;
        }
        LinkEffectHelper linkEffectHelperLJ = LinkEffectHelper.LJ();
        linkEffectHelperLJ.LIZJ().LIZ().LLLLZLL(linkEffectHelperLJ.LIZIZ);
        linkEffectHelperLJ.LIZJ().LIZ().release(false);
    }

    @Override // X.InterfaceC2381661I4z
    public final void LLJILLL(C638600OuV c638600OuV, ILiveEffectComposerManager.EffectInstanceType effectInstanceType, String str) {
        LiveEffectContextFactoryDelegate$Type effectType = getEffectType();
        List<String> list = LiveEffectContext.LJII;
        C1435400nLb.LIZ(effectType).LIZ().LLJILLL(c638600OuV, effectInstanceType, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0225  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C670490QBo(android.content.Context r14, X.C312720C7n r15, java.lang.String r16, boolean r17) {
        /*
            Method dump skipped, instructions count: 580
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C670490QBo.<init>(android.content.Context, X.0C7n, java.lang.String, boolean):void");
    }
}
