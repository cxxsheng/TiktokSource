package X;

import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0nqn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1454740nqn {
    public static final /* synthetic */ int LIZJ = 0;

    @SerializedName("openExempt")
    public Boolean LIZ = Boolean.TRUE;

    @SerializedName("config")
    public Map<String, ? extends Map<String, C1454780nqr>> LIZIZ = MapsKt__MapsKt.emptyMap();

    public final Map<String, Map<String, C1454780nqr>> LIZ() {
        return this.LIZIZ;
    }

    public final Boolean LIZIZ() {
        return this.LIZ;
    }

    public final void LIZJ(Map<String, ? extends Map<String, C1454780nqr>> map) {
        this.LIZIZ = map;
    }

    public final void LIZLLL(Boolean bool) {
        this.LIZ = bool;
    }
}
