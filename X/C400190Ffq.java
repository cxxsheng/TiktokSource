package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ffq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C400190Ffq {
    public final String LIZ;
    public final Long LIZIZ;
    public final List<AnonymousClass0878> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C400190Ffq)) {
            return false;
        }
        C400190Ffq c400190Ffq = (C400190Ffq) obj;
        return Intrinsics.areEqual(this.LIZ, c400190Ffq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c400190Ffq.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c400190Ffq.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        List<AnonymousClass0878> list = this.LIZJ;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UnreadDataModelStub(source=");
        sb.append(this.LIZ);
        sb.append(", sendTime=");
        sb.append(this.LIZIZ);
        sb.append(", unreadList=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C400190Ffq() {
        this(null, null, null);
    }

    public C400190Ffq(String str, Long l, List<AnonymousClass0878> list) {
        this.LIZ = str;
        this.LIZIZ = l;
        this.LIZJ = list;
    }
}
