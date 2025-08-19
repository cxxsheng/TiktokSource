package X;

import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.effect.api.ILiveEffectComposerManager;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.livesdk.config.LIVECORE_VE_TEXTURE_HD;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.ss.avframework.effect.IVideoEffectProcessor;
import com.ss.avframework.livestreamv2.ILiveStream;
import com.ss.avframework.livestreamv2.filter.IFilterManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import javax.microedition.khronos.egl.EGLContext;

/* renamed from: X.0OtE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C637810OtE extends AbstractC659440Pn1 implements IFilterManager.FaceDetectListener, ILiveStream.ILiveStreamErrorListener, IFilterManager.EffectMsgListener, ILiveStream.ITextureFrameAvailableListener, IFilterManager.ExpressionDetectListener {
    public final InterfaceC638400OuB d;
    public final C630360OhD e;
    public final C631620OjF f;
    public InterfaceC637840OtH g;
    public final InterfaceC639450Ovs h;

    @Override // X.AbstractC659440Pn1
    public final void LJ() {
    }

    @Override // X.AbstractC659440Pn1
    public final void LJFF() {
    }

    @Override // X.AbstractC659440Pn1
    public final void LJII() {
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor.ExpressionDetectListener
    public final void onExpressionDetectResultCallback(IVideoEffectProcessor.ExpressionBundle[] expressionBundleArr) {
    }

    @Override // X.AbstractC659440Pn1
    public final void LIZIZ() {
        this.h.r();
    }

    @Override // X.AbstractC659440Pn1
    public final void LJIIJ() {
        this.h.c();
    }

    @Override // X.AbstractC659440Pn1
    public final void LJIIIZ() {
        InterfaceC639450Ovs interfaceC639450Ovs = this.h;
        if (!HeliosOptimize.shouldSkip(9200011, interfaceC639450Ovs)) {
            Object[] objArr = new Object[0];
            if (!HeliosOptimize.shouldSkip(9200011, interfaceC639450Ovs, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "()V");
                extraInfo.setHashTokenValue(-196474259);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(9200011, "com/bytedance/android/live/pushstream/ILiveStream", "switchVideoCapture", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        interfaceC639450Ovs.M();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0053  */
    @Override // X.AbstractC659440Pn1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ() {
        /*
            r11 = this;
            r2 = 0
            r11.c = r2
            X.0Ovs r0 = r11.h
            r0.LIZLLL(r2, r2, r2)
            X.0OuB r0 = r11.d
            r0.release()
            X.0Ovs r0 = r11.h
            r0.Y(r11)
            X.0Ovs r7 = r11.h
            r3 = 9200010(0x8c618a, float:1.289196E-38)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7)
            if (r0 != 0) goto L53
            r1 = 0
            java.lang.Object[] r8 = new java.lang.Object[r1]
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7, r8)
            if (r0 != 0) goto L53
            com.bytedance.helios.statichook.api.HeliosApiHook r3 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r3.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r10 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "()V"
            r10.<init>(r1, r0)
            r0 = 1930066959(0x730a7c0f, float:1.0971881E31)
            r10.setHashTokenValue(r0)
            r10.psm = r1
            r4 = 9200010(0x8c618a, float:1.289196E-38)
            java.lang.String r5 = "com/bytedance/android/live/pushstream/ILiveStream"
            java.lang.String r6 = "stopVideoCapture"
            java.lang.String r9 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r3.preInvoke(r4, r5, r6, r7, r8, r9, r10)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto L53
        L4d:
            X.0Ovs r0 = r11.h
            r0.setErrorListener(r2)
            return
        L53:
            r7.stopVideoCapture()
            goto L4d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C637810OtE.LIZJ():void");
    }

    @Override // X.AbstractC659440Pn1
    public final void LJIIIIZZ(InterfaceC637840OtH interfaceC637840OtH) {
        this.g = interfaceC637840OtH;
    }

    @Override // X.InterfaceC1439660nST
    public final void LIZLLL(C637820OtF c637820OtF) {
        c637820OtF.LIZ = this.d;
        c637820OtF.LIZIZ = new WeakReference<>(this.f);
        c637820OtF.LIZJ = true;
        c637820OtF.LIZLLL = true;
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor.FaceDetectListener
    public final void onFaceDetectResultCallback(final int i) {
        List<IVideoEffectProcessor.FaceDetectListener> list = this.a;
        if (list == null) {
            return;
        }
        for (int size = ((ArrayList) list).size() - 1; size >= 0; size--) {
            ((IVideoEffectProcessor.FaceDetectListener) ((ArrayList) this.a).get(size)).onFaceDetectResultCallback(i);
        }
        MainThreadPostUtils.LIZIZ(new Runnable(i) { // from class: X.0OuQ
            @Override // java.lang.Runnable
            public final void run() {
                LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type = LiveEffectContextFactoryDelegate$Type.DEFAULT;
                List<String> list2 = LiveEffectContext.LJII;
                C1435400nLb.LIZ(liveEffectContextFactoryDelegate$Type).LIZ().LLLLZ(ILiveEffectComposerManager.EffectInstanceType.DEFAULT);
            }
        });
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream.ILiveStreamErrorListener
    public final void onError(int i, int i2, Exception exc) {
        InterfaceC637840OtH interfaceC637840OtH = this.g;
        if (interfaceC637840OtH != null) {
            interfaceC637840OtH.onError(i, i2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0092  */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0OjF] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C637810OtE(android.view.SurfaceView r11, X.InterfaceC639450Ovs r12, boolean r13) {
        /*
            r10 = this;
            r10.<init>()
            r6 = r12
            r10.h = r6
            r11.getContext()
            r6.X(r11)
            r6.c()
            r6.setErrorListener(r10)
            if (r13 != 0) goto L23
            X.0OtC r0 = X.C637790OtC.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r6.enableEffect(r0)
        L23:
            java.lang.Object r0 = X.C02OF.LIZ(r10)
            com.ss.avframework.livestreamv2.filter.IFilterManager$EffectMsgListener r0 = (com.ss.avframework.livestreamv2.filter.IFilterManager.EffectMsgListener) r0
            r6.LIZLLL(r10, r10, r0)
            X.0OuB r0 = r6.LJIJI()
            r10.d = r0
            X.0OhD r1 = new X.0OhD
            boolean r0 = r6.LJIJJ()
            r1.<init>(r0)
            r10.e = r1
            X.0OjF r0 = new X.0OjF
            r0.<init>()
            r10.f = r0
            if (r13 != 0) goto L8e
            r2 = 9200009(0x8c6189, float:1.2891958E-38)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6)
            if (r0 != 0) goto L92
            r1 = 0
            java.lang.Object[] r7 = new java.lang.Object[r1]
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6, r7)
            if (r0 != 0) goto L92
            com.bytedance.helios.statichook.api.HeliosApiHook r2 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r2.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r9 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "()V"
            r9.<init>(r1, r0)
            r0 = 100760241(0x6017ab1, float:2.4352343E-35)
            r9.setHashTokenValue(r0)
            r9.psm = r1
            r3 = 9200009(0x8c6189, float:1.2891958E-38)
            java.lang.String r4 = "com/bytedance/android/live/pushstream/ILiveStream"
            java.lang.String r5 = "startVideoCapture"
            java.lang.String r8 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r2.preInvoke(r3, r4, r5, r6, r7, r8, r9)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto L92
        L7f:
            com.bytedance.android.livesdk.config.LIVECORE_VE_TEXTURE_HD r0 = com.bytedance.android.livesdk.config.LIVECORE_VE_TEXTURE_HD.INSTANCE
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r6.P(r0)
        L8e:
            r6.E(r10)
            return
        L92:
            r6.startVideoCapture()
            goto L7f
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C637810OtE.<init>(android.view.SurfaceView, X.0Ovs, boolean):void");
    }

    @Override // X.AbstractC659440Pn1
    public final int LJI(int i, int i2, int i3, String str) {
        return this.h.sendEffectMsg(i, i2, i3, str);
    }

    @Override // com.ss.avframework.effect.IVideoEffectProcessor.EffectMsgListener
    public final void onMessageReceived(final int i, final int i2, final int i3, final String str) {
        if (i == 2139095041) {
            InterfaceC637840OtH interfaceC637840OtH = this.g;
            if (interfaceC637840OtH != null) {
                interfaceC637840OtH.LIZ();
            }
            this.h.P(LIVECORE_VE_TEXTURE_HD.INSTANCE.getValue().booleanValue());
            return;
        }
        if (this.b == null) {
            return;
        }
        MainThreadPostUtils.LIZIZ(new Runnable() { // from class: X.0OtG
            @Override // java.lang.Runnable
            public final void run() {
                C637810OtE c637810OtE = this.a;
                int i4 = i;
                int i5 = i2;
                int i6 = i3;
                String str2 = str;
                InterfaceC637860OtJ interfaceC637860OtJ = c637810OtE.b;
                if (interfaceC637860OtJ != null) {
                    interfaceC637860OtJ.onMessageReceived(i4, i5, i6, str2);
                }
            }
        });
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream.ITextureFrameAvailableListener
    public final void onTextureFrameAvailable(EGLContext eGLContext, int i, boolean z, int i2, int i3, long j, float[] fArr, Object... objArr) {
        InterfaceC637850OtI interfaceC637850OtI = this.c;
        if (interfaceC637850OtI != null) {
            interfaceC637850OtI.LIZIZ(i, z ? 1 : 0, i2, i3, j, eGLContext);
        }
    }
}
