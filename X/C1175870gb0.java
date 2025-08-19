package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gb0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1175870gb0 {
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1175870gb0) {
            return CheckNpe.checkEqual(((C1175870gb0) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SearchTabInfo:%s,%s,%s,%s", LIZ());
    }

    public C1175870gb0(String type, String searchFrom, boolean z, String keyword, int i) {
        z = (i & 4) != 0 ? true : z;
        keyword = (i & 8) != 0 ? "" : keyword;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(searchFrom, "searchFrom");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        this.LIZ = type;
        this.LIZIZ = searchFrom;
        this.LIZJ = z;
        this.LIZLLL = keyword;
    }
}
