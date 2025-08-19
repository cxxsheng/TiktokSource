package X;

import android.content.Context;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.livesdk.announcement.AnnouncementEntryDialog;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18AF, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C18AF {
    @JvmStatic
    public static void LIZ(Context context, boolean z, String requestPage, C18AH closeCallback, String liveType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        Intrinsics.checkNotNullParameter(closeCallback, "closeCallback");
        Intrinsics.checkNotNullParameter(liveType, "liveType");
        if (!(context instanceof FragmentActivity)) {
            return;
        }
        FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        if (supportFragmentManager.findFragmentByTag("AnnouncementEntryDialog") instanceof AnnouncementEntryDialog) {
            Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("AnnouncementEntryDialog");
            Intrinsics.checkNotNull(fragmentFindFragmentByTag, "null cannot be cast to non-null type com.bytedance.android.livesdk.announcement.AnnouncementEntryDialog");
            DialogFragment dialogFragment = (DialogFragment) fragmentFindFragmentByTag;
            if (dialogFragment.isAdded()) {
                return;
            }
            dialogFragment.showNow(supportFragmentManager, "AnnouncementEntryDialog");
            return;
        }
        AnnouncementEntryDialog announcementEntryDialog = new AnnouncementEntryDialog();
        announcementEntryDialog.setWhiteTheme(z);
        announcementEntryDialog.setRequestPage(requestPage);
        announcementEntryDialog.setCloseCallback(closeCallback);
        announcementEntryDialog.setLiveType(liveType);
        announcementEntryDialog.showNow(supportFragmentManager, "AnnouncementEntryDialog");
    }
}
