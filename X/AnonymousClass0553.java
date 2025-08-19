package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0553, reason: invalid class name */
/* loaded from: classes23.dex */
public final class AnonymousClass0553 {
    public final String LIZ;
    public final Integer LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnonymousClass0553)) {
            return false;
        }
        AnonymousClass0553 anonymousClass0553 = (AnonymousClass0553) obj;
        return Intrinsics.areEqual(this.LIZ, anonymousClass0553.LIZ) && Intrinsics.areEqual(this.LIZIZ, anonymousClass0553.LIZIZ) && Intrinsics.areEqual(this.LIZJ, anonymousClass0553.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.LIZJ;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FamiliarBottomListDialogItem(title=");
        sb.append(this.LIZ);
        sb.append(", titleColor=");
        sb.append(this.LIZIZ);
        sb.append(", description=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public AnonymousClass0553(String title, Integer num, int i) {
        num = (i & 2) != 0 ? null : num;
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZ = title;
        this.LIZIZ = num;
        this.LIZJ = null;
    }
}
