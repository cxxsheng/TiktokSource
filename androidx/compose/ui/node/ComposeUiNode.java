package androidx.compose.ui.node;

import X.C0FH2;
import X.C0FKW;
import X.InterfaceC371120Ea3;
import X.InterfaceC371430EaY;
import X.InterfaceC387190Ezy;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.AFLambdaS421S0000000_8;

/* loaded from: classes54.dex */
public interface ComposeUiNode {
    public static final Companion LJFF = Companion.LIZ;

    void LIZ(LayoutDirection layoutDirection);

    void LIZJ(C0FH2 c0fh2);

    void LIZLLL(InterfaceC371120Ea3 interfaceC371120Ea3);

    void LJI(InterfaceC387190Ezy interfaceC387190Ezy);

    void LJII(C0FKW c0fkw);

    void LJIIIIZZ();

    void LJIIJ(InterfaceC371430EaY interfaceC371430EaY);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Function0<ComposeUiNode> LIZIZ = LayoutNode.G;
        public static final Function2<ComposeUiNode, InterfaceC387190Ezy, Unit> LIZJ;
        public static final Function2<ComposeUiNode, C0FKW, Unit> LIZLLL;
        public static final Function2<ComposeUiNode, C0FH2, Unit> LJ;
        public static final Function2<ComposeUiNode, Integer, Unit> LJFF;

        static {
            AFLambdaS304S0000000_8.get$arr$(25);
            LIZJ = AFLambdaS421S0000000_8.get$arr$(33);
            AFLambdaS421S0000000_8.get$arr$(30);
            LIZLLL = AFLambdaS421S0000000_8.get$arr$(34);
            LJ = AFLambdaS421S0000000_8.get$arr$(32);
            AFLambdaS421S0000000_8.get$arr$(31);
            AFLambdaS421S0000000_8.get$arr$(35);
            LJFF = AFLambdaS421S0000000_8.get$arr$(29);
        }
    }
}
