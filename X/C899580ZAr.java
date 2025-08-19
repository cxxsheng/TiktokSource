package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZAr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C899580ZAr {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    /* JADX WARN: Illegal instructions before constructor call */
    public C899580ZAr() {
        String str = null;
        this(str, str, str, 7);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C899580ZAr) {
            return CheckNpe.checkEqual(((C899580ZAr) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SearchKeywordBean:%s,%s,%s", LIZ());
    }

    public C899580ZAr(String keyword, String correctWord, String guideSearchWord) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(correctWord, "correctWord");
        Intrinsics.checkNotNullParameter(guideSearchWord, "guideSearchWord");
        this.LIZ = keyword;
        this.LIZIZ = correctWord;
        this.LIZJ = guideSearchWord;
    }

    public /* synthetic */ C899580ZAr(String str, String str2, String str3, int i) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3);
    }
}
