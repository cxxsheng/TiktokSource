package X;

import android.net.Uri;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.poi.model.NearbyHotRankPoiStruct;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiSchema;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.15zN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20742215zN {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(FragmentActivity context, Aweme aweme, DetailFeedParam feedParam) {
        String poiId;
        String poiName;
        String poiScheme;
        String poiScheme2;
        String str = ProfileManager.VERSION;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        NearbyHotRankPoiStruct nearbyHotRankPoiStructLIZIZ = C161B.LIZIZ(aweme);
        String eventType = feedParam.getEventType();
        HashMap<String, String> linkedHashMap = new LinkedHashMap<>();
        try {
            PoiSchema ditoSchema = feedParam.getPoiFeedParam().getDitoSchema();
            if ((ditoSchema == null || (poiScheme2 = ditoSchema.getOpenUrl()) == null) && (nearbyHotRankPoiStructLIZIZ == null || (poiScheme2 = nearbyHotRankPoiStructLIZIZ.getPoiScheme()) == null)) {
                poiScheme2 = "//poi/detail";
            }
            String queryParameter = Uri.parse(poiScheme2).getQueryParameter("header_params");
            if (queryParameter == null) {
                queryParameter = "{}";
            }
            linkedHashMap = C399901aE.LIZ(new JSONObject(queryParameter));
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.ugcfeed.uti.RouterUtil", "jumpPoi", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        C207643167a c207643167a = new C207643167a();
        String str2 = null;
        if (nearbyHotRankPoiStructLIZIZ != null) {
            poiId = nearbyHotRankPoiStructLIZIZ.getPoiId();
        } else {
            poiId = null;
        }
        c207643167a.LJII = poiId;
        c207643167a.LIZ(aweme);
        if (nearbyHotRankPoiStructLIZIZ != null) {
            poiName = nearbyHotRankPoiStructLIZIZ.getPoiName();
        } else {
            poiName = null;
        }
        c207643167a.LJIIJ = poiName;
        c207643167a.LJIILIIL = eventType;
        c207643167a.LJLILLLLZI = feedParam.getScene();
        c207643167a.LJJLIIIJ = feedParam.getPreviousPage();
        c207643167a.LJJIIJZLJL = "click_down_video_button";
        c207643167a.LJIILLIIL = feedParam.getPoiFeedParam().getPoiModuleName();
        c207643167a.LJJZZIII = feedParam.getPoiFeedParam().getFTask();
        c207643167a.LJL = feedParam.getPoiFeedParam().getFToken();
        c207643167a.LJLI = feedParam.getPoiFeedParam().getFTaskSceneName();
        String enterSource = feedParam.getPoiFeedParam().getEnterSource();
        String str3 = "";
        if (enterSource == null) {
            enterSource = "";
        }
        c207643167a.LIZJ = enterSource;
        c207643167a.LJJLIIIJILLIZJL = feedParam.getPoiFeedParam().getPoiId();
        c207643167a.LJJLIIIJJI = feedParam.getPoiFeedParam().getBackendType();
        String fromGroupId = feedParam.getPoiFeedParam().getFromGroupId();
        if (fromGroupId != null) {
            c207643167a.LJJJJ = fromGroupId;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        if (C21629519e6.LJJJIL(aweme)) {
            str = "0";
        }
        linkedHashMap2.put("is_video", str);
        String aid = aweme.getAid();
        if (aid != null) {
            str3 = aid;
        }
        linkedHashMap2.put("from_group_id", str3);
        Map<String, String> poiFeedEnterDetailGrouponParams = feedParam.getPoiFeedParam().getPoiFeedEnterDetailGrouponParams();
        if (poiFeedEnterDetailGrouponParams != null) {
            linkedHashMap2.putAll(poiFeedEnterDetailGrouponParams);
        }
        c207643167a.LJJLIIIJLJLI = new HashMap<>(linkedHashMap2);
        Map<String, String> poiFeedEnterDetailGrouponParams2 = feedParam.getPoiFeedParam().getPoiFeedEnterDetailGrouponParams();
        if (poiFeedEnterDetailGrouponParams2 != null) {
            str2 = poiFeedEnterDetailGrouponParams2.get("group_id");
        }
        if (!TextUtils.isEmpty(str2)) {
            c207643167a.LJJIFFI = str2;
        } else {
            c207643167a.LJJIFFI = aweme.getAid();
        }
        c207643167a.LLIIIZ = feedParam.getPoiFeedParam().getSortId();
        c207643167a.LLIIIL = feedParam.getPoiFeedParam().getEnterId();
        c207643167a.LLIIJLIL = feedParam.getPoiFeedParam().getEnterId();
        c207643167a.LLJ = linkedHashMap;
        PoiBundle poiBundleLJI = c207643167a.LJI();
        if (nearbyHotRankPoiStructLIZIZ != null && (poiScheme = nearbyHotRankPoiStructLIZIZ.getPoiScheme()) != null) {
            if (!TextUtils.isEmpty(poiScheme)) {
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, poiScheme);
                smartRouteBuildRoute.withParam("poi_bundle", poiBundleLJI);
                smartRouteBuildRoute.open();
            } else {
                String string = Uri.parse("//poi/detail").buildUpon().build().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                SmartRoute smartRouteBuildRoute2 = SmartRouter.buildRoute(context, string);
                smartRouteBuildRoute2.withParam("poi_bundle", poiBundleLJI);
                smartRouteBuildRoute2.open();
            }
        }
    }
}
