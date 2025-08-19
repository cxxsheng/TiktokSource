package X;

import com.google.gson.annotations.SerializedName;
import com.im.platform.PlatformAbility;

/* renamed from: X.0yGS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1855050yGS {

    @SerializedName("status_code")
    public int LIZ = -1;

    @SerializedName("status_msg")
    public String LIZIZ;

    @SerializedName("data")
    public String LIZJ;
    public transient C1855220yGj LIZLLL;

    public final String LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final C1855220yGj LIZJ() {
        C1855220yGj c1855220yGjLIZ;
        C1855220yGj c1855220yGj = this.LIZLLL;
        if (c1855220yGj != null) {
            return c1855220yGj;
        }
        C1855060yGT c1855060yGT = (C1855060yGT) PlatformAbility.LIZIZ.getIncentive().LIZLLL(C1855060yGT.class, this.LIZJ);
        if (c1855060yGT != null) {
            c1855220yGjLIZ = c1855060yGT.LIZ();
        } else {
            c1855220yGjLIZ = null;
        }
        this.LIZLLL = c1855220yGjLIZ;
        return c1855220yGjLIZ;
    }
}
