package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02xA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C796902xA extends C1207320hPj {
    public final int a;
    public final Integer b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C796902xA)) {
            return false;
        }
        C796902xA c796902xA = (C796902xA) obj;
        return this.a == c796902xA.a && Intrinsics.areEqual(this.b, c796902xA.b);
    }

    public final int hashCode() {
        int i = this.a * 31;
        Integer num = this.b;
        return i + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchBlankCardData(height=");
        sb.append(this.a);
        sb.append(", color=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C796902xA(int i, Integer num) {
        this.a = i;
        this.b = num;
    }
}
