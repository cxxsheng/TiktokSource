package X;

import com.google.gson.annotations.SerializedName;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0peF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1523840peF extends C1522510pc6 {

    @SerializedName("white_parent_domain")
    public final List<String> LIZ;

    @SerializedName("white_whole_domain")
    public final List<String> LIZIZ;

    @SerializedName("white_url_reg")
    public final List<String> LIZJ;

    @SerializedName("exclude_white_url_reg")
    public final List<String> LIZLLL;

    @SerializedName("redirect_black_protocol")
    public final List<String> LJ;

    @SerializedName("redirect_black_url_reg")
    public final List<String> LJFF;

    @SerializedName("black_url_reg")
    public final List<String> LJI;

    @SerializedName("risk_info_page")
    public final String LJII;
    public C1523850peG LJIIIIZZ;

    public final List<String> LIZ() {
        return this.LJI;
    }

    public final List<String> LIZJ() {
        return this.LJ;
    }

    public final List<String> LIZLLL() {
        return this.LJFF;
    }

    public final String LJ() {
        return this.LJII;
    }

    public C1523840peF() {
        this(null, null, null, null, null, null, null, null);
    }

    public final C1523850peG LIZIZ() {
        if (this.LJIIIIZZ == null) {
            C1523850peG c1523850peG = new C1523850peG();
            List<String> list = this.LIZIZ;
            if (list != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10)), 16));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    linkedHashMap.put(it.next(), 1);
                }
                c1523850peG.LIZ = linkedHashMap;
            }
            List<String> list2 = this.LIZ;
            if (list2 != null) {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10)), 16));
                Iterator<T> it2 = list2.iterator();
                while (it2.hasNext()) {
                    linkedHashMap2.put(it2.next(), 1);
                }
                c1523850peG.LIZIZ = linkedHashMap2;
            }
            List<String> list3 = this.LIZJ;
            if (list3 != null) {
                c1523850peG.LIZJ = list3;
            }
            List<String> list4 = this.LIZLLL;
            if (list4 != null) {
                c1523850peG.LIZLLL = list4;
            }
            this.LJIIIIZZ = c1523850peG;
        }
        return this.LJIIIIZZ;
    }

    public C1523840peF(List<String> list, List<String> list2, List<String> list3, List<String> list4, List<String> list5, List<String> list6, List<String> list7, String str) {
        this.LIZ = list;
        this.LIZIZ = list2;
        this.LIZJ = list3;
        this.LIZLLL = list4;
        this.LJ = list5;
        this.LJFF = list6;
        this.LJI = list7;
        this.LJII = str;
    }
}
