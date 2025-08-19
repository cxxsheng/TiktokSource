package X;

import android.content.DialogInterface;
import com.bytedance.android.livesdk.wgamex.gameinvite.AnchorInviteDialogFragment;
import com.bytedance.android.livesdk.wgamex.gameinvite.AnchorInviteViewModel;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17x3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21237417x3 {
    @JvmStatic
    public static AnchorInviteDialogFragment LIZ(DataCenter dataCenter, AnchorInviteViewModel viewModel, long j, DialogInterface.OnDismissListener dismissListener) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(dismissListener, "dismissListener");
        AnchorInviteDialogFragment anchorInviteDialogFragment = new AnchorInviteDialogFragment();
        anchorInviteDialogFragment.dataCenter = dataCenter;
        anchorInviteDialogFragment.viewModel = viewModel;
        anchorInviteDialogFragment.gameId = j;
        anchorInviteDialogFragment.dismissListener = dismissListener;
        Object obj = dataCenter.get("data_is_portrait", (String) Boolean.TRUE);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        anchorInviteDialogFragment.isPortrait = zBooleanValue;
        anchorInviteDialogFragment.isNeedShowStatusBar = zBooleanValue;
        return anchorInviteDialogFragment;
    }
}
