package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b1B, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C961460b1B {
    public final Integer LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C961460b1B)) {
            return false;
        }
        C961460b1B c961460b1B = (C961460b1B) obj;
        return Intrinsics.areEqual(this.LIZ, c961460b1B.LIZ) && Intrinsics.areEqual(this.LIZIZ, c961460b1B.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FriendVideoShareErrorInfoModel(errorNo=");
        sb.append(this.LIZ);
        sb.append(", errorTips=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C961460b1B() {
        this(null, null);
    }

    public C961460b1B(Integer num, String str) {
        this.LIZ = num;
        this.LIZIZ = str;
    }
}
