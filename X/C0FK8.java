package X;

import androidx.compose.ui.modifier.ModifierLocalManager;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.OwnerSnapshotObserver;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0FK8, reason: invalid class name */
/* loaded from: classes54.dex */
public interface C0FK8 {
    public static final C392470FKg LJI = C392470FKg.LIZ;

    void LIZ(LayoutNode layoutNode, long j);

    void LIZIZ(boolean z);

    void LIZJ(C0FKN c0fkn);

    void LJ();

    void LJFF(LayoutNode layoutNode, boolean z, boolean z2, boolean z3);

    void LJI(Function0<Unit> function0);

    void LJII();

    void LJIIIIZZ(LayoutNode layoutNode, boolean z);

    void LJIIJ(LayoutNode layoutNode);

    void LJIIJJI(LayoutNode layoutNode);

    void LJIIL(LayoutNode layoutNode);

    long LJIILIIL(long j);

    void LJIILJJIL();

    InterfaceC392340FJt LJIILL(Function0 function0, Function1 function1);

    void LJIILLIIL(LayoutNode layoutNode, boolean z, boolean z2);

    InterfaceC392600FKt getAccessibilityManager();

    InterfaceC392640FKx getAutofill();

    C392980FMf getAutofillTree();

    InterfaceC392610FKu getClipboardManager();

    CoroutineContext getCoroutineContext();

    InterfaceC371120Ea3 getDensity();

    C0FLU getDragAndDropManager();

    C0FKH getFocusOwner();

    InterfaceC376370EiW getFontFamilyResolver();

    C0FCB getFontLoader();

    InterfaceC392570FKq getHapticFeedBack();

    InterfaceC372280Ebv getInputModeManager();

    LayoutDirection getLayoutDirection();

    ModifierLocalManager getModifierLocalManager();

    C0F45 getPlacementScope();

    InterfaceC390380FCf getPointerIconService();

    LayoutNode getRoot();

    C389970FAq getSharedDrawScope();

    boolean getShowLayoutBounds();

    OwnerSnapshotObserver getSnapshotObserver();

    InterfaceC392620FKv getSoftwareKeyboardController();

    C0FN1 getTextInputService();

    InterfaceC392630FKw getTextToolbar();

    InterfaceC371430EaY getViewConfiguration();

    InterfaceC392590FKs getWindowInfo();

    boolean requestFocus();

    void setShowLayoutBounds(boolean z);
}
