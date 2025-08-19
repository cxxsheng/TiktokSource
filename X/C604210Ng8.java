package X;

import android.app.Dialog;
import android.view.Window;
import android.view.WindowManager;
import com.bytedance.android.shopping.store.tabkit.container.TabKitDialogFragment;
import com.bytedance.android.shopping.store.tabkit.router.TabKitRouterParams;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ng8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C604210Ng8 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(TabKitDialogFragment tabKitDialogFragment, TabKitRouterParams tabKitRouterParams) {
        int i;
        Dialog dialog;
        Window window;
        Window window2;
        WindowManager.LayoutParams attributes;
        Integer numValueOf;
        if (tabKitDialogFragment == null) {
            return;
        }
        String pageExitAnim = null;
        if (tabKitRouterParams != null) {
            pageExitAnim = tabKitRouterParams.getPageExitAnim();
        }
        if (Intrinsics.areEqual(pageExitAnim, "fade")) {
            i = R.style.__res_0x7f12052a;
        } else {
            i = R.style.__res_0x7f120528;
        }
        Dialog dialog2 = tabKitDialogFragment.getDialog();
        if ((dialog2 == null || (window2 = dialog2.getWindow()) == null || (attributes = window2.getAttributes()) == null || (numValueOf = Integer.valueOf(attributes.windowAnimations)) == null || numValueOf.intValue() != i) && (dialog = tabKitDialogFragment.getDialog()) != null && (window = dialog.getWindow()) != null) {
            window.setWindowAnimations(i);
        }
    }
}
