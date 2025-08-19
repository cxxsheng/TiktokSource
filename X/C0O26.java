package X;

import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* renamed from: X.0O26, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O26 {

    @SerializedName("left")
    public double LIZ;

    @SerializedName("right")
    public double LIZIZ;

    @SerializedName("top")
    public double LIZJ;

    @SerializedName("bottom")
    public double LIZLLL;

    public C0O26() {
    }

    public final double LIZ() {
        return this.LIZLLL;
    }

    public final double LIZIZ() {
        return this.LIZ;
    }

    public final double LIZJ() {
        return this.LIZIZ;
    }

    public final double LIZLLL() {
        return this.LIZJ;
    }

    public C0O26(Map<String, ? extends Object> map) {
        Double d;
        double dDoubleValue;
        double dDoubleValue2;
        double dDoubleValue3;
        Double d2;
        Double d3;
        Double d4;
        if (map == null) {
            return;
        }
        Object obj = map.get("left");
        if (obj instanceof Double) {
            d = (Double) obj;
        } else {
            d = null;
        }
        double dDoubleValue4 = 0.0d;
        if (d != null) {
            dDoubleValue = d.doubleValue();
        } else {
            dDoubleValue = 0.0d;
        }
        this.LIZ = dDoubleValue;
        Object obj2 = map.get("right");
        if ((obj2 instanceof Double) && (d4 = (Double) obj2) != null) {
            dDoubleValue2 = d4.doubleValue();
        } else {
            dDoubleValue2 = 0.0d;
        }
        this.LIZIZ = dDoubleValue2;
        Object obj3 = map.get("top");
        if ((obj3 instanceof Double) && (d3 = (Double) obj3) != null) {
            dDoubleValue3 = d3.doubleValue();
        } else {
            dDoubleValue3 = 0.0d;
        }
        this.LIZJ = dDoubleValue3;
        Object obj4 = map.get("bottom");
        if ((obj4 instanceof Double) && (d2 = (Double) obj4) != null) {
            dDoubleValue4 = d2.doubleValue();
        }
        this.LIZLLL = dDoubleValue4;
    }
}
