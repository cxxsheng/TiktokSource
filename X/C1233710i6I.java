package X;

import java.util.Iterator;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsJvmKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0i6I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1233710i6I {
    public static final /* synthetic */ int LJ = 0;
    public final String LIZ;
    public final Set<String> LIZIZ;
    public Integer LIZJ;
    public String LIZLLL;

    public final int hashCode() {
        if (this.LIZJ == null) {
            StringBuilder sb = new StringBuilder();
            sb.append(this.LIZ);
            CollectionsKt___CollectionsJvmKt.toSortedSet(this.LIZIZ);
            Iterator<T> it = this.LIZIZ.iterator();
            while (it.hasNext()) {
                sb.append((String) it.next());
            }
            this.LIZJ = Integer.valueOf(sb.toString().hashCode());
        }
        Integer num = this.LIZJ;
        Intrinsics.checkNotNull(num, "null cannot be cast to non-null type kotlin.Int");
        return num.intValue();
    }

    public final String toString() {
        if (this.LIZLLL == null) {
            StringBuilder sb = new StringBuilder();
            sb.append(this.LIZ);
            if (!this.LIZIZ.isEmpty()) {
                sb.append('?');
            }
            CollectionsKt___CollectionsJvmKt.toSortedSet(this.LIZIZ);
            int i = 0;
            for (Object obj : this.LIZIZ) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                sb.append((String) obj);
                if (i < this.LIZIZ.size() - 1) {
                    sb.append('&');
                }
                i = i2;
            }
            this.LIZLLL = sb.toString();
        }
        String str = this.LIZLLL;
        Intrinsics.checkNotNull(str, "null cannot be cast to non-null type kotlin.String");
        return str;
    }

    public final boolean LIZ(C1233710i6I c1233710i6I) {
        if (Intrinsics.areEqual(this.LIZ, c1233710i6I.LIZ) && c1233710i6I.LIZIZ.containsAll(this.LIZIZ)) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof String) {
            return equals(C1250800iXr.LIZ((String) obj));
        }
        if ((obj instanceof C1233710i6I) && hashCode() == obj.hashCode()) {
            return true;
        }
        return false;
    }

    public C1233710i6I(String fullPath, Set<String> queries) {
        Intrinsics.checkNotNullParameter(fullPath, "fullPath");
        Intrinsics.checkNotNullParameter(queries, "queries");
        this.LIZ = fullPath;
        this.LIZIZ = queries;
    }
}
