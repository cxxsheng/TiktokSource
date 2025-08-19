package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AaM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C269390AaM {
    public final Long LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C269390AaM)) {
            return false;
        }
        C269390AaM c269390AaM = (C269390AaM) obj;
        return Intrinsics.areEqual(this.LIZ, c269390AaM.LIZ) && Intrinsics.areEqual(this.LIZIZ, c269390AaM.LIZIZ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiteInteractionMessageData(messageId=");
        sb.append(this.LIZ);
        sb.append(", messageMethod=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C269390AaM(Long l, String str) {
        this.LIZ = l;
        this.LIZIZ = str;
    }
}
