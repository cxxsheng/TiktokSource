package X;

import android.content.Context;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qix, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1565200qix {
    public static boolean LIZJ(String str) {
        if (str != null && str.length() != 0 && Intrinsics.areEqual("poi", Uri.parse(str).getAuthority())) {
            return true;
        }
        return false;
    }

    public static Uri LIZLLL(Uri uri, C1554520qRj c1554520qRj) {
        C1566350qko c1566350qko = c1554520qRj.LIZ.LJIJI;
        if (c1566350qko != null && c1566350qko.LIZ) {
            Uri uriLJJIIJ = AbstractC1566370qkq.LJJIIJ(uri, "modal_view_style");
            Intrinsics.checkNotNullExpressionValue(uriLJJIIJ, "removeQueryParameter(...)");
            Uri uriLJJIIJ2 = AbstractC1566370qkq.LJJIIJ(uriLJJIIJ, "modal_view_ratio");
            Intrinsics.checkNotNullExpressionValue(uriLJJIIJ2, "removeQueryParameter(...)");
            return uriLJJIIJ2;
        }
        return uri;
    }

    public static boolean LIZIZ(Context context, C1554520qRj params, Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        String openUrl;
        C207643167a c207643167a;
        Object objCreateFailure;
        String string;
        String logExtra;
        String string2;
        String str;
        String string3;
        Long creativeId;
        String uid;
        Intrinsics.checkNotNullParameter(params, "params");
        if (aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || (openUrl = awemeRawAdLIZIZ.getOpenUrl()) == null || openUrl.length() == 0 || !LIZJ(openUrl)) {
            return false;
        }
        Uri element = Uri.parse(openUrl);
        PoiStruct poiStruct = aweme.getPoiStruct();
        String id = null;
        String str2 = "";
        if (poiStruct != null) {
            c207643167a = PoiServiceImpl.LLJJJJLIIL().LLJJI(aweme, poiStruct, "", null, false);
        } else {
            c207643167a = null;
        }
        try {
            objCreateFailure = Uri.parse(openUrl).getQueryParameter("id");
            if (objCreateFailure == null) {
                objCreateFailure = "";
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.ut.ro.pr.loc35", "hpoiopur", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = "";
        }
        String str3 = (String) objCreateFailure;
        if (c207643167a == null) {
            c207643167a = new C207643167a();
            c207643167a.LIZ(aweme);
            c207643167a.LJII = str3;
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
            }
            c207643167a.LJJJJ = aid;
            AnchorInfo anchorInfo = aweme.getAnchorInfo();
            if (anchorInfo != null) {
                id = anchorInfo.getId();
            }
            c207643167a.LJJI = id;
            User author = aweme.getAuthor();
            if (author == null || (uid = author.getUid()) == null) {
                uid = "";
            }
            c207643167a.LJJJJJL = uid;
        }
        c207643167a.LJIILIIL = awemeRawAdLIZIZ.getPageFrom();
        Pair[] pairArr = new Pair[2];
        AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ2 == null || (creativeId = awemeRawAdLIZIZ2.getCreativeId()) == null || (string = creativeId.toString()) == null) {
            string = "";
        }
        pairArr[0] = TuplesKt.to("creative_id", string);
        AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ3 == null || (logExtra = awemeRawAdLIZIZ3.getLogExtra()) == null) {
            logExtra = "";
        }
        pairArr[1] = TuplesKt.to("log_extra", logExtra);
        c207643167a.LJJLIIIJLLLLLLLZ = MapsKt__MapsKt.hashMapOf(pairArr);
        PoiBundle poiBundleLJI = c207643167a.LJI();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("ad_id", awemeRawAdLIZIZ.getAdId());
            Long groupId = awemeRawAdLIZIZ.getGroupId();
            if (groupId == null || (string2 = groupId.toString()) == null) {
                string2 = "";
            }
            jSONObject.put("group_id", string2);
            Long l = aweme.authorUserId;
            if (l != null && (string3 = l.toString()) != null) {
                str2 = string3;
            }
            jSONObject.put("author_id", str2);
            PoiStruct poiStruct2 = aweme.getPoiStruct();
            if (poiStruct2 != null && (str = poiStruct2.poiId) != null) {
                str3 = str;
            }
            Result.m1866constructorimpl(jSONObject.put("poi_id", str3));
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.com1.ut.ro.pr.loc35", "hpoiopur", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th2));
        }
        poiBundleLJI.adExtraData = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        int i = C1565190qiw.LJJLIIIJJI;
        Intrinsics.checkNotNullExpressionValue(element, "element");
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, LIZLLL(element, params).toString());
        smartRouteBuildRoute.withParam("poi_bundle", poiBundleLJI);
        smartRouteBuildRoute.open();
        return true;
    }

    public static boolean LIZ(C1554520qRj params, Context context, Uri uri, AwemeRawAd awemeRawAd) throws JSONException {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (awemeRawAd == null) {
            return false;
        }
        String queryParameter = uri.getQueryParameter("common_extra");
        if (queryParameter != null && queryParameter.length() != 0) {
            jSONObject = new JSONObject(queryParameter);
        } else {
            jSONObject = new JSONObject();
        }
        if (jSONObject.isNull("cid")) {
            jSONObject.put("cid", awemeRawAd.getCreativeIdStr());
        }
        if (jSONObject.isNull("log_extra")) {
            jSONObject.put("log_extra", awemeRawAd.getLogExtra());
        }
        Uri uriLJJIIJ = AbstractC1566370qkq.LJJIIJ(uri, "common_extra");
        Intrinsics.checkNotNull(uriLJJIIJ);
        SmartRouter.buildRoute(context, LIZLLL(uriLJJIIJ, params).buildUpon().appendQueryParameter("common_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).build().toString()).open();
        return true;
    }
}
