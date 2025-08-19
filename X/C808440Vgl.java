package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vgl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C808440Vgl {
    public final List<String> LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final InterfaceC808540Vgv LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C808440Vgl)) {
            return false;
        }
        C808440Vgl c808440Vgl = (C808440Vgl) obj;
        return Intrinsics.areEqual(this.LIZ, c808440Vgl.LIZ) && Intrinsics.areEqual(this.LIZIZ, c808440Vgl.LIZIZ) && this.LIZJ == c808440Vgl.LIZJ && Intrinsics.areEqual(this.LIZLLL, c808440Vgl.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        InterfaceC808540Vgv interfaceC808540Vgv = this.LIZLLL;
        return iHashCode2 + (interfaceC808540Vgv != null ? interfaceC808540Vgv.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AuthorizeVcdParam(scopes=");
        sb.append(this.LIZ);
        sb.append(", secondaryUid=");
        sb.append(this.LIZIZ);
        sb.append(", stopVcdV1=");
        sb.append(this.LIZJ);
        sb.append(", callback=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C808440Vgl(InterfaceC808540Vgv interfaceC808540Vgv, String str, List scopes, boolean z) {
        Intrinsics.checkNotNullParameter(scopes, "scopes");
        this.LIZ = scopes;
        this.LIZIZ = str;
        this.LIZJ = z;
        this.LIZLLL = interfaceC808540Vgv;
    }
}
