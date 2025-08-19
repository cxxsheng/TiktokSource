package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Sud, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C740600Sud {
    public final InterfaceC738050SqW LIZ;
    public final InterfaceC738050SqW LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C740600Sud)) {
            return false;
        }
        C740600Sud c740600Sud = (C740600Sud) obj;
        return Intrinsics.areEqual(this.LIZ, c740600Sud.LIZ) && Intrinsics.areEqual(this.LIZIZ, c740600Sud.LIZIZ);
    }

    public final int hashCode() {
        InterfaceC738050SqW interfaceC738050SqW = this.LIZ;
        int iHashCode = (interfaceC738050SqW == null ? 0 : interfaceC738050SqW.hashCode()) * 31;
        InterfaceC738050SqW interfaceC738050SqW2 = this.LIZIZ;
        return iHashCode + (interfaceC738050SqW2 != null ? interfaceC738050SqW2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EditingStickerChangeData(from=");
        sb.append(this.LIZ);
        sb.append(", to=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C740600Sud(InterfaceC738050SqW interfaceC738050SqW, InterfaceC738050SqW interfaceC738050SqW2) {
        this.LIZ = interfaceC738050SqW;
        this.LIZIZ = interfaceC738050SqW2;
    }
}
