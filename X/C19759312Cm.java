package X;

import com.bytedance.android.gamecp.base.network.response.RequestError;
import com.bytedance.android.gamecp.host_api.model.network.Extra;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.Deprecated;

@Deprecated(message = "use ExtraResponse<T, R>")
/* renamed from: X.12Cm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public class C19759312Cm<T, R extends Extra> {

    @SerializedName("status_code")
    public int LIZ;

    @SerializedName("data")
    public T LIZIZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public R LIZJ;
    public String LIZLLL;
    public transient RequestError LJ;
}
