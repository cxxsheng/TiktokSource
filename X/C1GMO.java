package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GMO, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GMO {

    @SerializedName("progress_save_title")
    public String LIZ;

    @SerializedName("progress_title")
    public String LIZIZ;

    @SerializedName("progress_bg_color")
    public int LIZJ;
    public boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1GMO)) {
            return false;
        }
        C1GMO c1gmo = (C1GMO) obj;
        return Intrinsics.areEqual(this.LIZ, c1gmo.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1gmo.LIZIZ) && this.LIZJ == c1gmo.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImMediaDownloadUiConfig(progressSaveTitle=");
        sb.append(this.LIZ);
        sb.append(", progressDefaultTitle=");
        sb.append(this.LIZIZ);
        sb.append(", progressBgColor=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C1GMO() {
        this("正在保存到本地", "加载中", R.drawable.__res_0x7f0816ad);
    }

    public C1GMO(String str, String str2, int i) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = i;
    }
}
