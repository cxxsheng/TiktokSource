package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Ng, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C365301Ng {
    public final Long LIZ;
    public final Object LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C365301Ng)) {
            return false;
        }
        C365301Ng c365301Ng = (C365301Ng) obj;
        return Intrinsics.areEqual(this.LIZ, c365301Ng.LIZ) && Intrinsics.areEqual(this.LIZIZ, c365301Ng.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c365301Ng.LIZJ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Object obj = this.LIZIZ;
        int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        String str = this.LIZJ;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KtvLastSeiEvent(songId=");
        sb.append(this.LIZ);
        sb.append(", seiParseResult=");
        sb.append(this.LIZIZ);
        sb.append(", lastSeiEventSource=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C365301Ng() {
        this(null, "", null);
    }

    public C365301Ng(Long l, String str, Object obj) {
        this.LIZ = l;
        this.LIZIZ = obj;
        this.LIZJ = str;
    }
}
