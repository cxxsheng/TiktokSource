package X;

import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMiniAppContent;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0x0B, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1806520x0B {
    public static String LIZ(ShareMiniAppContent content) {
        SchemaInfo.Host host;
        JSONObject bdpAnyParams;
        String schema;
        ShareMiniAppContent.Extra extra;
        JSONObject bdpLogParams;
        Intrinsics.checkNotNullParameter(content, "content");
        SchemaInfo.Builder builder = new SchemaInfo.Builder();
        if (content.isGame()) {
            host = SchemaInfo.Host.MICROGAME;
        } else {
            host = SchemaInfo.Host.MICROAPP;
        }
        builder.host(host);
        String appId = content.getAppId();
        if (appId == null) {
            appId = "";
        }
        builder.appId(appId);
        ShareMiniAppContent.Extra extra2 = content.getExtra();
        if (extra2 != null) {
            bdpAnyParams = extra2.getBdpAnyParams();
        } else {
            bdpAnyParams = null;
        }
        if (bdpAnyParams != null) {
            Iterator<String> itKeys = bdpAnyParams.keys();
            Intrinsics.checkNotNull(itKeys);
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Intrinsics.checkNotNull(next);
                String strOptString = bdpAnyParams.optString(next);
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                builder.customField(next, strOptString);
            }
        }
        if (content.getType() == 2402 && (extra = content.getExtra()) != null && (bdpLogParams = extra.getBdpLogParams()) != null) {
            builder.bdpLog(bdpLogParams);
        }
        String strDecode = Uri.decode(content.getQuery());
        if (!TextUtils.isEmpty(strDecode)) {
            if (content.isGame()) {
                try {
                    builder.query(new JSONObject(strDecode));
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.ut.min102", "bumiappsc", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            } else {
                Intrinsics.checkNotNull(strDecode);
                builder.startPage(strDecode);
            }
        }
        SchemaInfo schemaInfoBuild = builder.build();
        if (schemaInfoBuild == null || (schema = schemaInfoBuild.toSchema()) == null) {
            return "";
        }
        return schema;
    }
}
