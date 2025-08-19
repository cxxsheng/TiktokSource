package X;

import com.ss.android.ugc.aweme.tools.infini.cover.selector.utils.CoverTemplateExpandState;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0StO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C739830StO {
    public final Function0<InterfaceC734040Sk3> LIZ;
    public final Function0<Boolean> LIZIZ;
    public final Function2<String, Boolean, Unit> LIZJ;
    public final Function1<CoverTemplateExpandState, Unit> LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C739830StO) {
            return CheckNpe.checkEqual(((C739830StO) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CoverPanelRootAction:%s,%s,%s,%s", LIZ());
    }

    public C739830StO(Function0 funcGetter, Function0 isVideoTextPanel, Function1 panelTouchMove, Function2 mobClickCoverEditorTab) {
        Intrinsics.checkNotNullParameter(funcGetter, "funcGetter");
        Intrinsics.checkNotNullParameter(isVideoTextPanel, "isVideoTextPanel");
        Intrinsics.checkNotNullParameter(mobClickCoverEditorTab, "mobClickCoverEditorTab");
        Intrinsics.checkNotNullParameter(panelTouchMove, "panelTouchMove");
        this.LIZ = funcGetter;
        this.LIZIZ = isVideoTextPanel;
        this.LIZJ = mobClickCoverEditorTab;
        this.LIZLLL = panelTouchMove;
    }
}
