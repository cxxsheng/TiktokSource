package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gRl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1170140gRl {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1170140gRl) {
            return CheckNpe.checkEqual(((C1170140gRl) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SearchPresetWord:%s,%s,%s,%s", LIZ());
    }

    public C1170140gRl(String word, String wordId) {
        Intrinsics.checkNotNullParameter(word, "word");
        Intrinsics.checkNotNullParameter(wordId, "wordId");
        this.LIZ = word;
        this.LIZIZ = wordId;
        this.LIZJ = "item_detail_default_keyword";
        this.LIZLLL = false;
    }
}
