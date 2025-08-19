package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.broadcast.api.model.ScheduledSettingInfo;
import com.bytedance.android.live.broadcast.dialog.ForenoticeSettingDialog;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mlc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1413090mlc {
    @JvmStatic
    public static void LIZ(Context context, int i, ScheduledSettingInfo scheduledSettingInfo, String str, InterfaceC1448630ngw interfaceC1448630ngw) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (context instanceof FragmentActivity) {
            FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            if (supportFragmentManager.findFragmentByTag("ForenoticeSettingDialog") instanceof ForenoticeSettingDialog) {
                Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("ForenoticeSettingDialog");
                Intrinsics.checkNotNull(fragmentFindFragmentByTag, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.dialog.ForenoticeSettingDialog");
                ForenoticeSettingDialog forenoticeSettingDialog = (ForenoticeSettingDialog) fragmentFindFragmentByTag;
                if (forenoticeSettingDialog.isAdded()) {
                    return;
                }
                forenoticeSettingDialog.setData(scheduledSettingInfo, i, str, interfaceC1448630ngw);
                forenoticeSettingDialog.showNow(supportFragmentManager, "ForenoticeSettingDialog");
                return;
            }
            ForenoticeSettingDialog forenoticeSettingDialog2 = new ForenoticeSettingDialog();
            forenoticeSettingDialog2.setData(scheduledSettingInfo, i, str, interfaceC1448630ngw);
            forenoticeSettingDialog2.showNow(supportFragmentManager, "ForenoticeSettingDialog");
        }
    }
}
