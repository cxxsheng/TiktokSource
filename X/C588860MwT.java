package X;

import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0MwT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C588860MwT {
    public static final Map<String, C588860MwT> LIZJ = new LinkedHashMap();
    public final String LIZ = "async_inflate_native_view";
    public final int LIZIZ = 2;

    public final void LIZ(int i, int i2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("type", this.LIZ);
        jSONObject.putOpt("state", Integer.valueOf(i));
        jSONObject.putOpt("result", Integer.valueOf(i2));
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("mall_async_task_event", jSONObject, "com.bytedance.android.shopping.mall.homepage.opt.MallAsyncTaskEvent", "com.bytedance.android.shopping.mall.homepage.opt.MallAsyncTaskEvent", "reportInner", "(II)V", "0");
    }
}
