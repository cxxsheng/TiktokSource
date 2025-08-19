package X;

import android.app.Activity;
import android.app.Dialog;
import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.plugin.PluginHelper;
import com.bytedance.android.shopping.anchorv3.repository.dto.FallbackPage;
import com.bytedance.commerce.base.string.StringUtilKt;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D8v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C338540D8v {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Dialog dialog) {
        Intrinsics.checkNotNullParameter(dialog, "<this>");
        Activity activity = PluginHelper.getActivity(dialog.getContext());
        if (activity != null && !activity.isFinishing() && !activity.isDestroyed() && dialog.isShowing()) {
            dialog.dismiss();
        }
    }

    public static boolean LIZIZ(FallbackPage fallbackPage) {
        ECUrlModel icon;
        List<String> urlList;
        String text;
        Object value;
        Object value2;
        Intrinsics.checkNotNullParameter(fallbackPage, "<this>");
        if (!fallbackPage.getShow() || (icon = fallbackPage.getIcon()) == null || (urlList = icon.getUrlList()) == null || !(!urlList.isEmpty()) || (text = fallbackPage.getText()) == null || !StringUtilKt.isNotNullOrEmpty(text)) {
            return false;
        }
        Object hostSettings = Boolean.TRUE;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue("ec_inflow_deleted_product_card_opt", hostSettings, true)) == null) {
                value2 = hostSettings;
            }
            hostSettings = OptSettingManager.getHostSettings("ec_inflow_deleted_product_card_opt", value2, hostSettings);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue("ec_inflow_deleted_product_card_opt", hostSettings, true)) != null) {
                hostSettings = value;
            }
        }
        if (!((Boolean) hostSettings).booleanValue()) {
            return false;
        }
        return true;
    }
}
