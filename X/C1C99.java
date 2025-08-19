package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.tt.miniapp.event.InnerEventHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1C99, reason: invalid class name */
/* loaded from: classes43.dex */
public abstract class C1C99 extends Behavior {
    public final BdpAppContext LIZ;
    public final String LIZIZ;

    public abstract LynxUI<?> LIZ(LynxContext lynxContext);

    @Override // com.lynx.tasm.behavior.Behavior
    public final LynxUI<?> createUI(LynxContext lynxContext) {
        if (lynxContext != null) {
            InnerEventHelper.mpComponent(this.LIZ, this.LIZIZ);
            return LIZ(lynxContext);
        }
        LynxUI<?> lynxUICreateUI = super.createUI(null);
        Intrinsics.checkNotNullExpressionValue(lynxUICreateUI, "{\n                super.…ateUI(null)\n            }");
        return lynxUICreateUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1C99(BdpAppContext appContext, String componentName) {
        super(componentName);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        this.LIZ = appContext;
        this.LIZIZ = componentName;
    }
}
