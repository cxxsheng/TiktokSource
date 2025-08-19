package X;

import android.content.Context;
import android.content.DialogInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.livesdk.audiencerecord.LiveAudienceBacktrackPreviewDialog;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ek7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2294081Ek7 {
    @JvmStatic
    public static void LIZ(Context context, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        LIZIZ(context, dataCenter, "live_room", null);
    }

    @JvmStatic
    public static void LIZIZ(Context context, DataCenter dataCenter, String source, DialogInterface.OnDismissListener onDismissListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(source, "source");
        if (context instanceof FragmentActivity) {
            FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            LiveAudienceBacktrackPreviewDialog liveAudienceBacktrackPreviewDialog = new LiveAudienceBacktrackPreviewDialog();
            liveAudienceBacktrackPreviewDialog.setData(dataCenter);
            liveAudienceBacktrackPreviewDialog.enterFrom = source;
            if (liveAudienceBacktrackPreviewDialog.mService != null) {
                dataCenter.lambda$put$1("cmd_live_toolbarmore_dialog_dismiss", new Object());
                dataCenter.lambda$put$1("cmd_backtrack_preview_dialog_show", Boolean.TRUE);
                liveAudienceBacktrackPreviewDialog.showNow(supportFragmentManager, "LiveAudienceBacktrackPreviewDialog");
                liveAudienceBacktrackPreviewDialog.logShow();
            }
            liveAudienceBacktrackPreviewDialog.setOnDismissListener(onDismissListener);
        }
    }
}
