package X;

import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.commerce.EnterpriseUserInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16ZB, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16ZB {
    public static final /* synthetic */ int LIZ = 0;

    public static List LIZJ(String str) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            try {
                return (List) GsonProtectorUtils.fromJson(GsonUtil.getGson(), str, new TypeToken<List<? extends C16ZF>>() { // from class: X.087r
                }.getType());
            } catch (JsonSyntaxException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.mar9.pu.ut.ent68", "gent5mar1toolocd", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        return null;
    }

    public static String LIZ(String originSchema, Function0 isNotStarAtlasUser) {
        Intrinsics.checkNotNullParameter(originSchema, "originSchema");
        Intrinsics.checkNotNullParameter(isNotStarAtlasUser, "isNotStarAtlasUser");
        Uri uri = Uri.parse(originSchema);
        Uri.Builder builderClearQuery = Uri.parse(originSchema).buildUpon().clearQuery();
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
        for (String str : queryParameterNames) {
            String queryParameter = uri.getQueryParameter(str);
            if (Intrinsics.areEqual(str, "url")) {
                if (queryParameter != null) {
                    builderClearQuery.appendQueryParameter("url", LIZIZ(queryParameter, isNotStarAtlasUser));
                }
            } else if (Intrinsics.areEqual(str, "rn_schema")) {
                if (queryParameter != null) {
                    builderClearQuery.appendQueryParameter("rn_schema", LIZIZ(queryParameter, isNotStarAtlasUser));
                }
            } else {
                builderClearQuery.appendQueryParameter(str, queryParameter);
            }
        }
        return builderClearQuery.build().toString();
    }

    public static String LIZIZ(String str, Function0 function0) {
        String eRoleKey;
        String json;
        String str2;
        boolean zIsNightMode = TiktokSkinHelper.isNightMode();
        Uri.Builder builderAppendQueryParameter = Uri.parse(str).buildUpon().appendQueryParameter("source_scene", "publish").appendQueryParameter("client_time", String.valueOf(System.currentTimeMillis()));
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser == null) {
            json = "";
        } else {
            Pair[] pairArr = new Pair[3];
            pairArr[0] = TuplesKt.to("enter_from", "publish_video");
            EnterpriseUserInfo enterpriseUserInfo = curUser.getEnterpriseUserInfo();
            if (enterpriseUserInfo != null) {
                eRoleKey = enterpriseUserInfo.getERoleKey();
            } else {
                eRoleKey = null;
            }
            pairArr[1] = TuplesKt.to("identity", eRoleKey);
            pairArr[2] = TuplesKt.to("is_star", String.valueOf(!((Boolean) function0.invoke()).booleanValue() ? 1 : 0));
            json = GsonProtectorUtils.toJson(new Gson(), MapsKt__MapsKt.mapOf(pairArr));
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        }
        String str3 = "161823";
        Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("track_params", json).appendQueryParameter("container_bgcolor", "161823").appendQueryParameter("status_font_dark", String.valueOf(!zIsNightMode ? 1 : 0));
        if (zIsNightMode) {
            str2 = "161823";
        } else {
            str2 = "ffffff";
        }
        Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("status_bar_color", str2);
        if (!zIsNightMode) {
            str3 = "ffffff";
        }
        String string = builderAppendQueryParameter3.appendQueryParameter("loading_bgcolor", str3).build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
