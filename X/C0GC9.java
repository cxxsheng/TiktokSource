package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GC9, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GC9 {
    public final CreationData LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0GC9)) {
            return false;
        }
        C0GC9 c0gc9 = (C0GC9) obj;
        return Intrinsics.areEqual(this.LIZ, c0gc9.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0gc9.LIZIZ);
    }

    public final int hashCode() {
        CreationData creationData = this.LIZ;
        return ((creationData == null ? 0 : creationData.hashCode()) * 31) + this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RequireCreationDataResult(creationData=");
        sb.append(this.LIZ);
        sb.append(", msg=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0GC9(CreationData creationData, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.LIZ = creationData;
        this.LIZIZ = msg;
    }
}
