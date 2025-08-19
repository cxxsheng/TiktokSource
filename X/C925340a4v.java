package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a4v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C925340a4v {

    @SerializedName("data")
    public final List<C925350a4w> LIZ;

    @SerializedName("icon_img")
    public final String LIZIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZJ;
    public long LIZLLL;
    public int LJ;
    public String LJFF;
    public Integer LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C925340a4v)) {
            return false;
        }
        C925340a4v c925340a4v = (C925340a4v) obj;
        return Intrinsics.areEqual(this.LIZ, c925340a4v.LIZ) && Intrinsics.areEqual(this.LIZIZ, c925340a4v.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c925340a4v.LIZJ);
    }

    public final int hashCode() {
        List<C925350a4w> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECLivePreviewProducts(productList=");
        sb.append(this.LIZ);
        sb.append(", icon=");
        sb.append(this.LIZIZ);
        sb.append(", title=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final List<C925350a4w> LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public C925340a4v() {
        this(null, null, null);
    }

    public final boolean LIZ() {
        List<C925350a4w> list = this.LIZ;
        if (list == null || list.isEmpty()) {
            return false;
        }
        if (this.LJ == 1 && System.currentTimeMillis() / 1000 > this.LIZLLL) {
            return false;
        }
        return true;
    }

    public C925340a4v(List<C925350a4w> list, String str, String str2) {
        this.LIZ = list;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }
}
