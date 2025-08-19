package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0848, reason: invalid class name */
/* loaded from: classes45.dex */
public final class AnonymousClass0848 {

    @SerializedName("msg_content")
    public final C087E LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AnonymousClass0848) && Intrinsics.areEqual(this.LIZ, ((AnonymousClass0848) obj).LIZ);
    }

    public final int hashCode() {
        C087E c087e = this.LIZ;
        if (c087e == null) {
            return 0;
        }
        return c087e.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SendMsgFailStatusMsg(msgContent=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C087E LIZ() {
        return this.LIZ;
    }

    public AnonymousClass0848() {
        this(null);
    }

    public AnonymousClass0848(C087E c087e) {
        this.LIZ = c087e;
    }
}
