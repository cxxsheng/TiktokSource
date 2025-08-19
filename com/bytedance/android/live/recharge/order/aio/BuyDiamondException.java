package com.bytedance.android.live.recharge.order.aio;

import X.C21181317o0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class BuyDiamondException extends RuntimeException {
    public final int errorCode;
    public final String errorMessage;
    public final String errorPrompt;

    public final int getErrorCode() {
        return this.errorCode;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getErrorPrompt() {
        return this.errorPrompt;
    }

    public final C21181317o0 toBuyDiamondResponse() {
        C21181317o0 c21181317o0 = new C21181317o0();
        c21181317o0.LJ(OrderResultCode.Failure);
        c21181317o0.LIZIZ(this.errorCode);
        c21181317o0.LIZJ(this.errorMessage);
        c21181317o0.LIZLLL(this.errorPrompt);
        return c21181317o0;
    }

    public BuyDiamondException(int i, String errorMessage, String errorPrompt) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        Intrinsics.checkNotNullParameter(errorPrompt, "errorPrompt");
        this.errorCode = i;
        this.errorMessage = errorMessage;
        this.errorPrompt = errorPrompt;
    }
}
