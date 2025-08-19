package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.broadcast.dialog.AnnounceExpireDateSettingDialog;
import java.util.Calendar;
import java.util.TimeZone;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.189Q, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C189Q {
    @JvmStatic
    public static void LIZ(C212803189m config) {
        Intrinsics.checkNotNullParameter(config, "config");
        Context context = config.LIZ;
        if (context instanceof FragmentActivity) {
            FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            AnnounceExpireDateSettingDialog announceExpireDateSettingDialog = new AnnounceExpireDateSettingDialog();
            announceExpireDateSettingDialog.setEnterFromType(config.LIZIZ);
            Calendar calendar = Calendar.getInstance(TimeZone.getDefault());
            calendar.setTimeInMillis(config.LJ * 1000);
            announceExpireDateSettingDialog.setCurSelectYear(calendar.get(1));
            announceExpireDateSettingDialog.setCurSelectMonth(calendar.get(2));
            announceExpireDateSettingDialog.setCurSelectDay(calendar.get(5));
            announceExpireDateSettingDialog.setMaxCanSelectTimestamp(config.LIZLLL);
            announceExpireDateSettingDialog.setMinCanSelectTimestamp(config.LIZJ);
            AnnounceExpireDateSettingDialog.Companion.getClass();
            announceExpireDateSettingDialog.showNow(supportFragmentManager, AnnounceExpireDateSettingDialog.TAG);
        }
    }
}
