package X;

import com.ss.android.ugc.aweme.port.in.common.model.AigcInspirationStruct;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GQc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C419470GQc {
    public final Function1<CharSequence, Unit> LIZ;
    public final Function0<Unit> LIZIZ;
    public final Function0<Unit> LIZJ;
    public final Function0<Unit> LIZLLL;
    public final Function1<Boolean, Unit> LJ;
    public final Function1<InterfaceC419670GQw, Unit> LJFF;
    public final Function0<Unit> LJI;
    public final Function0<Unit> LJII;
    public final Function0<Boolean> LJIIIIZZ;
    public final Function0<Unit> LJIIIZ;
    public final Function0<Unit> LJIIJ;
    public final Function2<AigcInspirationStruct, Integer, Unit> LJIIJJI;
    public final Function0<Unit> LJIIL;
    public final Function0<Unit> LJIILIIL;
    public final Function0<Unit> LJIILJJIL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ, this.LJIIJ, this.LJIIJJI, this.LJIIL, this.LJIILIIL, this.LJIILJJIL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C419470GQc) {
            return CheckNpe.checkEqual(((C419470GQc) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AIGCUgcFusionToolsAction:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C419470GQc(Function1<? super CharSequence, Unit> onEditorTextChanged, Function0<Unit> onClickCreateObject, Function0<Unit> onClickDeleteCreateObject, Function0<Unit> onClickSwitchPortrait, Function1<? super Boolean, Unit> onShowQuickSelector, Function1<? super InterfaceC419670GQw, Unit> onClickQuickSelectorItem, Function0<Unit> onQuickSelectorLoadMore, Function0<Unit> onClickEditorHelper, Function0<Boolean> onClickRefImage, Function0<Unit> onDeleteRefImage, Function0<Unit> onInspirationListLoadMore, Function2<? super AigcInspirationStruct, ? super Integer, Unit> onClickInspirationItem, Function0<Unit> onClickResourceType, Function0<Unit> onClickGenerateBtn, Function0<Unit> onHideResourceTypeBubble) {
        Intrinsics.checkNotNullParameter(onEditorTextChanged, "onEditorTextChanged");
        Intrinsics.checkNotNullParameter(onClickCreateObject, "onClickCreateObject");
        Intrinsics.checkNotNullParameter(onClickDeleteCreateObject, "onClickDeleteCreateObject");
        Intrinsics.checkNotNullParameter(onClickSwitchPortrait, "onClickSwitchPortrait");
        Intrinsics.checkNotNullParameter(onShowQuickSelector, "onShowQuickSelector");
        Intrinsics.checkNotNullParameter(onClickQuickSelectorItem, "onClickQuickSelectorItem");
        Intrinsics.checkNotNullParameter(onQuickSelectorLoadMore, "onQuickSelectorLoadMore");
        Intrinsics.checkNotNullParameter(onClickEditorHelper, "onClickEditorHelper");
        Intrinsics.checkNotNullParameter(onClickRefImage, "onClickRefImage");
        Intrinsics.checkNotNullParameter(onDeleteRefImage, "onDeleteRefImage");
        Intrinsics.checkNotNullParameter(onInspirationListLoadMore, "onInspirationListLoadMore");
        Intrinsics.checkNotNullParameter(onClickInspirationItem, "onClickInspirationItem");
        Intrinsics.checkNotNullParameter(onClickResourceType, "onClickResourceType");
        Intrinsics.checkNotNullParameter(onClickGenerateBtn, "onClickGenerateBtn");
        Intrinsics.checkNotNullParameter(onHideResourceTypeBubble, "onHideResourceTypeBubble");
        this.LIZ = onEditorTextChanged;
        this.LIZIZ = onClickCreateObject;
        this.LIZJ = onClickDeleteCreateObject;
        this.LIZLLL = onClickSwitchPortrait;
        this.LJ = onShowQuickSelector;
        this.LJFF = onClickQuickSelectorItem;
        this.LJI = onQuickSelectorLoadMore;
        this.LJII = onClickEditorHelper;
        this.LJIIIIZZ = onClickRefImage;
        this.LJIIIZ = onDeleteRefImage;
        this.LJIIJ = onInspirationListLoadMore;
        this.LJIIJJI = onClickInspirationItem;
        this.LJIIL = onClickResourceType;
        this.LJIILIIL = onClickGenerateBtn;
        this.LJIILJJIL = onHideResourceTypeBubble;
    }
}
