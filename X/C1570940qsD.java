package X;

import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.LynxFlattenUI;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.ui.image.FlattenUIImage;
import com.lynx.tasm.ui.image.UIImage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qsD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1570940qsD extends Behavior {
    public C1570940qsD() {
        super("origin-image");
    }

    @Override // com.lynx.tasm.behavior.Behavior
    public final LynxFlattenUI createFlattenUI(LynxContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new FlattenUIImage(context);
    }

    @Override // com.lynx.tasm.behavior.Behavior
    public final LynxUI<?> createUI(LynxContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new UIImage(context);
    }
}
