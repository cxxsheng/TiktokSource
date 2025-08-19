package X;

import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* renamed from: X.0O25, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O25 {

    @SerializedName("text")
    public String LIZ;

    @SerializedName("text_color")
    public String LIZIZ;

    @SerializedName("special_text_color")
    public String LIZJ;

    @SerializedName("font_size")
    public int LIZLLL;

    @SerializedName("font_type")
    public int LJ;

    @SerializedName("font_width")
    public int LJFF;

    @SerializedName("bg_color")
    public String LJI;

    @SerializedName("special_bg_color")
    public String LJII;

    @SerializedName("text_over_length_strategy")
    public Integer LJIIIIZZ;

    public final String LIZ() {
        return this.LJI;
    }

    public final int LIZIZ() {
        return this.LIZLLL;
    }

    public final int LIZJ() {
        return this.LJ;
    }

    public final int LIZLLL() {
        return this.LJFF;
    }

    public final String LJ() {
        return this.LJII;
    }

    public final String LJFF() {
        return this.LIZJ;
    }

    public final String LJI() {
        return this.LIZ;
    }

    public final String LJII() {
        return this.LIZIZ;
    }

    public final Integer LJIIIIZZ() {
        return this.LJIIIIZZ;
    }

    public C0O25() {
        this.LIZ = "";
        this.LIZIZ = "";
        this.LIZJ = "";
        this.LJI = "";
        this.LJII = "";
    }

    public C0O25(Map<String, ? extends Object> map) {
        String str;
        Number number;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        String str2;
        int iValueOf;
        Number number2;
        String str3;
        Number number3;
        Number number4;
        String str4;
        String str5;
        String str6 = "";
        this.LIZ = "";
        this.LIZIZ = "";
        this.LIZJ = "";
        this.LJI = "";
        this.LJII = "";
        if (map == null) {
            return;
        }
        Object obj = map.get("text");
        this.LIZ = (!(obj instanceof String) || (str5 = (String) obj) == null) ? "" : str5;
        Object obj2 = map.get("text_color");
        this.LIZIZ = (!(obj2 instanceof String) || (str4 = (String) obj2) == null) ? "" : str4;
        Object obj3 = map.get("special_text_color");
        if (obj3 instanceof String) {
            str = (String) obj3;
        } else {
            str = null;
        }
        this.LIZJ = str;
        Object obj4 = map.get("font_size");
        if (obj4 instanceof Number) {
            number = (Number) obj4;
        } else {
            number = null;
        }
        if (number != null) {
            iIntValue = number.intValue();
        } else {
            iIntValue = 0;
        }
        this.LIZLLL = iIntValue;
        Object obj5 = map.get("font_type");
        if ((obj5 instanceof Number) && (number4 = (Number) obj5) != null) {
            iIntValue2 = number4.intValue();
        } else {
            iIntValue2 = 0;
        }
        this.LJ = iIntValue2;
        Object obj6 = map.get("font_width");
        if ((obj6 instanceof Number) && (number3 = (Number) obj6) != null) {
            iIntValue3 = number3.intValue();
        } else {
            iIntValue3 = 0;
        }
        this.LJFF = iIntValue3;
        Object obj7 = map.get("bg_color");
        if ((obj7 instanceof String) && (str3 = (String) obj7) != null) {
            str6 = str3;
        }
        this.LJI = str6;
        Object obj8 = map.get("special_bg_color");
        if (obj8 instanceof String) {
            str2 = (String) obj8;
        } else {
            str2 = null;
        }
        this.LJII = str2;
        Object obj9 = map.get("text_over_length_strategy");
        if ((obj9 instanceof Number) && (number2 = (Number) obj9) != null) {
            iValueOf = Integer.valueOf(number2.intValue());
        } else {
            iValueOf = 0;
        }
        this.LJIIIIZZ = iValueOf;
    }
}
