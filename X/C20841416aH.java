package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.im.sdk.chat.input.live.LiveAdvanceNoticeBottomSheetDialog;
import com.ss.android.ugc.aweme.im.sdk.chat.input.live.model.ImAdvancedNoticeSettingModel;
import com.ss.android.ugc.aweme.im.sdk.chat.input.live.model.LiveAnnouncementRecordHelper;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16aH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20841416aH {
    public static void LIZ(FragmentActivity fragmentActivity, long j, ImAdvancedNoticeSettingModel settingModel, Fragment fragment, String str, Long l) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        Intrinsics.checkNotNullParameter(settingModel, "settingModel");
        LiveAdvanceNoticeBottomSheetDialog liveAdvanceNoticeBottomSheetDialog = new LiveAdvanceNoticeBottomSheetDialog(fragmentActivity, j, settingModel, str);
        if (l != null) {
            Lazy lazy = LiveAnnouncementRecordHelper.LIZ;
            ((Keva) LiveAnnouncementRecordHelper.LIZ.getValue()).storeLong("last_appointment_id", l.longValue());
            liveAdvanceNoticeBottomSheetDialog.refreshSummaryData();
        }
        C1451405fR.LIZ(liveAdvanceNoticeBottomSheetDialog, 10, fragment);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(liveAdvanceNoticeBottomSheetDialog);
    }
}
