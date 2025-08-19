package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0fBd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1121700fBd extends C1121770fBk {

    @SerializedName("maxInterval")
    public long LIZIZ = 604800000;

    @SerializedName("maxCounts")
    public int LIZJ = 1;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String LIZLLL = "开启消息通知";

    @SerializedName("subTitle")
    public String LJ = "开启提醒，精彩视频不再错过";

    @SerializedName("duration")
    public long LJFF = 5000;

    public final long LIZIZ() {
        return this.LJFF;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final long LIZLLL() {
        return this.LIZIZ;
    }

    public final String LJ() {
        return this.LJ;
    }

    public final String LJFF() {
        return this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enable = ");
        sb.append(LIZ());
        sb.append(", maxInterval = ");
        sb.append(this.LIZIZ);
        sb.append(", maxCounts = ");
        sb.append(this.LIZJ);
        sb.append(", title = ");
        sb.append(this.LIZLLL);
        sb.append(", subTitle = ");
        sb.append(this.LJ);
        return StringBuilderCache.release(sb);
    }
}
