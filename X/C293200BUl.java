package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BUl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C293200BUl {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final Pair<Integer, Integer> LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C293200BUl) {
            return CheckNpe.checkEqual(((C293200BUl) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ResolutionItem:%s,%s,%s,%s,%s", LIZ());
    }

    public C293200BUl(String title, String url, String bottomContent, String toastContent, Pair<Integer, Integer> ratio) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bottomContent, "bottomContent");
        Intrinsics.checkNotNullParameter(toastContent, "toastContent");
        Intrinsics.checkNotNullParameter(ratio, "ratio");
        this.LIZ = title;
        this.LIZIZ = url;
        this.LIZJ = bottomContent;
        this.LIZLLL = toastContent;
        this.LJ = ratio;
    }
}
