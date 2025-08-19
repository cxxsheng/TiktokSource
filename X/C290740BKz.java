package X;

import android.app.Activity;
import android.app.Dialog;
import android.view.View;
import android.view.Window;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BKz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C290740BKz {
    public static Dialog LIZ(Activity activity, View contentView, int i, int i2, int i3, int i4) {
        if ((i4 & 8) != 0) {
            i = -1;
        }
        if ((i4 & 16) != 0) {
            i2 = -2;
        }
        if ((i4 & 32) != 0) {
            i3 = 0;
        }
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        Dialog dialog = new Dialog(activity, R.style.__res_0x7f12090e);
        dialog.setContentView(contentView);
        dialog.setCanceledOnTouchOutside(false);
        dialog.setCancelable(false);
        Window window = dialog.getWindow();
        if (window != null) {
            window.setLayout(i, i2);
            if (i3 != 0) {
                window.setBackgroundDrawableResource(i3);
            }
        }
        return dialog;
    }
}
