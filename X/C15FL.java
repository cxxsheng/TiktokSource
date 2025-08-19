package X;

import android.content.Context;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.livesdk.announcement.instruction.AnnouncementInstructionDialog;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15FL, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15FL {
    @JvmStatic
    public static void LIZ(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!(context instanceof FragmentActivity)) {
            return;
        }
        FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        if (supportFragmentManager.findFragmentByTag("AnnouncementInstructionDialog") instanceof AnnouncementInstructionDialog) {
            Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("AnnouncementInstructionDialog");
            Intrinsics.checkNotNull(fragmentFindFragmentByTag, "null cannot be cast to non-null type com.bytedance.android.livesdk.announcement.instruction.AnnouncementInstructionDialog");
            DialogFragment dialogFragment = (DialogFragment) fragmentFindFragmentByTag;
            if (dialogFragment.isAdded()) {
                return;
            }
            dialogFragment.showNow(supportFragmentManager, "AnnouncementInstructionDialog");
            return;
        }
        AnnouncementInstructionDialog announcementInstructionDialog = new AnnouncementInstructionDialog();
        announcementInstructionDialog.whiteTheme = z;
        announcementInstructionDialog.showNow(supportFragmentManager, "AnnouncementInstructionDialog");
    }
}
