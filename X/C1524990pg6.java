package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pg6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1524990pg6 {
    public final String LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1524990pg6) {
            return CheckNpe.checkEqual(((C1524990pg6) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("WebMainFrameScriptInjectStrategyProvider$CSPPolicy$Directive:%s,%s", LIZ());
    }

    public C1524990pg6(String name, String valueStr) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(valueStr, "valueStr");
        this.LIZ = name;
        this.LIZIZ = valueStr;
    }
}
