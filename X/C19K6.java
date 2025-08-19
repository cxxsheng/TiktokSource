package X;

import com.bytedance.iac.iacGen.api.IaCCreativeTools;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.behavior.ui.krypton.LynxKryptonHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19K6, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19K6 {
    public static void LIZ(Object obj) {
        if (obj instanceof LynxView) {
            IaCCreativeTools.get().getIntegration_control().LIZ().getClass();
            IaCCreativeTools.get().getIntegration_control().LIZ().getClass();
            C1765720vwN c1765720vwN = new AbstractC1765700vwL() { // from class: X.0vwN
                @Override // X.AbstractC1765700vwL
                public final ClassLoader LIZ() {
                    return null;
                }

                @Override // X.AbstractC1765700vwL
                public final String LIZIZ(String plugin) {
                    Intrinsics.checkNotNullParameter(plugin, "plugin");
                    return "";
                }

                @Override // X.AbstractC1765700vwL
                public final boolean LIZLLL() {
                    return true;
                }

                @Override // X.AbstractC1765700vwL
                public final void LIZJ(String plugin, C1765710vwM c1765710vwM) {
                    Intrinsics.checkNotNullParameter(plugin, "plugin");
                    c1765710vwM.LIZ(true, "douyin is embed");
                }
            };
            LynxKryptonHelper lynxKryptonHelperLIZ = C1804620wx7.LIZ((LynxView) obj);
            if (lynxKryptonHelperLIZ != null) {
                lynxKryptonHelperLIZ.registerService(AbstractC1765700vwL.class, c1765720vwN);
            }
        }
    }
}
