package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0flS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1143910flS {

    @SerializedName("task_type")
    public final String LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZIZ;

    @SerializedName("tip_title")
    public final String LIZJ;

    @SerializedName("start_time")
    public final Long LIZLLL;

    @SerializedName("tip_show_time")
    public final Long LJ;

    @SerializedName("end_time")
    public final Long LJFF;

    @SerializedName("task_anchor_info")
    public final C1143930flU LJI;

    public final Long LIZ() {
        return this.LJFF;
    }

    public final Long LIZIZ() {
        return this.LIZLLL;
    }

    public final C1143930flU LIZJ() {
        return this.LJI;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final Long LJ() {
        return this.LJ;
    }

    public final String LJFF() {
        return this.LIZJ;
    }

    public final String LJI() {
        return this.LIZIZ;
    }

    public C1143910flS() {
        this(null, null, null, 0L, 0L, 0L, null);
    }

    public final String toString() {
        Long lLIZIZ;
        C1143930flU c1143930flU = this.LJI;
        String strLIZJ = null;
        if (c1143930flU != null) {
            lLIZIZ = c1143930flU.LIZIZ();
        } else {
            lLIZIZ = null;
        }
        C1143930flU c1143930flU2 = this.LJI;
        if (c1143930flU2 != null) {
            strLIZJ = c1143930flU2.LIZJ();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("task_type:");
        sb.append(this.LIZ);
        sb.append(", title:");
        sb.append(this.LIZIZ);
        sb.append(", tip_title:");
        sb.append(this.LIZJ);
        sb.append(", start_time:");
        sb.append(this.LIZLLL);
        sb.append(", tip_show_time:");
        sb.append(this.LJ);
        sb.append(", end_time:");
        sb.append(this.LJFF);
        sb.append(", task_id:");
        sb.append(lLIZIZ);
        sb.append(", task_key:");
        sb.append(strLIZJ);
        return StringBuilderCache.release(sb);
    }

    public C1143910flS(String str, String str2, String str3, Long l, Long l2, Long l3, C1143930flU c1143930flU) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = l;
        this.LJ = l2;
        this.LJFF = l3;
        this.LJI = c1143930flU;
    }
}
