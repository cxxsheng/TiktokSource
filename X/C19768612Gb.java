package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12Gb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19768612Gb {
    public final boolean LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final InterfaceC19765812Ez LJ;

    public C19768612Gb() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19768612Gb)) {
            return false;
        }
        C19768612Gb c19768612Gb = (C19768612Gb) obj;
        return this.LIZ == c19768612Gb.LIZ && Intrinsics.areEqual(this.LIZIZ, c19768612Gb.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19768612Gb.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19768612Gb.LIZLLL) && Intrinsics.areEqual(this.LJ, c19768612Gb.LJ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        InterfaceC19765812Ez interfaceC19765812Ez = this.LJ;
        return iHashCode3 + (interfaceC19765812Ez != null ? interfaceC19765812Ez.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UpdateRequestParams(showLoading=");
        sb.append(this.LIZ);
        sb.append(", noNetWorkToast=");
        sb.append(this.LIZIZ);
        sb.append(", serverErrorToast=");
        sb.append(this.LIZJ);
        sb.append(", versionNotOutToast=");
        sb.append(this.LIZLLL);
        sb.append(", requestListener=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19768612Gb(int i) {
        this.LIZ = true;
        this.LIZIZ = "网络错误，稍后重试";
        this.LIZJ = "网络错误，稍后重试";
        this.LIZLLL = "当前已是最新版本";
        this.LJ = null;
    }
}
