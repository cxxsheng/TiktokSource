package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nCl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1429920nCl {
    public String LIZ;
    public String LIZIZ;
    public boolean LIZJ;

    public C1429920nCl() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1429920nCl)) {
            return false;
        }
        C1429920nCl c1429920nCl = (C1429920nCl) obj;
        return Intrinsics.areEqual(this.LIZ, c1429920nCl.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1429920nCl.LIZIZ) && this.LIZJ == c1429920nCl.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JsbInfo(nameSpace=");
        sb.append(this.LIZ);
        sb.append(", jsObjectName=");
        sb.append(this.LIZIZ);
        sb.append(", isShouldFlattenData=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1429920nCl(int i) {
        this.LIZ = "webcast";
        this.LIZIZ = "ToutiaoJSBridge";
        this.LIZJ = true;
    }
}
