package X;

import android.view.SurfaceView;
import com.ss.avframework.effect.IVideoEffectProcessor;
import com.ss.avframework.livestreamv2.render.IRenderFilter;

/* renamed from: X.0OhE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class C630370OhE implements InterfaceC638400OuB {
    public final boolean LIZ;
    public IRenderFilter LIZIZ;

    @Override // X.InterfaceC638400OuB
    public final void LIZ(int i) {
    }

    @Override // X.InterfaceC638400OuB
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
    public final int composerSetNodes(String[] strArr, int i) {
        return -1;
    }

    @Override // X.InterfaceC638400OuB
    public final void enableMockFace(boolean z) {
    }

    @Override // X.InterfaceC638400OuB
    public final void processDoubleClickEvent(float f, float f2) {
    }

    @Override // X.InterfaceC638400OuB
    public final void processLongPressEvent(float f, float f2) {
    }

    @Override // X.InterfaceC638400OuB
    public final void processPanEvent(float f, float f2, float f3, float f4, float f5) {
    }

    @Override // X.InterfaceC638400OuB
    public final void processScaleEvent(float f, float f2) {
    }

    @Override // X.InterfaceC638400OuB
    public final void processTouchDownEvent(float f, float f2, int i) {
    }

    @Override // X.InterfaceC638400OuB
    public final void processTouchEvent(float f, float f2) {
    }

    @Override // X.InterfaceC638400OuB
    public final void processTouchEventWithTouchType(long j, float f, float f2, float f3, float f4, int i, int i2) {
    }

    @Override // X.InterfaceC638400OuB
    public final void processTouchUpEvent(float f, float f2, int i) {
    }

    @Override // X.InterfaceC638400OuB
    public final int resetFrameCostStatistics() {
        return -1;
    }

    @Override // X.InterfaceC638400OuB
    public final void setCustomEffect(String str, String str2) {
    }

    @Override // X.InterfaceC638400OuB
    public final void setSticker(String str) {
    }

    @Override // X.InterfaceC638400OuB
    public final int setStickerPaths(String[] strArr, int[] iArr, String str) {
        return -1;
    }

    @Override // X.InterfaceC638400OuB
    public void release() {
        IRenderFilter iRenderFilter = this.LIZIZ;
        if (iRenderFilter != null) {
            iRenderFilter.release();
        }
    }

    public C630370OhE(boolean z) {
        this.LIZ = z;
    }

    @Override // X.InterfaceC638400OuB
    public int LIZJ(String[] strArr) {
        IVideoEffectProcessor videoEffectManager;
        int length;
        IRenderFilter iRenderFilter = this.LIZIZ;
        if (iRenderFilter != null && (videoEffectManager = iRenderFilter.getVideoEffectManager()) != null) {
            if (strArr != null) {
                length = strArr.length;
            } else {
                length = 0;
            }
            return videoEffectManager.composerRemoveNodes(strArr, length);
        }
        return -1;
    }

    @Override // X.InterfaceC638400OuB
    public int LIZIZ(String[] strArr, String[] strArr2) {
        IVideoEffectProcessor videoEffectManager;
        int length;
        IRenderFilter iRenderFilter = this.LIZIZ;
        if (iRenderFilter != null && (videoEffectManager = iRenderFilter.getVideoEffectManager()) != null) {
            if (strArr != null) {
                length = strArr.length;
            } else {
                length = 0;
            }
            return videoEffectManager.composerAppendNodesWithTags(strArr, length, strArr2);
        }
        return -1;
    }

    @Override // X.InterfaceC638400OuB
    public int composerSetMode(int i, int i2) {
        IVideoEffectProcessor videoEffectManager;
        IRenderFilter iRenderFilter = this.LIZIZ;
        if (iRenderFilter != null && (videoEffectManager = iRenderFilter.getVideoEffectManager()) != null) {
            return videoEffectManager.composerSetMode(1, 0);
        }
        return -1;
    }

    public int LJ(String[] strArr, int i, String[] strArr2) {
        IVideoEffectProcessor videoEffectManager;
        IRenderFilter iRenderFilter = this.LIZIZ;
        if (iRenderFilter != null && (videoEffectManager = iRenderFilter.getVideoEffectManager()) != null) {
            return videoEffectManager.composerSetNodesWithTags(strArr, i, strArr2);
        }
        return -1;
    }

    @Override // X.InterfaceC638400OuB
    public void sendEffectMsg(int i, int i2, int i3, String str) {
        IVideoEffectProcessor videoEffectManager;
        IRenderFilter iRenderFilter = this.LIZIZ;
        if (iRenderFilter != null && (videoEffectManager = iRenderFilter.getVideoEffectManager()) != null) {
            videoEffectManager.sendEffectMsg(i, i2, i3, str);
        }
    }
}
