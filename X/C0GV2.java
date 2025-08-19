package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GV2, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GV2 {
    public final Function1<C0GV3, Unit> LIZ;
    public final Function1<C421110GWk, Unit> LIZIZ;
    public final Function1<C421110GWk, Unit> LIZJ;
    public final Function0<Unit> LIZLLL;
    public final Function1<Boolean, Unit> LJ;
    public final Function0<Unit> LJFF;
    public final Function1<C0GV3, Unit> LJI;
    public final Function0<Unit> LJII;
    public final Function1<List<C421110GWk>, Unit> LJIIIIZZ;
    public final Function2<List<C421110GWk>, List<C421110GWk>, Unit> LJIIIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0GV2) {
            return CheckNpe.checkEqual(((C0GV2) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AICreationCreateAction:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0GV2(Function1<? super C0GV3, Unit> selectArtStyle, Function1<? super C421110GWk, Unit> selectKeyword, Function1<? super C421110GWk, Unit> unselectKeyword, Function0<Unit> clearSelectedKeywords, Function1<? super Boolean, Unit> showErrorStatus, Function0<Unit> fetchEffects, Function1<? super C0GV3, Unit> clickFinish, Function0<Unit> clickBack, Function1<? super List<C421110GWk>, Unit> openAddKeywordsPage, Function2<? super List<C421110GWk>, ? super List<C421110GWk>, Unit> modifyCustomKeywords) {
        Intrinsics.checkNotNullParameter(selectArtStyle, "selectArtStyle");
        Intrinsics.checkNotNullParameter(selectKeyword, "selectKeyword");
        Intrinsics.checkNotNullParameter(unselectKeyword, "unselectKeyword");
        Intrinsics.checkNotNullParameter(clearSelectedKeywords, "clearSelectedKeywords");
        Intrinsics.checkNotNullParameter(showErrorStatus, "showErrorStatus");
        Intrinsics.checkNotNullParameter(fetchEffects, "fetchEffects");
        Intrinsics.checkNotNullParameter(clickFinish, "clickFinish");
        Intrinsics.checkNotNullParameter(clickBack, "clickBack");
        Intrinsics.checkNotNullParameter(openAddKeywordsPage, "openAddKeywordsPage");
        Intrinsics.checkNotNullParameter(modifyCustomKeywords, "modifyCustomKeywords");
        this.LIZ = selectArtStyle;
        this.LIZIZ = selectKeyword;
        this.LIZJ = unselectKeyword;
        this.LIZLLL = clearSelectedKeywords;
        this.LJ = showErrorStatus;
        this.LJFF = fetchEffects;
        this.LJI = clickFinish;
        this.LJII = clickBack;
        this.LJIIIIZZ = openAddKeywordsPage;
        this.LJIIIZ = modifyCustomKeywords;
    }
}
