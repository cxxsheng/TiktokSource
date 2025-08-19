package X;

import android.content.Context;
import android.view.Window;
import android.view.accessibility.AccessibilityManager;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DlK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C352630DlK {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ(Context context) {
        if (context != null) {
            Object systemService = context.getSystemService("accessibility");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
            AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
            if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Window LIZ(Context context, Fragment fragment) {
        InterfaceC352620DlJ interfaceC352620DlJ;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (!(context instanceof InterfaceC352620DlJ) || (interfaceC352620DlJ = (InterfaceC352620DlJ) context) == null) {
            ActivityResultCaller parentFragment = fragment.getParentFragment();
            if (!(parentFragment instanceof InterfaceC352620DlJ) || (interfaceC352620DlJ = (InterfaceC352620DlJ) parentFragment) == null) {
                return null;
            }
        }
        return interfaceC352620DlJ.getDiaLogWindow();
    }
}
