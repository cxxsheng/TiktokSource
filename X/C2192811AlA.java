package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AlA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2192811AlA {
    public final InterfaceC2192951AlO LIZ;
    public final LinkedList<C2192961AlP> LIZIZ;

    public C2192811AlA() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2192811AlA)) {
            return false;
        }
        C2192811AlA c2192811AlA = (C2192811AlA) obj;
        return Intrinsics.areEqual(this.LIZ, c2192811AlA.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2192811AlA.LIZIZ);
    }

    public final int hashCode() {
        InterfaceC2192951AlO interfaceC2192951AlO = this.LIZ;
        return ((interfaceC2192951AlO == null ? 0 : interfaceC2192951AlO.hashCode()) * 31) + this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Data(identifier=");
        sb.append(this.LIZ);
        sb.append(", history=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2192811AlA(C2192841AlD c2192841AlD) {
        LinkedList<C2192961AlP> linkedList = new LinkedList<>();
        this.LIZ = c2192841AlD;
        this.LIZIZ = linkedList;
    }
}
