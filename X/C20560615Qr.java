package X;

import com.bytedance.android.shopping.anchorv3.commentv2.api.ToastData;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Qr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20560615Qr implements C15PC {
    public final ToastData LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C20560615Qr) && Intrinsics.areEqual(this.LIZ, ((C20560615Qr) obj).LIZ);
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

    public C20560615Qr() {
        this(null);
    }

    public C20560615Qr(ToastData toastData) {
        this.LIZ = toastData;
    }
}
