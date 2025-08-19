package X;

import android.net.Uri;
import com.bytedance.android.ec.common.impl.sku.SkuViewModel;
import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.Setting;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0De1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C348100De1 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(SkuViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Object obj = ExperimentEntityUtiilKt.setting("buynow_h5_android_sku_prerender", Boolean.class, Boolean.FALSE, Setting.INSTANCE.isSticky());
        if (obj == null) {
            Intrinsics.throwNpe();
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String strLIZJ = C348580Den.LIZJ(viewModel);
        if (strLIZJ == null || strLIZJ.length() == 0) {
            return false;
        }
        boolean booleanQueryParameter = Uri.parse(strLIZJ).getBooleanQueryParameter("canUsePrerender", false);
        if (zBooleanValue && booleanQueryParameter) {
            return true;
        }
        return false;
    }
}
