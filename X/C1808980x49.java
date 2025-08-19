package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0x49, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1808980x49 {

    @SerializedName("open_id")
    public final String LIZ;

    @SerializedName("sec_uid")
    public final String LIZIZ;

    @SerializedName("user_img")
    public final String LIZJ;

    @SerializedName("nick_name")
    public final String LIZLLL;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1808980x49) {
            return CheckNpe.checkEqual(((C1808980x49) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UserInfo:%s,%s,%s,%s", LIZIZ());
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public C1808980x49(String openId, String secUid, String userImg, String nickName) {
        Intrinsics.checkNotNullParameter(openId, "openId");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        Intrinsics.checkNotNullParameter(userImg, "userImg");
        Intrinsics.checkNotNullParameter(nickName, "nickName");
        this.LIZ = openId;
        this.LIZIZ = secUid;
        this.LIZJ = userImg;
        this.LIZLLL = nickName;
    }
}
