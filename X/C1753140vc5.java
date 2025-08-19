package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "辐条闭环基建实验(新容器+新链路)，已迁移至新架构，全量后删除")
/* renamed from: X.0vc5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1753140vc5 extends C1708580uSD {
    public final boolean b;
    public final C1753130vc4 c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1753140vc5)) {
            return false;
        }
        C1753140vc5 c1753140vc5 = (C1753140vc5) obj;
        return this.b == c1753140vc5.b && Intrinsics.areEqual(this.c, c1753140vc5.c);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TopMessageState(show=");
        sb.append(this.b);
        sb.append(", topMsgData=");
        sb.append(this.c);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.C1708580uSD
    public final boolean LIZ() {
        return this.b;
    }

    public C1753140vc5() {
        this(false, null);
    }

    public final int hashCode() {
        int i;
        int i2;
        if (this.b) {
            i = 1231;
        } else {
            i = 1237;
        }
        int i3 = i * 31;
        C1753130vc4 c1753130vc4 = this.c;
        if (c1753130vc4 == null) {
            i2 = 0;
        } else {
            i2 = c1753130vc4.LIZIZ;
        }
        return i3 + i2;
    }

    public C1753140vc5(boolean z, C1753130vc4 c1753130vc4) {
        super(z);
        this.b = z;
        this.c = c1753130vc4;
    }
}
