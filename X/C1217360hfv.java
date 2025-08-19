package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0hfv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1217360hfv {

    @SerializedName("bubble_delay_time")
    public long LIZ;

    @SerializedName("hide_close_button")
    public boolean LIZJ;

    @SerializedName("dismiss_time")
    public long LIZIZ = 8;

    @SerializedName("bubble_limit_count")
    public int LIZLLL = 1;

    @SerializedName("caption_client_interval")
    public long LJ = 86400;

    @SerializedName("caption_close_time_limit")
    public long LJFF = 259200;

    public final long LIZ() {
        return this.LJFF;
    }

    public final long LIZIZ() {
        return this.LJ;
    }

    public final long LIZJ() {
        return this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchEntranceAnimConfig{showAnimStartDelay=");
        sb.append(this.LIZ);
        sb.append(", hideAnimStartDelay=");
        sb.append(this.LIZIZ);
        sb.append(", hideCloseBtn=");
        sb.append(this.LIZJ);
        sb.append(", showBubbleLimit=");
        sb.append(this.LIZLLL);
        sb.append(", captionShowTimeLimit=");
        sb.append(this.LJ);
        sb.append(", captionCloseTimeLimit=");
        sb.append(this.LJFF);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
