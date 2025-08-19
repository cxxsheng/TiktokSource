package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.livesdk.interactivity.roomnotice.view.RoomNoticeDialog;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06lc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1744506lc {
    @JvmStatic
    public static RoomNoticeDialog LIZ(FragmentActivity activity, String str, String str2) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        RoomNoticeDialog roomNoticeDialog = new RoomNoticeDialog();
        roomNoticeDialog.show(activity.getSupportFragmentManager(), "RoomNoticeDialog");
        roomNoticeDialog.setDialogCallback(null);
        if (str == null) {
            str = "";
        }
        RoomNoticeDialog.userId = str;
        if (str2 == null) {
            str2 = "";
        }
        RoomNoticeDialog.enterType = str2;
        return roomNoticeDialog;
    }
}
