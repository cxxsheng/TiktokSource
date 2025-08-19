package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ErB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C381740ErB {
    public final String LIZ;
    public final int LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("(uid=");
        sb.append(this.LIZ);
        sb.append(", cf_type=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C381740ErB(String uid, int i) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        this.LIZ = uid;
        this.LIZIZ = i;
    }
}
