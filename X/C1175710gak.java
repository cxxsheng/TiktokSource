package X;

import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gak, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1175710gak {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final Fragment LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1175710gak)) {
            return false;
        }
        C1175710gak c1175710gak = (C1175710gak) obj;
        return Intrinsics.areEqual(this.LIZ, c1175710gak.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1175710gak.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1175710gak.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1175710gak.LIZLLL) && Intrinsics.areEqual(this.LJ, c1175710gak.LJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Fragment fragment = this.LJ;
        return iHashCode4 + (fragment != null ? fragment.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EcomSwitchTabEvent(tabType=");
        sb.append(this.LIZ);
        sb.append(", searchSource=");
        sb.append(this.LIZIZ);
        sb.append(", lastTabType=");
        sb.append(this.LIZJ);
        sb.append(", source=");
        sb.append(this.LIZLLL);
        sb.append(", fragment=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1175710gak(Fragment fragment, String tabType, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        this.LIZ = tabType;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = fragment;
    }
}
