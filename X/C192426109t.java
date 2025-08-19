package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.pad_impl.channel.common.section.PadChannelSectionType;
import com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.SectionInteractType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.109t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C192426109t {
    public final C19244810Ap LIZ;
    public final C19245410Av LIZIZ;
    public final SectionInteractType LIZJ;
    public final PadChannelSectionType LIZLLL;
    public final C10CJ LJ;
    public final String LJFF;
    public final C10CJ LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C192426109t)) {
            return false;
        }
        C192426109t c192426109t = (C192426109t) obj;
        return Intrinsics.areEqual(this.LIZ, c192426109t.LIZ) && Intrinsics.areEqual(this.LIZIZ, c192426109t.LIZIZ) && this.LIZJ == c192426109t.LIZJ && this.LIZLLL == c192426109t.LIZLLL && Intrinsics.areEqual(this.LJ, c192426109t.LJ) && Intrinsics.areEqual(this.LJFF, c192426109t.LJFF) && Intrinsics.areEqual(this.LJI, c192426109t.LJI);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        C19245410Av c19245410Av = this.LIZIZ;
        return ((((((((((iHashCode + (c19245410Av == null ? 0 : c19245410Av.hashCode())) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CardHolderData(data=");
        sb.append(this.LIZ);
        sb.append(", formulaData=");
        sb.append(this.LIZIZ);
        sb.append(", interactType=");
        sb.append(this.LIZJ);
        sb.append(", sectionType=");
        sb.append(this.LIZLLL);
        sb.append(", pageKey=");
        sb.append(this.LJ);
        sb.append(", sectionName=");
        sb.append(this.LJFF);
        sb.append(", fromPage=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C192426109t(C19244810Ap data, C19245410Av c19245410Av, SectionInteractType interactType, PadChannelSectionType sectionType, C10CJ pageKey, String sectionName, C10CJ fromPage) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(interactType, "interactType");
        Intrinsics.checkNotNullParameter(sectionType, "sectionType");
        Intrinsics.checkNotNullParameter(pageKey, "pageKey");
        Intrinsics.checkNotNullParameter(sectionName, "sectionName");
        Intrinsics.checkNotNullParameter(fromPage, "fromPage");
        this.LIZ = data;
        this.LIZIZ = c19245410Av;
        this.LIZJ = interactType;
        this.LIZLLL = sectionType;
        this.LJ = pageKey;
        this.LJFF = sectionName;
        this.LJI = fromPage;
    }
}
