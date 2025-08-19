package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0etJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public class C1110340etJ {

    @SerializedName("install_type")
    public String LIZ = "unknown";

    @SerializedName("install_style_type")
    public String LIZIZ = "unknown";

    @SerializedName("install_name")
    public String LIZJ = "unknown";

    @SerializedName("data")
    public String LIZLLL = "{}";

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DesktopInstallConfig(installType=");
        sb.append(this.LIZ);
        sb.append(", installStyleType=");
        sb.append(this.LIZIZ);
        sb.append(", installName=");
        sb.append(this.LIZJ);
        sb.append(", data=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void LJ(String str) {
        this.LIZLLL = str;
    }

    public final void LJFF(String str) {
        this.LIZJ = str;
    }

    public final void LJI(String str) {
        this.LIZIZ = str;
    }

    public final void LJII(String str) {
        this.LIZ = str;
    }
}
