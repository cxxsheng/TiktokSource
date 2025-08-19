package X;

import com.bytedance.android.monitorV2.base.BaseMonitorData;
import com.bytedance.android.monitorV2.util.JsonUtils;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1GXq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2338151GXq extends BaseMonitorData {
    public static final /* synthetic */ int LJII = 0;
    public long LIZ;
    public long LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public long LJ;
    public long LJFF;
    public int LJI = -1;

    @Override // com.bytedance.android.monitorV2.base.BaseMonitorData
    public final void fillInJsonObject(JSONObject jsonObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        JsonUtils.safePut(jsonObject, "load_start", this.LIZ);
        JsonUtils.safePut(jsonObject, "load_finish", this.LIZIZ);
        JsonUtils.safePut(jsonObject, "load_failed", 0L);
        JsonUtils.safePut(jsonObject, "show_start", this.LIZJ);
        JsonUtils.safePut(jsonObject, "show_end", this.LIZLLL);
        JsonUtils.safePut(jsonObject, "receive_error", 0L);
        JsonUtils.safePut(jsonObject, "first_screen", this.LJ);
        JsonUtils.safePut(jsonObject, "runtime_ready", this.LJFF);
    }
}
