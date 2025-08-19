package X;

import com.bytedance.android.ec.store.repository.vo.DividerLineType;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0O24, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O24 {

    @SerializedName("line_type")
    public int LIZ;

    @SerializedName("line_color")
    public String LIZIZ;

    @SerializedName("special_line_color")
    public String LIZJ;

    @SerializedName("line_width")
    public Double LIZLLL;

    @SerializedName("line_style")
    public List<Double> LJ;

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final List<Double> LIZIZ() {
        return this.LJ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public final Double LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LIZJ;
    }

    public C0O24() {
        this.LIZ = DividerLineType.DASHED_LINE.getType();
        this.LIZIZ = "";
        this.LIZJ = "";
        this.LJ = CollectionsKt__CollectionsKt.emptyList();
    }

    public C0O24(Map<String, ? extends Object> map) {
        int type;
        List<Double> list;
        Double d;
        String string;
        Number number;
        DividerLineType dividerLineType = DividerLineType.DASHED_LINE;
        this.LIZ = dividerLineType.getType();
        String str = "";
        this.LIZIZ = "";
        this.LIZJ = "";
        this.LJ = CollectionsKt__CollectionsKt.emptyList();
        if (map == null) {
            return;
        }
        Object obj = map.get("line_type");
        if ((obj instanceof Number) && (number = (Number) obj) != null) {
            type = number.intValue();
        } else {
            type = dividerLineType.getType();
        }
        this.LIZ = type;
        Object obj2 = map.get("line_color");
        if (obj2 != null && (string = obj2.toString()) != null) {
            str = string;
        }
        this.LIZIZ = str;
        Object obj3 = map.get("special_line_color");
        this.LIZJ = obj3 != null ? obj3.toString() : null;
        Object obj4 = map.get("line_width");
        this.LIZLLL = (!(obj4 instanceof Double) || (d = (Double) obj4) == null) ? Double.valueOf(0.0d) : d;
        Object obj5 = map.get("line_style");
        this.LJ = (!(obj5 instanceof List) || (list = (List) obj5) == null) ? CollectionsKt__CollectionsKt.emptyList() : list;
    }
}
