package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.07D8, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07D8 {

    @SerializedName("bubble_id")
    public int LIZ;

    @SerializedName("associate_button_id")
    public final long LIZIZ;

    @SerializedName("status")
    public int LIZJ;

    @SerializedName("show_times")
    public int LIZLLL;

    @SerializedName("last_show_time")
    public long LJ;

    @SerializedName("show_panel_effect")
    public int LJFF;

    public final void LJII() {
        this.LIZJ = 1;
    }

    public final void LJIIIIZZ() {
        this.LJFF = 1;
    }

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final long LIZJ() {
        return this.LJ;
    }

    public final int LIZLLL() {
        return this.LIZLLL;
    }

    public final boolean LJ() {
        if (this.LIZJ == 1) {
            return true;
        }
        return false;
    }

    public final boolean LJFF() {
        if (this.LJFF == 1) {
            return true;
        }
        return false;
    }

    public final boolean LJI() {
        if (!LJ() && this.LIZLLL < 3) {
            return false;
        }
        return true;
    }

    public final void LJIIIZ() {
        this.LJ = System.currentTimeMillis();
        int i = this.LIZLLL + 1;
        this.LIZLLL = i;
        if (this.LIZ != 1001 && i >= 3 && !C07BK.LIZ()) {
            this.LIZJ = 1;
        } else {
            this.LJFF = 0;
        }
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Item(bubbleId=");
        sb.append(this.LIZ);
        sb.append(", associateButtonId=");
        sb.append(this.LIZIZ);
        sb.append(", status=");
        sb.append(this.LIZJ);
        sb.append(", showTimes=");
        sb.append(this.LIZLLL);
        sb.append(", lastShowTime=");
        sb.append(this.LJ);
        sb.append(", showPanelEffect=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C07D8(int i, long j) {
        this.LIZ = i;
        this.LIZIZ = j;
    }
}
