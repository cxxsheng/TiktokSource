package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FsB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C407840FsB {

    @SerializedName(Scene.SCENE_SERVICE)
    public final int LIZ;

    @SerializedName("shop_id")
    public final String LIZIZ;

    @SerializedName("product_id")
    public final String LIZJ;

    @SerializedName("sdk_address")
    public final String LIZLLL;

    @SerializedName("biz_type_list")
    public final List<Integer> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C407840FsB)) {
            return false;
        }
        C407840FsB c407840FsB = (C407840FsB) obj;
        return this.LIZ == c407840FsB.LIZ && Intrinsics.areEqual(this.LIZIZ, c407840FsB.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c407840FsB.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c407840FsB.LIZLLL) && Intrinsics.areEqual(this.LJ, c407840FsB.LJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<Integer> list = this.LJ;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StoreListQuery(scene=");
        sb.append(this.LIZ);
        sb.append(", shopId=");
        sb.append(this.LIZIZ);
        sb.append(", productId=");
        sb.append(this.LIZJ);
        sb.append(", address=");
        sb.append(this.LIZLLL);
        sb.append(", bizTypeList=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C407840FsB() {
        this(0, null, null, null, null);
    }

    public C407840FsB(int i, String str, String str2, String str3, List<Integer> list) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = list;
    }
}
