package X;

import android.view.SurfaceView;
import com.bytedance.velivepusher.app.VeLiveVideoEffectManagerExt;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ogh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1486920ogh implements InterfaceC638400OuB {
    public final VeLiveVideoEffectManagerExt LIZ;
    public boolean LIZIZ;

    @Override // X.InterfaceC638400OuB
    public final void LIZ(int i) {
    }

    @Override // X.InterfaceC638400OuB
    @Deprecated(message = "Deprecated", replaceWith = @ReplaceWith(expression = "composerSetNodesWithTags()", imports = {}))
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC638400OuB
    public final void LJJL() {
    }

    @Override // X.InterfaceC638400OuB
    public final void LJJLI(SurfaceView surfaceView) {
    }

    @Override // X.InterfaceC638400OuB
    public final void LJJLIIIIJ() {
    }

    @Override // X.InterfaceC638400OuB
    public final void LJJLIIIJ() {
    }

    @Override // X.InterfaceC638400OuB
    @Deprecated(message = "Covered by livePusher")
    public final int composerSetMode(int i, int i2) {
        return -1;
    }

    @Override // X.InterfaceC638400OuB
    @Deprecated(message = "Deprecated", replaceWith = @ReplaceWith(expression = "composerSetNodesWithTags()", imports = {}))
    public final int composerSetNodes(String[] strArr, int i) {
        return -1;
    }

    @Override // X.InterfaceC638400OuB
    public final void release() {
        this.LIZIZ = true;
    }

    @Override // X.InterfaceC638400OuB
    @Deprecated(message = "Deprecated", replaceWith = @ReplaceWith(expression = "composerSetNodesWithTags()", imports = {}))
    public final void setSticker(String str) {
    }

    @Override // X.InterfaceC638400OuB
    public final int setStickerPaths(String[] strArr, int[] iArr, String str) {
        return -2;
    }

    @Override // X.InterfaceC638400OuB
    public final int resetFrameCostStatistics() {
        if (this.LIZIZ) {
            return -3;
        }
        return -2;
    }

    public C1486920ogh(VeLiveVideoEffectManagerExt effectManager) {
        Intrinsics.checkNotNullParameter(effectManager, "effectManager");
        this.LIZ = effectManager;
    }

    @Override // X.InterfaceC638400OuB
    public final int LIZJ(String[] strArr) {
        if (this.LIZIZ) {
            return -3;
        }
        this.LIZ.removeComposeNodes(strArr);
        return 0;
    }

    @Override // X.InterfaceC638400OuB
    public final void enableMockFace(boolean z) {
        if (this.LIZIZ) {
            return;
        }
        this.LIZ.enableMockFace(z);
    }

    @Override // X.InterfaceC638400OuB
    public final int LIZIZ(String[] strArr, String[] strArr2) {
        if (this.LIZIZ) {
            return -3;
        }
        this.LIZ.appendComposeNodesWithTags(strArr, strArr.length, strArr2);
        return 0;
    }

    @Override // X.InterfaceC638400OuB
    public final void processDoubleClickEvent(float f, float f2) {
        if (this.LIZIZ) {
            return;
        }
        this.LIZ.processDoubleClickEvent(f, f2);
    }

    @Override // X.InterfaceC638400OuB
    public final void processLongPressEvent(float f, float f2) {
        if (this.LIZIZ) {
            return;
        }
        this.LIZ.processLongPressEvent(f, f2);
    }

    @Override // X.InterfaceC638400OuB
    public final void processScaleEvent(float f, float f2) {
        if (this.LIZIZ) {
            return;
        }
        this.LIZ.processScaleEvent(f, f2);
    }

    @Override // X.InterfaceC638400OuB
    public final void processTouchEvent(float f, float f2) {
        if (this.LIZIZ) {
            return;
        }
        this.LIZ.processTouchEvent(f, f2);
    }

    @Override // X.InterfaceC638400OuB
    public final void setCustomEffect(String str, String str2) {
        if (this.LIZIZ) {
            return;
        }
        this.LIZ.setCustomEffect(str, str2);
    }

    @Override // X.InterfaceC638400OuB
    public final void processTouchDownEvent(float f, float f2, int i) {
        if (this.LIZIZ) {
            return;
        }
        this.LIZ.processTouchDownEvent(f, f2, i);
    }

    @Override // X.InterfaceC638400OuB
    public final void processTouchUpEvent(float f, float f2, int i) {
        if (this.LIZIZ) {
            return;
        }
        this.LIZ.processTouchUpEvent(f, f2, i);
    }

    @Override // X.InterfaceC638400OuB
    public final void sendEffectMsg(int i, int i2, int i3, String str) {
        if (this.LIZIZ) {
            return;
        }
        this.LIZ.sendEffectMsg(i, i2, i3, str);
    }

    @Override // X.InterfaceC638400OuB
    public final void processPanEvent(float f, float f2, float f3, float f4, float f5) {
        if (this.LIZIZ) {
            return;
        }
        this.LIZ.processPanEvent(f, f2, f3, f4, f5);
    }

    @Override // X.InterfaceC638400OuB
    public final void processTouchEventWithTouchType(long j, float f, float f2, float f3, float f4, int i, int i2) {
        if (this.LIZIZ) {
            return;
        }
        this.LIZ.processTouchEventWithTouchType(j, f, f2, f3, f4, i, i2);
    }
}
