package X;

import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zwo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C920310Zwo {
    public final Room LIZ;
    public final LiveMode LIZIZ;
    public final Long LIZJ;
    public final C1442240nWd LIZLLL;
    public final Function1<C1442240nWd, Unit> LJ;
    public final Function1<Boolean, Unit> LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C920310Zwo)) {
            return false;
        }
        C920310Zwo c920310Zwo = (C920310Zwo) obj;
        return Intrinsics.areEqual(this.LIZ, c920310Zwo.LIZ) && this.LIZIZ == c920310Zwo.LIZIZ && Intrinsics.areEqual(this.LIZJ, c920310Zwo.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c920310Zwo.LIZLLL) && Intrinsics.areEqual(this.LJ, c920310Zwo.LJ) && Intrinsics.areEqual(this.LJFF, c920310Zwo.LJFF);
    }

    public final int hashCode() {
        Room room = this.LIZ;
        int iHashCode = (room == null ? 0 : room.hashCode()) * 31;
        LiveMode liveMode = this.LIZIZ;
        int iHashCode2 = (iHashCode + (liveMode == null ? 0 : liveMode.hashCode())) * 31;
        Long l = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        C1442240nWd c1442240nWd = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c1442240nWd == null ? 0 : c1442240nWd.hashCode())) * 31;
        Function1<C1442240nWd, Unit> function1 = this.LJ;
        int iHashCode5 = (iHashCode4 + (function1 == null ? 0 : function1.hashCode())) * 31;
        Function1<Boolean, Unit> function12 = this.LJFF;
        return iHashCode5 + (function12 != null ? function12.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RoomIntroParamsV2(_room=");
        sb.append(this.LIZ);
        sb.append(", _liveMode=");
        sb.append(this.LIZIZ);
        sb.append(", _gameCategory=");
        sb.append(this.LIZJ);
        sb.append(", inputPoiStruct=");
        sb.append(this.LIZLLL);
        sb.append(", poiChangeCallback=");
        sb.append(this.LJ);
        sb.append(", onRoomIntroChangeCallback=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZJ() {
        LiveMode streamType;
        Room room = this.LIZ;
        if (room == null) {
            streamType = this.LIZIZ;
        } else {
            streamType = room.getStreamType();
        }
        return C0C7G.LIZ(streamType);
    }

    public final Long LIZLLL() {
        Room room = this.LIZ;
        if (room != null) {
            return Long.valueOf(room.getId());
        }
        return null;
    }

    public final String LIZ() {
        String ownerUserIdString;
        Room room = this.LIZ;
        if (room == null || (ownerUserIdString = room.getOwnerUserIdString()) == null) {
            return ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
        }
        return ownerUserIdString;
    }

    public final Long LIZIZ() {
        C0AOU c0aou;
        if (Intrinsics.areEqual("game", LIZJ())) {
            Room room = this.LIZ;
            if (room != null && (c0aou = room.gameExtraInfo) != null) {
                return Long.valueOf(c0aou.LIZJ);
            }
            return this.LIZJ;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C920310Zwo(Room room, LiveMode liveMode, Long l, C1442240nWd c1442240nWd, Function1<? super C1442240nWd, Unit> function1, Function1<? super Boolean, Unit> function12) {
        this.LIZ = room;
        this.LIZIZ = liveMode;
        this.LIZJ = l;
        this.LIZLLL = c1442240nWd;
        this.LJ = function1;
        this.LJFF = function12;
    }
}
