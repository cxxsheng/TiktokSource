package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10YA, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10YA {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public C10YA() {
        this(null, null, null, 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10YA)) {
            return false;
        }
        C10YA c10ya = (C10YA) obj;
        return Intrinsics.areEqual(this.LIZ, c10ya.LIZ) && Intrinsics.areEqual(this.LIZIZ, c10ya.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c10ya.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c10ya.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        String str = this.LIZLLL;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RemoveFriendParams(enterFrom=");
        sb.append(this.LIZ);
        sb.append(", previousPage=");
        sb.append(this.LIZIZ);
        sb.append(", enterMethod=");
        sb.append(this.LIZJ);
        sb.append(", aid=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C10YA(String enterFrom, String enterMethod, String str, int i) {
        String previousPage;
        enterFrom = (i & 1) != 0 ? "" : enterFrom;
        if ((i & 2) != 0) {
            previousPage = "";
        } else {
            previousPage = null;
        }
        enterMethod = (i & 4) != 0 ? "" : enterMethod;
        str = (i & 8) != 0 ? "" : str;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        this.LIZ = enterFrom;
        this.LIZIZ = previousPage;
        this.LIZJ = enterMethod;
        this.LIZLLL = str;
    }
}
