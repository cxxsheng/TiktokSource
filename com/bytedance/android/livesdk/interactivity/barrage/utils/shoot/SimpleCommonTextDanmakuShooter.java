package com.bytedance.android.livesdk.interactivity.barrage.utils.shoot;

import X.C1598230raE;
import X.C1598390raU;
import X.InterfaceC1594020rTR;
import java.util.LinkedList;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.ALambdaS3S0000200_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class SimpleCommonTextDanmakuShooter extends C1598390raU {
    @Override // X.C1598390raU, X.AbstractC1599010rbU
    public final /* bridge */ /* synthetic */ void LJ(InterfaceC1594020rTR interfaceC1594020rTR) {
        LJ(interfaceC1594020rTR);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimpleCommonTextDanmakuShooter(C1598230raE danmakuReceiver) {
        super(danmakuReceiver);
        Intrinsics.checkNotNullParameter(danmakuReceiver, "danmakuReceiver");
    }

    @Override // X.C1598390raU
    /* renamed from: LJIIJJI */
    public final void LJ(InterfaceC1594020rTR danmaku) {
        Intrinsics.checkNotNullParameter(danmaku, "danmaku");
        ((LinkedList) this.LIZJ).add(danmaku);
        LJIIJ();
    }

    public final void LJIILIIL(long j, long j2) {
        CollectionsKt__MutableCollectionsKt.removeAll(this.LIZJ, new ALambdaS3S0000200_32(j, j2, 0));
    }
}
