package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1F4P, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F4P<T> implements C1F4J<T> {
    public final C1F4G<T> LIZ;

    @Override // X.C1F4H
    public final C11IG<T> LIZ() {
        return this.LIZ.LIZ();
    }

    public final int hashCode() {
        return this.LIZ.hashCode();
    }

    @Override // X.C1F4H
    public final C1F42<T> parser() {
        return this.LIZ.parser();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BasicFormatStructure(");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1F4P(C1F4G<? super T> directive) {
        Intrinsics.checkNotNullParameter(directive, "directive");
        this.LIZ = directive;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof C1F4P) && Intrinsics.areEqual(this.LIZ, ((C1F4P) obj).LIZ)) {
            return true;
        }
        return false;
    }
}
