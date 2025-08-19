package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10jj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19371210jj implements InterfaceC19374810kJ<InterfaceC19371310jk> {
    public final InterfaceC19371310jk LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C19371210jj) && Intrinsics.areEqual(this.LIZ, ((C19371210jj) obj).LIZ);
    }

    public final int hashCode() {
        InterfaceC19371310jk interfaceC19371310jk = this.LIZ;
        if (interfaceC19371310jk == null) {
            return 0;
        }
        return interfaceC19371310jk.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserNameState(data=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC19374810kJ
    public final InterfaceC1406270mac getData() {
        return this.LIZ;
    }

    public C19371210jj() {
        this(null);
    }

    public C19371210jj(InterfaceC19371310jk interfaceC19371310jk) {
        this.LIZ = interfaceC19371310jk;
    }
}
