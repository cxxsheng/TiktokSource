package X;

import com.lynx.tasm.LynxView;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.krypton.LynxKryptonHelper;
import com.lynx.tasm.behavior.ui.krypton.LynxKryptonModule;

/* renamed from: X.0wx7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1804620wx7 {
    public static LynxKryptonHelper LIZ(LynxView lynxView) {
        LynxContext lynxContext = lynxView.getLynxContext();
        if (lynxContext == null) {
            LLog.e("LynxKryptonUtils", "context is null");
            return null;
        }
        LynxKryptonModule lynxKryptonModule = (LynxKryptonModule) lynxContext.getExtensionModuleByKey("LynxKryptonModule");
        if (lynxKryptonModule == null) {
            LLog.e("LynxKryptonUtils", "krypton module is null");
            return null;
        }
        return lynxKryptonModule.getLynxKryptonHelper();
    }
}
