package com.bytedance.android.ec.yata.common.expr;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes53.dex */
public final class YataExprResult {
    public final boolean LIZ;
    public final String LIZIZ;
    public final Object LIZJ;
    public final String LIZLLL;
    public final Throwable LJ;
    public final Integer LJFF;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof YataExprResult) {
            return CheckNpe.checkEqual(((YataExprResult) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("YataExprResult:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public YataExprResult(boolean z, String str, Object obj, String str2, Throwable th, Integer num) {
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = obj;
        this.LIZLLL = str2;
        this.LJ = th;
        this.LJFF = num;
    }
}
