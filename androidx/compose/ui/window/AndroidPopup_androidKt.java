package androidx.compose.ui.window;

import X.AnonymousClass0974;
import X.C0EV9;
import X.C0F3U;
import X.C0F4V;
import X.C0F4W;
import X.C0F5S;
import X.C0F5V;
import X.C0F5X;
import X.C0FAB;
import X.C0FH2;
import X.C0FMT;
import X.C0FRQ;
import X.C1IOV;
import X.C1IP8;
import X.C2386641IOd;
import X.C385290Ewu;
import X.C385950Exy;
import X.C386970Ezc;
import X.C388350F4k;
import X.C388910F6o;
import X.C389400F8l;
import X.InterfaceC371120Ea3;
import X.InterfaceC387190Ezy;
import X.InterfaceC387300F0j;
import X.InterfaceC387420F0v;
import X.InterfaceC388040F3f;
import android.view.View;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.LayoutDirection;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.List;
import java.util.UUID;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.ALambdaS15S1400000_8;
import kotlin.jvm.internal.ALambdaS3S0402000_8;
import kotlin.jvm.internal.ALambdaS481S0200000_8;
import kotlin.jvm.internal.ALambdaS584S0200000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class AndroidPopup_androidKt {
    public static final C385950Exy LIZ = CompositionLocalKt.LIZJ(AFLambdaS304S0000000_8.get$arr$(59));

    public static final void LIZ(InterfaceC388040F3f interfaceC388040F3f, Function0<Unit> function0, C0FMT c0fmt, Function2<? super C0F5S, ? super Integer, Unit> function2, C0F5S c0f5s, int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        boolean z;
        Object obj;
        C0FMT c0fmt2 = c0fmt;
        final Function0<Unit> function02 = function0;
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(-830247068);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 14) == 0) {
            if (composerImplLJIJJLI.LJIIJJI(interfaceC388040F3f)) {
                i4 = 4;
            } else {
                i4 = 2;
            }
            i3 = i4 | i;
        } else {
            i3 = i;
        }
        int i8 = i2 & 2;
        if (i8 != 0) {
            i3 |= 48;
        } else if ((i & 112) == 0) {
            if (composerImplLJIJJLI.LIZLLL(function02)) {
                i5 = 32;
            } else {
                i5 = 16;
            }
            i3 |= i5;
        }
        int i9 = i2 & 4;
        if (i9 != 0) {
            i3 |= 384;
        } else if ((i & 896) == 0) {
            if (composerImplLJIJJLI.LJIIJJI(c0fmt2)) {
                i6 = 256;
            } else {
                i6 = 128;
            }
            i3 |= i6;
        }
        if ((i2 & 8) != 0) {
            i3 |= 3072;
        } else if ((i & 7168) == 0) {
            if (composerImplLJIJJLI.LIZLLL(function2)) {
                i7 = 2048;
            } else {
                i7 = 1024;
            }
            i3 |= i7;
        }
        if ((i3 & 5851) == 1170 && composerImplLJIJJLI.LJIIZILJ()) {
            composerImplLJIJJLI.LJIJ();
        } else {
            if (i8 != 0) {
                function02 = null;
            }
            if (i9 != 0) {
                c0fmt2 = new C0FMT(63);
            }
            View view = (View) composerImplLJIJJLI.LJIILLIIL(AndroidCompositionLocals_androidKt.LJFF);
            InterfaceC371120Ea3 interfaceC371120Ea3 = (InterfaceC371120Ea3) composerImplLJIJJLI.LJIILLIIL(CompositionLocalsKt.LJ);
            final String str = (String) composerImplLJIJJLI.LJIILLIIL(LIZ);
            final LayoutDirection layoutDirection = (LayoutDirection) composerImplLJIJJLI.LJIILLIIL(CompositionLocalsKt.LJIIJ);
            composerImplLJIJJLI.LJIILJJIL(-1165786124);
            C2386641IOd c2386641IOdLJJIJIL = composerImplLJIJJLI.LJJIJIL();
            composerImplLJIJJLI.LJJIJIIJI();
            AnonymousClass0974 anonymousClass0974LJIIJJI = C388910F6o.LJIIJJI(function2, composerImplLJIJJLI);
            UUID uuid = (UUID) C0FAB.LIZ(new Object[0], null, AFLambdaS304S0000000_8.get$arr$(60), composerImplLJIJJLI, 6);
            composerImplLJIJJLI.LJIILJJIL(-492369756);
            Object objLJII = composerImplLJIJJLI.LJII();
            C0F5S.LIZ.getClass();
            if (objLJII == C0F5X.LIZIZ) {
                PopupLayout popupLayout = popupLayout;
                z = true;
                function02 = function02;
                PopupLayout popupLayout2 = new PopupLayout(function02, c0fmt2, str, view, interfaceC371120Ea3, interfaceC388040F3f, uuid);
                popupLayout.LJI(c2386641IOdLJJIJIL, new ComposableLambdaImpl(1302892335, new ALambdaS584S0200000_8(popupLayout, (PopupLayout) anonymousClass0974LJIIJJI, (C0EV9<? extends Function2<? super C0F5S, ? super Integer, Unit>>) 9), true));
                composerImplLJIJJLI.LJIILIIL(popupLayout);
                obj = popupLayout;
            } else {
                z = true;
                obj = objLJII;
            }
            composerImplLJIJJLI.LJJJJ(false);
            final PopupLayout popupLayout3 = (PopupLayout) obj;
            Function0<Unit> function03 = function02;
            C385290Ewu.LIZIZ(popupLayout3, new ALambdaS15S1400000_8(popupLayout3, (PopupLayout) function03, (Function0<Unit>) c0fmt2, (C0FMT) str, (String) layoutDirection, (LayoutDirection) 0), composerImplLJIJJLI);
            function02 = function03;
            final C0FMT c0fmt3 = c0fmt2;
            composerImplLJIJJLI.LJJIIZ(new Function0<Unit>() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    popupLayout3.LJII(function02, c0fmt3, str, layoutDirection);
                    return Unit.INSTANCE;
                }
            });
            C385290Ewu.LIZIZ(interfaceC388040F3f, new ALambdaS481S0200000_8(popupLayout3, interfaceC388040F3f, 38), composerImplLJIJJLI);
            C385290Ewu.LIZLLL(popupLayout3, new AndroidPopup_androidKt$Popup$5(popupLayout3, null), composerImplLJIJJLI);
            InterfaceC387190Ezy interfaceC387190EzyLIZ = C386970Ezc.LIZ(InterfaceC387190Ezy.LIZ, new ALambdaS892S0100000_8(popupLayout3, 85));
            C0FH2 c0fh2 = new C0FH2() { // from class: androidx.compose.ui.window.AndroidPopup_androidKt$Popup$8
                @Override // X.C0FH2
                public final /* synthetic */ int LIZ(NodeCoordinator nodeCoordinator, List list, int i10) {
                    return C389400F8l.LIZ(this, nodeCoordinator, list, i10);
                }

                @Override // X.C0FH2
                public final /* synthetic */ int LIZIZ(NodeCoordinator nodeCoordinator, List list, int i10) {
                    return C389400F8l.LIZIZ(this, nodeCoordinator, list, i10);
                }

                @Override // X.C0FH2
                public final /* synthetic */ int LIZJ(NodeCoordinator nodeCoordinator, List list, int i10) {
                    return C389400F8l.LIZLLL(this, nodeCoordinator, list, i10);
                }

                @Override // X.C0FH2
                public final /* synthetic */ int LIZLLL(NodeCoordinator nodeCoordinator, List list, int i10) {
                    return C389400F8l.LIZJ(this, nodeCoordinator, list, i10);
                }

                @Override // X.C0FH2
                public final InterfaceC387300F0j LJ(InterfaceC387420F0v interfaceC387420F0v, List<? extends C0F3U> list, long j) {
                    popupLayout3.setParentLayoutDirection(layoutDirection);
                    return interfaceC387420F0v.LJJIL(0, 0, MapsKt__MapsKt.emptyMap(), AFLambdaS360S0000000_8.get$arr$(BuildConfig.VERSION_CODE));
                }
            };
            composerImplLJIJJLI.LJIILJJIL(-1323940314);
            int iLIZ = C0F5V.LIZ(composerImplLJIJJLI);
            C0FRQ c0frqLJJIZ = composerImplLJIJJLI.LJJIZ();
            ComposeUiNode.LJFF.getClass();
            Function0<ComposeUiNode> function04 = ComposeUiNode.Companion.LIZIZ;
            ComposableLambdaImpl composableLambdaImplLIZ = C0F4W.LIZ(interfaceC387190EzyLIZ);
            if (composerImplLJIJJLI.LIZIZ instanceof C1IP8) {
                composerImplLJIJJLI.LJIIJ();
                if (composerImplLJIJJLI.LJJJI) {
                    composerImplLJIJJLI.LJIIIIZZ(function04);
                } else {
                    composerImplLJIJJLI.LJFF();
                }
                C388350F4k.LIZ(composerImplLJIJJLI, c0fh2, ComposeUiNode.Companion.LJ);
                C388350F4k.LIZ(composerImplLJIJJLI, c0frqLJJIZ, ComposeUiNode.Companion.LIZLLL);
                Function2<ComposeUiNode, Integer, Unit> function22 = ComposeUiNode.Companion.LJFF;
                if (composerImplLJIJJLI.LJJJI || !Intrinsics.areEqual(composerImplLJIJJLI.LJII(), Integer.valueOf(iLIZ))) {
                    composerImplLJIJJLI.LJIILIIL(Integer.valueOf(iLIZ));
                    composerImplLJIJJLI.LJJI(Integer.valueOf(iLIZ), function22);
                }
                composableLambdaImplLIZ.invoke(new C0F4V(composerImplLJIJJLI), composerImplLJIJJLI, 0);
                composerImplLJIJJLI.LJIILJJIL(2058660585);
                composerImplLJIJJLI.LJJJJ(false);
                composerImplLJIJJLI.LJJJJ(z);
                composerImplLJIJJLI.LJJJJ(false);
            } else {
                C0F5V.LIZIZ();
                throw null;
            }
        }
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            c1iovLJJJJJL.LIZLLL = new ALambdaS3S0402000_8(interfaceC388040F3f, (InterfaceC388040F3f) function02, (Function0<Unit>) c0fmt2, (C0FMT) function2, (Function2<? super C0F5S, ? super Integer, Unit>) i, i2, 1);
        }
    }
}
