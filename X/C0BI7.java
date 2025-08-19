package X;

import com.bytedance.android.live.base.model.Extra;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0BI7, reason: invalid class name */
/* loaded from: classes52.dex */
public class C0BI7<T, R extends Extra> {

    @SerializedName("status_code")
    public int LIZ;

    @SerializedName("data")
    public T LIZIZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public R LIZJ;
}
