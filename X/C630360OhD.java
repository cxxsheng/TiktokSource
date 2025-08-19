package X;

import com.ss.avframework.effect.IVideoEffectProcessor;
import com.ss.avframework.livestreamv2.render.IRenderFilter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OhD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C630360OhD extends C630370OhE {
    public InterfaceC630440OhL LIZJ;

    @Override // X.C630370OhE, X.InterfaceC638400OuB
    public final void release() {
        if (this.LIZ) {
            InterfaceC630440OhL interfaceC630440OhL = this.LIZJ;
            if (interfaceC630440OhL != null) {
                interfaceC630440OhL.release();
                return;
            }
            return;
        }
        IRenderFilter iRenderFilter = this.LIZIZ;
        if (iRenderFilter == null) {
            return;
        }
        iRenderFilter.release();
    }

    public C630360OhD(boolean z) {
        super(z);
    }

    @Override // X.C630370OhE, X.InterfaceC638400OuB
    public final int LIZJ(String[] strArr) {
        IVideoEffectProcessor videoEffectManager;
        InterfaceC630350OhC effect;
        int length = 0;
        if (this.LIZ) {
            InterfaceC630440OhL interfaceC630440OhL = this.LIZJ;
            if (interfaceC630440OhL == null || (effect = interfaceC630440OhL.getEffect()) == null) {
                return -1;
            }
            if (strArr != null) {
                length = strArr.length;
            }
            return effect.composerRemoveNodes(strArr, length);
        }
        IRenderFilter iRenderFilter = this.LIZIZ;
        if (iRenderFilter == null || (videoEffectManager = iRenderFilter.getVideoEffectManager()) == null) {
            return -1;
        }
        if (strArr != null) {
            length = strArr.length;
        }
        return videoEffectManager.composerRemoveNodes(strArr, length);
    }

    public final void LJFF(C630380OhF config) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (this.LIZ) {
            InterfaceC630440OhL interfaceC630440OhL = this.LIZJ;
            if (interfaceC630440OhL != null) {
                interfaceC630440OhL.LIZ(config);
                return;
            }
            return;
        }
        IRenderFilter.RenderFilterConfig renderFilterConfig = new IRenderFilter.RenderFilterConfig();
        renderFilterConfig.effectABInfo = config.LIZIZ;
        renderFilterConfig.effectABLicense = config.LIZJ;
        renderFilterConfig.effectPlatformConfig = config.LIZ;
        IRenderFilter iRenderFilter = this.LIZIZ;
        if (iRenderFilter == null) {
            return;
        }
        iRenderFilter.init(renderFilterConfig);
    }

    @Override // X.C630370OhE, X.InterfaceC638400OuB
    public final int LIZIZ(String[] strArr, String[] strArr2) {
        IVideoEffectProcessor videoEffectManager;
        InterfaceC630350OhC effect;
        int length = 0;
        if (this.LIZ) {
            InterfaceC630440OhL interfaceC630440OhL = this.LIZJ;
            if (interfaceC630440OhL == null || (effect = interfaceC630440OhL.getEffect()) == null) {
                return -1;
            }
            if (strArr != null) {
                length = strArr.length;
            }
            return effect.composerAppendNodesWithTags(strArr, length, strArr2);
        }
        IRenderFilter iRenderFilter = this.LIZIZ;
        if (iRenderFilter == null || (videoEffectManager = iRenderFilter.getVideoEffectManager()) == null) {
            return -1;
        }
        if (strArr != null) {
            length = strArr.length;
        }
        return videoEffectManager.composerAppendNodesWithTags(strArr, length, strArr2);
    }

    @Override // X.C630370OhE, X.InterfaceC638400OuB
    public final int composerSetMode(int i, int i2) {
        IVideoEffectProcessor videoEffectManager;
        InterfaceC630350OhC effect;
        if (this.LIZ) {
            InterfaceC630440OhL interfaceC630440OhL = this.LIZJ;
            if (interfaceC630440OhL == null || (effect = interfaceC630440OhL.getEffect()) == null) {
                return -1;
            }
            return effect.composerSetMode(1, 0);
        }
        IRenderFilter iRenderFilter = this.LIZIZ;
        if (iRenderFilter == null || (videoEffectManager = iRenderFilter.getVideoEffectManager()) == null) {
            return -1;
        }
        return videoEffectManager.composerSetMode(1, 0);
    }

    @Override // X.C630370OhE
    public final int LJ(String[] strArr, int i, String[] strArr2) {
        IVideoEffectProcessor videoEffectManager;
        InterfaceC630350OhC effect;
        if (this.LIZ) {
            InterfaceC630440OhL interfaceC630440OhL = this.LIZJ;
            if (interfaceC630440OhL == null || (effect = interfaceC630440OhL.getEffect()) == null) {
                return -1;
            }
            return effect.composerSetNodesWithTags(strArr, i, strArr2);
        }
        IRenderFilter iRenderFilter = this.LIZIZ;
        if (iRenderFilter == null || (videoEffectManager = iRenderFilter.getVideoEffectManager()) == null) {
            return -1;
        }
        return videoEffectManager.composerSetNodesWithTags(strArr, i, strArr2);
    }

    public final void LJI(IVideoEffectProcessor.FaceDetectListener faceDetectListener, IVideoEffectProcessor.ExpressionDetectListener expressionDetectListener, IVideoEffectProcessor.EffectMsgListener effectMsgListener) {
        IVideoEffectProcessor videoEffectManager;
        IVideoEffectProcessor videoEffectManager2;
        IVideoEffectProcessor videoEffectManager3;
        InterfaceC630350OhC effect;
        InterfaceC630350OhC effect2;
        InterfaceC630350OhC effect3;
        if (this.LIZ) {
            InterfaceC630440OhL interfaceC630440OhL = this.LIZJ;
            if (interfaceC630440OhL != null && (effect3 = interfaceC630440OhL.getEffect()) != null) {
                effect3.setFaceDetectListener(faceDetectListener);
            }
            InterfaceC630440OhL interfaceC630440OhL2 = this.LIZJ;
            if (interfaceC630440OhL2 != null && (effect2 = interfaceC630440OhL2.getEffect()) != null) {
                effect2.setExpressionDetectListener(expressionDetectListener);
            }
            InterfaceC630440OhL interfaceC630440OhL3 = this.LIZJ;
            if (interfaceC630440OhL3 != null && (effect = interfaceC630440OhL3.getEffect()) != null) {
                effect.setEffectMsgListener(effectMsgListener);
                return;
            }
            return;
        }
        IRenderFilter iRenderFilter = this.LIZIZ;
        if (iRenderFilter != null && (videoEffectManager3 = iRenderFilter.getVideoEffectManager()) != null) {
            videoEffectManager3.setFaceDetectListener(faceDetectListener);
        }
        IRenderFilter iRenderFilter2 = this.LIZIZ;
        if (iRenderFilter2 != null && (videoEffectManager2 = iRenderFilter2.getVideoEffectManager()) != null) {
            videoEffectManager2.setExpressionDetectListener(expressionDetectListener);
        }
        IRenderFilter iRenderFilter3 = this.LIZIZ;
        if (iRenderFilter3 == null || (videoEffectManager = iRenderFilter3.getVideoEffectManager()) == null) {
            return;
        }
        videoEffectManager.setEffectMsgListener(effectMsgListener);
    }

    @Override // X.C630370OhE, X.InterfaceC638400OuB
    public final void sendEffectMsg(int i, int i2, int i3, String str) {
        IVideoEffectProcessor videoEffectManager;
        InterfaceC630350OhC effect;
        if (this.LIZ) {
            InterfaceC630440OhL interfaceC630440OhL = this.LIZJ;
            if (interfaceC630440OhL != null && (effect = interfaceC630440OhL.getEffect()) != null) {
                effect.sendEffectMsg(i, i2, i3, str);
                return;
            }
            return;
        }
        IRenderFilter iRenderFilter = this.LIZIZ;
        if (iRenderFilter == null || (videoEffectManager = iRenderFilter.getVideoEffectManager()) == null) {
            return;
        }
        videoEffectManager.sendEffectMsg(i, i2, i3, str);
    }
}
