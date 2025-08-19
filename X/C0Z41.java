package X;

import android.util.TypedValue;
import android.view.View;
import com.GlobalProxyLancet;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.search.ai.AiConversationSearchInfo;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.base.SearchAiNativeWrapLayout;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.RenderInfoItem;
import com.ss.ugc.android.cachalot.core.model.UiInfo;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0Z41, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z41 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZJ(FeedStructModel feedStructModel) {
        JsonObject jsonObjectLIZ;
        JsonElement jsonElement;
        RenderInfoItem renderInfoItem = feedStructModel.getRenderInfoItem();
        if (renderInfoItem != null && (jsonObjectLIZ = renderInfoItem.LIZ()) != null && (jsonElement = jsonObjectLIZ.get("type")) != null && jsonElement.getAsInt() == 999666) {
            return true;
        }
        return false;
    }

    public static float LIZ(FeedStructModel feedStructModel) {
        UiInfo uiInfoLIZLLL;
        RenderInfoItem renderInfoItem = feedStructModel.getRenderInfoItem();
        Float fValueOf = null;
        if (renderInfoItem != null && (uiInfoLIZLLL = renderInfoItem.LIZLLL()) != null) {
            if (uiInfoLIZLLL.LJIIJ() != null) {
                fValueOf = Float.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, r0.floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            if (uiInfoLIZLLL.LJIIJJI() != null) {
                fValueOf = Float.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, r0.intValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            if (fValueOf != null && fValueOf.floatValue() > 0.0f) {
                return fValueOf.floatValue();
            }
        }
        Integer num = 12;
        return TypedValue.applyDimension(1, num.floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
    }

    public static String LIZIZ(FeedStructModel model) {
        DynamicCardData dynamicCardData;
        AiConversationSearchInfo conversationInfo;
        String searchId;
        String imprId;
        JsonElement jsonElement;
        String asString;
        JsonElement jsonElement2;
        String asString2;
        Intrinsics.checkNotNullParameter(model, "model");
        JsonObject log = model.getLog();
        if (log == null || (jsonElement2 = log.get("search_id")) == null || (asString2 = jsonElement2.getAsString()) == null) {
            JsonObject log2 = model.getLog();
            Object data = null;
            if (log2 == null || (jsonElement = log2.get("impr_id")) == null || (asString = jsonElement.getAsString()) == null) {
                LogPbBean logPbBean = model.getLogPbBean();
                if (logPbBean == null || (imprId = logPbBean.getImprId()) == null) {
                    BusinessDataItem businessDataItem = model.getBusinessDataItem();
                    if (businessDataItem != null) {
                        data = businessDataItem.getData();
                    }
                    if (!(data instanceof DynamicCardData) || (dynamicCardData = (DynamicCardData) data) == null || (conversationInfo = dynamicCardData.getConversationInfo()) == null || (searchId = conversationInfo.getSearchId()) == null) {
                        return "";
                    }
                    return searchId;
                }
                return imprId;
            }
            return asString;
        }
        return asString2;
    }

    public static boolean LIZLLL(FeedStructModel model) {
        String asString;
        String asString2;
        JsonObject jsonObjectLIZ;
        JsonElement jsonElement;
        JsonObject jsonObjectLIZ2;
        JsonElement jsonElement2;
        JsonObject jsonObjectLIZ3;
        JsonElement jsonElement3;
        Intrinsics.checkNotNullParameter(model, "model");
        if (!LIZJ(model)) {
            RenderInfoItem renderInfoItem = model.getRenderInfoItem();
            String asString3 = null;
            if (renderInfoItem != null && (jsonObjectLIZ3 = renderInfoItem.LIZ()) != null && (jsonElement3 = jsonObjectLIZ3.get("schema")) != null) {
                asString = jsonElement3.getAsString();
            } else {
                asString = null;
            }
            if (!C0Z42.LIZ(asString)) {
                RenderInfoItem renderInfoItem2 = model.getRenderInfoItem();
                if (renderInfoItem2 != null && (jsonObjectLIZ2 = renderInfoItem2.LIZ()) != null && (jsonElement2 = jsonObjectLIZ2.get("card_type_name")) != null) {
                    asString2 = jsonElement2.getAsString();
                } else {
                    asString2 = null;
                }
                if (!Intrinsics.areEqual(asString2, "douyin_ai_query_recommend")) {
                    RenderInfoItem renderInfoItem3 = model.getRenderInfoItem();
                    if (renderInfoItem3 != null && (jsonObjectLIZ = renderInfoItem3.LIZ()) != null && (jsonElement = jsonObjectLIZ.get("card_type_name")) != null) {
                        asString3 = jsonElement.getAsString();
                    }
                    if (!Intrinsics.areEqual(asString3, "douyin_ai_search_extra_panel")) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static void LJ(View view, boolean z) {
        if (view instanceof C1214220har) {
            ((C1214220har) view).setInterceptTouchEvent(z);
            return;
        }
        if (view instanceof C887370Ykm) {
            C887370Ykm c887370Ykm = (C887370Ykm) view;
            C1065003zJ c1065003zJLIZIZ = C1205900hNR.LIZIZ(c887370Ykm);
            if (c1065003zJLIZIZ != null) {
                c1065003zJLIZIZ.setInterceptTouchEvent(z);
            } else {
                c887370Ykm.setInterceptTouchEvent(z);
            }
            if (z) {
                return;
            }
            c887370Ykm.setInterceptTouchEvent(false);
            return;
        }
        if (!(view instanceof SearchAiNativeWrapLayout)) {
            return;
        }
        ((SearchAiNativeWrapLayout) view).setInterceptTouchEvent(z);
    }
}
