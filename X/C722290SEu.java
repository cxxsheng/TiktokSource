package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SEu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C722290SEu<T> {
    public final int LIZ;
    public final String LIZIZ;
    public final T LIZJ;
    public final List<String> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C722290SEu)) {
            return false;
        }
        C722290SEu c722290SEu = (C722290SEu) obj;
        return this.LIZ == c722290SEu.LIZ && Intrinsics.areEqual(this.LIZIZ, c722290SEu.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c722290SEu.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c722290SEu.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31;
        T t2 = this.LIZJ;
        return ((iHashCode + (t2 == null ? 0 : t2.hashCode())) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExecuteResult(ret=");
        sb.append(this.LIZ);
        sb.append(", trackType=");
        sb.append(this.LIZIZ);
        sb.append(", data=");
        sb.append(this.LIZJ);
        sb.append(", speakIds=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C722290SEu() {
        this(0, "origin", null, new ArrayList());
    }

    public C722290SEu(int i, String trackType, T t2, List<String> speakIds) {
        Intrinsics.checkNotNullParameter(trackType, "trackType");
        Intrinsics.checkNotNullParameter(speakIds, "speakIds");
        this.LIZ = i;
        this.LIZIZ = trackType;
        this.LIZJ = t2;
        this.LIZLLL = speakIds;
    }
}
