package androidx.compose.ui.semantics;

import X.C0FJU;
import X.C0FLQ;
import X.C0FLS;
import X.C0FM6;
import X.C1HYB;
import X.C2405771Izs;
import X.C385330Ewy;
import X.C385830Exm;
import X.C391850FHw;
import X.C393320FNn;
import androidx.compose.ui.state.ToggleableState;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS421S0000000_8;

/* loaded from: classes54.dex */
public final class SemanticsProperties {
    public static final SemanticsProperties LIZ = new SemanticsProperties();
    public static final C0FLQ<List<String>> LIZIZ = C0FLS.LIZIZ("ContentDescription", AFLambdaS421S0000000_8.get$arr$(40));
    public static final C0FLQ<String> LIZJ = C0FLS.LIZ("StateDescription");
    public static final C0FLQ<C0FM6> LIZLLL = C0FLS.LIZ("ProgressBarRangeInfo");
    public static final C0FLQ<String> LJ = C0FLS.LIZIZ("PaneTitle", AFLambdaS421S0000000_8.get$arr$(44));
    public static final C0FLQ<Unit> LJFF = C0FLS.LIZ("SelectableGroup");
    public static final C0FLQ<C385830Exm> LJI = C0FLS.LIZ("CollectionInfo");
    public static final C0FLQ<C2405771Izs> LJII = C0FLS.LIZ("CollectionItemInfo");
    public static final C0FLQ<Unit> LJIIIIZZ = C0FLS.LIZ("Heading");
    public static final C0FLQ<Unit> LJIIIZ = C0FLS.LIZ("Disabled");
    public static final C0FLQ<C1HYB> LJIIJ = C0FLS.LIZ("LiveRegion");
    public static final C0FLQ<Boolean> LJIIJJI = C0FLS.LIZ("Focused");
    public static final C0FLQ<Boolean> LJIIL = C0FLS.LIZ("IsTraversalGroup");
    public static final C0FLQ<Unit> LJIILIIL = new C0FLQ<>("InvisibleToUser", AFLambdaS421S0000000_8.get$arr$(41));
    public static final C0FLQ<Float> LJIILJJIL = C0FLS.LIZIZ("TraversalIndex", AFLambdaS421S0000000_8.get$arr$(48));
    public static final C0FLQ<C385330Ewy> LJIILL = C0FLS.LIZ("HorizontalScrollAxisRange");
    public static final C0FLQ<C385330Ewy> LJIILLIIL = C0FLS.LIZ("VerticalScrollAxisRange");
    public static final C0FLQ<Unit> LJIIZILJ = C0FLS.LIZIZ("IsPopup", AFLambdaS421S0000000_8.get$arr$(43));
    public static final C0FLQ<C393320FNn> LJIJ;
    public static final C0FLQ<String> LJIJI;
    public static final C0FLQ<List<C391850FHw>> LJIJJ;
    public static final C0FLQ<C391850FHw> LJIJJLI;
    public static final C0FLQ<Boolean> LJIL;
    public static final C0FLQ<C391850FHw> LJJ;
    public static final C0FLQ<C0FJU> LJJI;
    public static final C0FLQ<Boolean> LJJIFFI;
    public static final C0FLQ<ToggleableState> LJJII;
    public static final C0FLQ<Unit> LJJIII;
    public static final C0FLQ<String> LJJIIJ;
    public static final C0FLQ<Function1<Object, Integer>> LJJIIJZLJL;

    static {
        C0FLS.LIZIZ("IsDialog", AFLambdaS421S0000000_8.get$arr$(42));
        LJIJ = C0FLS.LIZIZ("Role", AFLambdaS421S0000000_8.get$arr$(45));
        LJIJI = new C0FLQ<>(false, "TestTag", AFLambdaS421S0000000_8.get$arr$(46));
        LJIJJ = C0FLS.LIZIZ("Text", AFLambdaS421S0000000_8.get$arr$(47));
        LJIJJLI = new C0FLQ<>("TextSubstitution");
        LJIL = new C0FLQ<>("IsShowingTextSubstitution");
        LJJ = C0FLS.LIZ("EditableText");
        LJJI = C0FLS.LIZ("TextSelectionRange");
        C0FLS.LIZ("ImeAction");
        LJJIFFI = C0FLS.LIZ("Selected");
        LJJII = C0FLS.LIZ("ToggleableState");
        LJJIII = C0FLS.LIZ("Password");
        LJJIIJ = C0FLS.LIZ("Error");
        LJJIIJZLJL = new C0FLQ<>("IndexForKey");
    }
}
