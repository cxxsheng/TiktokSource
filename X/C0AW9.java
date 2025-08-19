package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revenue.model.extension.IRoomLinkExt;
import com.bytedance.android.livesdk.link.model.ILinkMicBattleScore;
import com.bytedance.android.livesdk.link.model.ILinkMicChannelInfo;
import com.bytedance.android.livesdk.link.model.IRoomLinkInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AW9, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AW9 {
    public static final C0AWA LIZ(IRoom iRoom) {
        Long l;
        Intrinsics.checkNotNullParameter(iRoom, "<this>");
        Map<String, Long> mapLIZ = C0AX5.LIZ(iRoom);
        if (mapLIZ != null && (l = mapLIZ.get("7")) != null) {
            return new C0AWA(l.longValue());
        }
        return null;
    }

    public static final C20870616ez LIZIZ(IRoom iRoom) {
        ILinkMicChannelInfo channelInfo;
        int i;
        String idString;
        Intrinsics.checkNotNullParameter(iRoom, "<this>");
        IRoomLinkInfo linkMicInfo = ((IRoomLinkExt) iRoom.castTo(IRoomLinkExt.class)).getLinkMicInfo();
        Object obj = null;
        if (linkMicInfo == null || (channelInfo = linkMicInfo.getChannelInfo()) == null) {
            return null;
        }
        long channelId = linkMicInfo.getChannelId();
        String guestId = linkMicInfo.getGuestId();
        if (channelId <= 0) {
            return null;
        }
        long dimension = channelInfo.getDimension();
        long layout = channelInfo.getLayout();
        int i2 = (int) dimension;
        if (i2 != 1 || (i = (int) layout) != 4) {
            return null;
        }
        List<ILinkMicBattleScore> battleScorePairList = linkMicInfo.getBattleScorePairList();
        if (battleScorePairList != null) {
            Iterator<T> it = battleScorePairList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                ILinkMicBattleScore iLinkMicBattleScore = (ILinkMicBattleScore) next;
                if (iRoom.getOwner() != null) {
                    IBaseUser owner = iRoom.getOwner();
                    if (owner != null) {
                        idString = owner.getIdString();
                    } else {
                        idString = null;
                    }
                    if (!Intrinsics.areEqual(idString, iLinkMicBattleScore.getUserId())) {
                        obj = next;
                        break;
                    }
                }
            }
            ILinkMicBattleScore iLinkMicBattleScore2 = (ILinkMicBattleScore) obj;
            if (iLinkMicBattleScore2 != null) {
                guestId = iLinkMicBattleScore2.getUserId();
            }
        }
        return new C20870616ez(guestId, channelId, i2, i, linkMicInfo);
    }
}
