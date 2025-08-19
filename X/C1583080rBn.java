package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rBn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1583080rBn {
    public final InterfaceC1596510rXS LIZ;
    public final C1589490rM8 LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1583080rBn)) {
            return false;
        }
        C1583080rBn c1583080rBn = (C1583080rBn) obj;
        return Intrinsics.areEqual(this.LIZ, c1583080rBn.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1583080rBn.LIZIZ);
    }

    public final int hashCode() {
        InterfaceC1596510rXS interfaceC1596510rXS = this.LIZ;
        int iHashCode = (interfaceC1596510rXS == null ? 0 : interfaceC1596510rXS.hashCode()) * 31;
        C1589490rM8 c1589490rM8 = this.LIZIZ;
        return iHashCode + (c1589490rM8 != null ? c1589490rM8.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RenderConfigSet(rendConfig=");
        sb.append(this.LIZ);
        sb.append(", rendConfigV2=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1583080rBn() {
        this(null, null);
    }

    public C1583080rBn(InterfaceC1596510rXS interfaceC1596510rXS, C1589490rM8 c1589490rM8) {
        this.LIZ = interfaceC1596510rXS;
        this.LIZIZ = c1589490rM8;
    }
}
