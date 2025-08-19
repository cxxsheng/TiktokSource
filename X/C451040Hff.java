package X;

import com.bytedance.android.service.manager.permission.boot.PushPermissionBootShowResult;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Hff, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C451040Hff {

    @SerializedName("error_code")
    public final int LIZ;

    @SerializedName("message")
    public final String LIZIZ;

    @SerializedName("strategy_version")
    public final int LIZJ;

    @SerializedName("data")
    public final C451000Hfb LIZLLL;
    public final transient PushPermissionBootShowResult LJ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, Integer.valueOf(this.LIZJ), this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C451040Hff) {
            return CheckNpe.checkEqual(((C451040Hff) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StrategyResponse:%s,%s,%s,%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final C451000Hfb LIZLLL() {
        return this.LIZLLL;
    }

    public final int LJ() {
        return this.LIZJ;
    }

    public C451040Hff() {
        this(-1, "failed", 0, null, null);
    }

    public C451040Hff(int i, String str, int i2, C451000Hfb c451000Hfb, PushPermissionBootShowResult pushPermissionBootShowResult) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = i2;
        this.LIZLLL = c451000Hfb;
        this.LJ = pushPermissionBootShowResult;
    }
}
