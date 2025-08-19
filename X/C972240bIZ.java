package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bIZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C972240bIZ {
    public final int LIZ;
    public final byte[] LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReactLynxSSRChunk(type=");
        sb.append(this.LIZ);
        sb.append(", body=");
        sb.append(Arrays.toString(this.LIZIZ));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int hashCode() {
        return (this.LIZ * 31) + Arrays.hashCode(this.LIZIZ);
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C972240bIZ.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.ies.bullet.forest.ReactLynxSSRChunk");
        C972240bIZ c972240bIZ = (C972240bIZ) obj;
        if (this.LIZ == c972240bIZ.LIZ && Arrays.equals(this.LIZIZ, c972240bIZ.LIZIZ)) {
            return true;
        }
        return false;
    }

    public C972240bIZ(int i, byte[] body) {
        Intrinsics.checkNotNullParameter(body, "body");
        this.LIZ = i;
        this.LIZIZ = body;
    }
}
