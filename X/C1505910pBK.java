package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pBK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1505910pBK {
    public final Class<?> LIZ;
    public final Class<?> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1505910pBK) {
            return CheckNpe.checkEqual(((C1505910pBK) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MethodModelBean:%s,%s", LIZ());
    }

    public C1505910pBK(Class<?> paramMode, Class<?> resultModel) {
        Intrinsics.checkNotNullParameter(paramMode, "paramMode");
        Intrinsics.checkNotNullParameter(resultModel, "resultModel");
        this.LIZ = paramMode;
        this.LIZIZ = resultModel;
    }
}
