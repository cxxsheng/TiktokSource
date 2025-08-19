package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QZN, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QZN {
    public final Function0<Unit> LIZ;
    public final Function0<Unit> LIZIZ;
    public final Function0<Unit> LIZJ;
    public final Function0<Unit> LIZLLL;
    public final Function2<C0QSP, Integer, Unit> LJ;
    public final Function4<List<? extends C0QSP>, Boolean, Integer, Integer, Unit> LJFF;
    public final Function0<Boolean> LJI;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0QZN) {
            return CheckNpe.checkEqual(((C0QZN) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GenericTemplateEditAction:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0QZN(Function0<Unit> onSave, Function0<Unit> onCancel, Function0<Unit> onClickToCut, Function0<Unit> onClickToAlbum, Function2<? super C0QSP, ? super Integer, Unit> onClickItemAction, Function4<? super List<? extends C0QSP>, ? super Boolean, ? super Integer, ? super Integer, Unit> onMaterialOrderChanged, Function0<Boolean> checkEnableDrag) {
        Intrinsics.checkNotNullParameter(onSave, "onSave");
        Intrinsics.checkNotNullParameter(onCancel, "onCancel");
        Intrinsics.checkNotNullParameter(onClickToCut, "onClickToCut");
        Intrinsics.checkNotNullParameter(onClickToAlbum, "onClickToAlbum");
        Intrinsics.checkNotNullParameter(onClickItemAction, "onClickItemAction");
        Intrinsics.checkNotNullParameter(onMaterialOrderChanged, "onMaterialOrderChanged");
        Intrinsics.checkNotNullParameter(checkEnableDrag, "checkEnableDrag");
        this.LIZ = onSave;
        this.LIZIZ = onCancel;
        this.LIZJ = onClickToCut;
        this.LIZLLL = onClickToAlbum;
        this.LJ = onClickItemAction;
        this.LJFF = onMaterialOrderChanged;
        this.LJI = checkEnableDrag;
    }
}
