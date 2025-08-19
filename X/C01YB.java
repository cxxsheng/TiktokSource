package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01YB, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01YB {
    public final String LIZ;
    public String LIZIZ;
    public final Map<String, List<String>> LIZJ;

    public C01YB() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01YB)) {
            return false;
        }
        C01YB c01yb = (C01YB) obj;
        return Intrinsics.areEqual(this.LIZ, c01yb.LIZ) && Intrinsics.areEqual(this.LIZIZ, c01yb.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c01yb.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReportOnceEventStackItem(portraitHashCode=");
        sb.append(this.LIZ);
        sb.append(", landscapeHashCode=");
        sb.append(this.LIZIZ);
        sb.append(", reportOnceEventMap=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C01YB(String portraitHashCode) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Intrinsics.checkNotNullParameter(portraitHashCode, "portraitHashCode");
        this.LIZ = portraitHashCode;
        this.LIZIZ = null;
        this.LIZJ = linkedHashMap;
    }
}
