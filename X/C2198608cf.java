package X;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08cf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2198608cf {

    @SerializedName("avatar")
    public final String LIZ;

    @SerializedName("user_nick")
    public final String LIZIZ;

    @SerializedName(UGCMonitor.EVENT_COMMENT)
    public final String LIZJ;

    public final Object[] LIZJ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2198608cf) {
            return CheckNpe.checkEqual(((C2198608cf) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BuyerShowVO:%s,%s,%s", LIZJ());
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public C2198608cf(String avatar, String userNick, String comment) {
        Intrinsics.checkNotNullParameter(avatar, "avatar");
        Intrinsics.checkNotNullParameter(userNick, "userNick");
        Intrinsics.checkNotNullParameter(comment, "comment");
        this.LIZ = avatar;
        this.LIZIZ = userNick;
        this.LIZJ = comment;
    }
}
