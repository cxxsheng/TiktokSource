package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.RenderInfoItem;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yu6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C893150Yu6 {
    public static final void LIZ(FeedStructModel feedStructModel, Function1<? super FeedStructModel, Unit> function1) {
        String strLIZJ;
        Object data;
        Object data2;
        SearchDynamicPatch searchDynamicPatch;
        String str;
        SearchDynamicPatch searchDynamicPatch2;
        Intrinsics.checkNotNullParameter(feedStructModel, "<this>");
        if (1 == ABManager.getInstance().getIntValue(true, "search_ai_web_to_lynx", 31744, 1)) {
            RenderInfoItem renderInfoItem = feedStructModel.getRenderInfoItem();
            Object data3 = null;
            if (renderInfoItem != null) {
                strLIZJ = renderInfoItem.LIZJ();
            } else {
                strLIZJ = null;
            }
            if (Intrinsics.areEqual(strLIZJ, "2")) {
                BusinessDataItem businessDataItem = feedStructModel.getBusinessDataItem();
                if (businessDataItem != null) {
                    data = businessDataItem.getData();
                } else {
                    data = null;
                }
                if (data instanceof DynamicCardData) {
                    BusinessDataItem businessDataItem2 = feedStructModel.getBusinessDataItem();
                    if (businessDataItem2 != null) {
                        data2 = businessDataItem2.getData();
                    } else {
                        data2 = null;
                    }
                    if ((data2 instanceof DynamicCardData) && (searchDynamicPatch = (SearchDynamicPatch) data2) != null && (str = searchDynamicPatch.fallbackLynxSchema) != null) {
                        feedStructModel.store().clear();
                        BusinessDataItem businessDataItem3 = feedStructModel.getBusinessDataItem();
                        if (businessDataItem3 != null) {
                            data3 = businessDataItem3.getData();
                        }
                        if ((data3 instanceof DynamicCardData) && (searchDynamicPatch2 = (SearchDynamicPatch) data3) != null) {
                            searchDynamicPatch2.setSchema(str);
                            searchDynamicPatch2.setWaterfallLayoutSingleSchema(str);
                        }
                        RenderInfoItem renderInfoItem2 = feedStructModel.getRenderInfoItem();
                        if (renderInfoItem2 != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(renderInfoItem2.LIZIZ());
                            sb.append("_lynx");
                            renderInfoItem2.LJFF(StringBuilderCache.release(sb));
                            renderInfoItem2.LJI(ProfileManager.VERSION);
                            JsonObject jsonObjectLIZ = renderInfoItem2.LIZ();
                            if (jsonObjectLIZ == null) {
                                jsonObjectLIZ = new JsonObject();
                            }
                            JsonObject jsonObjectDeepCopy = jsonObjectLIZ.deepCopy();
                            jsonObjectDeepCopy.addProperty("schema", str);
                            renderInfoItem2.LJ(jsonObjectDeepCopy);
                        }
                        function1.invoke(feedStructModel);
                    }
                }
            }
        }
    }
}
