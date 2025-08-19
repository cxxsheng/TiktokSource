package com.bytedance.android.live.broadcast.utils;

import X.C189G;
import android.content.Context;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS152S0101000_6;

/* loaded from: classes39.dex */
public final class AnnounceSequenceTipShowUtil {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Type inference failed for: r1v0, types: [T, kotlin.Unit] */
    public static void LIZ(int i, Context context) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        CallResult callResult = callScope.getCallResult();
        if (!C189G.LIZLLL(Integer.valueOf(i))) {
            UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, true, new ALambdaS152S0101000_6(context, i, 0));
        }
        ?? r1 = Unit.INSTANCE;
        callResult.value = r1;
        callScope.setHasMatched(true);
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = r1;
        }
        callScope.getCallResult();
    }
}
