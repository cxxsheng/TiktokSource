package X;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uzw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1729490uzw {
    public final Message LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public /* synthetic */ C1729490uzw() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1729490uzw)) {
            return false;
        }
        C1729490uzw c1729490uzw = (C1729490uzw) obj;
        return Intrinsics.areEqual(this.LIZ, c1729490uzw.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1729490uzw.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1729490uzw.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AwemeContentMessage(mMessage=");
        sb.append(this.LIZ);
        sb.append(", itemId=");
        sb.append(this.LIZIZ);
        sb.append(", validateId=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1729490uzw(Message mMessage, String str, String str2) {
        Intrinsics.checkNotNullParameter(mMessage, "mMessage");
        this.LIZ = mMessage;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }
}
