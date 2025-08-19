package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y5k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1848410y5k {
    public final String LIZ;
    public final String LIZIZ;
    public final InterfaceC1848420y5l LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1848410y5k)) {
            return false;
        }
        C1848410y5k c1848410y5k = (C1848410y5k) obj;
        return Intrinsics.areEqual(this.LIZ, c1848410y5k.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1848410y5k.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1848410y5k.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        InterfaceC1848420y5l interfaceC1848420y5l = this.LIZJ;
        return iHashCode2 + (interfaceC1848420y5l != null ? interfaceC1848420y5l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FromPitayaParam(leftTittle=");
        sb.append(this.LIZ);
        sb.append(", rightAction=");
        sb.append(this.LIZIZ);
        sb.append(", pushPermissionGuideData=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1848410y5k() {
        this(null, null, null);
    }

    public C1848410y5k(String str, String str2, InterfaceC1848420y5l interfaceC1848420y5l) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = interfaceC1848420y5l;
    }
}
