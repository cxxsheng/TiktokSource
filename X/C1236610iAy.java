package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0iAy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1236610iAy {

    @SerializedName("statement_not_matched_risk")
    public final int LIZ;

    @SerializedName("cert_empty_risk")
    public final int LIZIZ;

    @SerializedName("default_risk")
    public final int LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1236610iAy) {
            return CheckNpe.checkEqual(((C1236610iAy) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UncaughtConfig:%s,%s,%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }

    public C1236610iAy() {
        this(LivePhotoEditExperiments.DEFAULT, LivePhotoEditExperiments.DEFAULT, 300);
    }

    public C1236610iAy(int i, int i2, int i3) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
    }
}
