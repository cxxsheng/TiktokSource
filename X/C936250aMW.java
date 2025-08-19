package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aMW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C936250aMW {

    @SerializedName("room_id")
    public final String LIZ;

    @SerializedName("room_name")
    public final String LIZIZ;

    @SerializedName("anchor_id")
    public final String LIZJ;

    @SerializedName("anchor_name")
    public final String LIZLLL;

    @SerializedName("enter_room_time")
    public final String LJ;
    public final long LJFF;

    @SerializedName("exit_room_time")
    public String LJI;

    @SerializedName("exit_reason")
    public String LJII;

    @SerializedName("performance")
    public final List<C936260aMX> LJIIIIZZ;

    public final Object[] LJFF() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, Long.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C936250aMW) {
            return CheckNpe.checkEqual(((C936250aMW) obj).LJFF(), LJFF());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJFF());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RoomInfoLog:%s,%s,%s,%s,%s,%s", LJFF());
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LJII;
    }

    public final String LJ() {
        return this.LJI;
    }

    public final List<C936260aMX> LJI() {
        return this.LJIIIIZZ;
    }

    public final String LJII() {
        return this.LIZ;
    }

    public final String LJIIIIZZ() {
        return this.LIZIZ;
    }

    public final void LJIIIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJII = str;
    }

    public final void LJIIJ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJI = str;
    }

    public C936250aMW(String roomId, String roomName, String anchorId, String anchorName, String enterRoomTime, long j) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(roomName, "roomName");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(anchorName, "anchorName");
        Intrinsics.checkNotNullParameter(enterRoomTime, "enterRoomTime");
        this.LIZ = roomId;
        this.LIZIZ = roomName;
        this.LIZJ = anchorId;
        this.LIZLLL = anchorName;
        this.LJ = enterRoomTime;
        this.LJFF = j;
        this.LJI = "";
        this.LJII = "";
        this.LJIIIIZZ = new ArrayList();
    }
}
