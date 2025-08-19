package com.bytedance.android.live.effect.utils;

import X.C1423680n2h;
import X.C1431610nFU;
import X.C1436050nMe;
import X.InterfaceC1431570nFQ;
import com.bytedance.android.live.effect.base.RenderTriggerType;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class LiveEffectBaseProxy implements InterfaceC1431570nFQ {
    public static final Lazy<LiveEffectBaseProxy> LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(285));

    @Override // X.InterfaceC1431570nFQ
    public final void LIZ(C1431610nFU traceInfo, String eventPage) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(traceInfo, "traceInfo");
        Intrinsics.checkNotNullParameter(eventPage, "eventPage");
        C1436050nMe.LJIILL(10000, traceInfo.LIZLLL, "replace_sticker", "", "", "", "", "download_fail", "");
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("status_code", "10000");
        Sticker sticker = traceInfo.LIZIZ;
        Integer numValueOf = null;
        if (sticker != null) {
            lValueOf = Long.valueOf(sticker.getId());
        } else {
            lValueOf = null;
        }
        pairArr[1] = TuplesKt.to("sticker_id", String.valueOf(lValueOf));
        pairArr[2] = TuplesKt.to("panel", traceInfo.LIZJ);
        RenderTriggerType renderTriggerType = traceInfo.LIZLLL;
        if (renderTriggerType != null) {
            numValueOf = Integer.valueOf(renderTriggerType.getCode());
        }
        pairArr[3] = TuplesKt.to("trigger_type", String.valueOf(numValueOf));
        C1423680n2h.LIZIZ("ttlive_apply_sticker_all", eventPage, MapsKt__MapsKt.hashMapOf(pairArr));
    }
}
