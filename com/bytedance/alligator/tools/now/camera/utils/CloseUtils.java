package com.bytedance.alligator.tools.now.camera.utils;

import X.C1771900w6L;
import X.C1772060w6b;
import X.C1772360w75;
import X.C1773510w8w;
import X.C1773520w8x;
import android.os.Build;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.alligator.tools.now.camera.ui.NewMomentSettingsDialog;
import com.bytedance.alligator.tools.now.camera.ui.SwitchesSettingsItem;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS448S0000000_35;
import kotlin.jvm.internal.ALambdaS972S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class CloseUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(FragmentActivity context, boolean z) {
        NewMomentSettingsDialog newMomentSettingsDialog;
        Intrinsics.checkNotNullParameter(context, "context");
        BrandService brandService = BrandService.INSTANCE;
        brandService.getClass();
        String string = brandService.getString("发布{social_brand}后自动保存", BrandService.LIZIZ);
        C1773520w8x c1773520w8x = NewMomentSettingsDialog.Companion;
        FragmentManager supportFragmentManager = context.getSupportFragmentManager();
        C1773510w8w c1773510w8w = new C1773510w8w();
        Keva keva = C1772360w75.LIZ;
        boolean z2 = true;
        if (!keva.getBoolean("save_local_when_publish", true) || (Build.VERSION.SDK_INT < 30 && !SystemPermissionUtils.LJ(context))) {
            z2 = false;
        }
        ((ArrayList) c1773510w8w.LIZ).add(new SwitchesSettingsItem(R.drawable.__res_0x7f08292b, string, z2, z, new ALambdaS972S0100000_35(context, 3)));
        if (z) {
            String string2 = context.getString(R.string.__res_0x7f117761);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            ((ArrayList) c1773510w8w.LIZ).add(new SwitchesSettingsItem(R.drawable.__res_0x7f08292c, string2, keva.getBoolean("save_local_with_frame", false), false, AFLambdaS448S0000000_35.get$arr$(0)));
        }
        c1773520w8x.getClass();
        Fragment fragmentFindFragmentByTag = null;
        if (supportFragmentManager != null) {
            fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("NewMomentSettingsDialog");
        }
        if (!(fragmentFindFragmentByTag instanceof NewMomentSettingsDialog) || (newMomentSettingsDialog = (NewMomentSettingsDialog) fragmentFindFragmentByTag) == null) {
            newMomentSettingsDialog = new NewMomentSettingsDialog();
            newMomentSettingsDialog.getSettingsItems().addAll(c1773510w8w.LIZ);
        }
        newMomentSettingsDialog.show(context.getSupportFragmentManager());
        C1772060w6b.LIZ.getClass();
        C1771900w6L.LIZ.onEventV3("click_moment_post_page_more_button");
    }
}
