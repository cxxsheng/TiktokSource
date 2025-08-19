package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.broadcast.dialog.FansClubSettingDetailDialog;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05dV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1439405dV {
    @JvmStatic
    public static void LIZ(Context context, C2585009xt c2585009xt) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (context instanceof FragmentActivity) {
            FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            if (supportFragmentManager.findFragmentByTag("FansClubSettingDetailDialog") instanceof FansClubSettingDetailDialog) {
                Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("FansClubSettingDetailDialog");
                Intrinsics.checkNotNull(fragmentFindFragmentByTag, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.dialog.FansClubSettingDetailDialog");
                FansClubSettingDetailDialog fansClubSettingDetailDialog = (FansClubSettingDetailDialog) fragmentFindFragmentByTag;
                fansClubSettingDetailDialog.setAnimationType("right");
                fansClubSettingDetailDialog.setShouldUseNewPanel(true);
                fansClubSettingDetailDialog.fansClubConfig = c2585009xt;
                if (fansClubSettingDetailDialog.isAdded()) {
                    return;
                }
                fansClubSettingDetailDialog.showNow(supportFragmentManager, "FansClubSettingDetailDialog");
                return;
            }
            FansClubSettingDetailDialog fansClubSettingDetailDialog2 = new FansClubSettingDetailDialog();
            fansClubSettingDetailDialog2.fansClubConfig = c2585009xt;
            fansClubSettingDetailDialog2.showNow(supportFragmentManager, "FansClubSettingDetailDialog");
        }
    }
}
