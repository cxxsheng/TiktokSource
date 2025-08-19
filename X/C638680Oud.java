package X;

import android.view.SurfaceView;
import com.bytedance.android.live.effect.api.ILiveEffectComposerManager;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Oud, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class C638680Oud implements InterfaceC1433380nIL {
    public C638690Oue LIZ;
    public C638640OuZ LIZIZ;
    public C638700Ouf LIZJ;

    @Override // X.InterfaceC1433380nIL
    public final void LIZ(boolean z) {
    }

    @Override // X.InterfaceC1433380nIL
    public final void LIZJ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // X.InterfaceC1433380nIL
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC1433380nIL
    public final void sendLog(String eventName, HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(map, "map");
    }

    @Override // X.InterfaceC1433380nIL
    public final InterfaceC1433370nIK LIZIZ() {
        if (this.LIZ == null) {
            this.LIZ = new C638690Oue();
        }
        C638690Oue c638690Oue = this.LIZ;
        Intrinsics.checkNotNull(c638690Oue);
        return c638690Oue;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0OuZ] */
    @Override // X.InterfaceC1433380nIL
    public InterfaceC1435770nMC LJ() {
        if (this.LIZIZ == null) {
            this.LIZIZ = new InterfaceC1435770nMC() { // from class: X.0OuZ
                @Override // X.InterfaceC1435770nMC
                public final void LIZ(int i) {
                }

                @Override // X.InterfaceC1435770nMC
                public final void LIZIZ(C638600OuV msg, ILiveEffectComposerManager.EffectInstanceType effectInstanceType) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    Intrinsics.checkNotNullParameter(effectInstanceType, "effectInstanceType");
                }

                @Override // X.InterfaceC1435770nMC
                public final int LIZJ() {
                    return 0;
                }

                @Override // X.InterfaceC1435770nMC
                public final int LIZLLL(String[] strArr) {
                    return 0;
                }

                @Override // X.InterfaceC1435770nMC
                public final int LJ(String[] strArr, ILiveEffectComposerManager.EffectInstanceType effectInstanceType) {
                    Intrinsics.checkNotNullParameter(effectInstanceType, "effectInstanceType");
                    return 0;
                }

                @Override // X.InterfaceC1435770nMC
                public final int LJFF(boolean z, ILiveEffectComposerManager.EffectInstanceType effectInstanceType) {
                    Intrinsics.checkNotNullParameter(effectInstanceType, "effectInstanceType");
                    return 0;
                }

                @Override // X.InterfaceC1435770nMC
                public final int LJI(String[] strArr, String[] strArr2, ILiveEffectComposerManager.EffectInstanceType effectInstanceType) {
                    Intrinsics.checkNotNullParameter(effectInstanceType, "effectInstanceType");
                    return 0;
                }

                @Override // X.InterfaceC1435770nMC
                public final int LJIIIZ(Boolean bool, String str, String str2) {
                    return 0;
                }

                @Override // X.InterfaceC1435770nMC
                public final void LJJJZ() {
                }

                @Override // X.InterfaceC1435770nMC
                public final void LJJL() {
                }

                @Override // X.InterfaceC1435770nMC
                public final void LJJLI(SurfaceView surfaceView) {
                }

                @Override // X.InterfaceC1435770nMC
                public final void LJJLIIIIJ() {
                }

                @Override // X.InterfaceC1435770nMC
                public final void LJJLIIIJ() {
                }

                @Override // X.InterfaceC1435770nMC
                public final int hide() {
                    return 0;
                }

                @Override // X.InterfaceC1435770nMC
                public final boolean isInit() {
                    return false;
                }

                @Override // X.InterfaceC1435770nMC
                public final int resetFrameCostStatistics() {
                    return 0;
                }

                @Override // X.InterfaceC1435770nMC
                public final int setStickerPaths(String[] strArr, int[] iArr, String str) {
                    return 0;
                }
            };
        }
        C638640OuZ c638640OuZ = this.LIZIZ;
        Intrinsics.checkNotNull(c638640OuZ);
        return c638640OuZ;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0Ouf] */
    @Override // X.InterfaceC1433380nIL
    public final InterfaceC1449320ni3 LJFF() {
        if (this.LIZJ == null) {
            this.LIZJ = new InterfaceC1449320ni3() { // from class: X.0Ouf
                @Override // X.InterfaceC1449320ni3
                public final void processDoubleClickEvent(float f, float f2) {
                }

                @Override // X.InterfaceC1449320ni3
                public final void processLongPressEvent(float f, float f2) {
                }

                @Override // X.InterfaceC1449320ni3
                public final void processPanEvent(float f, float f2, float f3, float f4, float f5) {
                }

                @Override // X.InterfaceC1449320ni3
                public final void processScaleEvent(float f, float f2) {
                }

                @Override // X.InterfaceC1449320ni3
                public final void processTouchDownEvent(float f, float f2, int i) {
                }

                @Override // X.InterfaceC1449320ni3
                public final void processTouchEvent(float f, float f2) {
                }

                @Override // X.InterfaceC1449320ni3
                public final void processTouchEventWithTouchType(long j, float f, float f2, float f3, float f4, int i, int i2) {
                }

                @Override // X.InterfaceC1449320ni3
                public final void processTouchUpEvent(float f, float f2, int i) {
                }
            };
        }
        C638700Ouf c638700Ouf = this.LIZJ;
        Intrinsics.checkNotNull(c638700Ouf);
        return c638700Ouf;
    }
}
