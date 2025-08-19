package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Jjn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C504560Jjn {
    public final List<String> LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C504560Jjn)) {
            return false;
        }
        C504560Jjn c504560Jjn = (C504560Jjn) obj;
        return Intrinsics.areEqual(this.LIZ, c504560Jjn.LIZ) && Intrinsics.areEqual(this.LIZIZ, c504560Jjn.LIZIZ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SendMsgUIData(background=");
        sb.append(this.LIZ);
        sb.append(", textColor=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C504560Jjn() {
        this(null, null);
    }

    public C504560Jjn(List<String> list, String str) {
        this.LIZ = list;
        this.LIZIZ = str;
    }
}
