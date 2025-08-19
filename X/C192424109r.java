package X;

import com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.SectionInteractType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.109r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C192424109r {
    public int LIZ;
    public final C192425109s LIZIZ;
    public final C192425109s LIZJ;
    public SectionInteractType LIZLLL;
    public C10CJ LJ;
    public C10CJ LJFF;
    public String LJI;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C192424109r) {
            return CheckNpe.checkEqual(((C192424109r) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CardViewHolderConfig:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C192424109r(C192425109s cardSizeConfig, C192425109s coverSizeConfig, SectionInteractType interactType, C10CJ pageKey, C10CJ fromPage) {
        Intrinsics.checkNotNullParameter(cardSizeConfig, "cardSizeConfig");
        Intrinsics.checkNotNullParameter(coverSizeConfig, "coverSizeConfig");
        Intrinsics.checkNotNullParameter(interactType, "interactType");
        Intrinsics.checkNotNullParameter(pageKey, "pageKey");
        Intrinsics.checkNotNullParameter(fromPage, "fromPage");
        this.LIZ = 1;
        this.LIZIZ = cardSizeConfig;
        this.LIZJ = coverSizeConfig;
        this.LIZLLL = interactType;
        this.LJ = pageKey;
        this.LJFF = fromPage;
        this.LJI = "";
    }
}
