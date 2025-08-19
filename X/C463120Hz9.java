package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0Hz9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C463120Hz9 {
    public int LIZ;

    @SerializedName("version_code")
    public int LIZIZ;

    @SerializedName("version_name")
    public String LIZJ;

    @SerializedName("update_version_code")
    public int LIZLLL;

    @SerializedName("channel")
    public String LJ;
    public String LJFF;

    public final String LIZ() {
        return this.LJ;
    }

    public final int LIZIZ() {
        return this.LIZLLL;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AppInfo{aid=");
        sb.append(this.LIZ);
        sb.append(", versionCode=");
        sb.append(this.LIZIZ);
        sb.append(", versionName='");
        sb.append(this.LIZJ);
        sb.append('\'');
        sb.append(", updateVersionCode=");
        sb.append(this.LIZLLL);
        sb.append(", channel='");
        sb.append(this.LJ);
        sb.append('\'');
        sb.append(", appName='");
        sb.append(this.LJFF);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void LJ(String str) {
        this.LJ = str;
    }

    public final void LJFF(int i) {
        this.LIZLLL = i;
    }

    public final void LJI(int i) {
        this.LIZIZ = i;
    }

    public final void LJII(String str) {
        this.LIZJ = str;
    }
}
