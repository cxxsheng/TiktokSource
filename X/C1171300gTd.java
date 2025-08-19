package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.model.commodity.CommodityResultParam;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0gTd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1171300gTd {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String str, CommodityResultParam commodityResultParam, SearchResultParam searchResultParam, String str2, String str3, String str4, List list) {
        boolean z;
        Intrinsics.checkNotNullParameter(commodityResultParam, "commodityResultParam");
        Intrinsics.checkNotNullParameter(searchResultParam, "searchResultParam");
        if (str != null) {
            if (str.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    jSONObject.putOpt("filter_option", commodityResultParam.getFilterOption());
                    jSONObject.putOpt("filter_option_id", commodityResultParam.getFilterOptionId());
                    jSONObject.putOpt("filter_option_type", commodityResultParam.getFilterOptionType());
                    jSONObject.putOpt("tab_search_type", commodityResultParam.getTabSearchType());
                    jSONObject.putOpt("pre_search_id", str2);
                    jSONObject.putOpt("filter_origin_search_id", str3);
                    jSONObject.putOpt("enter_method", searchResultParam.getEnterMethod());
                    jSONObject.putOpt("is_banner_search", Boolean.valueOf(commodityResultParam.getIsBannerSearch()));
                    jSONObject.putOpt("is_banner_select", Boolean.valueOf(commodityResultParam.getIsBannerSelect()));
                    jSONObject.putOpt("pass_through", str4);
                    if (((ArrayList) list).size() > 0) {
                        jSONObject.putOpt("select_position", C1192580h1x.LIZIZ.jsonArray(GsonUtil.toJson(list)));
                    }
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.com5.uti.sor1", "con6sorpar", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        }
        return str;
    }
}
