package X;

import android.net.Uri;
import com.android.ttcjpaysdk.base.ktextension.ICJTag;
import com.android.ttcjpaysdk.base.ktextension.ICJTagKt;
import com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt;
import com.bytedance.caijing.sdk.infra.base.api.env.CJHostService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.cjpay.helper.CJHelper;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.12EF, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12EF implements ICJTag {
    public static final C12EF a = new C12EF();

    @Override // com.android.ttcjpaysdk.base.ktextension.ICJTag
    public final String CJTag() {
        return "CJAnnieXWebcastHelper";
    }

    public static JSONObject LIZIZ() {
        String deviceId;
        JSONObject jSONObject = new JSONObject();
        KtSafeMethodExtensionKt.safePut(jSONObject, "app_platform", "native");
        KtSafeMethodExtensionKt.safePut(jSONObject, "platform", "native");
        KtSafeMethodExtensionKt.safePut(jSONObject, "params_for_special", "tppp");
        CJHostService cJHostServiceLIZIZ = CJHelper.LIZIZ();
        String hostAid = null;
        if (cJHostServiceLIZIZ != null) {
            deviceId = cJHostServiceLIZIZ.getDeviceId();
        } else {
            deviceId = null;
        }
        KtSafeMethodExtensionKt.safePut(jSONObject, "device_id", deviceId);
        CJHostService cJHostServiceLIZIZ2 = CJHelper.LIZIZ();
        if (cJHostServiceLIZIZ2 != null) {
            hostAid = cJHostServiceLIZIZ2.getHostAid();
        }
        KtSafeMethodExtensionKt.safePut(jSONObject, "aid", hostAid);
        KtSafeMethodExtensionKt.safePut(jSONObject, "host_version_name", CJHelper.LIZIZ().getHostVersionName());
        KtSafeMethodExtensionKt.safePut(jSONObject, "host_version_code", Integer.valueOf(CJHelper.LIZIZ().getHostVersionCode()));
        return jSONObject;
    }

    public static String LIZ(String str) {
        try {
            String string = Uri.parse(str).buildUpon().clearQuery().build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cjp.hos1.con.cja1", "cleq", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return str;
        }
    }

    public final String LIZJ(Uri uri) {
        boolean z;
        String queryParameter;
        Uri uriBuild;
        Set<String> queryParameterNames;
        String queryParameter2;
        String queryParameter3;
        String strDecode;
        List<String> listSplit$default;
        String queryParameter4;
        String queryParameter5;
        String queryParameter6;
        String strDecode2;
        List<String> listSplit$default2;
        List<String> listSplit$default3;
        Intrinsics.checkNotNullParameter(uri, "uri");
        long jCurrentTimeMillis = System.currentTimeMillis();
        String queryParameter7 = uri.getQueryParameter("wallet_popup_url");
        if (queryParameter7 == null && (queryParameter7 = uri.getQueryParameter("bill_detail_url")) == null) {
            queryParameter7 = uri.getQueryParameter("phone_popup_url");
        }
        String queryParameter8 = uri.getQueryParameter("cj_popup_session_id");
        if (queryParameter7 != null && (!StringsKt__StringsKt.isBlank(queryParameter7))) {
            z = true;
        } else {
            z = false;
        }
        String queryParameter9 = null;
        if (z) {
            if (!StringsKt__StringsJVMKt.startsWith$default(queryParameter7, "sslocal://", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(queryParameter7, "aweme://", false, 2, null) && ((queryParameter7 = Uri.decode(queryParameter7)) == null || (!StringsKt__StringsJVMKt.startsWith$default(queryParameter7, "sslocal://", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(queryParameter7, "aweme://", false, 2, null)))) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("schema is not in [sslocal, aweme]. schema: ");
                sb.append(queryParameter7);
                ICJTagKt.i(this, StringBuilderCache.release(sb));
                return null;
            }
            Uri.Builder builderBuildUpon = Uri.parse(queryParameter7).buildUpon();
            String queryParameter10 = uri.getQueryParameter("popup_scheme_query_keys");
            if (queryParameter10 != null && (listSplit$default3 = StringsKt__StringsKt.split$default((CharSequence) queryParameter10, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null) {
                for (String str : listSplit$default3) {
                    String queryParameter11 = uri.getQueryParameter(str);
                    if (queryParameter11 != null) {
                        builderBuildUpon.appendQueryParameter(str, queryParameter11);
                    }
                }
            }
            builderBuildUpon.appendQueryParameter("open_half_screen_time", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            Uri uriBuild2 = builderBuildUpon.build();
            if (uriBuild2 != null) {
                queryParameter9 = uriBuild2.getQueryParameter("cj_enable_popup_event");
            }
            if (Intrinsics.areEqual(ProfileManager.VERSION, queryParameter9)) {
                Uri.Builder builderBuildUpon2 = uriBuild2.buildUpon();
                builderBuildUpon2.appendQueryParameter("cj_popup_session_id", queryParameter8);
                uriBuild2 = builderBuildUpon2.build();
            }
            return uriBuild2.toString();
        }
        String queryParameter12 = uri.getQueryParameter("popup_entry");
        if (queryParameter12 == null || !(!StringsKt__StringsKt.isBlank(queryParameter12))) {
            return null;
        }
        Uri.Builder builderAppendQueryParameter = new Uri.Builder().scheme("sslocal").authority("webcast_redirect").appendQueryParameter("entry", queryParameter12);
        Uri.Builder builderAuthority = new Uri.Builder().scheme("mock").authority("mock");
        String queryParameter13 = uri.getQueryParameter("popup_scheme_query_keys");
        if (queryParameter13 != null && (strDecode2 = Uri.decode(queryParameter13)) != null && (listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) strDecode2, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null) {
            for (String str2 : listSplit$default2) {
                String queryParameter14 = uri.getQueryParameter(str2);
                if (queryParameter14 != null) {
                    builderAppendQueryParameter.appendQueryParameter(str2, queryParameter14);
                }
            }
        }
        Set<String> queryParameterNames2 = uri.getQueryParameterNames();
        if (queryParameterNames2 != null) {
            for (String str3 : queryParameterNames2) {
                if (str3 != null) {
                    if (StringsKt__StringsJVMKt.startsWith$default(str3, "p_s_", false, 2, null) && (queryParameter6 = uri.getQueryParameter(str3)) != null) {
                        builderAppendQueryParameter.appendQueryParameter(StringsKt__StringsKt.removePrefix(str3, (CharSequence) "p_s_"), queryParameter6);
                    }
                    if (StringsKt__StringsJVMKt.startsWith$default(str3, "p_u_", false, 2, null) && (queryParameter5 = uri.getQueryParameter(str3)) != null) {
                        builderAuthority.appendQueryParameter(StringsKt__StringsKt.removePrefix(str3, (CharSequence) "p_u_"), queryParameter5);
                    }
                }
            }
        }
        String queryParameter15 = uri.getQueryParameter("scheme_query");
        if (queryParameter15 != null && (!StringsKt__StringsKt.isBlank(queryParameter15)) && (uriBuild = new Uri.Builder().scheme("mock").authority("mock").query(queryParameter15).build()) != null && (queryParameterNames = uriBuild.getQueryParameterNames()) != null) {
            for (String str4 : queryParameterNames) {
                if (str4 != null) {
                    if (StringsKt__StringsJVMKt.startsWith$default(str4, "p_s_", false, 2, null) && (queryParameter4 = uriBuild.getQueryParameter(str4)) != null) {
                        builderAppendQueryParameter.appendQueryParameter(StringsKt__StringsKt.removePrefix(str4, (CharSequence) "p_s_"), queryParameter4);
                    }
                    if (Intrinsics.areEqual(str4, "popup_scheme_query_keys") && (queryParameter3 = uriBuild.getQueryParameter(str4)) != null && (strDecode = Uri.decode(queryParameter3)) != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strDecode, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null) {
                        for (String str5 : listSplit$default) {
                            String queryParameter16 = uriBuild.getQueryParameter(str5);
                            if (queryParameter16 != null) {
                                builderAppendQueryParameter.appendQueryParameter(str5, queryParameter16);
                            }
                        }
                    }
                    if (str4 != null && StringsKt__StringsJVMKt.startsWith$default(str4, "p_u_", false, 2, null) && (queryParameter2 = uriBuild.getQueryParameter(str4)) != null) {
                        builderAuthority.appendQueryParameter(StringsKt__StringsKt.removePrefix(str4, (CharSequence) "p_u_"), queryParameter2);
                    }
                }
            }
        }
        String query = builderAuthority.build().getQuery();
        if (query != null && (!StringsKt__StringsKt.isBlank(query))) {
            builderAppendQueryParameter.appendQueryParameter("url_query", query);
        }
        builderAppendQueryParameter.appendQueryParameter("open_half_screen_time", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        Uri uriBuild3 = builderAppendQueryParameter.build();
        if (uriBuild3 != null) {
            queryParameter = uriBuild3.getQueryParameter("cj_enable_popup_event");
        } else {
            queryParameter = null;
        }
        if (Intrinsics.areEqual(ProfileManager.VERSION, queryParameter)) {
            Uri.Builder builderBuildUpon3 = uriBuild3.buildUpon();
            builderBuildUpon3.appendQueryParameter("cj_popup_session_id", queryParameter8);
            uriBuild3 = builderBuildUpon3.build();
        }
        return uriBuild3.toString();
    }
}
