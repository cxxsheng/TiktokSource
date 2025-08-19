package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U5t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C770900U5t {
    public final Function0<Unit> LIZ;
    public final Function0<Unit> LIZIZ;
    public final Function0<Unit> LIZJ;
    public final Function0<Unit> LIZLLL;
    public final Function1<Effect, Unit> LJ;
    public final Function0<Unit> LJFF;
    public final Function0<Float> LJI;
    public final Function6<Integer, Integer, Integer, String, String, String, Unit> LJII;
    public final Function4<String, String, Integer, Integer, Unit> LJIIIIZZ;
    public final Function2<String, String, Unit> LJIIIZ;
    public final Function1<String, Unit> LJIIJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ, this.LJIIJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C770900U5t) {
            return CheckNpe.checkEqual(((C770900U5t) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NewCoverTextRootAction:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C770900U5t(Function0<Unit> requestTextTemplateList, Function0<Unit> requestRecommendList, Function0<Unit> requestTextHistoryTemplateList, Function0<Unit> mobDefaultTextTemplateTab, Function1<? super Effect, Unit> onClickTemplate, Function0<Unit> banTextTemplate, Function0<Float> getCanvasWidth, Function6<? super Integer, ? super Integer, ? super Integer, ? super String, ? super String, ? super String, Unit> changeTextStyle, Function4<? super String, ? super String, ? super Integer, ? super Integer, Unit> refreshTextTemplate, Function2<? super String, ? super String, Unit> mobRecommendText, Function1<? super String, Unit> refreshCurrentInputString) {
        Intrinsics.checkNotNullParameter(requestTextTemplateList, "requestTextTemplateList");
        Intrinsics.checkNotNullParameter(requestRecommendList, "requestRecommendList");
        Intrinsics.checkNotNullParameter(requestTextHistoryTemplateList, "requestTextHistoryTemplateList");
        Intrinsics.checkNotNullParameter(mobDefaultTextTemplateTab, "mobDefaultTextTemplateTab");
        Intrinsics.checkNotNullParameter(onClickTemplate, "onClickTemplate");
        Intrinsics.checkNotNullParameter(banTextTemplate, "banTextTemplate");
        Intrinsics.checkNotNullParameter(getCanvasWidth, "getCanvasWidth");
        Intrinsics.checkNotNullParameter(changeTextStyle, "changeTextStyle");
        Intrinsics.checkNotNullParameter(refreshTextTemplate, "refreshTextTemplate");
        Intrinsics.checkNotNullParameter(mobRecommendText, "mobRecommendText");
        Intrinsics.checkNotNullParameter(refreshCurrentInputString, "refreshCurrentInputString");
        this.LIZ = requestTextTemplateList;
        this.LIZIZ = requestRecommendList;
        this.LIZJ = requestTextHistoryTemplateList;
        this.LIZLLL = mobDefaultTextTemplateTab;
        this.LJ = onClickTemplate;
        this.LJFF = banTextTemplate;
        this.LJI = getCanvasWidth;
        this.LJII = changeTextStyle;
        this.LJIIIIZZ = refreshTextTemplate;
        this.LJIIIZ = mobRecommendText;
        this.LJIIJ = refreshCurrentInputString;
    }
}
