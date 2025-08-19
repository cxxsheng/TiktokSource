package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0n9n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public class C1428080n9n {

    @SerializedName("status")
    public int LIZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CheckOrderData{status=");
        sb.append(this.LIZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
