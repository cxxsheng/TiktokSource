package X;

import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* renamed from: X.0XXC, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XXC extends C0XX8 {

    @SerializedName("recommend")
    public C0XX8 LJIILIIL;

    @SerializedName("recommend_double")
    public C0XX8 LJIILJJIL;

    public final C0XX8 LJIIL() {
        return this.LJIILJJIL;
    }

    public final C0XX8 LJIILIIL() {
        return this.LJIILIIL;
    }

    @Override // X.C0XX8
    public final Map<String, Object> LJIIJJI() {
        Map<String, Object> mapLJIIJJI = super.LJIIJJI();
        C0XX8 c0xx8 = this.LJIILIIL;
        if (c0xx8 != null) {
            mapLJIIJJI.put("recommend", c0xx8.LJIIJJI());
        }
        C0XX8 c0xx82 = this.LJIILJJIL;
        if (c0xx82 != null) {
            mapLJIIJJI.put("recommend_double", c0xx82.LJIIJJI());
        }
        return mapLJIIJJI;
    }
}
