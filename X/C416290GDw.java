package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GDw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C416290GDw {

    @SerializedName("data")
    public final C416280GDv LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C416290GDw) && Intrinsics.areEqual(this.LIZ, ((C416290GDw) obj).LIZ);
    }

    public final int hashCode() {
        C416280GDv c416280GDv = this.LIZ;
        if (c416280GDv == null) {
            return 0;
        }
        return c416280GDv.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RedPacketSendResponse(rpSendResultInfo=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C416280GDv LIZ() {
        return this.LIZ;
    }

    public C416290GDw() {
        this(null);
    }

    public C416290GDw(C416280GDv c416280GDv) {
        this.LIZ = c416280GDv;
    }
}
