package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Ti, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21331918Ti {

    @SerializedName("cid")
    public final long LIZ;

    @SerializedName("version")
    public final String LIZIZ;

    @SerializedName("splash_ad_id")
    public final String LIZJ;

    @SerializedName("type")
    public final int LIZLLL;

    public final Object[] LIZIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21331918Ti) {
            return CheckNpe.checkEqual(((C21331918Ti) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SplashAdWithVersion:%s,%s,%s,%s", LIZIZ());
    }

    public final long LIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public C21331918Ti(long j, String version, String splashAdId, int i) {
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(splashAdId, "splashAdId");
        this.LIZ = j;
        this.LIZIZ = version;
        this.LIZJ = splashAdId;
        this.LIZLLL = i;
    }
}
