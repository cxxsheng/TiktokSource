package X;

import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0KjN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C529780KjN extends C02QB {

    @SerializedName("conversation_id")
    public String LIZJ;

    @SerializedName("brief")
    public C529880KjX LIZLLL;

    @SerializedName("sync_update_time")
    public HashMap<String, Long> LJ;

    public final C529880KjX LIZIZ() {
        return this.LIZLLL;
    }

    public final HashMap<String, Long> LIZJ() {
        return this.LJ;
    }

    public final boolean LIZLLL() {
        int iIntValue;
        C529800KjP c529800KjPLIZJ;
        Map<String, C529600Kj5> mapLIZJ;
        C529870KjW c529870KjWLIZIZ;
        Integer numLJ;
        C529860KjV c529860KjVLIZLLL;
        Integer numLJ2;
        C529880KjX c529880KjX = this.LIZLLL;
        if (c529880KjX != null && (c529860KjVLIZLLL = c529880KjX.LIZLLL()) != null && (numLJ2 = c529860KjVLIZLLL.LJ()) != null) {
            iIntValue = numLJ2.intValue();
        } else {
            iIntValue = -1;
        }
        if (iIntValue >= 0) {
            return false;
        }
        C529880KjX c529880KjX2 = this.LIZLLL;
        if (c529880KjX2 != null && (c529870KjWLIZIZ = c529880KjX2.LIZIZ()) != null && (numLJ = c529870KjWLIZIZ.LJ()) != null && numLJ.intValue() >= 0) {
            return false;
        }
        C529880KjX c529880KjX3 = this.LIZLLL;
        if (c529880KjX3 != null && (c529800KjPLIZJ = c529880KjX3.LIZJ()) != null && (mapLIZJ = c529800KjPLIZJ.LIZJ()) != null && !mapLIZJ.isEmpty()) {
            return false;
        }
        return true;
    }

    public final void LJ(C529880KjX c529880KjX) {
        this.LIZLLL = c529880KjX;
    }

    public final void LJFF(String str) {
        this.LIZJ = str;
    }

    public final void LJI(HashMap<String, Long> map) {
        this.LJ = map;
    }
}
