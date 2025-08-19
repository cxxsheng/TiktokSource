package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.17G0, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17G0 {

    @SerializedName("background")
    public String LIZ;

    @SerializedName("height")
    public int LIZIZ;

    @SerializedName("width")
    public int LIZJ;

    public final String LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SeiCanvas{background='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", height=");
        sb.append(this.LIZIZ);
        sb.append(", width=");
        sb.append(this.LIZJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void LIZLLL(String str) {
        this.LIZ = str;
    }

    public final void LJ(int i) {
        this.LIZIZ = i;
    }

    public final void LJFF(int i) {
        this.LIZJ = i;
    }
}
