package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.store.repository.vo.ClickAction;
import com.bytedance.android.ec.store.repository.vo.SubTagType;
import com.google.gson.annotations.SerializedName;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O23, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O23 {

    @SerializedName("type")
    public int LIZ;

    @SerializedName("text")
    public C0O25 LIZIZ;

    @SerializedName("image")
    public ECUrlModel LIZJ;

    @SerializedName("special_image")
    public ECUrlModel LIZLLL;

    @SerializedName("divider_line")
    public C0O24 LJ;

    @SerializedName("margin_left")
    public double LJFF;

    @SerializedName("margin_right")
    public double LJI;

    @SerializedName("padding")
    public C0O26 LJII;

    @SerializedName("click_action")
    public final ClickAction LJIIIIZZ;

    @SerializedName("show_event_name")
    public final String LJIIIZ;

    @SerializedName("click_event_name")
    public final String LJIIJ;

    @SerializedName("show_event_params")
    public final Map<String, String> LJIIJJI;

    @SerializedName("click_event_params")
    public Map<String, String> LJIIL;

    @SerializedName("priority")
    public Integer LJIILIIL;

    public final ClickAction LIZ() {
        return this.LJIIIIZZ;
    }

    public final String LIZIZ() {
        return this.LJIIJ;
    }

    public final Map<String, String> LIZJ() {
        return this.LJIIL;
    }

    public final C0O24 LIZLLL() {
        return this.LJ;
    }

    public final ECUrlModel LJ() {
        return this.LIZJ;
    }

    public final double LJFF() {
        return this.LJFF;
    }

    public final double LJI() {
        return this.LJI;
    }

    public final C0O26 LJII() {
        return this.LJII;
    }

    public final Integer LJIIIIZZ() {
        return this.LJIILIIL;
    }

    public final String LJIIIZ() {
        return this.LJIIIZ;
    }

    public final ECUrlModel LJIIJ() {
        return this.LIZLLL;
    }

    public final C0O25 LJIIJJI() {
        return this.LIZIZ;
    }

    public final int LJIIL() {
        return this.LIZ;
    }

    public final void LJIILIIL() {
        this.LIZIZ.getClass();
    }

    public C0O23() {
        this.LIZ = SubTagType.TEXT.getType();
        this.LIZIZ = new C0O25();
        this.LJ = new C0O24();
        this.LJIIJJI = new LinkedHashMap();
        this.LJIIL = new LinkedHashMap();
    }

    public C0O23(Map<String, ? extends Object> sliceData) {
        int type;
        Map map;
        Map map2;
        Map map3;
        Map map4;
        Double d;
        double dDoubleValue;
        Double d2;
        Number number;
        Intrinsics.checkNotNullParameter(sliceData, "sliceData");
        SubTagType subTagType = SubTagType.TEXT;
        this.LIZ = subTagType.getType();
        this.LIZIZ = new C0O25();
        this.LJ = new C0O24();
        this.LJIIJJI = new LinkedHashMap();
        this.LJIIL = new LinkedHashMap();
        Object obj = sliceData.get("type");
        if ((obj instanceof Number) && (number = (Number) obj) != null) {
            type = number.intValue();
        } else {
            type = subTagType.getType();
        }
        this.LIZ = type;
        Object obj2 = sliceData.get("text");
        if (obj2 instanceof Map) {
            map = (Map) obj2;
        } else {
            map = null;
        }
        this.LIZIZ = new C0O25(map);
        Object obj3 = sliceData.get("image");
        if (obj3 instanceof Map) {
            map2 = (Map) obj3;
        } else {
            map2 = null;
        }
        this.LIZJ = C0DZG.LIZLLL(map2);
        Object obj4 = sliceData.get("special_image");
        if (obj4 instanceof Map) {
            map3 = (Map) obj4;
        } else {
            map3 = null;
        }
        this.LIZLLL = C0DZG.LIZLLL(map3);
        Object obj5 = sliceData.get("divider_line");
        if (obj5 instanceof Map) {
            map4 = (Map) obj5;
        } else {
            map4 = null;
        }
        this.LJ = new C0O24(map4);
        Object obj6 = sliceData.get("margin_left");
        if (obj6 instanceof Double) {
            d = (Double) obj6;
        } else {
            d = null;
        }
        double dDoubleValue2 = 0.0d;
        if (d != null) {
            dDoubleValue = d.doubleValue();
        } else {
            dDoubleValue = 0.0d;
        }
        this.LJFF = dDoubleValue;
        Object obj7 = sliceData.get("margin_right");
        if ((obj7 instanceof Double) && (d2 = (Double) obj7) != null) {
            dDoubleValue2 = d2.doubleValue();
        }
        this.LJI = dDoubleValue2;
        Object obj8 = sliceData.get("padding");
        this.LJII = new C0O26(obj8 instanceof Map ? (Map) obj8 : null);
    }
}
