package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17T3, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17T3 {

    @SerializedName("user_id")
    public final String LIZ;

    @SerializedName("nick_name")
    public final String LIZIZ;

    @SerializedName("sec_user_id")
    public final String LIZJ;

    @SerializedName("avtar_url")
    public final String LIZLLL;

    @SerializedName("risky_avtar_url")
    public final String LJ;

    @SerializedName("is_risky_owner")
    public final boolean LJFF;

    public C17T3(String userId, String nickName, String secUserId, String avtarUrl, String riskyAvtarUrl, boolean z) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(nickName, "nickName");
        Intrinsics.checkNotNullParameter(secUserId, "secUserId");
        Intrinsics.checkNotNullParameter(avtarUrl, "avtarUrl");
        Intrinsics.checkNotNullParameter(riskyAvtarUrl, "riskyAvtarUrl");
        this.LIZ = userId;
        this.LIZIZ = nickName;
        this.LIZJ = secUserId;
        this.LIZLLL = avtarUrl;
        this.LJ = riskyAvtarUrl;
        this.LJFF = z;
    }
}
