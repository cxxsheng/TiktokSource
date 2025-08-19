package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.broadcast.dialog.AnnounceCreateSuccessDialog;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1892, reason: invalid class name */
/* loaded from: classes39.dex */
public final class AnonymousClass1892 {
    @JvmStatic
    public static void LIZ(AnonymousClass1896 config) {
        Intrinsics.checkNotNullParameter(config, "config");
        Context context = config.LIZ;
        if (context instanceof FragmentActivity) {
            FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            AnnounceCreateSuccessDialog announceCreateSuccessDialog = new AnnounceCreateSuccessDialog();
            announceCreateSuccessDialog.setAnnouncementId(Long.valueOf(config.LIZIZ));
            announceCreateSuccessDialog.setEnterFromType(config.LIZLLL);
            announceCreateSuccessDialog.setCalendarStartTime(config.LJFF);
            announceCreateSuccessDialog.setDialogCallback(config.LIZJ);
            announceCreateSuccessDialog.setFromChooseDialog(config.LJ);
            announceCreateSuccessDialog.setMContext(config.LIZ);
            announceCreateSuccessDialog.showNow(supportFragmentManager, announceCreateSuccessDialog.getTag());
        }
    }
}
