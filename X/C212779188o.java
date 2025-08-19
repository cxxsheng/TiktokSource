package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.broadcast.dialog.AnnounceShowSettingDialog;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.188o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C212779188o {
    @JvmStatic
    public static void LIZ(C212780188p config) {
        Intrinsics.checkNotNullParameter(config, "config");
        Context context = config.LIZ;
        if (context instanceof FragmentActivity) {
            FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            AnnounceShowSettingDialog announceShowSettingDialog = new AnnounceShowSettingDialog();
            announceShowSettingDialog.setEnterFromType(config.LIZIZ);
            AnnounceShowSettingDialog.Companion.getClass();
            announceShowSettingDialog.showNow(supportFragmentManager, AnnounceShowSettingDialog.TAG);
        }
    }
}
