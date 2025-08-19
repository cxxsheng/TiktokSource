package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PDG, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PDG extends AbstractC1869420ydd {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0PDG)) {
            return false;
        }
        obj.getClass();
        return Intrinsics.areEqual((Object) null, (Object) null);
    }

    public final int hashCode() {
        return Arrays.hashCode((byte[]) null);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ByteArrayResource(templateByteArray=");
        sb.append(Arrays.toString((byte[]) null));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
