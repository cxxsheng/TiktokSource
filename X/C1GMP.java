package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GMP, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GMP {

    @SerializedName("common_config")
    public final C1GMR LIZ;

    @SerializedName("ui_config")
    public final C1GMO LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1GMP)) {
            return false;
        }
        C1GMP c1gmp = (C1GMP) obj;
        return Intrinsics.areEqual(this.LIZ, c1gmp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1gmp.LIZIZ);
    }

    public final int hashCode() {
        C1GMR c1gmr = this.LIZ;
        int iHashCode = (c1gmr == null ? 0 : c1gmr.hashCode()) * 31;
        C1GMO c1gmo = this.LIZIZ;
        return iHashCode + (c1gmo != null ? c1gmo.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImMediaConfig(commonConfig=");
        sb.append(this.LIZ);
        sb.append(", uiConfig=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1GMR LIZ() {
        return this.LIZ;
    }

    public final C1GMO LIZIZ() {
        return this.LIZIZ;
    }

    public C1GMP() {
        this(new C1GMR(false, false, false, 0, null, 31, null), new C1GMO("正在保存到本地", "加载中", R.drawable.__res_0x7f0816ad));
    }

    public C1GMP(C1GMR c1gmr, C1GMO c1gmo) {
        this.LIZ = c1gmr;
        this.LIZIZ = c1gmo;
    }
}
