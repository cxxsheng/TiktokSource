package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.homepage.multitabs.ui.maintabconfig.DragType;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BOo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2208391BOo {
    public final String LIZ;
    public final String LIZIZ;
    public final DragType LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public List<C2208391BOo> LJFF;

    public C2208391BOo() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2208391BOo)) {
            return false;
        }
        C2208391BOo c2208391BOo = (C2208391BOo) obj;
        return Intrinsics.areEqual(this.LIZ, c2208391BOo.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2208391BOo.LIZIZ) && this.LIZJ == c2208391BOo.LIZJ && this.LIZLLL == c2208391BOo.LIZLLL && this.LJ == c2208391BOo.LJ && Intrinsics.areEqual(this.LJFF, c2208391BOo.LJFF);
    }

    public final int hashCode() {
        int iHashCode = ((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        List<C2208391BOo> list = this.LJFF;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MainTabConfigAdapterTab(id=");
        sb.append(this.LIZ);
        sb.append(", name=");
        sb.append(this.LIZIZ);
        sb.append(", dragType=");
        sb.append(this.LIZJ);
        sb.append(", hasAdd=");
        sb.append(this.LIZLLL);
        sb.append(", isTopBottomReplace=");
        sb.append(this.LJ);
        sb.append(", subChannels=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2208391BOo(String id, String name, DragType dragType, boolean z, boolean z2, int i) {
        z2 = (i & 16) != 0 ? false : z2;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(dragType, "dragType");
        this.LIZ = id;
        this.LIZIZ = name;
        this.LIZJ = dragType;
        this.LIZLLL = z;
        this.LJ = z2;
        this.LJFF = null;
    }
}
