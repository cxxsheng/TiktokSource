package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.discover.model.CommodityText;
import com.ss.android.ugc.aweme.discover.model.SearchClickLinkConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YWu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C879850YWu {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(SearchClickLinkConfig searchClickLinkConfig, CommodityText commodityText) {
        String type;
        String source = null;
        if (commodityText != null) {
            type = commodityText.getType();
        } else {
            type = null;
        }
        if (Intrinsics.areEqual(type, "less_result")) {
            return true;
        }
        if (searchClickLinkConfig != null) {
            source = searchClickLinkConfig.getSource();
        }
        if (TextUtils.equals(source, "ecom_billion_subsidy")) {
            return true;
        }
        return false;
    }
}
