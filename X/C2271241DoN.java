package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DoN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2271241DoN {

    @SerializedName("play_id")
    public final String LIZ;

    @SerializedName("enter_from")
    public final String LIZIZ;

    @SerializedName("enter_method")
    public final String LIZJ;

    @SerializedName("room_id")
    public final String LIZLLL;

    @SerializedName("aweme_item_id")
    public final String LJ;

    @SerializedName("aweme_avatar_info")
    public final String LJFF;

    @SerializedName("interactive_room_mode")
    public final int LJI;

    @SerializedName("avatar_recmd_extra")
    public final String LJII;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final Map<String, String> LJIIIIZZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, Integer.valueOf(this.LJI), this.LJII, this.LJIIIIZZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2271241DoN) {
            return CheckNpe.checkEqual(((C2271241DoN) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EnterFormatLiveRequest:%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C2271241DoN(String playId, String enterFrom, String enterMethod, String roomId, String itemId, String avatarInfo, int i, String recmdExtra, Map<String, String> extra) {
        Intrinsics.checkNotNullParameter(playId, "playId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(avatarInfo, "avatarInfo");
        Intrinsics.checkNotNullParameter(recmdExtra, "recmdExtra");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.LIZ = playId;
        this.LIZIZ = enterFrom;
        this.LIZJ = enterMethod;
        this.LIZLLL = roomId;
        this.LJ = itemId;
        this.LJFF = avatarInfo;
        this.LJI = i;
        this.LJII = recmdExtra;
        this.LJIIIIZZ = extra;
    }
}
