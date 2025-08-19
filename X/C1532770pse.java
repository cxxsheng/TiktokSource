package X;

import com.lynx.animax.util.LynxAnimaX;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.LynxUI;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pse, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1532770pse extends Behavior {
    public C1532770pse() {
        super("animax-view");
    }

    @Override // com.lynx.tasm.behavior.Behavior
    public final LynxUI<?> createUI(LynxContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LynxAnimaX.inst().init(null);
        LynxUI<?> lynxUICreateUI = LynxAnimaX.inst().createUI(context);
        Intrinsics.checkNotNullExpressionValue(lynxUICreateUI, "createUI(...)");
        return lynxUICreateUI;
    }
}
