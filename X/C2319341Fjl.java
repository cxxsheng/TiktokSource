package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;

/* renamed from: X.1Fjl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2319341Fjl {

    @SerializedName("moment")
    public int LIZ;

    @SerializedName("group")
    public int LIZIZ;

    @SerializedName("plugins")
    public String[] LIZJ;

    @SerializedName("tag")
    public int LIZLLL;

    @SerializedName("delay")
    public int LJ;

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final String[] LJ() {
        return this.LIZJ;
    }

    public C2319341Fjl() {
        this.LIZJ = new String[0];
    }

    public final int LIZJ() {
        int i = this.LJ;
        if (i != 0) {
            return i;
        }
        int i2 = this.LIZ % 10000;
        this.LJ = i2;
        return i2;
    }

    public final int LIZLLL() {
        int i = this.LIZLLL;
        if (i != 0) {
            return i;
        }
        int i2 = this.LIZ / 10000;
        this.LIZLLL = i2;
        return i2;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PluginGrade{moment=");
        sb.append(this.LIZ);
        sb.append(", group=");
        sb.append(this.LIZIZ);
        sb.append(", plugins=");
        sb.append(Arrays.toString(this.LIZJ));
        sb.append(", tag=");
        sb.append(this.LIZLLL);
        sb.append(", delay=");
        sb.append(this.LJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void LJFF(String[] strArr) {
        this.LIZJ = strArr;
    }

    public C2319341Fjl(int i, int i2, String[] strArr) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = strArr;
    }
}
