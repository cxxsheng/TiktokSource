package X;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.businesstools.PrivateMsgSettingDialog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oJK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1472430oJK {
    public static void LIZ(FragmentActivity activity, String appId, boolean z, String settingDesc) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(settingDesc, "settingDesc");
        PrivateMsgSettingDialog privateMsgSettingDialog = new PrivateMsgSettingDialog();
        Bundle bundle = new Bundle();
        bundle.putString("param_app_id", appId);
        bundle.putString("param_setting_desc", settingDesc);
        bundle.putBoolean("param_is_enable", z);
        privateMsgSettingDialog.setArguments(bundle);
        FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        privateMsgSettingDialog.show(supportFragmentManager, "PrivateMsgSettingDialog");
    }
}
