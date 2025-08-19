package X;

import com.bytedance.android.gamecp.base.network.response.RequestError;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.12J2, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12J2<T> {

    @SerializedName("status_code")
    public int LIZ;

    @SerializedName("data")
    public T LIZIZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Object LIZJ;
    public transient RequestError LIZLLL;
}
