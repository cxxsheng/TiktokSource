package X;

import com.bytedance.android.livelite.pb.Extra;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

/* renamed from: X.1HD1, reason: invalid class name */
/* loaded from: classes48.dex */
public class C1HD1<T, R extends Extra> {

    @SerializedName("status_code")
    public int LIZ;

    @SerializedName("data")
    public List<T> LIZIZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public R LIZJ;
}
