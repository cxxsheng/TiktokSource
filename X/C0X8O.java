package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0X8O, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0X8O {
    public final CharSequence LIZ;
    public final InterfaceC848240X9f LIZIZ;
    public boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0X8O)) {
            return false;
        }
        C0X8O c0x8o = (C0X8O) obj;
        return Intrinsics.areEqual(this.LIZ, c0x8o.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0x8o.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        InterfaceC848240X9f interfaceC848240X9f = this.LIZIZ;
        return iHashCode + (interfaceC848240X9f == null ? 0 : interfaceC848240X9f.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DanmakuSendInfo(text=");
        sb.append((Object) this.LIZ);
        sb.append(", extra=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0X8O(CharSequence text, InterfaceC848240X9f interfaceC848240X9f) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.LIZ = text;
        this.LIZIZ = interfaceC848240X9f;
    }
}
