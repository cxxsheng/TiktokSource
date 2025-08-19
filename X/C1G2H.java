package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.1G2H, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G2H {

    @SerializedName("cpu_info")
    public C1098500eaD LIZ;

    @SerializedName("memory_info")
    public C20467014w5 LIZIZ;

    @SerializedName("page_name")
    public String LIZJ;

    @SerializedName("build_time")
    public String LIZLLL;

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommonInfo(cpuInfo=");
        sb.append(this.LIZ);
        sb.append(", memoryInfo=");
        sb.append(this.LIZIZ);
        sb.append(", pageName=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void LIZIZ(String str) {
        this.LIZLLL = str;
    }

    public final void LIZJ(C1098500eaD c1098500eaD) {
        this.LIZ = c1098500eaD;
    }

    public final void LIZLLL(C20467014w5 c20467014w5) {
        this.LIZIZ = c20467014w5;
    }

    public final void LJ(String str) {
        this.LIZJ = str;
    }
}
