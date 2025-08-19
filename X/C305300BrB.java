package X;

import android.content.Context;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.livesdk.announcement.time.AnnouncementTimeSettingDialog;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BrB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C305300BrB {
    @JvmStatic
    public static void LIZ(Context context, C182W c182w, InterfaceC291200BMt interfaceC291200BMt, boolean z, String requestPage, boolean z2) {
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        if (context instanceof FragmentActivity) {
            FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            if (supportFragmentManager.findFragmentByTag("AnnouncementTimeSettingDialog") instanceof AnnouncementTimeSettingDialog) {
                Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("AnnouncementTimeSettingDialog");
                Intrinsics.checkNotNull(fragmentFindFragmentByTag, "null cannot be cast to non-null type com.bytedance.android.livesdk.announcement.time.AnnouncementTimeSettingDialog");
                DialogFragment dialogFragment = (DialogFragment) fragmentFindFragmentByTag;
                if (dialogFragment.isAdded()) {
                    return;
                }
                dialogFragment.showNow(supportFragmentManager, "AnnouncementTimeSettingDialog");
                return;
            }
            AnnouncementTimeSettingDialog announcementTimeSettingDialog = new AnnouncementTimeSettingDialog();
            announcementTimeSettingDialog.requestPage = requestPage;
            announcementTimeSettingDialog.dateInfo = c182w;
            announcementTimeSettingDialog.setWhiteTheme(z);
            announcementTimeSettingDialog.ignorePeriod = z2;
            announcementTimeSettingDialog.showNow(supportFragmentManager, "AnnouncementTimeSettingDialog");
            announcementTimeSettingDialog.setActionListener(interfaceC291200BMt);
        }
    }
}
