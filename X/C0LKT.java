package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0LKT, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LKT {
    public static C1200360hEV LIZ(String urlJson, SoftReference softReference) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(urlJson, "urlJson");
        try {
            JSONObject jSONObject = new JSONObject(urlJson);
            UrlModel urlModel = new UrlModel();
            urlModel.setUri(jSONObject.optString("image_uri", jSONObject.optString("uri")));
            urlModel.setWidth(Integer.valueOf(jSONObject.optInt("image_width", jSONObject.optInt("width"))));
            urlModel.setHeight(Integer.valueOf(jSONObject.optInt("image_height", jSONObject.optInt("height"))));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("url_list");
            if (jSONArrayOptJSONArray != null) {
                arrayList = new ArrayList();
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    String strOptString = jSONArrayOptJSONArray.optString(i);
                    if (strOptString != null) {
                        arrayList.add(strOptString);
                    }
                }
            } else {
                arrayList = null;
            }
            urlModel.setUrlList(arrayList);
            return new C1200360hEV(softReference, urlModel);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.dat.AiQueryImageInfo$Companion", "pa", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
