package X;

import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zwi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C920250Zwi {
    public final Room LIZ;
    public final LiveMode LIZIZ;
    public final Long LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C920250Zwi)) {
            return false;
        }
        C920250Zwi c920250Zwi = (C920250Zwi) obj;
        return Intrinsics.areEqual(this.LIZ, c920250Zwi.LIZ) && this.LIZIZ == c920250Zwi.LIZIZ && Intrinsics.areEqual(this.LIZJ, c920250Zwi.LIZJ);
    }

    public final int hashCode() {
        Room room = this.LIZ;
        int iHashCode = (room == null ? 0 : room.hashCode()) * 31;
        LiveMode liveMode = this.LIZIZ;
        int iHashCode2 = (iHashCode + (liveMode == null ? 0 : liveMode.hashCode())) * 31;
        Long l = this.LIZJ;
        return iHashCode2 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RoomIntroParams(_room=");
        sb.append(this.LIZ);
        sb.append(", _liveMode=");
        sb.append(this.LIZIZ);
        sb.append(", _gameCategory=");
        sb.append(this.LIZJ);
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

    public C920250Zwi(Room room, LiveMode liveMode, Long l) {
        this.LIZ = room;
        this.LIZIZ = liveMode;
        this.LIZJ = l;
    }
}
