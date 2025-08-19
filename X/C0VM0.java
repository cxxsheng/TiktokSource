package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VM0, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VM0 {

    @SerializedName("uid")
    public final String LIZ;

    @SerializedName("session_key")
    public final String LIZIZ;

    @SerializedName("name")
    public final String LIZJ;

    @SerializedName("user_verified")
    public final boolean LIZLLL;

    @SerializedName("country_code")
    public String LJ;

    @SerializedName("sec_uid")
    public String LJFF;

    public final String LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C0VM0(String uid, String session, String name, boolean z, String countryCode, String secUid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        this.LIZ = uid;
        this.LIZIZ = session;
        this.LIZJ = name;
        this.LIZLLL = z;
        this.LJ = countryCode;
        this.LJFF = secUid;
    }
}
