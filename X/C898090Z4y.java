package X;

import android.net.Uri;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdUtilsKt;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.local_test.LocalTestApi;
import com.ss.android.ugc.aweme.local_test.services.ISDTIntermediateUtils;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.RenderInfoItem;
import com.ss.ugc.android.cachalot.core.model.UiInfo;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z4y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C898090Z4y {
    public static final FeedModel LIZ(FeedModel feedModel, String id) {
        ISDTIntermediateUtils sDTIntermediateUtils;
        String localTestUrl;
        FeedModel feedModelCopy;
        RenderInfoItem renderInfoItem;
        String strLIZIZ;
        String strLIZJ;
        JsonObject jsonObjectDeepCopy;
        JsonObject jsonObjectLIZ;
        String asString;
        Intrinsics.checkNotNullParameter(id, "id");
        LocalTestApi localTestApi = (LocalTestApi) ServiceManager.get().getService(LocalTestApi.class);
        if (localTestApi != null && (sDTIntermediateUtils = localTestApi.getSDTIntermediateUtils()) != null && (localTestUrl = sDTIntermediateUtils.getLocalTestUrl(id)) != null) {
            UiInfo uiInfoLIZLLL = null;
            if (feedModel == null || (feedModelCopy = feedModel.copy()) == null) {
                return null;
            }
            CopyOnWriteArrayList<RenderInfoItem> renderInfo = feedModelCopy.getRenderInfo();
            if (renderInfo != null) {
                renderInfoItem = (RenderInfoItem) CollectionsKt___CollectionsKt.firstOrNull((List) renderInfo);
            } else {
                renderInfoItem = null;
            }
            CopyOnWriteArrayList<RenderInfoItem> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            RenderInfoItem renderInfoItem2 = new RenderInfoItem();
            if (renderInfoItem != null) {
                strLIZIZ = renderInfoItem.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            renderInfoItem2.LJFF(strLIZIZ);
            if (renderInfoItem != null) {
                strLIZJ = renderInfoItem.LIZJ();
            } else {
                strLIZJ = null;
            }
            renderInfoItem2.LJI(strLIZJ);
            if (renderInfoItem != null && (jsonObjectLIZ = renderInfoItem.LIZ()) != null && (jsonObjectDeepCopy = jsonObjectLIZ.deepCopy()) != null) {
                JsonElement jsonElement = jsonObjectDeepCopy.get("schema");
                if (jsonElement != null) {
                    asString = jsonElement.getAsString();
                } else {
                    asString = null;
                }
                Uri uri = Uri.parse(asString);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                Uri.Builder builderBuildUpon = CommonAdUtilsKt.LJIIL(uri, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"channel", "bundle", "surl"})).buildUpon();
                builderBuildUpon.appendQueryParameter("surl", localTestUrl);
                String string = builderBuildUpon.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                jsonObjectDeepCopy.addProperty("schema", string);
            } else {
                jsonObjectDeepCopy = null;
            }
            renderInfoItem2.LJ(jsonObjectDeepCopy);
            if (renderInfoItem != null) {
                uiInfoLIZLLL = renderInfoItem.LIZLLL();
            }
            renderInfoItem2.LJII(uiInfoLIZLLL);
            copyOnWriteArrayList.add(renderInfoItem2);
            feedModelCopy.setRenderInfo(copyOnWriteArrayList);
            return feedModelCopy;
        }
        return feedModel;
    }
}
