package X;

import com.bytedance.android.monitorV2.base.BaseNativeInfo;
import com.bytedance.android.monitorV2.util.JsonUtils;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pjc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1527170pjc extends BaseNativeInfo {
    public String LIZ;
    public String LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public String LJ;
    public String LJFF;
    public int LJI;
    public String LJII;

    public C1527170pjc() {
        super("fetchError");
    }

    @Override // com.bytedance.android.monitorV2.base.BaseMonitorData
    public final void fillInJsonObject(JSONObject jsonObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        JsonUtils.safePut(jsonObject, "method", this.LIZ);
        JsonUtils.safePut(jsonObject, "error_no", this.LJI);
        JsonUtils.safePut(jsonObject, "error_msg", this.LJFF);
        JsonUtils.safePut(jsonObject, "url", this.LIZIZ);
        JsonUtils.safePut(jsonObject, "status_code", this.LIZJ);
        JsonUtils.safePut(jsonObject, "request_error_code", this.LIZLLL);
        JsonUtils.safePut(jsonObject, "request_error_msg", this.LJ);
        JsonUtils.safePut(jsonObject, "jsb_ret", 0);
        JsonUtils.safePut(jsonObject, "hit_prefetch", 0);
        JsonUtils.safePut(jsonObject, "tt_log_id", this.LJII);
    }
}
