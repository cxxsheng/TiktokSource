package X;

import com.bytedance.forest.utils.LoaderUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0olp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1490100olp {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final C968870bD8 LIZ;

    @SerializedName("schema")
    public final String LIZIZ;

    @SerializedName("key")
    public final String LIZJ;

    @SerializedName("value")
    public final String LIZLLL;

    @SerializedName("disable_edit")
    public final Integer LJ;

    @SerializedName("toast")
    public final String LJFF;
    public boolean LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1490100olp)) {
            return false;
        }
        C1490100olp c1490100olp = (C1490100olp) obj;
        return Intrinsics.areEqual(this.LIZ, c1490100olp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1490100olp.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1490100olp.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1490100olp.LIZLLL) && Intrinsics.areEqual(this.LJ, c1490100olp.LJ) && Intrinsics.areEqual(this.LJFF, c1490100olp.LJFF);
    }

    public final int hashCode() {
        C968870bD8 c968870bD8 = this.LIZ;
        int iHashCode = (c968870bD8 == null ? 0 : c968870bD8.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.LJ;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.LJFF;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiListInfo(content=");
        sb.append(this.LIZ);
        sb.append(", schema=");
        sb.append(this.LIZIZ);
        sb.append(", key=");
        sb.append(this.LIZJ);
        sb.append(", value=");
        sb.append(this.LIZLLL);
        sb.append(", disableEdit=");
        sb.append(this.LJ);
        sb.append(", toast=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C968870bD8 LIZ() {
        return this.LIZ;
    }

    public final Integer LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public final String LJFF() {
        return this.LJFF;
    }

    public final String LJI() {
        return this.LIZLLL;
    }

    public C1490100olp() {
        this(null, null, null, null, 0, null);
    }

    public final List<String> LIZLLL() {
        List<C1489920olX> listLIZIZ;
        C968870bD8 c968870bD8 = this.LIZ;
        if (c968870bD8 != null && (listLIZIZ = c968870bD8.LIZIZ()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLIZIZ) {
                if (LoaderUtils.INSTANCE.isNotNullOrEmpty(((C1489920olX) obj).LIZJ())) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String strLIZJ = ((C1489920olX) it.next()).LIZJ();
                Intrinsics.checkNotNull(strLIZJ);
                arrayList2.add(strLIZJ);
            }
            return arrayList2;
        }
        return null;
    }

    public C1490100olp(C968870bD8 c968870bD8, String str, String str2, String str3, Integer num, String str4) {
        this.LIZ = c968870bD8;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = num;
        this.LJFF = str4;
    }
}
