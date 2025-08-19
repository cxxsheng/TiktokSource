package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.HashMap;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07kj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1993807kj {
    public final String LIZ;
    public final HashMap<String, Object> LIZIZ;

    public C1993807kj() {
        throw null;
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1993807kj) {
            return CheckNpe.checkEqual(((C1993807kj) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AigcEnhanceAipResult:%s,%s", LIZ());
    }

    public C1993807kj(String aipFilePath) {
        HashMap<String, Object> map = new HashMap<>();
        Intrinsics.checkNotNullParameter(aipFilePath, "aipFilePath");
        this.LIZ = aipFilePath;
        this.LIZIZ = map;
    }
}
