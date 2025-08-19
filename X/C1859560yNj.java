package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.IMBaseSession;
import java.util.List;

/* renamed from: X.0yNj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public class C1859560yNj {

    @SerializedName("read_count")
    public int LIZ;

    @SerializedName("all_count")
    public int LIZIZ;

    @SerializedName("status")
    public IMBaseSession.Status LIZJ;

    @SerializedName("uids")
    public List<Long> LIZLLL;

    @SerializedName("msg_id")
    public long LJ;

    public C1859560yNj() {
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CacheStatus{readCount=");
        sb.append(this.LIZ);
        sb.append(", allChatCount=");
        sb.append(this.LIZIZ);
        sb.append(", mStatus=");
        sb.append(this.LIZJ);
        sb.append(", uids=");
        sb.append(this.LIZLLL);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C1859560yNj(int i, int i2, IMBaseSession.Status status) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = status;
    }
}
