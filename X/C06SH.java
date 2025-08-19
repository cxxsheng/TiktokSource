package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.06SH, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06SH {

    @SerializedName("open_status")
    public boolean LIZ;

    @SerializedName("open_delay_time")
    public long LIZIZ;

    @SerializedName("open_url")
    public String LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("QueryRpOpenTimeData{openStatus=");
        sb.append(this.LIZ);
        sb.append(", openDelayTime=");
        sb.append(this.LIZIZ);
        sb.append(", openUrl='");
        sb.append(this.LIZJ);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
