package X;

import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* renamed from: X.0iEa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1238850iEa {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("strategy_config")
    public Map<Integer, C1238780iET> LIZIZ;

    public final Map<Integer, C1238780iET> LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final void LIZJ(Map<Integer, C1238780iET> map) {
        this.LIZIZ = map;
    }
}
