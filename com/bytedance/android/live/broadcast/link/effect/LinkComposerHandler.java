package com.bytedance.android.live.broadcast.link.effect;

import X.C630360OhD;
import X.C630380OhF;
import X.C630470OhO;
import X.C637820OtF;
import X.C638510OuM;
import X.C638600OuV;
import X.C645200PCh;
import X.InterfaceC1435770nMC;
import X.InterfaceC638400OuB;
import android.view.SurfaceView;
import com.bytedance.android.live.effect.api.ILiveEffectComposerManager;
import com.bytedance.android.liveffect.EffectWrapper;
import com.bytedance.android.livesdk.config.LIVE_EFFECT_NEW_ENGINE_CONFIG;
import com.ss.avframework.effect.IVideoEffectProcessor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class LinkComposerHandler extends C637820OtF implements InterfaceC1435770nMC {
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(9));
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 14));
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 15));
    public final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(10));

    @Override // X.InterfaceC1435770nMC
    public final void LIZ(int i) {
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
    public final int setStickerPaths(String[] strArr, int[] iArr, String str) {
        return 0;
    }

    @Override // X.InterfaceC1435770nMC
    public final boolean isInit() {
        if (this.LIZ != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1435770nMC
    public final int LIZJ() {
        InterfaceC638400OuB interfaceC638400OuB = this.LIZ;
        if (interfaceC638400OuB != null) {
            return interfaceC638400OuB.composerSetMode(1, 0);
        }
        return -1000;
    }

    @Override // X.InterfaceC1435770nMC
    public final int hide() {
        InterfaceC638400OuB interfaceC638400OuB = this.LIZ;
        if (interfaceC638400OuB == null) {
            return -1000;
        }
        interfaceC638400OuB.setSticker(null);
        return 0;
    }

    @Override // X.InterfaceC1435770nMC
    public final int resetFrameCostStatistics() {
        InterfaceC638400OuB interfaceC638400OuB = this.LIZ;
        if (interfaceC638400OuB != null) {
            return interfaceC638400OuB.resetFrameCostStatistics();
        }
        return -1000;
    }

    @Override // X.InterfaceC1435770nMC
    public final void LJJJZ() {
        boolean z;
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
        C630360OhD c630360OhDLJIIJ = LJIIJ();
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
        C630360OhD c630360OhDLJIIJ2 = LJIIJ();
        if (c630360OhDLJIIJ2 != null) {
            c630360OhDLJIIJ2.LJFF(c630380OhF);
        }
        C630360OhD c630360OhDLJIIJ3 = LJIIJ();
        if (c630360OhDLJIIJ3 != null) {
            c630360OhDLJIIJ3.LJI((IVideoEffectProcessor.FaceDetectListener) this.LJI.getValue(), (IVideoEffectProcessor.ExpressionDetectListener) this.LJII.getValue(), (IVideoEffectProcessor.EffectMsgListener) this.LJFF.getValue());
            c630360OhDLJIIJ3.composerSetMode(1, 0);
        }
    }

    @Override // X.InterfaceC1435770nMC
    public final int LIZLLL(String[] strArr) {
        InterfaceC638400OuB interfaceC638400OuB = this.LIZ;
        if (interfaceC638400OuB != null) {
            return interfaceC638400OuB.composerSetNodes(strArr, strArr.length);
        }
        return -1000;
    }

    public final InterfaceC638400OuB LJIIJJI(ILiveEffectComposerManager.EffectInstanceType effectInstanceType) {
        int i = C638510OuM.LIZ[effectInstanceType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return null;
            }
            return LJIIJ();
        }
        return this.LIZ;
    }

    @Override // X.InterfaceC1435770nMC
    public final void LIZIZ(C638600OuV msg, ILiveEffectComposerManager.EffectInstanceType effectInstanceType) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(effectInstanceType, "effectInstanceType");
        InterfaceC638400OuB interfaceC638400OuBLJIIJJI = LJIIJJI(effectInstanceType);
        if (interfaceC638400OuBLJIIJJI != null) {
            interfaceC638400OuBLJIIJJI.sendEffectMsg(msg.LIZ, msg.LIZIZ, msg.LIZJ, msg.LIZLLL);
        }
    }

    @Override // X.InterfaceC1435770nMC
    public final int LJ(String[] strArr, ILiveEffectComposerManager.EffectInstanceType effectInstanceType) {
        Intrinsics.checkNotNullParameter(effectInstanceType, "effectInstanceType");
        InterfaceC638400OuB interfaceC638400OuBLJIIJJI = LJIIJJI(effectInstanceType);
        if (interfaceC638400OuBLJIIJJI != null) {
            return interfaceC638400OuBLJIIJJI.LIZJ(strArr);
        }
        return -1000;
    }

    @Override // X.InterfaceC1435770nMC
    public final int LJFF(boolean z, ILiveEffectComposerManager.EffectInstanceType effectInstanceType) {
        Intrinsics.checkNotNullParameter(effectInstanceType, "effectInstanceType");
        if (LJIIJJI(effectInstanceType) == null) {
            return -1000;
        }
        InterfaceC638400OuB interfaceC638400OuBLJIIJJI = LJIIJJI(effectInstanceType);
        if (interfaceC638400OuBLJIIJJI != null) {
            interfaceC638400OuBLJIIJJI.enableMockFace(z);
            return 0;
        }
        return 0;
    }

    @Override // X.InterfaceC1435770nMC
    public final int LJI(String[] strArr, String[] strArr2, ILiveEffectComposerManager.EffectInstanceType effectInstanceType) {
        Intrinsics.checkNotNullParameter(effectInstanceType, "effectInstanceType");
        InterfaceC638400OuB interfaceC638400OuBLJIIJJI = LJIIJJI(effectInstanceType);
        if (interfaceC638400OuBLJIIJJI != null) {
            return interfaceC638400OuBLJIIJJI.LIZIZ(strArr, strArr2);
        }
        return -1000;
    }

    @Override // X.InterfaceC1435770nMC
    public final int LJIIIZ(Boolean bool, String str, String str2) {
        InterfaceC638400OuB interfaceC638400OuB = this.LIZ;
        if (interfaceC638400OuB == null) {
            return -1000;
        }
        Intrinsics.areEqual(bool, Boolean.TRUE);
        interfaceC638400OuB.setCustomEffect(str, str2);
        return 0;
    }
}
