package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ueg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C781670Ueg {
    public final Integer LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C781670Ueg)) {
            return false;
        }
        C781670Ueg c781670Ueg = (C781670Ueg) obj;
        return Intrinsics.areEqual(this.LIZ, c781670Ueg.LIZ) && this.LIZIZ == c781670Ueg.LIZIZ && Intrinsics.areEqual(this.LIZJ, c781670Ueg.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c781670Ueg.LIZLLL) && Intrinsics.areEqual(this.LJ, c781670Ueg.LJ) && Intrinsics.areEqual(this.LJFF, c781670Ueg.LJFF);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (((num == null ? 0 : num.hashCode()) * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        return ((((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReflowRequestParam(requestPage=");
        sb.append(this.LIZ);
        sb.append(", itemType=");
        sb.append(this.LIZIZ);
        sb.append(", itemId=");
        sb.append(this.LIZJ);
        sb.append(", originUserId=");
        sb.append(this.LIZLLL);
        sb.append(", marketingChannel=");
        sb.append(this.LJ);
        sb.append(", schema=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C781670Ueg(String str, String originUserId, String schema, Integer num) {
        Intrinsics.checkNotNullParameter(originUserId, "originUserId");
        Intrinsics.checkNotNullParameter(schema, "schema");
        this.LIZ = num;
        this.LIZIZ = 4;
        this.LIZJ = str;
        this.LIZLLL = originUserId;
        this.LJ = "";
        this.LJFF = schema;
    }
}
