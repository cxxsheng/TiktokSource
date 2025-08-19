package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.seat.AvatarType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pen, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C654340Pen implements InterfaceC650010PUu {
    public final long LIZ;
    public final /* synthetic */ C654330Pem LIZIZ;

    @Override // X.InterfaceC650010PUu
    public final boolean LIZJ() {
        return true;
    }

    @Override // X.InterfaceC650010PUu
    public final InterfaceC639450Ovs getLiveStream() {
        return null;
    }

    @Override // X.InterfaceC650010PUu
    public final IBaseUser getOwner() {
        return null;
    }

    @Override // X.InterfaceC650010PUu
    public final boolean isAnchor() {
        return false;
    }

    @Override // X.InterfaceC650010PUu
    public final long getRoomId() {
        return this.LIZ;
    }

    @Override // X.InterfaceC650010PUu
    public final String LIZ() {
        String str = this.LIZIZ.LIZIZ.ownerUserIdString;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // X.InterfaceC650010PUu
    public final Map<String, String> getAnchorAbMap() {
        IRoom feedRoom;
        InterfaceC654370Peq interfaceC654370Peq = this.LIZIZ.LIZJ;
        if (interfaceC654370Peq != null && (feedRoom = interfaceC654370Peq.getFeedRoom()) != null) {
            return feedRoom.getAnchorABMap();
        }
        return null;
    }

    public C654340Pen(C654330Pem c654330Pem) {
        this.LIZIZ = c654330Pem;
        this.LIZ = c654330Pem.LIZIZ.LIZJ;
    }

    @Override // X.InterfaceC650010PUu
    public final IImageModel LIZIZ(Integer num) {
        int value;
        Object next;
        IBaseUser user;
        String idString;
        if (num != null) {
            value = num.intValue();
        } else {
            value = AvatarType.AVATAR_THUMB.getValue();
        }
        IRoom iRoom = this.LIZIZ.LIZIZ.room;
        if (iRoom == null || (user = iRoom.getOwner()) == null) {
            List<LinkPlayerInfo> onlineUserList = this.LIZIZ.LJI.getOnlineUserList();
            if (onlineUserList == null) {
                return null;
            }
            C654330Pem c654330Pem = this.LIZIZ;
            Iterator<T> it = onlineUserList.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    IBaseUser user2 = ((LinkPlayerInfo) next).getUser();
                    if (user2 != null) {
                        idString = user2.getIdString();
                    } else {
                        idString = null;
                    }
                    if (Intrinsics.areEqual(idString, c654330Pem.getOwerUid())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            LinkPlayerInfo linkPlayerInfo = (LinkPlayerInfo) next;
            if (linkPlayerInfo == null || (user = linkPlayerInfo.getUser()) == null) {
                return null;
            }
        }
        return C309430Bxq.LJIIIZ(value, user);
    }
}
