package com.aweme.android.bytenn.llm.jni;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class InitResult {
    public final int errCode;
    public final String handleKey;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.errCode), this.handleKey};
    }

    public final InitResult copy(int i, String handleKey) {
        Intrinsics.checkNotNullParameter(handleKey, "handleKey");
        return new InitResult(i, handleKey);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof InitResult) {
            return CheckNpe.checkEqual(((InitResult) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("InitResult:%s,%s", getObjects());
    }

    public final int getErrCode() {
        return this.errCode;
    }

    public final String getHandleKey() {
        return this.handleKey;
    }

    public InitResult(int i, String handleKey) {
        Intrinsics.checkNotNullParameter(handleKey, "handleKey");
        this.errCode = i;
        this.handleKey = handleKey;
    }
}
