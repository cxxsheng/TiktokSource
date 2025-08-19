package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.livesdk.announce.AnnouncementInfo;
import com.bytedance.android.livesdk.announcement.AnnouncementSettingVideoDialog;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.182A, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C182A {
    @JvmStatic
    public static void LIZ(Context context, boolean z, AnnouncementInfo announcementInfo, String enterFrom, Long l, C0B5Q c0b5q, AnonymousClass1890 anonymousClass1890, boolean z2, int i) {
        Intrinsics.checkNotNullParameter(announcementInfo, "announcementInfo");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (context instanceof FragmentActivity) {
            FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            if (supportFragmentManager.findFragmentByTag("AnnouncementSettingVideoDialog") instanceof AnnouncementSettingVideoDialog) {
                Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("AnnouncementSettingVideoDialog");
                Intrinsics.checkNotNull(fragmentFindFragmentByTag, "null cannot be cast to non-null type com.bytedance.android.livesdk.announcement.AnnouncementSettingVideoDialog");
                AnnouncementSettingVideoDialog announcementSettingVideoDialog = (AnnouncementSettingVideoDialog) fragmentFindFragmentByTag;
                announcementSettingVideoDialog.setAnimationType("right");
                announcementSettingVideoDialog.setShouldUseNewPanel(true);
                announcementSettingVideoDialog.lightTheme = z;
                announcementSettingVideoDialog.enterFrom = enterFrom;
                announcementSettingVideoDialog.announcementInfo = announcementInfo;
                announcementSettingVideoDialog.actionListener = c0b5q;
                announcementSettingVideoDialog.calendarStartTime = l;
                announcementSettingVideoDialog.callback = anonymousClass1890;
                announcementSettingVideoDialog.isPostLink = z2;
                announcementSettingVideoDialog.enterFromType = Integer.valueOf(i);
                if (announcementSettingVideoDialog.isAdded()) {
                    return;
                }
                announcementSettingVideoDialog.showNow(supportFragmentManager, "AnnouncementSettingVideoDialog");
                return;
            }
            AnnouncementSettingVideoDialog announcementSettingVideoDialog2 = new AnnouncementSettingVideoDialog();
            announcementSettingVideoDialog2.announcementInfo = announcementInfo;
            announcementSettingVideoDialog2.lightTheme = z;
            announcementSettingVideoDialog2.enterFrom = enterFrom;
            announcementSettingVideoDialog2.enterFromMerge = announcementSettingVideoDialog2.enterFromMerge;
            announcementSettingVideoDialog2.actionListener = c0b5q;
            announcementSettingVideoDialog2.calendarStartTime = l;
            announcementSettingVideoDialog2.callback = anonymousClass1890;
            announcementSettingVideoDialog2.isPostLink = z2;
            announcementSettingVideoDialog2.enterFromType = Integer.valueOf(i);
            announcementSettingVideoDialog2.showNow(supportFragmentManager, "AnnouncementSettingVideoDialog");
        }
    }
}
