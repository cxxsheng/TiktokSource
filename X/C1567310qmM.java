package X;

import com.ss.android.ugc.aweme.bottomsheet.dialogfragment.AbsBottomSheetDialogFragment;
import com.ss.android.ugc.aweme.bottomsheet.dialogfragment.WebBottomSheetDialogFragment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qmM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1567310qmM extends C1567380qmT {
    public final AbsBottomSheetDialogFragment LIZJ;

    public final void LIZ(C08MJ listener) {
        WebBottomSheetDialogFragment webBottomSheetDialogFragment;
        Intrinsics.checkNotNullParameter(listener, "listener");
        AbsBottomSheetDialogFragment absBottomSheetDialogFragment = this.LIZJ;
        if ((absBottomSheetDialogFragment instanceof WebBottomSheetDialogFragment) && (webBottomSheetDialogFragment = (WebBottomSheetDialogFragment) absBottomSheetDialogFragment) != null) {
            webBottomSheetDialogFragment.setTitleBarListener(listener);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1567310qmM(C1567350qmQ args) {
        WebBottomSheetDialogFragment webBottomSheetDialogFragment;
        super(args);
        Intrinsics.checkNotNullParameter(args, "args");
        AbsBottomSheetDialogFragment absBottomSheetDialogFragmentLIZ = C1567390qmU.LIZ.LIZ();
        if (absBottomSheetDialogFragmentLIZ != null) {
            absBottomSheetDialogFragmentLIZ.setParams(args);
            if ((absBottomSheetDialogFragmentLIZ instanceof WebBottomSheetDialogFragment) && (webBottomSheetDialogFragment = (WebBottomSheetDialogFragment) absBottomSheetDialogFragmentLIZ) != null) {
                webBottomSheetDialogFragment.setWebViewClientDelegate(new C0W80(this));
            }
        } else {
            absBottomSheetDialogFragmentLIZ = null;
        }
        this.LIZJ = absBottomSheetDialogFragmentLIZ;
    }
}
