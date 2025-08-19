package X;

import android.content.Context;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.broadcast.dialog.AnnounceTimeSettingDialog;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.188m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C212777188m {
    @JvmStatic
    public static void LIZ(C212778188n config) {
        Intrinsics.checkNotNullParameter(config, "config");
        Context context = config.LIZ;
        if (context instanceof FragmentActivity) {
            FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            if (supportFragmentManager.findFragmentByTag("AnnounceTimeSettingDialogOpt") instanceof AnnounceTimeSettingDialog) {
                Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("AnnounceTimeSettingDialogOpt");
                Intrinsics.checkNotNull(fragmentFindFragmentByTag, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.dialog.AnnounceTimeSettingDialog");
                DialogFragment dialogFragment = (DialogFragment) fragmentFindFragmentByTag;
                if (dialogFragment.isAdded()) {
                    return;
                }
                dialogFragment.showNow(supportFragmentManager, "AnnounceTimeSettingDialogOpt");
                return;
            }
            new AnnounceTimeSettingDialog().showNow(supportFragmentManager, "AnnounceTimeSettingDialogOpt");
        }
    }
}
