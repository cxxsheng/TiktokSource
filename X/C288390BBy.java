package X;

import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.network.response.RequestError;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.Deprecated;

@Deprecated(message = "use ExtraResponse<List<T>, R> or ExtraResponse<Set<T>, R>")
/* renamed from: X.0BBy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public class C288390BBy<T, R extends Extra> {

    @SerializedName("status_code")
    public int LIZ;

    @SerializedName("data")
    public List<T> LIZIZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public R LIZJ;
    public transient RequestError LIZLLL;
}
