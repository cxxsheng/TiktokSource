package X;

import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0cY1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1020260cY1 {
    public static String LIZ(String str, Map map) {
        boolean z;
        boolean z2 = false;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return str;
        }
        Uri uriBuild = Uri.parse(str);
        String queryParameter = uriBuild.getQueryParameter("common_extra");
        if (queryParameter == null || queryParameter.length() == 0) {
            z2 = true;
        }
        if (z2) {
            return str;
        }
        Intrinsics.checkNotNull(uriBuild);
        if (uriBuild.isHierarchical()) {
            Uri.Builder builderClearQuery = uriBuild.buildUpon().clearQuery();
            Intrinsics.checkNotNullExpressionValue(builderClearQuery, "clearQuery(...)");
            for (String str2 : uriBuild.getQueryParameterNames()) {
                if (!Intrinsics.areEqual(str2, "common_extra")) {
                    Iterator<String> it = uriBuild.getQueryParameters(str2).iterator();
                    while (it.hasNext()) {
                        builderClearQuery.appendQueryParameter(str2, it.next());
                    }
                }
            }
            uriBuild = builderClearQuery.build();
            Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        }
        try {
            JSONObject jSONObject = new JSONObject(queryParameter);
            String strOptString = new JSONObject(jSONObject.optString("life_extra_info")).optString("life_share_ext");
            String strLIZIZ = C1020240cXz.LIZIZ(strOptString, map);
            if (strLIZIZ != null) {
                strOptString = strLIZIZ;
            }
            Uri.Builder builderBuildUpon = uriBuild.buildUpon();
            JSONObject jSONObject2 = new JSONObject();
            if (strOptString == null) {
                strOptString = "";
            }
            jSONObject2.put("life_share_ext", C18S1.LIZIZ(strOptString, true));
            jSONObject.put("life_extra_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
            builderBuildUpon.appendQueryParameter("common_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            str = builderBuildUpon.toString();
            return str;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.hos.sha.pd.goo21", "palifshext1", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
            return str;
        }
    }
}
