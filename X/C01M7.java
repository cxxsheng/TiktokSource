package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01M7, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01M7 {
    public final int hashCode() {
        throw null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(C01M7.class.getSimpleName());
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(" Type: ");
        sb2.append((Object) null);
        sb.append(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(" Nullable: ");
        sb3.append(false);
        sb.append(StringBuilderCache.release(sb3));
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "sb.toString()");
        return string;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !Intrinsics.areEqual(C01M7.class, obj.getClass())) {
            return false;
        }
        obj.getClass();
        obj.getClass();
        obj.getClass();
        if (!Intrinsics.areEqual((Object) null, (Object) null)) {
            return false;
        }
        obj.getClass();
        return true;
    }
}
