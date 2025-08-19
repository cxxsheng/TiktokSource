package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BOO, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BOO {

    @SerializedName("tab_data_hash")
    public String LIZ;

    @SerializedName("tab_data_hash_v2")
    public String LIZIZ;

    @SerializedName("tab_list")
    public List<C1BNJ> LIZJ;

    @SerializedName("tab_config")
    public C1918630zv0 LIZLLL;

    @SerializedName("land_tab")
    public String LJ;

    @SerializedName("main_tab")
    public String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1BOO)) {
            return false;
        }
        C1BOO c1boo = (C1BOO) obj;
        return Intrinsics.areEqual(this.LIZ, c1boo.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1boo.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1boo.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1boo.LIZLLL) && Intrinsics.areEqual(this.LJ, c1boo.LJ) && Intrinsics.areEqual(this.LJFF, c1boo.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<C1BNJ> list = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        C1918630zv0 c1918630zv0 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c1918630zv0 == null ? 0 : c1918630zv0.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJFF;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HomeTabData(tabDataHash=");
        sb.append(this.LIZ);
        sb.append(", tabDataHashV2=");
        sb.append(this.LIZIZ);
        sb.append(", tabList=");
        sb.append(this.LIZJ);
        sb.append(", tabConfig=");
        sb.append(this.LIZLLL);
        sb.append(", landTab=");
        sb.append(this.LJ);
        sb.append(", mainTab=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LJFF;
    }

    public final C1918630zv0 LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public final List<C1BNJ> LJFF() {
        return this.LIZJ;
    }

    public C1BOO() {
        this(null, null, null, null, null, null);
    }

    public final C1BOO LIZ() {
        List mutableList;
        String str = this.LIZ;
        String str2 = this.LIZIZ;
        List<C1BNJ> list = this.LIZJ;
        if (list != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((C1BNJ) it.next()).LJIIL());
            }
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        } else {
            mutableList = null;
        }
        return new C1BOO(str, str2, mutableList, this.LIZLLL, this.LJ, this.LJFF);
    }

    public C1BOO(String str, String str2, List<C1BNJ> list, C1918630zv0 c1918630zv0, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = list;
        this.LIZLLL = c1918630zv0;
        this.LJ = str3;
        this.LJFF = str4;
    }
}
