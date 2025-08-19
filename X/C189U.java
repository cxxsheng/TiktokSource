package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.broadcast.dialog.AnnounceGlobalSettingDialog;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.189U, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C189U {
    @JvmStatic
    public static void LIZ(C212806189p config) {
        Intrinsics.checkNotNullParameter(config, "config");
        Context context = config.LIZ;
        if (context instanceof FragmentActivity) {
            FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            AnnounceGlobalSettingDialog announceGlobalSettingDialog = new AnnounceGlobalSettingDialog();
            announceGlobalSettingDialog.setEnterFromType(config.LIZIZ);
            AnnounceGlobalSettingDialog.Companion.getClass();
            announceGlobalSettingDialog.showNow(supportFragmentManager, AnnounceGlobalSettingDialog.TAG);
        }
    }
}
