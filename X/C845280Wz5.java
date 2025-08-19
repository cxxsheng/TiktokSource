package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wz5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C845280Wz5 implements InterfaceC844280WxT {
    public final String a;
    public final String b;
    public final Number c;
    public final boolean d;

    public C845280Wz5() {
        this(null, null, false, 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C845280Wz5)) {
            return false;
        }
        C845280Wz5 c845280Wz5 = (C845280Wz5) obj;
        return Intrinsics.areEqual(this.a, c845280Wz5.a) && Intrinsics.areEqual(this.b, c845280Wz5.b) && Intrinsics.areEqual(this.c, c845280Wz5.c) && this.d == c845280Wz5.d;
    }

    public final int hashCode() {
        String str = this.a;
        return ((((((str == null ? 0 : str.hashCode()) * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + (this.d ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NoMoreLessonState(uniqueId=");
        sb.append(this.a);
        sb.append(", tips=");
        sb.append(this.b);
        sb.append(", sequence=");
        sb.append(this.c);
        sb.append(", updateCompletely=");
        sb.append(this.d);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC844280WxT
    public final String getUniqueId() {
        return this.a;
    }

    public C845280Wz5(String tips, Number sequence, boolean z, int i) {
        tips = (i & 2) != 0 ? "课程已完结" : tips;
        sequence = (i & 4) != 0 ? 0 : sequence;
        z = (i & 8) != 0 ? false : z;
        Intrinsics.checkNotNullParameter(tips, "tips");
        Intrinsics.checkNotNullParameter(sequence, "sequence");
        this.a = null;
        this.b = tips;
        this.c = sequence;
        this.d = z;
    }
}
