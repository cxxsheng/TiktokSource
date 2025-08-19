package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ttm.player.MediaPlayer;
import java.util.Arrays;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aAX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C928820aAX {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public String[] LJ;
    public final C923870a2Y LJFF;
    public final String LJI;
    public final Map<String, String> LJII;
    public final Map<String, String> LJIIIIZZ;

    public C928820aAX() {
        this(null, null, null, null, null, null, null, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C928820aAX)) {
            return false;
        }
        C928820aAX c928820aAX = (C928820aAX) obj;
        return Intrinsics.areEqual(this.LIZ, c928820aAX.LIZ) && Intrinsics.areEqual(this.LIZIZ, c928820aAX.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c928820aAX.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c928820aAX.LIZLLL) && Intrinsics.areEqual(this.LJ, c928820aAX.LJ) && Intrinsics.areEqual(this.LJFF, c928820aAX.LJFF) && Intrinsics.areEqual(this.LJI, c928820aAX.LJI) && Intrinsics.areEqual(this.LJII, c928820aAX.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c928820aAX.LJIIIIZZ);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31;
        String[] strArr = this.LJ;
        int iHashCode2 = (iHashCode + (strArr == null ? 0 : Arrays.hashCode(strArr))) * 31;
        C923870a2Y c923870a2Y = this.LJFF;
        int iHashCode3 = (((iHashCode2 + (c923870a2Y == null ? 0 : c923870a2Y.hashCode())) * 31) + this.LJI.hashCode()) * 31;
        Map<String, String> map = this.LJII;
        int iHashCode4 = (iHashCode3 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, String> map2 = this.LJIIIIZZ;
        return iHashCode4 + (map2 != null ? map2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RoomEnterParams(requestId=");
        sb.append(this.LIZ);
        sb.append(", roomId=");
        sb.append(this.LIZIZ);
        sb.append(", uid=");
        sb.append(this.LIZJ);
        sb.append(", secUid=");
        sb.append(this.LIZLLL);
        sb.append(", roomIds=");
        sb.append(Arrays.toString(this.LJ));
        sb.append(", streamInfo=");
        sb.append(this.LJFF);
        sb.append(", anchorId=");
        sb.append(this.LJI);
        sb.append(", logParams=");
        sb.append(this.LJII);
        sb.append(", extraParams=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C928820aAX(String requestId, String roomId, String uid, String secUid, C923870a2Y c923870a2Y, String anchorId, Map map, int i) {
        requestId = (i & 1) != 0 ? "" : requestId;
        roomId = (i & 2) != 0 ? "" : roomId;
        uid = (i & 4) != 0 ? "" : uid;
        secUid = (i & 8) != 0 ? "" : secUid;
        c923870a2Y = (i & 32) != 0 ? null : c923870a2Y;
        anchorId = (i & 64) != 0 ? "" : anchorId;
        map = (i & 128) != 0 ? null : map;
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        this.LIZ = requestId;
        this.LIZIZ = roomId;
        this.LIZJ = uid;
        this.LIZLLL = secUid;
        this.LJ = null;
        this.LJFF = c923870a2Y;
        this.LJI = anchorId;
        this.LJII = map;
        this.LJIIIIZZ = null;
    }
}
