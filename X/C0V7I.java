package X;

import android.content.Context;
import android.content.DialogInterface;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.dialog.alert.StyleController;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V7I, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V7I {
    public static void LIZ(FragmentActivity activity, String blockTitle, final String blockContent) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(blockTitle, "blockTitle");
        Intrinsics.checkNotNullParameter(blockContent, "blockContent");
        if (blockContent.length() > 0) {
            DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(activity);
            duxAlertDialogBuilder.title(blockTitle);
            duxAlertDialogBuilder.body(new StyleController() { // from class: X.03n9
                @Override // com.bytedance.dux.dialog.alert.StyleController
                public final void attachToDialog(DuxAlertDialog dialog) {
                    Intrinsics.checkNotNullParameter(dialog, "dialog");
                }

                @Override // com.bytedance.dux.dialog.alert.StyleController
                public final void attachToParent(Context context, FrameLayout frameLayout) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(frameLayout, "frameLayout");
                    ViewGroup.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
                    TextView textView = new TextView(context);
                    textView.setTextSize(14.0f);
                    textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextReverse2));
                    textView.setGravity(17);
                    textView.setText(blockContent);
                    frameLayout.addView(textView, layoutParams);
                }
            });
            duxAlertDialogBuilder.verticalButton();
            DuxAlertDialogBuilder.positiveButton$default(duxAlertDialogBuilder, "确定", new DialogInterface.OnClickListener() { // from class: X.0V7J
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                }
            }, (ButtonStyleController.TextColorType) null, 4, (Object) null);
            duxAlertDialogBuilder.show();
        }
    }
}
