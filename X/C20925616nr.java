package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16nr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20925616nr {
    public final String LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20925616nr)) {
            return false;
        }
        C20925616nr c20925616nr = (C20925616nr) obj;
        return Intrinsics.areEqual(this.LIZ, c20925616nr.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20925616nr.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InviteeLogParams(inviteeID=");
        sb.append(this.LIZ);
        sb.append(", inviteeList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20925616nr(String str, String inviteeList) {
        Intrinsics.checkNotNullParameter(inviteeList, "inviteeList");
        this.LIZ = str;
        this.LIZIZ = inviteeList;
    }
}
