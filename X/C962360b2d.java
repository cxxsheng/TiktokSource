package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b2d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C962360b2d {
    public final List<C1DMK> LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SearchSugWordsBean:%s", this.LIZ);
    }

    public C962360b2d(List<C1DMK> wordsList) {
        Intrinsics.checkNotNullParameter(wordsList, "wordsList");
        this.LIZ = wordsList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C962360b2d)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C962360b2d) obj).LIZ}, new Object[]{this.LIZ});
    }
}
