package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.search.visualsearch.container.mix.VisualSearchMixModuleHolder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0h65, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1195140h65 {
    public final AmeBaseFragment LIZ;
    public final C1195180h69 LIZIZ;
    public final InterfaceC1195200h6B LIZJ;
    public InterfaceC1194750h5S LIZLLL;
    public final InterfaceC1195320h6N LJ;
    public InterfaceC1190330gyK LJFF;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VisualSearchFragmentModel(fragment=");
        sb.append(this.LIZ);
        sb.append(", tab=");
        sb.append(this.LIZIZ);
        sb.append(", moduleHolder=");
        sb.append(this.LIZJ);
        sb.append(", backgroundHolder=");
        sb.append(this.LIZLLL);
        sb.append(", selectorHolder=");
        sb.append(this.LJ);
        sb.append(", searchButtonHolder=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3 = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        InterfaceC1195200h6B interfaceC1195200h6B = this.LIZJ;
        int iHashCode4 = 0;
        if (interfaceC1195200h6B != null) {
            iHashCode = interfaceC1195200h6B.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = (iHashCode3 + iHashCode) * 31;
        InterfaceC1194750h5S interfaceC1194750h5S = this.LIZLLL;
        if (interfaceC1194750h5S != null) {
            iHashCode2 = interfaceC1194750h5S.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        InterfaceC1195320h6N interfaceC1195320h6N = this.LJ;
        if (interfaceC1195320h6N != null) {
            iHashCode4 = interfaceC1195320h6N.hashCode();
        }
        return i2 + iHashCode4;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1195140h65)) {
            return false;
        }
        C1195140h65 c1195140h65 = (C1195140h65) obj;
        if (!Intrinsics.areEqual(this.LIZ, c1195140h65.LIZ) || !Intrinsics.areEqual(this.LIZIZ, c1195140h65.LIZIZ) || !Intrinsics.areEqual(this.LIZJ, c1195140h65.LIZJ) || !Intrinsics.areEqual(this.LIZLLL, c1195140h65.LIZLLL) || !Intrinsics.areEqual(this.LJ, c1195140h65.LJ) || !Intrinsics.areEqual(this.LJ, c1195140h65.LJ)) {
            return false;
        }
        return true;
    }

    public C1195140h65(AmeBaseFragment fragment, C1195180h69 tab, VisualSearchMixModuleHolder visualSearchMixModuleHolder, InterfaceC1194750h5S interfaceC1194750h5S, InterfaceC1195320h6N interfaceC1195320h6N) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(tab, "tab");
        this.LIZ = fragment;
        this.LIZIZ = tab;
        this.LIZJ = visualSearchMixModuleHolder;
        this.LIZLLL = interfaceC1194750h5S;
        this.LJ = interfaceC1195320h6N;
        this.LJFF = null;
    }
}
