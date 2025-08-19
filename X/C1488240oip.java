package X;

import android.content.Context;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.announcement.AnnouncementSettingDialog2;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oip, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1488240oip {
    @JvmStatic
    public static void LIZ(Context context, boolean z, String requestPage, String enterFrom, String liveType, boolean z2, boolean z3, boolean z4, boolean z5, InterfaceC1488050oiW interfaceC1488050oiW) {
        boolean z6;
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(liveType, "liveType");
        if (context != null && (context instanceof FragmentActivity)) {
            FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            if (supportFragmentManager.findFragmentByTag("AnnouncementCreateDialog") instanceof AnnouncementSettingDialog2) {
                Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("AnnouncementCreateDialog");
                Intrinsics.checkNotNull(fragmentFindFragmentByTag, "null cannot be cast to non-null type com.bytedance.android.livesdk.announcement.AnnouncementSettingDialog2");
                DialogFragment dialogFragment = (DialogFragment) fragmentFindFragmentByTag;
                if (dialogFragment.isAdded()) {
                    return;
                }
                dialogFragment.showNow(supportFragmentManager, "AnnouncementCreateDialog");
                return;
            }
            AnnouncementSettingDialog2 announcementSettingDialog2 = new AnnouncementSettingDialog2();
            announcementSettingDialog2.setLightTheme(z);
            announcementSettingDialog2.requestPage = requestPage;
            announcementSettingDialog2.enterFrom = enterFrom;
            announcementSettingDialog2.setLiveType(liveType);
            announcementSettingDialog2.setBackToSettingPage(z5);
            announcementSettingDialog2.setCloseCallback(interfaceC1488050oiW);
            announcementSettingDialog2.setFullScreen(z2);
            announcementSettingDialog2.setEnableFanGroupMention(z3);
            announcementSettingDialog2.setEnablePublishVideo(z4);
            announcementSettingDialog2.showNow(supportFragmentManager, "AnnouncementCreateDialog");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create AnnouncementSettingDialog2, invalid context: ");
        if (context == null) {
            z6 = true;
        } else {
            z6 = false;
        }
        sb.append(z6);
        ALogger.e("AnnouncementCreateDialog", StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static void LIZJ(Context context, boolean z, String requestPage, String enterFrom, String liveType, boolean z2, boolean z3, boolean z4, boolean z5, Map previewExtraLog, InterfaceC1488050oiW interfaceC1488050oiW) {
        boolean z6;
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(liveType, "liveType");
        Intrinsics.checkNotNullParameter(previewExtraLog, "previewExtraLog");
        if (context != null && (context instanceof FragmentActivity)) {
            FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            if (supportFragmentManager.findFragmentByTag("AnnouncementCreateDialog") instanceof AnnouncementSettingDialog2) {
                Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("AnnouncementCreateDialog");
                Intrinsics.checkNotNull(fragmentFindFragmentByTag, "null cannot be cast to non-null type com.bytedance.android.livesdk.announcement.AnnouncementSettingDialog2");
                DialogFragment dialogFragment = (DialogFragment) fragmentFindFragmentByTag;
                if (dialogFragment.isAdded()) {
                    return;
                }
                dialogFragment.showNow(supportFragmentManager, "AnnouncementCreateDialog");
                return;
            }
            AnnouncementSettingDialog2 announcementSettingDialog2 = new AnnouncementSettingDialog2();
            announcementSettingDialog2.setLightTheme(z);
            announcementSettingDialog2.requestPage = requestPage;
            announcementSettingDialog2.enterFrom = enterFrom;
            announcementSettingDialog2.setLiveType(liveType);
            announcementSettingDialog2.setBackToSettingPage(z5);
            announcementSettingDialog2.setCloseCallback(interfaceC1488050oiW);
            announcementSettingDialog2.setFullScreen(z2);
            announcementSettingDialog2.setEnableFanGroupMention(z3);
            announcementSettingDialog2.setEnablePublishVideo(z4);
            Map<String, String> previewExtraLog2 = announcementSettingDialog2.getPreviewExtraLog();
            previewExtraLog2.clear();
            previewExtraLog2.putAll(previewExtraLog);
            announcementSettingDialog2.showNow(supportFragmentManager, "AnnouncementCreateDialog");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create AnnouncementSettingDialog2, invalid context: ");
        if (context == null) {
            z6 = true;
        } else {
            z6 = false;
        }
        sb.append(z6);
        ALogger.e("AnnouncementCreateDialog", StringBuilderCache.release(sb));
    }
}
