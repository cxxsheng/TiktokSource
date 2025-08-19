package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vu1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C816660Vu1 {
    public final int LIZ;
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C816660Vu1)) {
            return false;
        }
        C816660Vu1 c816660Vu1 = (C816660Vu1) obj;
        return this.LIZ == c816660Vu1.LIZ && Intrinsics.areEqual(this.LIZIZ, c816660Vu1.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        Integer num = this.LIZIZ;
        return i + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TitleUIItem(textSize=");
        sb.append(this.LIZ);
        sb.append(", containerHeight=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C816660Vu1(int i, Integer num) {
        this.LIZ = i;
        this.LIZIZ = num;
    }
}
