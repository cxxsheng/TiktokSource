package X;

import com.ss.android.ugc.aweme.sticker.view.internal.search.SearchPropMobEvent;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rba, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C703310Rba extends SearchPropMobEvent {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Effect LIZLLL;
    public final int LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C703310Rba) {
            return CheckNpe.checkEqual(((C703310Rba) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SearchPropMobEvent$PropShow:%s,%s,%s,%s,%s", LIZ());
    }

    public C703310Rba(int i, Effect effect, String searchMethod, String searchId, String panelUnfold) {
        Intrinsics.checkNotNullParameter(searchMethod, "searchMethod");
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        Intrinsics.checkNotNullParameter(panelUnfold, "panelUnfold");
        Intrinsics.checkNotNullParameter(effect, "effect");
        this.LIZ = searchMethod;
        this.LIZIZ = searchId;
        this.LIZJ = panelUnfold;
        this.LIZLLL = effect;
        this.LJ = i;
    }
}
