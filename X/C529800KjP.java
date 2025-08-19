package X;

import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* renamed from: X.0KjP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public class C529800KjP extends C02QB {

    @SerializedName("major_version")
    public Integer LIZJ;

    @SerializedName("algorithm_version")
    public Integer LIZLLL;

    @SerializedName("context")
    public Map<String, ? extends C529600Kj5> LJ;

    public final Integer LIZIZ() {
        return this.LIZLLL;
    }

    public final Map<String, C529600Kj5> LIZJ() {
        return this.LJ;
    }

    public final Integer LIZLLL() {
        return this.LIZJ;
    }

    public final void LJ(Integer num) {
        this.LIZLLL = num;
    }

    public final void LJFF(Map<String, ? extends C529600Kj5> map) {
        this.LJ = map;
    }

    public final void LJI(Integer num) {
        this.LIZJ = num;
    }
}
