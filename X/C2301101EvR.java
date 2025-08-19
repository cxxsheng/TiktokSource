package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EvR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2301101EvR {
    public final String LIZ;
    public final List<String> LIZIZ;
    public final List<String> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2301101EvR) {
            return CheckNpe.checkEqual(((C2301101EvR) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TextTemplateEffectCache:%s,%s,%s", LIZ());
    }

    public C2301101EvR(String dependString, List<String> resId, List<String> resPath) {
        Intrinsics.checkNotNullParameter(dependString, "dependString");
        Intrinsics.checkNotNullParameter(resId, "resId");
        Intrinsics.checkNotNullParameter(resPath, "resPath");
        this.LIZ = dependString;
        this.LIZIZ = resId;
        this.LIZJ = resPath;
    }
}
