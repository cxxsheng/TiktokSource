package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ft1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C408360Ft1 {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final Long LIZLLL;
    public final HashMap<String, Object> LJ;
    public final boolean LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C408360Ft1)) {
            return false;
        }
        C408360Ft1 c408360Ft1 = (C408360Ft1) obj;
        return Intrinsics.areEqual(this.LIZ, c408360Ft1.LIZ) && Intrinsics.areEqual(this.LIZIZ, c408360Ft1.LIZIZ) && this.LIZJ == c408360Ft1.LIZJ && Intrinsics.areEqual(this.LIZLLL, c408360Ft1.LIZLLL) && Intrinsics.areEqual(this.LJ, c408360Ft1.LJ) && this.LJFF == c408360Ft1.LJFF;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ) * 31;
        Long l = this.LIZLLL;
        return ((((iHashCode2 + (l != null ? l.hashCode() : 0)) * 31) + this.LJ.hashCode()) * 31) + (this.LJFF ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OpenImBulletContainerEvent(conversationId=");
        sb.append(this.LIZ);
        sb.append(", messageId=");
        sb.append(this.LIZIZ);
        sb.append(", openMode=");
        sb.append(this.LIZJ);
        sb.append(", timeOut=");
        sb.append(this.LIZLLL);
        sb.append(", patch=");
        sb.append(this.LJ);
        sb.append(", forbidMsgScroll=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C408360Ft1(String conversationId, String str, int i, Long l, HashMap<String, Object> patch, boolean z) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(patch, "patch");
        this.LIZ = conversationId;
        this.LIZIZ = str;
        this.LIZJ = i;
        this.LIZLLL = l;
        this.LJ = patch;
        this.LJFF = z;
    }
}
