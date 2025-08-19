package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18DX, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18DX {
    public final boolean LIZ;
    public final InterfaceC1690580tzB LIZIZ;

    public C18DX() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C18DX)) {
            return false;
        }
        C18DX c18dx = (C18DX) obj;
        return this.LIZ == c18dx.LIZ && Intrinsics.areEqual(this.LIZIZ, c18dx.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        InterfaceC1690580tzB interfaceC1690580tzB = this.LIZIZ;
        return i + (interfaceC1690580tzB == null ? 0 : interfaceC1690580tzB.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DoubleClickAdaptionConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", doubleClickEventInfoProvider=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C18DX(int i) {
        this(false, null);
    }

    public C18DX(boolean z, InterfaceC1690580tzB interfaceC1690580tzB) {
        this.LIZ = z;
        this.LIZIZ = interfaceC1690580tzB;
    }
}
