package X;

import com.bytedance.android.shopping.anchorv4.voavhs.VOIdentifier;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CZO, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CZO extends VOIdentifier {

    @SerializedName("main_title")
    public String b;

    @SerializedName("main_content")
    public List<C05QX> c;
    public final int d;
    public final boolean e;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CZO)) {
            return false;
        }
        C0CZO c0czo = (C0CZO) obj;
        return Intrinsics.areEqual(this.b, c0czo.b) && Intrinsics.areEqual(this.c, c0czo.c) && this.d == c0czo.d && this.e == c0czo.e;
    }

    public final int hashCode() {
        String str = this.b;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<C05QX> list = this.c;
        return ((((iHashCode + (list != null ? list.hashCode() : 0)) * 31) + this.d) * 31) + (this.e ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorV3UnifiedTipsVO(mainTitle=");
        sb.append(this.b);
        sb.append(", mainContent=");
        sb.append(this.c);
        sb.append(", index=");
        sb.append(this.d);
        sb.append(", lastTip=");
        sb.append(this.e);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C05QX> LIZ() {
        return this.c;
    }

    public final String LIZIZ() {
        return this.b;
    }

    public C0CZO() {
        this(null, null, 0, false);
    }

    public C0CZO(String str, List<C05QX> list, int i, boolean z) {
        this.b = str;
        this.c = list;
        this.d = i;
        this.e = z;
    }
}
