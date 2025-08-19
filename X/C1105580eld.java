package X;

import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.service.router.RouterServiceKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.promotion.campaign.settings.RelationCampaignSettings;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0eld, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1105580eld {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String str, String str2) {
        String queryParameter;
        Object objOpt;
        Uri uri = Uri.parse(str);
        Intrinsics.checkNotNull(uri);
        String queryParameterSafely = RouterServiceKt.getQueryParameterSafely(uri, "buriedInfo");
        if (queryParameterSafely != null && queryParameterSafely.length() != 0) {
            C1105590ele c1105590ele = (C1105590ele) RelationCampaignSettings.LIZIZ.getValue();
            if (c1105590ele == null) {
                c1105590ele = RelationCampaignSettings.LIZ;
            }
            if (!c1105590ele.LIZ()) {
                JSONObject jSONObject = new JSONObject(queryParameterSafely);
                JSONObject jSONObject2 = new JSONObject(str2);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (!jSONObject2.has(next) && (objOpt = jSONObject.opt(next)) != null) {
                        jSONObject2.put(next, objOpt);
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("mergeBuriedInfo, src= ");
                sb.append(jSONObject);
                sb.append(", new=");
                sb.append(jSONObject2);
                C1105550ela.LIZ(StringBuilderCache.release(sb));
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                Set<String> queryParameterNames = uri.getQueryParameterNames();
                Uri.Builder builderBuildUpon = uri.buildUpon();
                if (queryParameterNames.contains("buriedInfo")) {
                    builderBuildUpon.clearQuery();
                    for (String str3 : queryParameterNames) {
                        if (StringUtilsKt.isNonNullOrEmpty(str3)) {
                            if (Intrinsics.areEqual(str3, "buriedInfo")) {
                                queryParameter = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                            } else {
                                queryParameter = uri.getQueryParameter(str3);
                            }
                            builderBuildUpon.appendQueryParameter(str3, queryParameter);
                        }
                    }
                } else {
                    builderBuildUpon.appendQueryParameter("buriedInfo", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                }
                return String.valueOf(builderBuildUpon.build());
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append("&buriedInfo=");
        sb2.append(str2);
        return StringBuilderCache.release(sb2);
    }
}
