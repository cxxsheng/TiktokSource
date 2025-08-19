package X;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt;
import com.bytedance.ies.hunter.utils.HunterUtilsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.09HG, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09HG {
    public static final String LJI(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Uri uri = Uri.parse(str);
        if (StringExtKt.isNotNullOrEmpty(uri.getQueryParameter("forbid_load_more"))) {
            return str;
        }
        Uri.Builder builderBuildUpon = uri.buildUpon();
        Intrinsics.checkNotNull(builderBuildUpon);
        HunterUtilsKt.LJ(builderBuildUpon, "forbid_load_more");
        String string = builderBuildUpon.appendQueryParameter("forbid_load_more", ProfileManager.VERSION).build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final String LIZJ(String str, String albumId) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(albumId, "albumId");
        if (TextUtils.isEmpty(albumId)) {
            return str;
        }
        Uri uri = Uri.parse(str);
        if (StringExtKt.isNotNullOrEmpty(uri.getQueryParameter("album_id"))) {
            return str;
        }
        Uri.Builder builderBuildUpon = uri.buildUpon();
        Intrinsics.checkNotNull(builderBuildUpon);
        HunterUtilsKt.LJ(builderBuildUpon, "album_id");
        String string = builderBuildUpon.appendQueryParameter("album_id", albumId).build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final String LIZLLL(String str, String enterMethod) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Uri uri = Uri.parse(str);
        if (StringExtKt.isNotNullOrEmpty(uri.getQueryParameter("enter_method"))) {
            return str;
        }
        Uri.Builder builderBuildUpon = uri.buildUpon();
        Intrinsics.checkNotNull(builderBuildUpon);
        HunterUtilsKt.LJ(builderBuildUpon, "enter_method");
        String string = builderBuildUpon.appendQueryParameter("enter_method", enterMethod).build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final String LJ(int i, String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Uri uri = Uri.parse(str);
        if (StringExtKt.isNotNullOrEmpty(uri.getQueryParameter("enter_scene"))) {
            return str;
        }
        Uri.Builder builderBuildUpon = uri.buildUpon();
        Intrinsics.checkNotNull(builderBuildUpon);
        HunterUtilsKt.LJ(builderBuildUpon, "enter_scene");
        String string = builderBuildUpon.appendQueryParameter("enter_scene", String.valueOf(i)).build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final String LJFF(String str, String episodeId) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(episodeId, "episodeId");
        Uri uri = Uri.parse(str);
        if (StringExtKt.isNotNullOrEmpty(uri.getQueryParameter("episode_id"))) {
            return str;
        }
        Uri.Builder builderBuildUpon = uri.buildUpon();
        Intrinsics.checkNotNull(builderBuildUpon);
        HunterUtilsKt.LJ(builderBuildUpon, "episode_id");
        String string = builderBuildUpon.appendQueryParameter("episode_id", episodeId).build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final String LIZ(String str, String aid) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(aid, "aid");
        if (TextUtils.isEmpty(aid)) {
            return str;
        }
        Uri uri = Uri.parse(str);
        String queryParameter = uri.getQueryParameter("aid");
        if (TextUtils.isEmpty(queryParameter)) {
            queryParameter = uri.getQueryParameter("aweme_id");
        }
        if (StringExtKt.isNotNullOrEmpty(queryParameter)) {
            return str;
        }
        Uri.Builder builderBuildUpon = uri.buildUpon();
        Intrinsics.checkNotNull(builderBuildUpon);
        HunterUtilsKt.LJ(builderBuildUpon, "aid");
        HunterUtilsKt.LJ(builderBuildUpon, "aweme_id");
        String string = uri.buildUpon().appendQueryParameter("aid", aid).appendQueryParameter("aweme_id", aid).build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final String LIZIZ(String str, List<String> list) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Uri uri = Uri.parse(str);
        if (!StringExtKt.isNotNullOrEmpty(uri.getQueryParameter("aweme_ids")) && !C410370FwG.LIZ(list)) {
            Uri.Builder builderBuildUpon = uri.buildUpon();
            Intrinsics.checkNotNull(builderBuildUpon);
            HunterUtilsKt.LJ(builderBuildUpon, "aweme_ids");
            Intrinsics.checkNotNull(list);
            String string = builderBuildUpon.appendQueryParameter("aweme_ids", CollectionsKt___CollectionsKt.joinToString$default(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null)).build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        return str;
    }

    public static final void LJIIIZ(String str, Map<String, String> paramsMap) {
        Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
        if (str != null && str.length() != 0) {
            try {
                Object objFromJson = GsonUtil.fromJson(str, (Class<Object>) HashMap.class);
                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                for (Map.Entry entry : ((Map) objFromJson).entrySet()) {
                    paramsMap.put(entry.getKey().toString(), entry.getValue().toString());
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lv.com.tra62", "patra7p", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    public static final String LJII(String str, C09HE c09he) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (c09he == null) {
            return str;
        }
        Uri uriBuild = Uri.parse(str);
        HashMap map = new HashMap();
        List<String> queryParameters = uriBuild.getQueryParameters("tracker_params");
        Intrinsics.checkNotNullExpressionValue(queryParameters, "getQueryParameters(...)");
        Iterator<T> it = queryParameters.iterator();
        while (it.hasNext()) {
            LJIIIZ((String) it.next(), map);
        }
        map.putAll(c09he.LIZ());
        if (!map.isEmpty()) {
            uriBuild = SchemaUtilsKt.removeQueryParameterSafely(uriBuild, "tracker_params").buildUpon().appendQueryParameter("tracker_params", FormatExtensionKtKt.toJSONString(map)).build();
            Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        }
        String path = uriBuild.getPath();
        if (path != null && StringsKt__StringsKt.contains$default((CharSequence) path, (CharSequence) "related_video_detail", false, 2, (Object) null) && uriBuild.getQueryParameter("enter_method") == null) {
            uriBuild = uriBuild.buildUpon().appendQueryParameter("enter_method", "").build();
            Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        }
        String string = uriBuild.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final void LJIIIIZZ(Context context, String url, C09HE c09he) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (context == null) {
            return;
        }
        String url2 = LJII(url, c09he);
        Intrinsics.checkNotNullParameter(url2, "url");
        SmartRouter.buildRoute(context, url2).open();
    }
}
