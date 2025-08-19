package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DoO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2271251DoO {

    @SerializedName("play_id")
    public final String LIZ;

    @SerializedName("enter_from")
    public final String LIZIZ;

    @SerializedName("enter_method")
    public final String LIZJ;

    @SerializedName("aweme_item_id")
    public final String LIZLLL;

    @SerializedName("aweme_avatar_info")
    public final String LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2271251DoO) {
            return CheckNpe.checkEqual(((C2271251DoO) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GetFormatLivePlayInfoRequest:%s,%s,%s,%s,%s", LIZ());
    }

    public C2271251DoO(String playId, String enterFrom, String enterMethod, String itemId, String avatarInfo) {
        Intrinsics.checkNotNullParameter(playId, "playId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(avatarInfo, "avatarInfo");
        this.LIZ = playId;
        this.LIZIZ = enterFrom;
        this.LIZJ = enterMethod;
        this.LIZLLL = itemId;
        this.LJ = avatarInfo;
    }
}
