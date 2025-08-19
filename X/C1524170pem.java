package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0pem, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1524170pem extends AbstractC1524200pep {

    @SerializedName("first_load_max_risk_level")
    public final Integer LIZIZ;

    @SerializedName("redirect_max_risk_level")
    public final Integer LIZJ;

    @SerializedName("check_scene")
    public final String LIZLLL;

    @SerializedName("first_use_sync")
    public final boolean LJ;

    @SerializedName("redirect_use_sync")
    public final boolean LJFF;

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final Integer LIZJ() {
        return this.LIZIZ;
    }

    public final boolean LIZLLL() {
        return this.LJ;
    }

    public final Integer LJ() {
        return this.LIZJ;
    }

    public final boolean LJFF() {
        return this.LJFF;
    }

    public C1524170pem() {
        this(2, 8, null, false, false);
    }

    public C1524170pem(Integer num, Integer num2, String str, boolean z, boolean z2) {
        this.LIZIZ = num;
        this.LIZJ = num2;
        this.LIZLLL = str;
        this.LJ = z;
        this.LJFF = z2;
    }
}
