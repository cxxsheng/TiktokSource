package X;

import com.bytedance.android.gamecp.base.network.response.RequestError;
import com.bytedance.android.gamecp.host_api.model.network.Extra;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.Deprecated;

@Deprecated(message = "use ExtraResponse<List<T>, R> or ExtraResponse<Set<T>, R>")
/* renamed from: X.12J1, reason: invalid class name */
/* loaded from: classes35.dex */
public class C12J1<T, R extends Extra> {

    @SerializedName("status_code")
    public int LIZ;

    @SerializedName("data")
    public List<T> LIZIZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public R LIZJ;
    public transient RequestError LIZLLL;
}
