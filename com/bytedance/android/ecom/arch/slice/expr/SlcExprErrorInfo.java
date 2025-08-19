package com.bytedance.android.ecom.arch.slice.expr;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes32.dex */
public final class SlcExprErrorInfo {
    public final String LIZ;
    public final Throwable LIZIZ;
    public final Integer LIZJ;

    public SlcExprErrorInfo() {
        this(null, null, 7);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SlcExprErrorInfo) {
            return CheckNpe.checkEqual(((SlcExprErrorInfo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SlcExprErrorInfo:%s,%s,%s", LIZ());
    }

    public final Integer getCode() {
        return this.LIZJ;
    }

    public final String getExpr() {
        return this.LIZ;
    }

    public final Throwable getThrowable() {
        return this.LIZIZ;
    }

    public SlcExprErrorInfo(String str, Throwable th, int i) {
        str = (i & 1) != 0 ? null : str;
        th = (i & 2) != 0 ? null : th;
        this.LIZ = str;
        this.LIZIZ = th;
        this.LIZJ = null;
    }
}
