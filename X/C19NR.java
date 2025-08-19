package X;

import android.content.Context;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.diversion.api.IDiversionAppService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19NR, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19NR {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZLLL() {
        IDiversionAppService.LIZ.getClass();
        return C8298035x.LIZ().LIZIZ("com.ss.android.article.video");
    }

    public static C0BGI LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        IDiversionAppService.LIZ.getClass();
        return C8298035x.LIZ().LIZJ(context, true);
    }

    public static HashMap LIZJ(Aweme aweme, String fromModule, String fromModuleName) {
        String authorUid;
        String str;
        Intrinsics.checkNotNullParameter(fromModule, "fromModule");
        Intrinsics.checkNotNullParameter(fromModuleName, "fromModuleName");
        HashMap map = new HashMap();
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        map.put("author_id", authorUid);
        map.put("if_consumable", ProfileManager.VERSION);
        map.put("from_module", fromModule);
        map.put("from_module_name", fromModuleName);
        if (LIZLLL()) {
            str = "0";
        } else {
            str = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        map.put("if_remind_open", str);
        return map;
    }

    public static String LIZIZ(String zLinkUrl, String jumpShema, String str, String str2) throws JSONException {
        Intrinsics.checkNotNullParameter(zLinkUrl, "zLinkUrl");
        Intrinsics.checkNotNullParameter(jumpShema, "jumpShema");
        Uri.Builder builderBuildUpon = Uri.parse(jumpShema).buildUpon();
        builderBuildUpon.appendQueryParameter("skip_from", "aweme");
        builderBuildUpon.appendQueryParameter("skip_ad", "0");
        builderBuildUpon.appendQueryParameter("land_type", "cold_launch");
        if (str2 == null) {
            str2 = "";
        }
        builderBuildUpon.appendQueryParameter("gd_label", str2);
        try {
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("open_url", builderBuildUpon);
            jSONObject.put("type", "dialog");
            jSONObject.put("group_id", str);
            jSONArray.put(jSONObject);
            Uri.Builder builderBuildUpon2 = Uri.parse("snssdk32://cold_launch").buildUpon();
            builderBuildUpon2.encodedQuery(Uri.parse(zLinkUrl).getQuery());
            builderBuildUpon2.appendQueryParameter("tasks", jSONArray.toString());
            builderBuildUpon2.appendQueryParameter("zlink", zLinkUrl);
            String string = builderBuildUpon2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ut.xig6", "gcol3lausc", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }
}
