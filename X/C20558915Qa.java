package X;

import com.bytedance.android.shopping.commentv3.data.interfaces.ToastData;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Qa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20558915Qa implements InterfaceC20556715Pe {
    public final ToastData LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C20558915Qa) && Intrinsics.areEqual(this.LIZ, ((C20558915Qa) obj).LIZ);
    }

    public final int hashCode() {
        ToastData toastData = this.LIZ;
        if (toastData == null) {
            return 0;
        }
        return toastData.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentRootState(toastData=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20558915Qa() {
        this(null);
    }

    public C20558915Qa(ToastData toastData) {
        this.LIZ = toastData;
    }
}
