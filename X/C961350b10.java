package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b10, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C961350b10 implements InterfaceC961310b0w {
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C961350b10) && Intrinsics.areEqual(this.LIZ, ((C961350b10) obj).LIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MergeLabelState(text=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C961350b10(String str) {
        this.LIZ = str;
    }
}
