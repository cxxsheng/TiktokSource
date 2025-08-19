package X;

import Y.AObjectS0S1212000_8;
import Y.AObjectS11S1101000_8;
import Y.AObjectS17S0500000_8;
import Y.AObjectS83S0101000_8;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.node.ComposeUiNode;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.Subcategory;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.SubscribeChannel;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0F5f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C388560F5f {
    public static final void LIZIZ(String title, Function0<Unit> onClick, C0F5S c0f5s, int i) {
        int i2;
        int i3;
        int i4;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(-1794261269);
        if ((i & 6) == 0) {
            if (composerImplLJIJJLI.LJIIJJI(title)) {
                i4 = 4;
            } else {
                i4 = 2;
            }
            i2 = i4 | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            if (composerImplLJIJJLI.LIZLLL(onClick)) {
                i3 = 32;
            } else {
                i3 = 16;
            }
            i2 |= i3;
        }
        if ((i2 & 19) == 18 && composerImplLJIJJLI.LJIIZILJ()) {
            composerImplLJIJJLI.LJIJ();
        } else {
            C387180Ezx c387180Ezx = InterfaceC387190Ezy.LIZ;
            float f = 12;
            InterfaceC387190Ezy interfaceC387190EzyLJII = PaddingKt.LJII(PaddingKt.LJFF(c387180Ezx, 0.0f, f, 1), 20, 0.0f, f, 0.0f, 10);
            C0F24.LIZ.getClass();
            C0F1S c0f1s = C0F1O.LJIIJ;
            composerImplLJIJJLI.LJIILJJIL(693286680);
            C0FH2 c0fh2LIZ = C388640F5n.LIZ(C0F3B.LIZ, c0f1s, composerImplLJIJJLI);
            composerImplLJIJJLI.LJIILJJIL(-1323940314);
            int iLIZ = C0F5V.LIZ(composerImplLJIJJLI);
            C0FRQ c0frqLJJIZ = composerImplLJIJJLI.LJJIZ();
            ComposeUiNode.LJFF.getClass();
            Function0<ComposeUiNode> function0 = ComposeUiNode.Companion.LIZIZ;
            ComposableLambdaImpl composableLambdaImplLIZ = C0F4W.LIZ(interfaceC387190EzyLJII);
            if (composerImplLJIJJLI.LIZIZ instanceof C1IP8) {
                composerImplLJIJJLI.LJIIJ();
                if (composerImplLJIJJLI.LJJJI) {
                    composerImplLJIJJLI.LJIIIIZZ(function0);
                } else {
                    composerImplLJIJJLI.LJFF();
                }
                C388350F4k.LIZ(composerImplLJIJJLI, c0fh2LIZ, ComposeUiNode.Companion.LJ);
                C388350F4k.LIZ(composerImplLJIJJLI, c0frqLJJIZ, ComposeUiNode.Companion.LIZLLL);
                Function2<ComposeUiNode, Integer, Unit> function2 = ComposeUiNode.Companion.LJFF;
                if (composerImplLJIJJLI.LJJJI || !Intrinsics.areEqual(composerImplLJIJJLI.LJII(), Integer.valueOf(iLIZ))) {
                    composerImplLJIJJLI.LJIILIIL(Integer.valueOf(iLIZ));
                    composerImplLJIJJLI.LJJI(Integer.valueOf(iLIZ), function2);
                }
                composableLambdaImplLIZ.invoke(new C0F4V(composerImplLJIJJLI), composerImplLJIJJLI, 0);
                composerImplLJIJJLI.LJIILJJIL(2058660585);
                C388600F5j.LIZ(title, PaddingKt.LJII(C388710F5u.LIZ.LIZIZ(c387180Ezx, true), 0.0f, 0.0f, f, 0.0f, 11), C0F6K.LIZ(composerImplLJIJJLI).LJIIZILJ(), C0F6K.LIZIZ(composerImplLJIJJLI).LIZLLL, C387540F1h.i, 0L, null, null, 0L, 2, false, 1, 0, null, composerImplLJIJJLI, (i2 & 14) | 805330944, 48, 13792);
                C388520F5b.LIZJ(onClick, composerImplLJIJJLI, (i2 >> 3) & 14);
                composerImplLJIJJLI.LJJJJ(false);
                composerImplLJIJJLI.LJJJJ(true);
                composerImplLJIJJLI.LJJJJ(false);
                composerImplLJIJJLI.LJJJJ(false);
            } else {
                C0F5V.LIZIZ();
                throw null;
            }
        }
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            c1iovLJJJJJL.LIZLLL = new AObjectS11S1101000_8(i, title, onClick, 1);
        }
    }

    public static final void LIZ(final Subcategory subcategory, final AnonymousClass0974<Boolean> shouldAvoidBottomHeight, final Function0<Unit> onClose, final Function1<? super Integer, Unit> onClick, final Function1<? super Integer, Unit> onHeightChange, C0F5S c0f5s, final int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        Intrinsics.checkNotNullParameter(subcategory, "subcategory");
        Intrinsics.checkNotNullParameter(shouldAvoidBottomHeight, "shouldAvoidBottomHeight");
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Intrinsics.checkNotNullParameter(onHeightChange, "onHeightChange");
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(1134008540);
        if ((i & 6) == 0) {
            if (composerImplLJIJJLI.LIZLLL(subcategory)) {
                i7 = 4;
            } else {
                i7 = 2;
            }
            i2 = i7 | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            if (composerImplLJIJJLI.LJIIJJI(shouldAvoidBottomHeight)) {
                i6 = 32;
            } else {
                i6 = 16;
            }
            i2 |= i6;
        }
        if ((i & 384) == 0) {
            if (composerImplLJIJJLI.LIZLLL(onClose)) {
                i5 = 256;
            } else {
                i5 = 128;
            }
            i2 |= i5;
        }
        if ((i & 3072) == 0) {
            if (composerImplLJIJJLI.LIZLLL(onClick)) {
                i4 = 2048;
            } else {
                i4 = 1024;
            }
            i2 |= i4;
        }
        if ((i & 24576) == 0) {
            if (composerImplLJIJJLI.LIZLLL(onHeightChange)) {
                i3 = 16384;
            } else {
                i3 = 8192;
            }
            i2 |= i3;
        }
        if ((i2 & 9363) == 9362 && composerImplLJIJJLI.LJIIZILJ()) {
            composerImplLJIJJLI.LJIJ();
        } else {
            C0F6L.LIZ(false, null, C0FTM.LIZIZ(composerImplLJIJJLI, -1948050963, new AObjectS17S0500000_8(onHeightChange, subcategory, onClose, shouldAvoidBottomHeight, onClick, 2)), composerImplLJIJJLI, 384, 3);
        }
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            c1iovLJJJJJL.LIZLLL = new Function2() { // from class: X.0F65
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Subcategory subcategory2 = subcategory;
                    AnonymousClass0974 anonymousClass0974 = shouldAvoidBottomHeight;
                    Function0 function0 = onClose;
                    Function1 function1 = onClick;
                    Function1 function12 = onHeightChange;
                    int i8 = i;
                    ((Integer) obj2).intValue();
                    C388560F5f.LIZ(subcategory2, anonymousClass0974, function0, function1, function12, (C0F5S) obj, C385010EwS.LIZ(i8 | 1));
                    return Unit.INSTANCE;
                }
            };
        }
    }

    public static final void LIZJ(Subcategory subcategory, int i, String title, boolean z, Function1<? super Integer, Unit> onClick, C0F5S c0f5s, int i2) {
        int i3;
        boolean z2;
        boolean z3;
        ArrayList<SubscribeChannel> arrayList;
        SubscribeChannel subscribeChannel;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        Intrinsics.checkNotNullParameter(subcategory, "subcategory");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(-1447824823);
        if ((i2 & 6) == 0) {
            if (composerImplLJIJJLI.LIZLLL(subcategory)) {
                i8 = 4;
            } else {
                i8 = 2;
            }
            i3 = i8 | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            if (composerImplLJIJJLI.LJJIIJ(i)) {
                i7 = 32;
            } else {
                i7 = 16;
            }
            i3 |= i7;
        }
        if ((i2 & 384) == 0) {
            if (composerImplLJIJJLI.LJIIJJI(title)) {
                i6 = 256;
            } else {
                i6 = 128;
            }
            i3 |= i6;
        }
        if ((i2 & 3072) == 0) {
            if (composerImplLJIJJLI.LJJII(z)) {
                i5 = 2048;
            } else {
                i5 = 1024;
            }
            i3 |= i5;
        }
        if ((i2 & 24576) == 0) {
            if (composerImplLJIJJLI.LIZLLL(onClick)) {
                i4 = 16384;
            } else {
                i4 = 8192;
            }
            i3 |= i4;
        }
        if ((i3 & 9363) == 9362 && composerImplLJIJJLI.LJIIZILJ()) {
            composerImplLJIJJLI.LJIJ();
        } else {
            composerImplLJIJJLI.LJIILJJIL(-1336146284);
            Object objLJII = composerImplLJIJJLI.LJII();
            C0F5S.LIZ.getClass();
            C0F5Y c0f5y = C0F5X.LIZIZ;
            if (objLJII == c0f5y) {
                objLJII = new C371090Ea0();
                composerImplLJIJJLI.LJIILIIL(objLJII);
            }
            InterfaceC370670EYk interfaceC370670EYk = (InterfaceC370670EYk) objLJII;
            composerImplLJIJJLI.LJJJJ(false);
            C387180Ezx c387180Ezx = InterfaceC387190Ezy.LIZ;
            InterfaceC387190Ezy interfaceC387190EzyLJ = PaddingKt.LJ(c387180Ezx, 16, 15);
            composerImplLJIJJLI.LJIILJJIL(-1336137021);
            if ((57344 & i3) == 16384) {
                z2 = true;
            } else {
                z2 = false;
            }
            if ((i3 & 112) == 32) {
                z3 = true;
            } else {
                z3 = false;
            }
            boolean z4 = z2 | z3;
            Object objLJII2 = composerImplLJIJJLI.LJII();
            if (z4 || objLJII2 == c0f5y) {
                objLJII2 = new AObjectS83S0101000_8(onClick, i, 2);
                composerImplLJIJJLI.LJIILIIL(objLJII2);
            }
            composerImplLJIJJLI.LJJJJ(false);
            InterfaceC387190Ezy interfaceC387190EzyLIZ = C387080Ezn.LIZ(interfaceC387190EzyLJ, interfaceC370670EYk, null, true, null, null, (Function0) objLJII2);
            C0F24.LIZ.getClass();
            C0F1R c0f1r = C0F1O.LJIILIIL;
            composerImplLJIJJLI.LJIILJJIL(-483455358);
            C0FH2 c0fh2LIZ = C388650F5o.LIZ(C0F3B.LIZJ, c0f1r, composerImplLJIJJLI);
            composerImplLJIJJLI.LJIILJJIL(-1323940314);
            int iLIZ = C0F5V.LIZ(composerImplLJIJJLI);
            C0FRQ c0frqLJJIZ = composerImplLJIJJLI.LJJIZ();
            ComposeUiNode.LJFF.getClass();
            Function0<ComposeUiNode> function0 = ComposeUiNode.Companion.LIZIZ;
            ComposableLambdaImpl composableLambdaImplLIZ = C0F4W.LIZ(interfaceC387190EzyLIZ);
            if (composerImplLJIJJLI.LIZIZ instanceof C1IP8) {
                composerImplLJIJJLI.LJIIJ();
                if (composerImplLJIJJLI.LJJJI) {
                    composerImplLJIJJLI.LJIIIIZZ(function0);
                } else {
                    composerImplLJIJJLI.LJFF();
                }
                Function2<ComposeUiNode, C0FH2, Unit> function2 = ComposeUiNode.Companion.LJ;
                C388350F4k.LIZ(composerImplLJIJJLI, c0fh2LIZ, function2);
                Function2<ComposeUiNode, C0FKW, Unit> function22 = ComposeUiNode.Companion.LIZLLL;
                C388350F4k.LIZ(composerImplLJIJJLI, c0frqLJJIZ, function22);
                Function2<ComposeUiNode, Integer, Unit> function23 = ComposeUiNode.Companion.LJFF;
                if (composerImplLJIJJLI.LJJJI || !Intrinsics.areEqual(composerImplLJIJJLI.LJII(), Integer.valueOf(iLIZ))) {
                    composerImplLJIJJLI.LJIILIIL(Integer.valueOf(iLIZ));
                    composerImplLJIJJLI.LJJI(Integer.valueOf(iLIZ), function23);
                }
                composableLambdaImplLIZ.invoke(new C0F4V(composerImplLJIJJLI), composerImplLJIJJLI, 0);
                composerImplLJIJJLI.LJIILJJIL(2058660585);
                FillElement fillElement = C0F3W.LIZ;
                C0F1S c0f1s = C0F1O.LJIIJ;
                composerImplLJIJJLI.LJIILJJIL(693286680);
                C0FH2 c0fh2LIZ2 = C388640F5n.LIZ(C0F3B.LIZ, c0f1s, composerImplLJIJJLI);
                composerImplLJIJJLI.LJIILJJIL(-1323940314);
                int iLIZ2 = C0F5V.LIZ(composerImplLJIJJLI);
                C0FRQ c0frqLJJIZ2 = composerImplLJIJJLI.LJJIZ();
                ComposableLambdaImpl composableLambdaImplLIZ2 = C0F4W.LIZ(fillElement);
                if (composerImplLJIJJLI.LIZIZ instanceof C1IP8) {
                    composerImplLJIJJLI.LJIIJ();
                    if (composerImplLJIJJLI.LJJJI) {
                        composerImplLJIJJLI.LJIIIIZZ(function0);
                    } else {
                        composerImplLJIJJLI.LJFF();
                    }
                    C388350F4k.LIZ(composerImplLJIJJLI, c0fh2LIZ2, function2);
                    C388350F4k.LIZ(composerImplLJIJJLI, c0frqLJJIZ2, function22);
                    if (composerImplLJIJJLI.LJJJI || !Intrinsics.areEqual(composerImplLJIJJLI.LJII(), Integer.valueOf(iLIZ2))) {
                        composerImplLJIJJLI.LJIILIIL(Integer.valueOf(iLIZ2));
                        composerImplLJIJJLI.LJJI(Integer.valueOf(iLIZ2), function23);
                    }
                    composableLambdaImplLIZ2.invoke(new C0F4V(composerImplLJIJJLI), composerImplLJIJJLI, 0);
                    composerImplLJIJJLI.LJIILJJIL(2058660585);
                    float f = 12;
                    C388600F5j.LIZ(title, PaddingKt.LJII(C388710F5u.LIZ.LIZIZ(c387180Ezx, true), 0.0f, 0.0f, f, 0.0f, 11), C0F6K.LIZ(composerImplLJIJJLI).LJIIZILJ(), C0F6K.LIZIZ(composerImplLJIJJLI).LJ, null, 0L, null, null, 0L, 2, false, 1, 0, null, composerImplLJIJJLI, ((i3 >> 6) & 14) | 805306368, 48, 13808);
                    C0F4F.LIZ(z, false, 0.0f, composerImplLJIJJLI, (i3 >> 9) & 14, 6);
                    composerImplLJIJJLI.LJJJJ(false);
                    composerImplLJIJJLI.LJJJJ(true);
                    composerImplLJIJJLI.LJJJJ(false);
                    composerImplLJIJJLI.LJJJJ(false);
                    composerImplLJIJJLI.LJIILJJIL(-1455734200);
                    if (subcategory.LJIIJ == 1 && C389380F8j.LJII(Integer.valueOf(i)) && (arrayList = subcategory.LJFF) != null && (subscribeChannel = (SubscribeChannel) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList)) != null) {
                        C388550F5e.LIZ(subscribeChannel.LIZJ, C0F3T.LIZ(C0F3W.LJ(C0F3W.LJIIIZ(PaddingKt.LJII(c387180Ezx, 0.0f, 25, 0.0f, 0.0f, 13), 94), 192), C388840F6h.LIZ(8)), composerImplLJIJJLI, 0, 0);
                        String str = subscribeChannel.LIZIZ;
                        if (str == null) {
                            str = "";
                        }
                        C388600F5j.LIZ(str, PaddingKt.LJII(c387180Ezx, 0.0f, f, 0.0f, 10, 5), C0F6K.LIZ(composerImplLJIJJLI).LJIIZILJ(), C0F6K.LIZIZ(composerImplLJIJJLI).LJ, null, 0L, null, null, 0L, 2, false, 1, 0, null, composerImplLJIJJLI, 805306416, 48, 13808);
                    }
                    composerImplLJIJJLI.LJJJJ(false);
                    composerImplLJIJJLI.LJJJJ(false);
                    composerImplLJIJJLI.LJJJJ(true);
                    composerImplLJIJJLI.LJJJJ(false);
                    composerImplLJIJJLI.LJJJJ(false);
                } else {
                    C0F5V.LIZIZ();
                    throw null;
                }
            } else {
                C0F5V.LIZIZ();
                throw null;
            }
        }
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            c1iovLJJJJJL.LIZLLL = new AObjectS0S1212000_8(subcategory, title, z, onClick, i, i2, 3);
        }
    }
}
