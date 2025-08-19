package X;

import android.view.MotionEvent;
import android.view.SurfaceView;
import com.bytedance.android.live.broadcast.link.effect.DigitAvatarEffectHelper;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pmz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C659420Pmz extends SurfaceView implements InterfaceC314930CGa {
    public final AbstractC659440Pn1 a;
    public final InterfaceC639450Ovs b;
    public boolean c;
    public Disposable d;
    public boolean e;
    public final Set<InterfaceC659450Pn2> f;
    public C0QCN g;
    public boolean h;

    @Override // X.InterfaceC314930CGa
    public SurfaceView getSurfaceView() {
        return this;
    }

    public final C0QCN getBroadcastEffectService() {
        return this.g;
    }

    @Override // X.InterfaceC314930CGa
    public InterfaceC639450Ovs getLiveStream() {
        return this.b;
    }

    @Override // X.InterfaceC314930CGa
    public final void pause() {
        this.a.LJ();
        this.b.pause("avatar pause");
    }

    @Override // X.InterfaceC314930CGa
    public final void closeCamera() {
        if (!this.h) {
            return;
        }
        this.h = false;
        InterfaceC639450Ovs interfaceC639450Ovs = this.b;
        if (!HeliosOptimize.shouldSkip(9200011, interfaceC639450Ovs)) {
            Object[] objArr = {0};
            if (!HeliosOptimize.shouldSkip(9200011, interfaceC639450Ovs, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(I)V");
                extraInfo.setHashTokenValue(1431054336);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(9200011, "com/bytedance/android/live/pushstream/ILiveStream", "switchVideoCapture", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        interfaceC639450Ovs.switchVideoCapture(0);
    }

    @Override // X.InterfaceC314930CGa
    public final void release() {
        Disposable disposable = this.d;
        if (disposable != null) {
            disposable.dispose();
        }
        DigitAvatarEffectHelper.LIZIZ.getValue().getClass();
        List<String> list = LiveEffectContext.LJII;
        C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DIGIT_AVATAR).LIZ().release(false);
        this.a.LJ();
        this.a.LIZJ();
        this.b.pause("avatar release");
        this.b.release();
        onDetachedFromWindow();
        ((HashSet) this.f).clear();
    }

    @Override // X.InterfaceC314930CGa
    public final void resume() {
        this.a.LJFF();
        InterfaceC639450Ovs interfaceC639450Ovs = this.b;
        if (!HeliosOptimize.shouldSkip(9200004, interfaceC639450Ovs)) {
            Object[] objArr = {"avatar resume"};
            if (!HeliosOptimize.shouldSkip(9200004, interfaceC639450Ovs, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)V");
                extraInfo.setHashTokenValue(799390960);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(9200004, "com/bytedance/android/live/pushstream/ILiveStream", "resume", interfaceC639450Ovs, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        interfaceC639450Ovs.resume("avatar resume");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0087  */
    @Override // X.InterfaceC314930CGa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void openCamera() {
        /*
            r12 = this;
            boolean r0 = r12.h
            if (r0 == 0) goto L5
            return
        L5:
            r3 = 1
            r12.h = r3
            X.0Ovs r8 = r12.b
            r4 = 9200011(0x8c618b, float:1.2891961E-38)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r8)
            r2 = 1606642386(0x5fc36ad2, float:2.8162596E19)
            r1 = 0
            if (r0 != 0) goto L87
            java.lang.Object[] r9 = new java.lang.Object[r3]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r9[r1] = r0
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r8, r9)
            if (r0 != 0) goto L87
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
            if (r0 == 0) goto L87
        L49:
            boolean r0 = r12.e
            if (r0 != 0) goto L86
            r12.e = r3
            X.0Ovs r7 = r12.b
            r3 = 9200009(0x8c6189, float:1.2891958E-38)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7)
            if (r0 != 0) goto L8b
            java.lang.Object[] r8 = new java.lang.Object[r1]
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7, r8)
            if (r0 != 0) goto L8b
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
            if (r0 == 0) goto L8b
        L86:
            return
        L87:
            r8.switchVideoCapture(r3)
            goto L49
        L8b:
            r7.startVideoCapture()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C659420Pmz.openCamera():void");
    }

    public final void setBroadcastEffectService(C0QCN c0qcn) {
        this.g = c0qcn;
    }

    @Override // X.InterfaceC314930CGa
    public final void LIZ(InterfaceC659450Pn2 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((HashSet) this.f).remove(listener);
    }

    @Override // X.InterfaceC314930CGa
    public final void LIZIZ(InterfaceC659450Pn2 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((HashSet) this.f).add(listener);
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro.w.DigitAvatarPreView", "com_bytedance_android_live_broadcast_widget_DigitAvatarPreView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0174  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C659420Pmz(android.content.Context r18) {
        /*
            Method dump skipped, instructions count: 384
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C659420Pmz.<init>(android.content.Context):void");
    }
}
