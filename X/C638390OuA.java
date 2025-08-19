package X;

import android.view.SurfaceView;
import com.bytedance.android.live.broadcast.stream.capture.effect.StickerEffectHandler;
import com.bytedance.android.live.effect.api.ILiveEffectComposerManager;
import com.bytedance.android.liveffect.EffectWrapper;
import com.bytedance.android.livesdk.config.LIVE_EFFECT_NEW_ENGINE_CONFIG;
import com.ss.avframework.effect.IVideoEffectProcessor;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0OuA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C638390OuA implements InterfaceC1435770nMC {
    public final StickerEffectHandler LIZ;

    @Override // X.InterfaceC1435770nMC
    public final boolean isInit() {
        return this.LIZ.isInit();
    }

    @Override // X.InterfaceC1435770nMC
    public final int LIZJ() {
        if (!this.LIZ.isInit()) {
            return -1000;
        }
        return this.LIZ.LIZJ();
    }

    @Override // X.InterfaceC1435770nMC
    public final void LJJL() {
        InterfaceC638400OuB interfaceC638400OuB;
        if (this.LIZ.isInit() && (interfaceC638400OuB = this.LIZ.LIZ) != null) {
            interfaceC638400OuB.LJJL();
        }
    }

    @Override // X.InterfaceC1435770nMC
    public final void LJJLIIIIJ() {
        InterfaceC638400OuB interfaceC638400OuB;
        if (this.LIZ.isInit() && (interfaceC638400OuB = this.LIZ.LIZ) != null) {
            interfaceC638400OuB.LJJLIIIIJ();
        }
    }

    @Override // X.InterfaceC1435770nMC
    public final void LJJLIIIJ() {
        InterfaceC638400OuB interfaceC638400OuB;
        if (this.LIZ.isInit() && (interfaceC638400OuB = this.LIZ.LIZ) != null) {
            interfaceC638400OuB.LJJLIIIJ();
        }
    }

    @Override // X.InterfaceC1435770nMC
    public final int hide() {
        if (!this.LIZ.isInit()) {
            return -1000;
        }
        this.LIZ.hide();
        return 0;
    }

    @Override // X.InterfaceC1435770nMC
    public final int resetFrameCostStatistics() {
        if (!this.LIZ.isInit()) {
            return -1000;
        }
        return this.LIZ.resetFrameCostStatistics();
    }

    @Override // X.InterfaceC1435770nMC
    public final void LJJJZ() {
        boolean z;
        if (!this.LIZ.isInit()) {
            return;
        }
        StickerEffectHandler stickerEffectHandler = this.LIZ;
        stickerEffectHandler.getClass();
        C630380OhF c630380OhF = new C630380OhF();
        JSONObject jSONObjectLIZ = C645200PCh.LIZ.LIZ();
        if (jSONObjectLIZ == null) {
            jSONObjectLIZ = new JSONObject();
        }
        c630380OhF.LIZIZ = jSONObjectLIZ;
        String value = LIVE_EFFECT_NEW_ENGINE_CONFIG.INSTANCE.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        String str = value;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        c630380OhF.LIZ = str;
        C630360OhD c630360OhDLJIIJ = stickerEffectHandler.LJIIJ();
        if (c630360OhDLJIIJ != null && c630360OhDLJIIJ.LIZ) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C630470OhO c630470OhO = EffectWrapper.Companion;
            JSONObject jSONObject = c630380OhF.LIZIZ;
            c630470OhO.getClass();
            C630470OhO.LIZ(jSONObject, "live");
        } else {
            com.ss.avframework.effect.EffectWrapper.setEffectABInfoWithLicense(c630380OhF.LIZIZ, "live");
        }
        C630360OhD c630360OhDLJIIJ2 = stickerEffectHandler.LJIIJ();
        if (c630360OhDLJIIJ2 != null) {
            c630360OhDLJIIJ2.LJFF(c630380OhF);
        }
        C630360OhD c630360OhDLJIIJ3 = stickerEffectHandler.LJIIJ();
        if (c630360OhDLJIIJ3 != null) {
            c630360OhDLJIIJ3.LJI((IVideoEffectProcessor.FaceDetectListener) stickerEffectHandler.LJI.getValue(), (IVideoEffectProcessor.ExpressionDetectListener) stickerEffectHandler.LJII.getValue(), (IVideoEffectProcessor.EffectMsgListener) stickerEffectHandler.LJFF.getValue());
            c630360OhDLJIIJ3.composerSetMode(1, 0);
        }
    }

    public C638390OuA(StickerEffectHandler liveStickerEffect) {
        Intrinsics.checkNotNullParameter(liveStickerEffect, "liveStickerEffect");
        this.LIZ = liveStickerEffect;
    }

    @Override // X.InterfaceC1435770nMC
    public final void LIZ(int i) {
        InterfaceC638400OuB interfaceC638400OuB;
        if (this.LIZ.isInit() && (interfaceC638400OuB = this.LIZ.LIZ) != null) {
            interfaceC638400OuB.LIZ(i);
        }
    }

    @Override // X.InterfaceC1435770nMC
    public final int LIZLLL(String[] nodePaths) {
        Intrinsics.checkNotNullParameter(nodePaths, "nodePaths");
        if (!this.LIZ.isInit()) {
            return -1000;
        }
        return this.LIZ.LIZLLL(nodePaths);
    }

    @Override // X.InterfaceC1435770nMC
    public final void LJJLI(SurfaceView surfaceView) {
        InterfaceC638400OuB interfaceC638400OuB;
        if (this.LIZ.isInit() && (interfaceC638400OuB = this.LIZ.LIZ) != null) {
            interfaceC638400OuB.LJJLI(surfaceView);
        }
    }

    @Override // X.InterfaceC1435770nMC
    public final void LIZIZ(C638600OuV msg, ILiveEffectComposerManager.EffectInstanceType effectInstanceType) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(effectInstanceType, "effectInstanceType");
        if (!this.LIZ.isInit()) {
            return;
        }
        this.LIZ.LIZIZ(msg, effectInstanceType);
    }

    @Override // X.InterfaceC1435770nMC
    public final int LJFF(boolean z, ILiveEffectComposerManager.EffectInstanceType effectInstanceType) {
        Intrinsics.checkNotNullParameter(effectInstanceType, "effectInstanceType");
        if (effectInstanceType != ILiveEffectComposerManager.EffectInstanceType.DEFAULT) {
            return 0;
        }
        if (!this.LIZ.isInit()) {
            return -1000;
        }
        this.LIZ.LJFF(z, effectInstanceType);
        return 0;
    }

    @Override // X.InterfaceC1435770nMC
    public final int LJ(String[] nodePaths, ILiveEffectComposerManager.EffectInstanceType effectInstanceType) {
        Intrinsics.checkNotNullParameter(nodePaths, "nodePaths");
        Intrinsics.checkNotNullParameter(effectInstanceType, "effectInstanceType");
        if (!this.LIZ.isInit()) {
            return -1000;
        }
        if (nodePaths.length == 0) {
            return 0;
        }
        return this.LIZ.LJ(nodePaths, effectInstanceType);
    }

    @Override // X.InterfaceC1435770nMC
    public final int LJIIIZ(Boolean bool, String renderCacheKey, String resPath) {
        boolean zBooleanValue = bool.booleanValue();
        Intrinsics.checkNotNullParameter(renderCacheKey, "renderCacheKey");
        Intrinsics.checkNotNullParameter(resPath, "resPath");
        if (!this.LIZ.isInit()) {
            return -1000;
        }
        this.LIZ.LJII(renderCacheKey, resPath, zBooleanValue);
        return 0;
    }

    @Override // X.InterfaceC1435770nMC
    public final int setStickerPaths(String[] strArr, int[] iArr, String str) {
        InterfaceC638400OuB interfaceC638400OuB;
        if (!this.LIZ.isInit() || (interfaceC638400OuB = this.LIZ.LIZ) == null) {
            return 0;
        }
        return interfaceC638400OuB.setStickerPaths(strArr, iArr, str);
    }

    @Override // X.InterfaceC1435770nMC
    public final int LJI(String[] nodePaths, String[] extra, ILiveEffectComposerManager.EffectInstanceType effectInstanceType) {
        Intrinsics.checkNotNullParameter(nodePaths, "nodePaths");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(effectInstanceType, "effectInstanceType");
        if (!this.LIZ.isInit()) {
            return -1000;
        }
        if (nodePaths.length == 0) {
            return 0;
        }
        return this.LIZ.LJIIIIZZ(nodePaths, extra, effectInstanceType);
    }
}
