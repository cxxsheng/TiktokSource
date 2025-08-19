package X;

import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.network.response.RequestError;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.Deprecated;

@Deprecated(message = "use ExtraResponse<T, R>")
/* renamed from: X.0nE7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public class C1430760nE7<T, R extends Extra> {

    @SerializedName("data")
    public T data;
    public transient RequestError error;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public R extra;
    public int isSocketReuse = -1;
    public String logId;
    public int requestType;

    @SerializedName("status_code")
    public int statusCode;
    public String traceId;
    public String ttStable;
}
