package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.livesdk.interactivity.barrage.setting.vs.VSLiveLandscapeBarrageSettingDialog;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0riD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1603180riD {
    public static void LIZ(Context context, DataCenter dataCenter, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(context);
        if (fragmentActivityLIZIZ != null) {
            FragmentManager supportFragmentManager = fragmentActivityLIZIZ.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            if (supportFragmentManager.findFragmentByTag("VSLandscapeBarrageSettingDialog") instanceof VSLiveLandscapeBarrageSettingDialog) {
                Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("VSLandscapeBarrageSettingDialog");
                Intrinsics.checkNotNull(fragmentFindFragmentByTag, "null cannot be cast to non-null type com.bytedance.android.livesdk.interactivity.barrage.setting.vs.VSLiveLandscapeBarrageSettingDialog");
                VSLiveLandscapeBarrageSettingDialog vSLiveLandscapeBarrageSettingDialog = (VSLiveLandscapeBarrageSettingDialog) fragmentFindFragmentByTag;
                vSLiveLandscapeBarrageSettingDialog.setMContext(context);
                vSLiveLandscapeBarrageSettingDialog.setMDataCenter(dataCenter);
                vSLiveLandscapeBarrageSettingDialog.mRequestPage = str;
                vSLiveLandscapeBarrageSettingDialog.showNow(supportFragmentManager, "VSLandscapeBarrageSettingDialog");
                return;
            }
            VSLiveLandscapeBarrageSettingDialog vSLiveLandscapeBarrageSettingDialog2 = new VSLiveLandscapeBarrageSettingDialog();
            vSLiveLandscapeBarrageSettingDialog2.setMContext(context);
            vSLiveLandscapeBarrageSettingDialog2.setMDataCenter(dataCenter);
            vSLiveLandscapeBarrageSettingDialog2.mRequestPage = str;
            vSLiveLandscapeBarrageSettingDialog2.showNow(supportFragmentManager, "VSLandscapeBarrageSettingDialog");
        }
    }
}
