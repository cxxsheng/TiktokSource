package X;

import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0lp1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1376760lp1 {

    @SerializedName("dyd_open")
    public boolean LIZ = true;

    @SerializedName("f2f_sp_open")
    public boolean LIZIZ = true;

    @SerializedName("f2f_sp_auto_pop")
    public boolean LIZJ = true;

    @SerializedName("f2f_back_to_command")
    public boolean LIZLLL = true;

    @SerializedName("mob_sample")
    public Map<String, Double> LJ;

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZJ() {
        return this.LIZIZ;
    }

    public final Map<String, Double> LIZLLL() {
        return this.LJ;
    }

    public C1376760lp1() {
        HashMap map = new HashMap();
        Double dValueOf = Double.valueOf(1.0d);
        map.put("verify", dValueOf);
        map.put(FetchV3Method.METHOD_GET, Double.valueOf(0.1d));
        map.put("enter", dValueOf);
        this.LJ = map;
    }
}
