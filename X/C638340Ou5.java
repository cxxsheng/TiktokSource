package X;

import android.content.Context;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.BroadcastService;
import com.bytedance.android.live.broadcast.preview.ILiveCamera;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.pushstream.IPushStreamService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.broadcast.ILiveCoreExtraCameraListener;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.avframework.livestreamv2.core.LiveCore;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ou5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C638340Ou5 extends LiveRecyclableWidget implements ILiveCamera {
    public InterfaceC638400OuB a;
    public InterfaceC639450Ovs b;
    public View c;
    public C0QCN d;
    public InterfaceC1447900nfl e;

    public static void Ig(InterfaceC639450Ovs interfaceC639450Ovs, int i) {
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
        extraInfo.setHashTokenValue(-1874546192);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(9200011, "com/bytedance/android/live/pushstream/ILiveStream", "switchVideoCapture", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        interfaceC639450Ovs.switchVideoCapture(i);
    }

    @Override // com.bytedance.android.live.broadcast.preview.ILiveCamera
    public final void G2(LiveMode liveMode, LiveMode liveMode2) {
    }

    @Override // com.bytedance.android.live.broadcast.preview.ILiveCamera
    public final void LJZI() {
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d4381;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.broadcast.preview.ILiveCamera
    public final void qQ(ILiveCoreExtraCameraListener iLiveCoreExtraCameraListener) {
    }

    @Override // com.bytedance.android.live.broadcast.preview.ILiveCamera
    public final int LJJJJLL() {
        InterfaceC638400OuB interfaceC638400OuB = this.a;
        if (interfaceC638400OuB != null) {
            interfaceC638400OuB.setSticker("");
            return 0;
        }
        return 0;
    }

    @Override // com.bytedance.android.live.broadcast.preview.ILiveCamera
    public final int LJJJJZI() {
        InterfaceC638400OuB interfaceC638400OuB = this.a;
        if (interfaceC638400OuB != null) {
            return interfaceC638400OuB.composerSetMode(1, 0);
        }
        return -1;
    }

    public C638340Ou5() {
        BroadcastService.Companion.getClass();
        C1455060nrJ c1455060nrJLIZIZ = ((C1454900nr3) BroadcastService.diComponent).LIZIZ();
        this.d = c1455060nrJLIZIZ.LIZ.LJIIJ.get();
        this.e = c1455060nrJLIZIZ.LIZ.LIZIZ.get();
    }

    @Override // com.bytedance.android.live.broadcast.preview.ILiveCamera
    public final void closeCamera() {
        InterfaceC639450Ovs interfaceC639450Ovs = this.b;
        if (interfaceC639450Ovs != null) {
            if (!HeliosOptimize.shouldSkip(9200010, interfaceC639450Ovs)) {
                Object[] objArr = new Object[0];
                if (!HeliosOptimize.shouldSkip(9200010, interfaceC639450Ovs, objArr)) {
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "()V");
                    extraInfo.setHashTokenValue(32474476);
                    extraInfo.psm = 0;
                    if (heliosApiHook.preInvoke(9200010, "com/bytedance/android/live/pushstream/ILiveStream", "stopVideoCapture", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
                        return;
                    }
                }
            }
            interfaceC639450Ovs.stopVideoCapture();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0041  */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPause() {
        /*
            r10 = this;
            X.0Ovs r6 = r10.b
            if (r6 == 0) goto L3d
            r2 = 9200010(0x8c618a, float:1.289196E-38)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6)
            if (r0 != 0) goto L41
            r1 = 0
            java.lang.Object[] r7 = new java.lang.Object[r1]
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6, r7)
            if (r0 != 0) goto L41
            com.bytedance.helios.statichook.api.HeliosApiHook r2 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r2.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r9 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "()V"
            r9.<init>(r1, r0)
            r0 = -1004974714(0xffffffffc4194d86, float:-613.2113)
            r9.setHashTokenValue(r0)
            r9.psm = r1
            r3 = 9200010(0x8c618a, float:1.289196E-38)
            java.lang.String r4 = "com/bytedance/android/live/pushstream/ILiveStream"
            java.lang.String r5 = "stopVideoCapture"
            java.lang.String r8 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r2.preInvoke(r3, r4, r5, r6, r7, r8, r9)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto L41
        L3d:
            super.onPause()
            return
        L41:
            r6.stopVideoCapture()
            goto L3d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C638340Ou5.onPause():void");
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        super.onResume();
        InterfaceC639450Ovs interfaceC639450Ovs = this.b;
        if (interfaceC639450Ovs != null) {
            if (!HeliosOptimize.shouldSkip(9200009, interfaceC639450Ovs)) {
                Object[] objArr = new Object[0];
                if (!HeliosOptimize.shouldSkip(9200009, interfaceC639450Ovs, objArr)) {
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "()V");
                    extraInfo.setHashTokenValue(1799221531);
                    extraInfo.psm = 0;
                    if (heliosApiHook.preInvoke(9200009, "com/bytedance/android/live/pushstream/ILiveStream", "startVideoCapture", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
                        return;
                    }
                }
            }
            interfaceC639450Ovs.startVideoCapture();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0045  */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onUnload() {
        /*
            r10 = this;
            X.0Ovs r6 = r10.b
            if (r6 == 0) goto L3d
            r2 = 9200003(0x8c6183, float:1.289195E-38)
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
            r0 = 1893205997(0x70d807ed, float:5.3486675E29)
            r9.setHashTokenValue(r0)
            r9.psm = r1
            r3 = 9200003(0x8c6183, float:1.289195E-38)
            java.lang.String r4 = "com/bytedance/android/live/pushstream/ILiveStream"
            java.lang.String r5 = "stop"
            java.lang.String r8 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r2.preInvoke(r3, r4, r5, r6, r7, r8, r9)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto L45
        L3d:
            X.0Ovs r0 = r10.b
            if (r0 == 0) goto L44
            r0.release()
        L44:
            return
        L45:
            r6.stop()
            goto L3d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C638340Ou5.onUnload():void");
    }

    @Override // com.bytedance.android.live.broadcast.preview.ILiveCamera
    public final void openCamera() {
        InterfaceC639450Ovs interfaceC639450Ovs = this.b;
        if (interfaceC639450Ovs != null) {
            if (!HeliosOptimize.shouldSkip(9200009, interfaceC639450Ovs)) {
                Object[] objArr = new Object[0];
                if (!HeliosOptimize.shouldSkip(9200009, interfaceC639450Ovs, objArr)) {
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "()V");
                    extraInfo.setHashTokenValue(208062526);
                    extraInfo.psm = 0;
                    if (heliosApiHook.preInvoke(9200009, "com/bytedance/android/live/pushstream/ILiveStream", "startVideoCapture", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
                        return;
                    }
                }
            }
            interfaceC639450Ovs.startVideoCapture();
        }
    }

    @Override // com.bytedance.android.live.broadcast.preview.ILiveCamera
    public final int LJIIJ(String[] strArr) {
        InterfaceC638400OuB interfaceC638400OuB = this.a;
        if (interfaceC638400OuB != null) {
            return interfaceC638400OuB.LIZJ(strArr);
        }
        return -1;
    }

    @Override // com.bytedance.android.live.broadcast.preview.ILiveCamera
    public final int LJJIJIL(String[] strArr) {
        InterfaceC638400OuB interfaceC638400OuB = this.a;
        if (interfaceC638400OuB != null) {
            return interfaceC638400OuB.composerSetNodes(strArr, strArr.length);
        }
        return -1;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.zkf);
    }

    @Override // com.bytedance.android.live.broadcast.preview.ILiveCamera
    public final void LJJLIIJ(int i) {
        InterfaceC639450Ovs interfaceC639450Ovs;
        if (i != 0) {
            if (i == 1 && (interfaceC639450Ovs = this.b) != null) {
                Ig(interfaceC639450Ovs, 1);
                return;
            }
            return;
        }
        InterfaceC639450Ovs interfaceC639450Ovs2 = this.b;
        if (interfaceC639450Ovs2 == null) {
            return;
        }
        Ig(interfaceC639450Ovs2, 2);
    }

    @Override // com.bytedance.android.live.broadcast.preview.ILiveCamera
    public final void Ph(C638600OuV msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        InterfaceC638400OuB interfaceC638400OuB = this.a;
        if (interfaceC638400OuB != null) {
            interfaceC638400OuB.sendEffectMsg(msg.LIZ, msg.LIZIZ, msg.LIZJ, msg.LIZLLL);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        Context context = this.context;
        if (context != null) {
            C630620Ohd c630620Ohd = new C630620Ohd(context);
            c630620Ohd.LJIJJ = new InterfaceC630960OiB() { // from class: X.0Ou9
                @Override // X.InterfaceC630960OiB
                public final void e(String str, Throwable th) {
                }

                @Override // X.InterfaceC630960OiB
                public final void i() {
                }
            };
            c630620Ohd.LJIIIIZZ = OpenOptimizeTakePhotoMaxW.OPTION_W;
            c630620Ohd.LJIIIZ = OpenOptimizeTakePhotoMaxH.OPTION_H;
            c630620Ohd.LJIL = "live-preview";
            c630620Ohd.LJJIJL = OpenOptimizeTakePhotoMaxW.OPTION_W;
            c630620Ohd.LJJIJLIJ = OpenOptimizeTakePhotoMaxH.OPTION_H;
            c630620Ohd.LJII = 15;
            c630620Ohd.LJJIJ = context.getAssets();
            List<String> list = LiveEffectContext.LJII;
            LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type = LiveEffectContextFactoryDelegate$Type.DEFAULT;
            c630620Ohd.LJJIJIIJI = C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type).LJFF();
            LiveEffectContext liveEffectContextLIZ = C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type);
            Context context2 = this.context;
            Intrinsics.checkNotNull(context2);
            c630620Ohd.LJJIJIIJIL = liveEffectContextLIZ.LJI(context2);
            c630620Ohd.LJIJI = 0;
            c630620Ohd.LJIJ = 1;
            Boolean value = C638360Ou7.LIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            c630620Ohd.LJJJJLI = value.booleanValue();
            Boolean value2 = C638370Ou8.LIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            c630620Ohd.LJJJJLL = value2.booleanValue();
            C630610Ohc c630610OhcLIZ = c630620Ohd.LIZ();
            if (c630610OhcLIZ != null) {
                try {
                    InterfaceC639450Ovs interfaceC639450OvsCreateLiveStreamWithConfig = ((IPushStreamService) ServiceManager.LJIIJ(IPushStreamService.class)).createLiveStreamWithConfig(c630610OhcLIZ);
                    LiveCore liveCore = interfaceC639450OvsCreateLiveStreamWithConfig.getLiveCore();
                    if (liveCore != null) {
                        liveCore.setDisplay(this.c);
                    }
                    interfaceC639450OvsCreateLiveStreamWithConfig.LJIIJ(true, TuplesKt.to(1, 0), null);
                    this.b = interfaceC639450OvsCreateLiveStreamWithConfig;
                    this.a = interfaceC639450OvsCreateLiveStreamWithConfig.LJIJI();
                    C0QCN c0qcn = this.d;
                    if (c0qcn != null) {
                        c0qcn.LLILII(new InterfaceC1439660nST() { // from class: X.0Ou6
                            @Override // X.InterfaceC1439660nST
                            public final void LIZLLL(C637820OtF effect) {
                                Intrinsics.checkNotNullParameter(effect, "effect");
                                effect.LIZ = this.a.a;
                            }
                        });
                    }
                } catch (NoClassDefFoundError e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro.pre2.w.liv324", "inlivstr1", "java/lang/NoClassDefFoundError", ProfileManager.VERSION);
                    InterfaceC1447900nfl interfaceC1447900nfl = this.e;
                    if (interfaceC1447900nfl != null) {
                        interfaceC1447900nfl.LJIIJJI(this.context, "LiveCameraWidget", e);
                    }
                } catch (UnsatisfiedLinkError e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.l.bro.pre2.w.liv324", "inlivstr1", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                    InterfaceC1447900nfl interfaceC1447900nfl2 = this.e;
                    if (interfaceC1447900nfl2 != null) {
                        interfaceC1447900nfl2.LJIIJJI(this.context, "LiveCameraWidget", e2);
                    }
                }
            }
        }
    }

    @Override // com.bytedance.android.live.broadcast.preview.ILiveCamera
    public final void setCustomEffect(String str, String str2) {
        InterfaceC638400OuB interfaceC638400OuB = this.a;
        if (interfaceC638400OuB != null) {
            interfaceC638400OuB.setCustomEffect(str, str2);
        }
    }

    @Override // com.bytedance.android.live.broadcast.preview.ILiveCamera
    public final int LJJIIJ(String[] strArr, String[] strArr2) {
        InterfaceC638400OuB interfaceC638400OuB = this.a;
        if (interfaceC638400OuB != null) {
            return interfaceC638400OuB.LIZIZ(strArr, strArr2);
        }
        return -1;
    }
}
