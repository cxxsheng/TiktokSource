package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.1Bep, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2214361Bep {

    @SerializedName("show_times")
    public int LIZ;

    @SerializedName("last_show")
    public long LIZIZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String LIZJ = "";

    @SerializedName("id")
    public int LIZLLL = -1;

    @SerializedName("name")
    public String LJ = "";

    @SerializedName("status")
    public int LJFF;

    @SerializedName("interval_in_second")
    public long LJI;

    @SerializedName("max_show")
    public int LJII;

    public final int LIZ() {
        return this.LIZLLL;
    }

    public final long LIZIZ() {
        return this.LJI;
    }

    public final long LIZJ() {
        return this.LIZIZ;
    }

    public final int LIZLLL() {
        return this.LJII;
    }

    public final int LJ() {
        return this.LIZ;
    }

    public final int LJFF() {
        return this.LJFF;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FrequencyControlConfigModel(showTimes=");
        sb.append(this.LIZ);
        sb.append(", lastShowTime=");
        sb.append(this.LIZIZ);
        sb.append(", extra='");
        sb.append(this.LIZJ);
        sb.append("', id='");
        sb.append(this.LIZLLL);
        sb.append("', name='");
        sb.append(this.LJ);
        sb.append("', status=");
        sb.append(this.LJFF);
        sb.append(", intervalInSecond=");
        sb.append(this.LJI);
        sb.append(", maxShow=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void LJI(int i) {
        this.LIZ = i;
    }
}
