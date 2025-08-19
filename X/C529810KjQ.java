package X;

import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* renamed from: X.0KjQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C529810KjQ extends C02QB {

    @SerializedName("conversation_id")
    public String LIZJ;

    @SerializedName("sync_update_time")
    public Map<String, Long> LIZLLL;

    @SerializedName("brief")
    public C529880KjX LJ;

    public final C529880KjX LIZIZ() {
        return this.LJ;
    }

    public final Map<String, Long> LIZJ() {
        return this.LIZLLL;
    }

    public final void LIZLLL(C529880KjX c529880KjX) {
        this.LJ = c529880KjX;
    }

    public final void LJ(String str) {
        this.LIZJ = str;
    }

    public final void LJFF(Map<String, Long> map) {
        this.LIZLLL = map;
    }
}
