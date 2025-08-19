package X;

import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.flashmob.detail.FlashMobDetailCommonData;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.creation.BizData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0koX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1338020koX {
    public static final /* synthetic */ int LIZ = 0;

    public static Uri LIZ(Uri uri, String str) {
        Uri.Builder builderBuildUpon = uri.buildUpon();
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        builderBuildUpon.clearQuery();
        Intrinsics.checkNotNull(queryParameterNames);
        for (String str2 : queryParameterNames) {
            if (Intrinsics.areEqual(str2, "config")) {
                builderBuildUpon.appendQueryParameter(str2, str);
            } else {
                List<String> queryParameters = uri.getQueryParameters(str2);
                Intrinsics.checkNotNullExpressionValue(queryParameters, "getQueryParameters(...)");
                Iterator<T> it = queryParameters.iterator();
                while (it.hasNext()) {
                    builderBuildUpon.appendQueryParameter(str2, (String) it.next());
                }
            }
        }
        Uri uriBuild = builderBuildUpon.build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        return uriBuild;
    }

    public static String LIZIZ(String str, FlashMobDetailCommonData commonData) throws JSONException {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String string;
        Uri uri;
        String queryParameter;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2;
        Intrinsics.checkNotNullParameter(commonData, "commonData");
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Uri uri2 = Uri.parse(str);
        String queryParameter2 = uri2.getQueryParameter("config");
        if (queryParameter2 != null) {
            try {
                String enterMethod = commonData.getEnterMethod();
                if (enterMethod == null) {
                    enterMethod = "flash_mob_sticker";
                }
                JSONObject jSONObject = new JSONObject(queryParameter2);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("biz_data");
                if (jSONObjectOptJSONObject != null) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
                } else {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                }
                try {
                    BizData bizData = (BizData) GsonUtil.fromJson(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, BizData.class);
                    if (bizData == null) {
                        bizData = new BizData(null, null, new LinkedHashMap(), null, new LinkedHashMap(), null, null, null, null, null, null, null, null, new LinkedHashMap(), null, null, new ArrayList(), null, null, null, null, new LinkedHashMap(), null, null, null, null, null, null, null, null, null, null, null, null, null);
                    }
                    Map<String, String> coreTrackParams = bizData.getCoreTrackParams();
                    coreTrackParams.put("shoot_way", "flash_mob_page");
                    String enterFrom = commonData.getEnterFrom();
                    if (enterFrom == null) {
                        enterFrom = "flash_mob_page";
                    }
                    coreTrackParams.put("enter_from", enterFrom);
                    coreTrackParams.put("enter_detail_method", enterMethod);
                    coreTrackParams.put("item_trends_type", "ugc_flash");
                    JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("album");
                    if (jSONObjectOptJSONObject2 != null) {
                        Object objOpt = jSONObjectOptJSONObject2.opt("custom_cell_schema");
                        if (objOpt != null) {
                            string = objOpt.toString();
                        } else {
                            string = null;
                        }
                        if (!TextUtils.isEmpty(string) && (queryParameter = (uri = Uri.parse(string)).getQueryParameter("config")) != null) {
                            JSONObject jSONObject2 = new JSONObject(queryParameter);
                            JSONObject jSONObjectOptJSONObject3 = jSONObject2.optJSONObject("biz_data");
                            if (jSONObjectOptJSONObject3 != null) {
                                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject3);
                            } else {
                                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = null;
                            }
                            BizData bizData2 = (BizData) GsonUtil.fromJson(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, BizData.class);
                            if (bizData2 == null) {
                                bizData2 = new BizData(null, null, new LinkedHashMap(), null, new LinkedHashMap(), null, null, null, null, null, null, null, null, new LinkedHashMap(), null, null, new ArrayList(), null, null, null, null, new LinkedHashMap(), null, null, null, null, null, null, null, null, null, null, null, null, null);
                            }
                            bizData2.setEnterFrom("album_page");
                            String enterFrom2 = commonData.getEnterFrom();
                            if (enterFrom2 == null) {
                                enterFrom2 = "flash_mob_page";
                            }
                            bizData2.setShootEnterFrom(enterFrom2);
                            Map<String, String> coreTrackParams2 = bizData2.getCoreTrackParams();
                            coreTrackParams2.put("shoot_way", "flash_mob_page");
                            coreTrackParams2.put("enter_from", "album_page");
                            coreTrackParams2.put("enter_detail_method", enterMethod);
                            coreTrackParams2.put("item_trends_type", "ugc_flash");
                            jSONObject2.putOpt("biz_data", FastJSONObject.anyToJSONObject(GsonUtil.getGson(), bizData2));
                            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3, "toString(...)");
                            Intrinsics.checkNotNull(uri);
                            String string2 = LIZ(uri, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3).toString();
                            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                            jSONObjectOptJSONObject2.putOpt("custom_cell_schema", string2);
                            C418520GMl c418520GMl = C418520GMl.LIZIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("newCameraSchemaStr: ");
                            sb.append(string2);
                            sb.append(" \noldCameraSchemaStr: ");
                            sb.append(string);
                            ToolsLogUtil.i(c418520GMl, StringBuilderCache.release(sb));
                            jSONObject.putOpt("album", jSONObjectOptJSONObject2);
                        }
                    }
                    jSONObject.putOpt("biz_data", FastJSONObject.anyToJSONObject(GsonUtil.getGson(), bizData));
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString4, "toString(...)");
                    Intrinsics.checkNotNull(uri2);
                    String string3 = LIZ(uri2, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString4).toString();
                    Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                    C418520GMl c418520GMl2 = C418520GMl.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("newSchema: ");
                    sb2.append(string3);
                    sb2.append(" \noldSchema: ");
                    try {
                        sb2.append(str);
                        ToolsLogUtil.i(c418520GMl2, StringBuilderCache.release(sb2));
                        return string3;
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fla1.fla24", "tra2sc", "java/lang/Exception", ProfileManager.VERSION);
                        C418520GMl c418520GMl3 = C418520GMl.LIZIZ;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("originalSchema: ");
                        sb3.append(str);
                        sb3.append(" \n ");
                        sb3.append(e.getMessage());
                        ToolsLogUtil.e(c418520GMl3, StringBuilderCache.release(sb3));
                        return str;
                    }
                } catch (Exception e2) {
                    e = e2;
                }
            } catch (Exception e3) {
                e = e3;
            }
        } else {
            ToolsLogUtil.i(C418520GMl.LIZIZ, str);
            return str;
        }
    }
}
