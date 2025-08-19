package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.1BNK, reason: invalid class name */
/* loaded from: classes42.dex */
public class C1BNK {
    public boolean LIZ;

    @SerializedName("tab_type")
    public String LIZIZ;

    @SerializedName("tab_id")
    public String LIZJ;

    @SerializedName("tab_title")
    public String LIZLLL;

    @SerializedName("enter_from")
    public String LJ;

    @SerializedName("enter_method")
    public String LJFF;

    @SerializedName("limit_title_modify")
    public Integer LJI;

    public final String LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LJFF;
    }

    public final Integer LIZJ() {
        return this.LJI;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LIZLLL;
    }

    public final String LJFF() {
        return this.LIZIZ;
    }

    public C1BNK() {
        this(true, null, null, null, null, null, null);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("(isUsable=");
        sb.append(this.LIZ);
        sb.append(", tabType=");
        sb.append(this.LIZIZ);
        sb.append(", tabId=");
        sb.append(this.LIZJ);
        sb.append(", tabTitle=");
        sb.append(this.LIZLLL);
        sb.append(", enterFrom=");
        sb.append(this.LJ);
        sb.append(", enterMethod=");
        sb.append(this.LJFF);
        sb.append(", limitTitleModify=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void LJI(String str) {
        this.LJ = str;
    }

    public final void LJII(String str) {
        this.LJFF = str;
    }

    public final void LJIIIIZZ(Integer num) {
        this.LJI = num;
    }

    public final void LJIIIZ(String str) {
        this.LIZJ = str;
    }

    public final void LJIIJ(String str) {
        this.LIZLLL = str;
    }

    public final void LJIIJJI(String str) {
        this.LIZIZ = str;
    }

    public C1BNK(boolean z, String str, String str2, String str3, String str4, String str5, Integer num) {
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = num;
    }
}
