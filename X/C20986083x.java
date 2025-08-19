package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.083x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C20986083x {

    @SerializedName("enable_preload_image_white_list")
    public boolean LIZ;

    @SerializedName("dynamic_preload_image_urls_white_list")
    public ArrayList<String> LIZIZ;

    @SerializedName("stable_preload_image_urls_white_list")
    public ArrayList<String> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20986083x)) {
            return false;
        }
        C20986083x c20986083x = (C20986083x) obj;
        return this.LIZ == c20986083x.LIZ && Intrinsics.areEqual(this.LIZIZ, c20986083x.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20986083x.LIZJ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        ArrayList<String> arrayList = this.LIZIZ;
        int iHashCode = (i + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        ArrayList<String> arrayList2 = this.LIZJ;
        return iHashCode + (arrayList2 != null ? arrayList2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreloadImgWhiteListConfig(enablePreloadImageWhiteList=");
        sb.append(this.LIZ);
        sb.append(", dynamicPreloadImageUrlsWhiteList=");
        sb.append(this.LIZIZ);
        sb.append(", stablePreloadImageUrlsWhiteList=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ArrayList<String> LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final ArrayList<String> LIZJ() {
        return this.LIZJ;
    }

    public C20986083x() {
        this(false, null, null);
    }

    public C20986083x(boolean z, ArrayList<String> arrayList, ArrayList<String> arrayList2) {
        this.LIZ = z;
        this.LIZIZ = arrayList;
        this.LIZJ = arrayList2;
    }
}
