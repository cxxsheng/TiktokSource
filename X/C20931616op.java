package X;

import com.bytedance.android.livesdk.link.model.IAnchorLayoutInfo;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16op, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20931616op {
    public final int LIZ;
    public final IAnchorLayoutInfo LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20931616op)) {
            return false;
        }
        C20931616op c20931616op = (C20931616op) obj;
        return this.LIZ == c20931616op.LIZ && Intrinsics.areEqual(this.LIZIZ, c20931616op.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        IAnchorLayoutInfo iAnchorLayoutInfo = this.LIZIZ;
        return i + (iAnchorLayoutInfo == null ? 0 : iAnchorLayoutInfo.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReplyData(status=");
        sb.append(this.LIZ);
        sb.append(", layoutInfo=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20931616op(int i, IAnchorLayoutInfo iAnchorLayoutInfo) {
        this.LIZ = i;
        this.LIZIZ = iAnchorLayoutInfo;
    }
}
