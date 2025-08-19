package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.search.smart.rerank.experiment.EnableRerankMapFixedSettings;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hYq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1212970hYq {

    @SerializedName("doc_id")
    public final String LIZ;

    @SerializedName("rank")
    public final Integer LIZIZ;

    @SerializedName("action")
    public final String LIZJ;

    @SerializedName("doc_type")
    public final String LIZLLL;

    @SerializedName("page")
    public final Integer LJ;

    @SerializedName("ala_src")
    public final String LJFF;

    @SerializedName("is_single_column")
    public final Integer LJI;

    @SerializedName("list_item_id")
    public final String LJII;

    @SerializedName("card_type_name")
    public final String LJIIIIZZ;

    @SerializedName("parent_doc_id")
    public final String LJIIIZ;

    @SerializedName("doc_status")
    public Integer LJIIJ;

    @SerializedName("show_time")
    public Integer LJIIJJI;

    @SerializedName("pitaya_doc_feature")
    public JsonObject LJIIL;
    public transient boolean LJIILIIL;
    public final transient Set<String> LJIILJJIL;

    @SerializedName("doc_desc")
    public String LJIILL;

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LJIILL;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final Integer LIZLLL() {
        return this.LJIIJ;
    }

    public final String LJ() {
        return this.LIZLLL;
    }

    public final Integer LJI() {
        return this.LIZIZ;
    }

    public final Integer LJII() {
        return this.LJI;
    }

    public C1212970hYq() {
        this(null, null, null, null, null, null, null, null, null, null);
    }

    public final int hashCode() {
        return LJFF().hashCode();
    }

    public final String LJFF() {
        String str = this.LIZ;
        Comparable comparable = "";
        if (str == null) {
            str = "";
        }
        String str2 = this.LJII;
        if (str2 == null) {
            str2 = "";
        }
        Comparable comparable2 = this.LIZIZ;
        if (comparable2 != null) {
            comparable = comparable2;
        }
        if (((Boolean) EnableRerankMapFixedSettings.LIZ.getValue()).booleanValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append('_');
            sb.append(str2);
            sb.append('_');
            sb.append(comparable);
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append('_');
        sb2.append(str2);
        return StringBuilderCache.release(sb2);
    }

    public final void LJIIIIZZ(String str) {
        this.LJIILL = str;
    }

    public final void LJIIIZ(Integer num) {
        this.LJIIJ = num;
    }

    public final void LJIIJ(JsonObject jsonObject) {
        this.LJIIL = jsonObject;
    }

    public final void LJIIJJI(Integer num) {
        this.LJIIJJI = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1212970hYq) {
            return Intrinsics.areEqual(((C1212970hYq) obj).LJFF(), LJFF());
        }
        return false;
    }

    public C1212970hYq(String str, Integer num, String str2, String str3, Integer num2, String str4, Integer num3, String str5, String str6, String str7) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = num2;
        this.LJFF = str4;
        this.LJI = num3;
        this.LJII = str5;
        this.LJIIIIZZ = str6;
        this.LJIIIZ = str7;
        this.LJIILJJIL = new LinkedHashSet();
    }
}
