package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.livesdkapi.depend.model.live.Room;

/* renamed from: X.0AOj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C266140AOj implements InterfaceC19711611xX {
    public final Room LIZ;

    @Override // X.InterfaceC19711611xX
    public final long getId() {
        Room room = this.LIZ;
        if (room != null) {
            return room.getId();
        }
        return 0L;
    }

    @Override // X.InterfaceC19711611xX
    public final long getRoomId() {
        Room room = this.LIZ;
        if (room != null) {
            return room.getRoomId();
        }
        return 0L;
    }

    @Override // X.InterfaceC19711611xX
    public final int getUserCount() {
        Room room = this.LIZ;
        if (room != null) {
            return room.getUserCount();
        }
        return 0;
    }

    @Override // X.InterfaceC19711611xX
    public final String LIZ() {
        User owner;
        String nickName;
        Room room = this.LIZ;
        if (room == null || (owner = room.getOwner()) == null || (nickName = owner.getNickName()) == null) {
            return "";
        }
        return nickName;
    }

    @Override // X.InterfaceC19711611xX
    public final long getOwnerUserId() {
        String ownerUserIdString;
        UserIdCompat.Companion companion = UserIdCompat.Companion;
        Room room = this.LIZ;
        if (room != null) {
            ownerUserIdString = room.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        return companion.toAwemeUserId(ownerUserIdString);
    }

    public C266140AOj(Room room) {
        this.LIZ = room;
    }
}
