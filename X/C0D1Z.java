package X;

import android.net.Uri;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.utils.ECUrlUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D1Z, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D1Z {
    public static String LIZ = "";

    public static boolean LIZIZ(String str) {
        boolean iesec_pdp_prerender_buy_now = ECSettingKeys.getIESEC_PDP_PRERENDER_BUY_NOW();
        if (str == null && (str = LIZ) == null) {
            str = "";
        }
        boolean booleanQueryParameter = Uri.parse(str).getBooleanQueryParameter("canUsePrerender", false);
        if (!iesec_pdp_prerender_buy_now || !booleanQueryParameter) {
            return false;
        }
        return true;
    }

    public static String LIZ(int i, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        ECUrlUtil eCUrlUtil = ECUrlUtil.INSTANCE;
        return eCUrlUtil.replaceOrAppend(eCUrlUtil.replaceOrAppend(url, "prerender_cache_key", "buy_now_yata_pre_render_pdp"), "is_pre_render", String.valueOf(i));
    }
}
