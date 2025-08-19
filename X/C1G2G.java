package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.1G2G, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G2G {

    @SerializedName("type")
    public String LIZ;

    @SerializedName("sub_type")
    public String LIZIZ;

    @SerializedName("common_info")
    public C1G2H LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public String LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;

    @SerializedName("error_stack_trace")
    public String LJIIJ;
    public Long LJIIJJI;
    public Long LJIIL;

    public final C1G2H LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LJIIJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BusinessInfo(type=");
        sb.append(this.LIZ);
        sb.append(", subtype=");
        sb.append(this.LIZIZ);
        sb.append(", commonInfo=");
        sb.append(this.LIZJ);
        sb.append(", s1=");
        sb.append(this.LIZLLL);
        sb.append(", s2=");
        sb.append(this.LJ);
        sb.append(", s3=");
        sb.append(this.LJFF);
        sb.append(", s4=");
        sb.append(this.LJI);
        sb.append(", s5=");
        sb.append(this.LJII);
        sb.append(", s6=");
        sb.append(this.LJIIIIZZ);
        sb.append(", s7=");
        sb.append(this.LJIIIZ);
        sb.append(", s8=");
        sb.append((String) null);
        sb.append(", s9=");
        sb.append((String) null);
        sb.append(", errorStackTrace=");
        sb.append(this.LJIIJ);
        sb.append(", d1=");
        sb.append(this.LJIIJJI);
        sb.append(", d2=");
        sb.append(this.LJIIL);
        sb.append(", d3=");
        sb.append((Object) null);
        sb.append(", d4=");
        sb.append((Object) null);
        sb.append(", d5=");
        sb.append((Object) null);
        sb.append(", d6=");
        sb.append((Object) null);
        sb.append(", d7=");
        sb.append((Object) null);
        sb.append(", d8=");
        sb.append((Object) null);
        sb.append(", d9=");
        sb.append((Object) null);
        sb.append(", d10=");
        sb.append((Object) null);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void LJ(C1G2H c1g2h) {
        this.LIZJ = c1g2h;
    }

    public final void LJFF(String str) {
        this.LJIIJ = str;
    }

    public final void LJI(String str) {
        this.LIZIZ = str;
    }

    public final void LJII(String str) {
        this.LIZ = str;
    }
}
