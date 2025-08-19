package com.aweme.im.platform.host.business.crossplatform;

import X.C16ET;
import X.C1723450uqC;
import X.C1726060uuP;
import X.C1730100v0v;
import X.C1747660vTF;
import X.C1747670vTG;
import X.C1754270vdu;
import X.C967750bBK;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImPetElfFireConfig;
import com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.FlameAchieveConfig;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.ImDynamicRouterConfig;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.model.IBusinessData;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes29.dex */
public final class IMDynamicRoute extends BaseActionbarRoute {
    public static final C1747660vTF Companion = new Object() { // from class: X.0vTF
    };
    public static final String DEFAULT_SCHEMA = "default_schema";

    private final String getSchema(String str, String str2, Conversation conversation) {
        String strLIZ;
        String strLIZ2;
        C1747670vTG c1747670vTGLIZ;
        FlameAchieveConfig flameAchieveConfig;
        JsonElement jsonElement = null;
        String strLIZ3 = null;
        IBusinessData iBusinessDataLJJJJLL = C1754270vdu.LIZIZ().LJJJJLL("im_hunter_page_config", new C1730100v0v(conversation, null, null, null, null, null, null, null, null, null, null, null, null, new Uri.Builder().appendQueryParameter("schema_sub_scene", Uri.parse(str).getQueryParameter("schema_sub_scene")).build(), false, 49150));
        if ((iBusinessDataLJJJJLL instanceof FlameAchieveConfig) && (flameAchieveConfig = (FlameAchieveConfig) iBusinessDataLJJJJLL) != null) {
            strLIZ = flameAchieveConfig.LIZ();
        } else {
            strLIZ = null;
        }
        ImDynamicRouterConfig imDynamicRouterConfig = (ImDynamicRouterConfig) GsonUtil.LJII(ImDynamicRouterConfig.class, strLIZ);
        if (imDynamicRouterConfig != null && (c1747670vTGLIZ = imDynamicRouterConfig.LIZ()) != null) {
            strLIZ2 = c1747670vTGLIZ.LIZ();
        } else {
            strLIZ2 = null;
        }
        JsonObject jsonObject = (JsonObject) ImPetElfFireConfig.LIZJ.getValue();
        if (jsonObject != null) {
            jsonElement = jsonObject.get(strLIZ2);
        }
        C967750bBK c967750bBK = (C967750bBK) GsonUtil.LJI(jsonElement, C967750bBK.class);
        if (c967750bBK != null) {
            strLIZ3 = c967750bBK.LIZ();
        }
        IMModuleTag iMModuleTag = IMModuleTag.ROUTE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("zyh IMDynamicRoute getSchema schemaKey:");
        sb.append(strLIZ2);
        sb.append(" strategySchema: ");
        sb.append(strLIZ3);
        sb.append(" url:");
        sb.append(str);
        sb.append(" defaultSchem:");
        sb.append(str2);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (strLIZ3 == null) {
            if (str2 != null) {
                return str2;
            }
            return "";
        }
        return strLIZ3;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public Object doAction(Context context, String url, Bundle bundle) {
        long jLongValue;
        Long longOrNull;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        String param = getParam("conversation_id");
        String param2 = getParam("conversation_short_id");
        if (param2 != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(param2)) != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        String param3 = getParam(DEFAULT_SCHEMA);
        IMModuleTag iMModuleTag = IMModuleTag.ROUTE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("zyh IMDynamicRoute start conversationId");
        sb.append(param);
        sb.append(" set ");
        sb.append(bundle.keySet());
        sb.append(" defaultSchema");
        sb.append(param3);
        sb.append(" url");
        sb.append(url);
        sb.append(' ');
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(param);
        if (conversationLJII == null) {
            conversationLJII = C1723450uqC.LIZ().LJI(Long.valueOf(jLongValue));
        }
        String schema = getSchema(url, param3, conversationLJII);
        if (Uri.parse(schema).getQueryParameterNames().isEmpty()) {
            IMLog2.LJIIJ(iMModuleTag, "zyh IMDynamicRoute 解析shcema没参数 后面加个问号", null);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(schema);
            sb2.append('?');
            schema = StringBuilderCache.release(sb2);
        }
        Uri uri = Uri.parse(url);
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
        for (String str : queryParameterNames) {
            String queryParameter = uri.getQueryParameter(str);
            if (queryParameter != null && !Intrinsics.areEqual(str, DEFAULT_SCHEMA) && !Intrinsics.areEqual(str, "schema_sub_scene")) {
                if (StringsKt__StringsJVMKt.endsWith$default(schema, "?", false, 2, null)) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(schema);
                    sb3.append(str);
                    sb3.append('=');
                    sb3.append(queryParameter);
                    schema = StringBuilderCache.release(sb3);
                } else {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(schema);
                    sb4.append('&');
                    sb4.append(str);
                    sb4.append('=');
                    sb4.append(queryParameter);
                    schema = StringBuilderCache.release(sb4);
                }
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("zyh IMDynamicRoute 补充 ");
                sb5.append(str);
                sb5.append(' ');
                sb5.append(queryParameter);
                IMLog.LIZ(StringBuilderCache.release(sb5));
            }
        }
        IMModuleTag iMModuleTag2 = IMModuleTag.ROUTE;
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("zyh IMDynamicRoute end schema");
        sb6.append(schema);
        IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb6), null);
        C16ET c16etLIZ = C1726060uuP.LIZ(schema, "im_dynamic_router");
        c16etLIZ.LJFF = "smart_router";
        c16etLIZ.LIZIZ();
        return Boolean.TRUE;
    }
}
