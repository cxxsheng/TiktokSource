package com.bytedance.android.live.broadcast.stream.capture.effect;

import X.C637820OtF;
import X.C638520OuN;
import X.C638600OuV;
import X.InterfaceC638400OuB;
import X.InterfaceC672830QKo;
import android.text.TextUtils;
import com.bytedance.android.live.effect.api.ILiveEffectComposerManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.io.FileNotFoundException;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class StickerEffectHandler extends C637820OtF implements InterfaceC672830QKo {
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(29));
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 36));
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 37));
    public final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(30));

    @Override // X.InterfaceC672830QKo
    public final boolean isInit() {
        if (this.LIZ != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC672830QKo
    @Deprecated(message = "")
    public final int LIZJ() {
        InterfaceC638400OuB interfaceC638400OuB = this.LIZ;
        if (interfaceC638400OuB != null) {
            return interfaceC638400OuB.composerSetMode(1, 0);
        }
        return -1000;
    }

    @Override // X.InterfaceC672830QKo
    public final void hide() {
        InterfaceC638400OuB interfaceC638400OuB = this.LIZ;
        if (interfaceC638400OuB != null) {
            interfaceC638400OuB.setSticker(null);
        }
    }

    @Override // X.InterfaceC672830QKo
    public final int resetFrameCostStatistics() {
        InterfaceC638400OuB interfaceC638400OuB = this.LIZ;
        if (interfaceC638400OuB != null) {
            return interfaceC638400OuB.resetFrameCostStatistics();
        }
        return -1000;
    }

    @Override // X.InterfaceC672830QKo
    @Deprecated(message = "")
    public final void show() throws FileNotFoundException {
        if (!TextUtils.isEmpty("") && new File("").exists()) {
            InterfaceC638400OuB interfaceC638400OuB = this.LIZ;
            if (interfaceC638400OuB != null) {
                interfaceC638400OuB.LIZLLL();
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Filter file not exists:");
        sb.append("");
        throw new FileNotFoundException(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC672830QKo
    public final int LIZLLL(String[] nodePaths) {
        Intrinsics.checkNotNullParameter(nodePaths, "nodePaths");
        InterfaceC638400OuB interfaceC638400OuB = this.LIZ;
        if (interfaceC638400OuB != null) {
            return interfaceC638400OuB.composerSetNodes(nodePaths, nodePaths.length);
        }
        return -1000;
    }

    public final InterfaceC638400OuB LJIIJJI(ILiveEffectComposerManager.EffectInstanceType effectInstanceType) {
        int i = C638520OuN.LIZ[effectInstanceType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return null;
            }
            return LJIIJ();
        }
        return this.LIZ;
    }

    @Override // X.InterfaceC672830QKo
    public final void LJFF(boolean z, ILiveEffectComposerManager.EffectInstanceType effectInstanceType) {
        Intrinsics.checkNotNullParameter(effectInstanceType, "effectInstanceType");
        InterfaceC638400OuB interfaceC638400OuBLJIIJJI = LJIIJJI(effectInstanceType);
        if (interfaceC638400OuBLJIIJJI != null) {
            interfaceC638400OuBLJIIJJI.enableMockFace(z);
        }
    }

    @Override // X.InterfaceC672830QKo
    public final void LIZIZ(C638600OuV msg, ILiveEffectComposerManager.EffectInstanceType effectInstanceType) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(effectInstanceType, "effectInstanceType");
        InterfaceC638400OuB interfaceC638400OuBLJIIJJI = LJIIJJI(effectInstanceType);
        if (interfaceC638400OuBLJIIJJI != null) {
            interfaceC638400OuBLJIIJJI.sendEffectMsg(msg.LIZ, msg.LIZIZ, msg.LIZJ, msg.LIZLLL);
        }
    }

    @Override // X.InterfaceC672830QKo
    public final int LJ(String[] nodePaths, ILiveEffectComposerManager.EffectInstanceType effectInstanceType) {
        Intrinsics.checkNotNullParameter(nodePaths, "nodePaths");
        Intrinsics.checkNotNullParameter(effectInstanceType, "effectInstanceType");
        InterfaceC638400OuB interfaceC638400OuBLJIIJJI = LJIIJJI(effectInstanceType);
        if (interfaceC638400OuBLJIIJJI != null) {
            return interfaceC638400OuBLJIIJJI.LIZJ(nodePaths);
        }
        return -1000;
    }

    @Override // X.InterfaceC672830QKo
    public final void LJII(String renderCacheKey, String resPath, boolean z) {
        Intrinsics.checkNotNullParameter(renderCacheKey, "renderCacheKey");
        Intrinsics.checkNotNullParameter(resPath, "resPath");
        InterfaceC638400OuB interfaceC638400OuB = this.LIZ;
        if (interfaceC638400OuB != null) {
            interfaceC638400OuB.setCustomEffect(renderCacheKey, resPath);
        }
    }

    @Override // X.InterfaceC672830QKo
    public final int LJIIIIZZ(String[] nodes, String[] tags, ILiveEffectComposerManager.EffectInstanceType effectInstanceType) {
        Intrinsics.checkNotNullParameter(nodes, "nodes");
        Intrinsics.checkNotNullParameter(tags, "tags");
        Intrinsics.checkNotNullParameter(effectInstanceType, "effectInstanceType");
        InterfaceC638400OuB interfaceC638400OuBLJIIJJI = LJIIJJI(effectInstanceType);
        if (interfaceC638400OuBLJIIJJI != null) {
            return interfaceC638400OuBLJIIJJI.LIZIZ(nodes, tags);
        }
        return -1000;
    }
}
