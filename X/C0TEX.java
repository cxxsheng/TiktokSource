package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TEX, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TEX {
    public final AbstractC746970TBs LIZ;
    public final C0TEZ LIZIZ;
    public final AbstractC746970TBs LIZJ;
    public final AbstractC747590TEc LIZLLL;
    public final boolean LJ;
    public final AbstractC747590TEc LJFF;
    public final boolean LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0TEX)) {
            return false;
        }
        C0TEX c0tex = (C0TEX) obj;
        return Intrinsics.areEqual(this.LIZ, c0tex.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0tex.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0tex.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0tex.LIZLLL) && this.LJ == c0tex.LJ && Intrinsics.areEqual(this.LJFF, c0tex.LJFF) && this.LJI == c0tex.LJI;
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        AbstractC746970TBs abstractC746970TBs = this.LIZJ;
        int iHashCode2 = (iHashCode + (abstractC746970TBs == null ? 0 : abstractC746970TBs.hashCode())) * 31;
        AbstractC747590TEc abstractC747590TEc = this.LIZLLL;
        return ((((((iHashCode2 + (abstractC747590TEc != null ? abstractC747590TEc.hashCode() : 0)) * 31) + (this.LJ ? 1231 : 1237)) * 31) + this.LJFF.hashCode()) * 31) + (this.LJI ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Style(icon=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(", notifyIcon=");
        sb.append(this.LIZJ);
        sb.append(", notifyContent=");
        sb.append(this.LIZLLL);
        sb.append(", isChecked=");
        sb.append(this.LJ);
        sb.append(", contentDescription=");
        sb.append(this.LJFF);
        sb.append(", isEnable=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0TEX(AbstractC746970TBs icon, C0TEZ title, AbstractC746970TBs abstractC746970TBs, AbstractC747590TEc abstractC747590TEc, boolean z, AbstractC747590TEc contentDescription, boolean z2) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        this.LIZ = icon;
        this.LIZIZ = title;
        this.LIZJ = abstractC746970TBs;
        this.LIZLLL = abstractC747590TEc;
        this.LJ = z;
        this.LJFF = contentDescription;
        this.LJI = z2;
    }

    public /* synthetic */ C0TEX(C746990TBu c746990TBu, C0TEZ c0tez, C746990TBu c746990TBu2, C747570TEa c747570TEa, boolean z, C747580TEb c747580TEb, boolean z2, int i) {
        this(c746990TBu, c0tez, (i & 4) != 0 ? null : c746990TBu2, (i & 8) == 0 ? c747570TEa : null, z, c747580TEb, (i & 64) != 0 ? true : z2);
    }
}
