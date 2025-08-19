package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18oK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21438118oK {

    @SerializedName("access_key_id")
    public final String LIZ;

    @SerializedName("secret_access_key")
    public final String LIZIZ;

    @SerializedName("space_name")
    public final String LIZJ;

    @SerializedName("session_token")
    public final String LIZLLL;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21438118oK) {
            return CheckNpe.checkEqual(((C21438118oK) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Authorization2:%s,%s,%s,%s", LIZIZ());
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LIZJ;
    }

    public C21438118oK() {
        this("", "", "", "");
    }

    public C21438118oK(String accessKey, String secretKey, String spaceName, String sessionToken) {
        Intrinsics.checkNotNullParameter(accessKey, "accessKey");
        Intrinsics.checkNotNullParameter(secretKey, "secretKey");
        Intrinsics.checkNotNullParameter(spaceName, "spaceName");
        Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
        this.LIZ = accessKey;
        this.LIZIZ = secretKey;
        this.LIZJ = spaceName;
        this.LIZLLL = sessionToken;
    }
}
