package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0zvW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1918950zvW {

    @SerializedName("diff_show_text")
    public String LIZ;

    @SerializedName("diff_schema")
    public String LIZIZ;

    @SerializedName("diff_type")
    public Integer LIZJ;

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final Integer LIZLLL() {
        return this.LIZJ;
    }

    public final C1918950zvW LIZ() {
        C1918950zvW c1918950zvW = new C1918950zvW();
        c1918950zvW.LIZ = this.LIZ;
        c1918950zvW.LIZIZ = this.LIZIZ;
        c1918950zvW.LIZJ = this.LIZJ;
        return c1918950zvW;
    }

    public final boolean LJ() {
        if (!TextUtils.isEmpty(this.LIZ) && !TextUtils.isEmpty(this.LIZIZ)) {
            return true;
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{diff_show_text: ");
        sb.append(this.LIZ);
        sb.append(", diff_schema:");
        sb.append(this.LIZIZ);
        sb.append(", diff_type: ");
        sb.append(this.LIZJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
