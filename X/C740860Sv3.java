package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Sv3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C740860Sv3 {
    public final Function0<Unit> LIZ;
    public final Function1<String, Unit> LIZIZ;
    public final Function0<Unit> LIZJ;
    public final Function0<Unit> LIZLLL;
    public final Function4<Effect, Integer, Integer, InterfaceC740770Suu, Unit> LJ;
    public final Function4<Integer, Integer, Integer, String, Unit> LJFF;
    public final Function0<Boolean> LJI;
    public final Function1<Boolean, Unit> LJII;
    public final Function1<String, Unit> LJIIIIZZ;
    public final Function0<Unit> LJIIIZ;
    public final Function0<Unit> LJIIJ;
    public final Function0<Unit> LJIIJJI;
    public final Function0<Unit> LJIIL;
    public final Function2<String, String, Unit> LJIILIIL;
    public final Function3<String, Boolean, Boolean, Unit> LJIILJJIL;
    public final Function0<Unit> LJIILL;
    public final Function0<Unit> LJIILLIIL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ, this.LJIIJ, this.LJIIJJI, this.LJIIL, this.LJIILIIL, this.LJIILJJIL, this.LJIILL, this.LJIILLIIL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C740860Sv3) {
            return CheckNpe.checkEqual(((C740860Sv3) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EditTextPanelBottomAreaAction:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C740860Sv3(Function0<Unit> requestTextTemplateTab, Function1<? super String, Unit> requestTextTemplateListWithKey, Function0<Unit> showKeyboard, Function0<Unit> dismissKeyboard, Function4<? super Effect, ? super Integer, ? super Integer, ? super InterfaceC740770Suu, Unit> changeTextTemplate, Function4<? super Integer, ? super Integer, ? super Integer, ? super String, Unit> changeTextStyle, Function0<Boolean> isApplyTextTemplate, Function1<? super Boolean, Unit> showOrHideTextTemplateInput, Function1<? super String, Unit> cancelTextTemplate, Function0<Unit> mobClickTextFontEntrance, Function0<Unit> mobClickTextStyleEntrance, Function0<Unit> mobClickTextTemplateEntrance, Function0<Unit> mobClickTextKeyboardEntrance, Function2<? super String, ? super String, Unit> mobChangeTextTemplateTab, Function3<? super String, ? super Boolean, ? super Boolean, Unit> mobTextComplete, Function0<Unit> mobTextTemplateEditFinish, Function0<Unit> mobTextTemplateEdit) {
        Intrinsics.checkNotNullParameter(requestTextTemplateTab, "requestTextTemplateTab");
        Intrinsics.checkNotNullParameter(requestTextTemplateListWithKey, "requestTextTemplateListWithKey");
        Intrinsics.checkNotNullParameter(showKeyboard, "showKeyboard");
        Intrinsics.checkNotNullParameter(dismissKeyboard, "dismissKeyboard");
        Intrinsics.checkNotNullParameter(changeTextTemplate, "changeTextTemplate");
        Intrinsics.checkNotNullParameter(changeTextStyle, "changeTextStyle");
        Intrinsics.checkNotNullParameter(isApplyTextTemplate, "isApplyTextTemplate");
        Intrinsics.checkNotNullParameter(showOrHideTextTemplateInput, "showOrHideTextTemplateInput");
        Intrinsics.checkNotNullParameter(cancelTextTemplate, "cancelTextTemplate");
        Intrinsics.checkNotNullParameter(mobClickTextFontEntrance, "mobClickTextFontEntrance");
        Intrinsics.checkNotNullParameter(mobClickTextStyleEntrance, "mobClickTextStyleEntrance");
        Intrinsics.checkNotNullParameter(mobClickTextTemplateEntrance, "mobClickTextTemplateEntrance");
        Intrinsics.checkNotNullParameter(mobClickTextKeyboardEntrance, "mobClickTextKeyboardEntrance");
        Intrinsics.checkNotNullParameter(mobChangeTextTemplateTab, "mobChangeTextTemplateTab");
        Intrinsics.checkNotNullParameter(mobTextComplete, "mobTextComplete");
        Intrinsics.checkNotNullParameter(mobTextTemplateEditFinish, "mobTextTemplateEditFinish");
        Intrinsics.checkNotNullParameter(mobTextTemplateEdit, "mobTextTemplateEdit");
        this.LIZ = requestTextTemplateTab;
        this.LIZIZ = requestTextTemplateListWithKey;
        this.LIZJ = showKeyboard;
        this.LIZLLL = dismissKeyboard;
        this.LJ = changeTextTemplate;
        this.LJFF = changeTextStyle;
        this.LJI = isApplyTextTemplate;
        this.LJII = showOrHideTextTemplateInput;
        this.LJIIIIZZ = cancelTextTemplate;
        this.LJIIIZ = mobClickTextFontEntrance;
        this.LJIIJ = mobClickTextStyleEntrance;
        this.LJIIJJI = mobClickTextTemplateEntrance;
        this.LJIIL = mobClickTextKeyboardEntrance;
        this.LJIILIIL = mobChangeTextTemplateTab;
        this.LJIILJJIL = mobTextComplete;
        this.LJIILL = mobTextTemplateEditFinish;
        this.LJIILLIIL = mobTextTemplateEdit;
    }
}
