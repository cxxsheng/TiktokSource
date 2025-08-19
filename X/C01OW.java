package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* renamed from: X.01OW, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01OW {

    @SerializedName("card_info")
    public Map<Long, Object> LIZ;

    @SerializedName("status_code")
    public Integer LIZIZ;

    @SerializedName("status_msg")
    public String LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InviteCardResponse(cardInfo=");
        sb.append(this.LIZ);
        sb.append(", statusCode=");
        sb.append(this.LIZIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
