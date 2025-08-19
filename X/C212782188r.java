package X;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.broadcast.dialog.AnnounceSettingDialog;
import com.bytedance.android.live.core.utils.ActivityUtil;
import com.bytedance.android.livesdkapi.announcement.OpenAnnounceSettingConfig;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.188r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C212782188r {
    @JvmStatic
    public static void LIZ(OpenAnnounceSettingConfig config) {
        Context context;
        boolean z;
        Intrinsics.checkNotNullParameter(config, "config");
        Context context2 = config.getContext();
        if (context2 != null && (context2 instanceof FragmentActivity)) {
            context = config.getContext();
        } else {
            ActivityUtil.LIZ.getClass();
            Activity activityLIZLLL = ActivityUtil.LIZLLL();
            Intrinsics.checkNotNull(activityLIZLLL, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            context = (FragmentActivity) activityLIZLLL;
        }
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        AnnounceSettingDialog announceSettingDialog = new AnnounceSettingDialog();
        announceSettingDialog.setDialogCallback(config.getCallback());
        announceSettingDialog.setEnterFromType(config.getEnterFromType());
        Long l = config.LJIJJ;
        if (l != null && l.longValue() != 0) {
            z = false;
        } else {
            z = true;
        }
        announceSettingDialog.setNewAnnounce(z);
        announceSettingDialog.setAnnouncementId(config.LJIJJ);
        announceSettingDialog.isChosenDialogOpend = config.LJIJJLI;
        announceSettingDialog.setFromFansGroupEdit(config.LJIL);
        announceSettingDialog.setConfig(config);
        announceSettingDialog.showNow(supportFragmentManager, "ttlivesdk_AnnounceSettingOpt");
    }
}
