package X;

import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M36, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M36 {
    public static final <T> QUIModule LIZ(QUIModule qUIModule, Class<T> target) {
        List<QUIModule> subModules;
        Intrinsics.checkNotNullParameter(target, "target");
        if (qUIModule == null || (subModules = qUIModule.getSubModules()) == null) {
            return null;
        }
        for (QUIModule qUIModule2 : subModules) {
            if (target.isInstance(qUIModule2)) {
                return qUIModule2;
            }
            QUIModule qUIModuleLIZ = LIZ(qUIModule2, target);
            if (qUIModuleLIZ != null) {
                return qUIModuleLIZ;
            }
        }
        return null;
    }
}
