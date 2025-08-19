package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zNv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1898120zNv {
    public final Function1<C1897960zNf, Unit> LIZ;
    public final Function0<Unit> LIZIZ;
    public final Function0<Unit> LIZJ;
    public final Function0<Unit> LIZLLL;
    public final Function0<Unit> LJ;
    public final Function2<Integer, C1897960zNf, Unit> LJFF;
    public final Function1<C1897960zNf, Unit> LJI;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1898120zNv) {
            return CheckNpe.checkEqual(((C1898120zNv) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ChapterListActions:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1898120zNv(Function0 addChapterPointAction, Function0 editAbstractAction, Function0 addAbstractAction, Function0 deleteAbstractAction, Function1 editChapterPointAction, Function1 deletePointAction, Function2 selectItem) {
        Intrinsics.checkNotNullParameter(editChapterPointAction, "editChapterPointAction");
        Intrinsics.checkNotNullParameter(addChapterPointAction, "addChapterPointAction");
        Intrinsics.checkNotNullParameter(editAbstractAction, "editAbstractAction");
        Intrinsics.checkNotNullParameter(addAbstractAction, "addAbstractAction");
        Intrinsics.checkNotNullParameter(deleteAbstractAction, "deleteAbstractAction");
        Intrinsics.checkNotNullParameter(selectItem, "selectItem");
        Intrinsics.checkNotNullParameter(deletePointAction, "deletePointAction");
        this.LIZ = editChapterPointAction;
        this.LIZIZ = addChapterPointAction;
        this.LIZJ = editAbstractAction;
        this.LIZLLL = addAbstractAction;
        this.LJ = deleteAbstractAction;
        this.LJFF = selectItem;
        this.LJI = deletePointAction;
    }
}
