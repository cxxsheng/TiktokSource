package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.tab.SubTabRegister;
import com.ss.android.ugc.aweme.profile.tab3.FireFoxFavoriteTabForAwemes;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Ot, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19281610Ot {
    public final SubTabRegister LIZ;
    public final Class<? extends Fragment> LIZIZ;
    public final Bundle LIZJ;
    public final int LIZLLL;
    public final InterfaceC2262671DaY LJ;
    public final InterfaceC19282010Ox LJFF;
    public C10OS LJI;

    public C19281610Ot() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19281610Ot)) {
            return false;
        }
        C19281610Ot c19281610Ot = (C19281610Ot) obj;
        return this.LIZ == c19281610Ot.LIZ && Intrinsics.areEqual(this.LIZIZ, c19281610Ot.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19281610Ot.LIZJ) && this.LIZLLL == c19281610Ot.LIZLLL && Intrinsics.areEqual(this.LJ, c19281610Ot.LJ) && Intrinsics.areEqual(this.LJFF, c19281610Ot.LJFF);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        Bundle bundle = this.LIZJ;
        int iHashCode2 = (((iHashCode + (bundle == null ? 0 : bundle.hashCode())) * 31) + this.LIZLLL) * 31;
        InterfaceC2262671DaY interfaceC2262671DaY = this.LJ;
        int iHashCode3 = (iHashCode2 + (interfaceC2262671DaY == null ? 0 : interfaceC2262671DaY.hashCode())) * 31;
        InterfaceC19282010Ox interfaceC19282010Ox = this.LJFF;
        return iHashCode3 + (interfaceC19282010Ox != null ? interfaceC19282010Ox.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FireFoxSubTab(subTabRegister=");
        sb.append(this.LIZ);
        sb.append(", clazz=");
        sb.append(this.LIZIZ);
        sb.append(", bundle=");
        sb.append(this.LIZJ);
        sb.append(", count=");
        sb.append(this.LIZLLL);
        sb.append(", fireFoxSubTabExt=");
        sb.append(this.LJ);
        sb.append(", fireFoxTabViewExt=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19281610Ot(SubTabRegister subTabRegister, Class clazz, Bundle bundle, FireFoxFavoriteTabForAwemes fireFoxFavoriteTabForAwemes, C10P1 c10p1) {
        Intrinsics.checkNotNullParameter(subTabRegister, "subTabRegister");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        this.LIZ = subTabRegister;
        this.LIZIZ = clazz;
        this.LIZJ = bundle;
        this.LIZLLL = 0;
        this.LJ = fireFoxFavoriteTabForAwemes;
        this.LJFF = c10p1;
    }
}
