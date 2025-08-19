package X;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0ekK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1104770ekK {

    @SerializedName("trig_data")
    public final C1108600eqV LIZIZ;

    @SerializedName("freq_controls")
    public final C1108670eqc LIZJ;

    @SerializedName("business_id")
    public final String LIZ = "";
    public final Map<String, Object> LIZLLL = MapsKt__MapsKt.emptyMap();

    @SerializedName("extra_data")
    public C1104750ekI LJ = new C1104750ekI(new ArrayList(), 60, null, "", "{}", "[]");

    public final String LIZ() {
        return this.LIZ;
    }

    public final C1108670eqc LIZIZ() {
        return this.LIZJ;
    }

    public final C1104750ekI LIZJ() {
        return this.LJ;
    }

    public final C1108600eqV LIZLLL() {
        return this.LIZIZ;
    }

    public final void LJ(C1104750ekI c1104750ekI) {
        this.LJ = c1104750ekI;
    }
}
