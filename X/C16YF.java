package X;

import com.ss.android.ugc.aweme.services.publish.ExtensionState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16YF, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16YF {
    public static final ExtensionState LIZ(ExtensionState extensionState, Boolean bool, Boolean bool2, Boolean bool3) {
        boolean zIsAvailable;
        boolean zIsSelected;
        boolean zIsEnable;
        Intrinsics.checkNotNullParameter(extensionState, "<this>");
        if (bool != null) {
            zIsAvailable = bool.booleanValue();
        } else {
            zIsAvailable = extensionState.isAvailable();
        }
        if (bool2 != null) {
            zIsSelected = bool2.booleanValue();
        } else {
            zIsSelected = extensionState.isSelected();
        }
        if (bool3 != null) {
            zIsEnable = bool3.booleanValue();
        } else {
            zIsEnable = extensionState.isEnable();
        }
        return extensionState.copy(extensionState.identity, zIsAvailable, zIsSelected, zIsEnable);
    }
}
