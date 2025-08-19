package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fsc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C408110Fsc {
    public final int LIZ;
    public final String LIZIZ;
    public final Long LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C408110Fsc)) {
            return false;
        }
        C408110Fsc c408110Fsc = (C408110Fsc) obj;
        return this.LIZ == c408110Fsc.LIZ && Intrinsics.areEqual(this.LIZIZ, c408110Fsc.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c408110Fsc.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c408110Fsc.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31;
        Long l = this.LIZJ;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.LIZLLL;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CloseBulletEvent(locationTypeValue=");
        sb.append(this.LIZ);
        sb.append(", conversationId=");
        sb.append(this.LIZIZ);
        sb.append(", messageId=");
        sb.append(this.LIZJ);
        sb.append(", messageUuid=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C408110Fsc(String conversationId, String str, int i, Long l) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.LIZ = i;
        this.LIZIZ = conversationId;
        this.LIZJ = l;
        this.LIZLLL = str;
    }
}
