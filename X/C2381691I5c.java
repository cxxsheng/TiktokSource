package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.fifa.core.IChannelLinkService;
import com.bytedance.android.live.liveinteract.plantform.model.IChannelLinkUser;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1I5c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2381691I5c implements IChannelLinkService.IOnlineUserLinkerStatus {
    public final IChannelLinkUser LIZ;
    public final IChannelLinkService.IOnlineUserLinkerStatus.VolumeLevel LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChannelOnlineUserLinkerStatus(channelLinkUser=");
        sb.append(this.LIZ);
        sb.append(", volumeLevel=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.live.fifa.core.IChannelLinkService.IOnlineUserLinkerStatus
    public final IChannelLinkService.IOnlineUserLinkerStatus.VolumeLevel LIZ() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.live.fifa.core.IChannelLinkService.IOnlineUserLinkerStatus
    public final IChannelLinkUser LIZIZ() {
        return this.LIZ;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2 = this.LIZ.getRtcUserId().hashCode();
        IBaseUser user = this.LIZ.getUser();
        if (user != null) {
            iHashCode2 = (iHashCode2 * 31) + user.getIdString().hashCode();
        }
        int linkStatus = ((((((iHashCode2 * 31) + this.LIZ.getLinkStatus()) * 31) + this.LIZ.getSilenceStatus()) * 31) + this.LIZ.getLinkType()) * 31;
        long modifyTime = this.LIZ.getModifyTime();
        int roleType = (((((((((linkStatus + ((int) (modifyTime ^ (modifyTime >>> 32)))) * 31) + this.LIZ.getRoleType()) * 31) + this.LIZ.getApplyType()) * 31) + this.LIZ.getInviteType()) * 31) + this.LIZ.getLinkerReportor()) * 31;
        String extra = this.LIZ.getExtra();
        if (extra != null) {
            iHashCode = extra.hashCode();
        } else {
            iHashCode = 0;
        }
        return ((roleType + iHashCode) * 31) + this.LIZIZ.hashCode();
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        String idString;
        if (this == obj) {
            return true;
        }
        String idString2 = null;
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C2381691I5c.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.channel.model.ChannelOnlineUserLinkerStatus");
        C2381691I5c c2381691I5c = (C2381691I5c) obj;
        if (!Intrinsics.areEqual(this.LIZ.getRtcUserId(), c2381691I5c.LIZ.getRtcUserId())) {
            return false;
        }
        IBaseUser user = this.LIZ.getUser();
        if (user != null) {
            idString = user.getIdString();
        } else {
            idString = null;
        }
        IBaseUser user2 = c2381691I5c.LIZ.getUser();
        if (user2 != null) {
            idString2 = user2.getIdString();
        }
        if (Intrinsics.areEqual(idString, idString2) && this.LIZ.getLinkStatus() == c2381691I5c.LIZ.getLinkStatus() && this.LIZ.getSilenceStatus() == c2381691I5c.LIZ.getSilenceStatus() && this.LIZ.getLinkType() == c2381691I5c.LIZ.getLinkType() && this.LIZ.getModifyTime() == c2381691I5c.LIZ.getModifyTime() && this.LIZ.getRoleType() == c2381691I5c.LIZ.getRoleType() && this.LIZ.getApplyType() == c2381691I5c.LIZ.getApplyType() && this.LIZ.getInviteType() == c2381691I5c.LIZ.getInviteType() && this.LIZ.getLinkerReportor() == c2381691I5c.LIZ.getLinkerReportor() && Intrinsics.areEqual(this.LIZ.getExtra(), c2381691I5c.LIZ.getExtra()) && this.LIZIZ == c2381691I5c.LIZIZ) {
            return true;
        }
        return false;
    }

    public C2381691I5c(IChannelLinkUser channelLinkUser, IChannelLinkService.IOnlineUserLinkerStatus.VolumeLevel volumeLevel) {
        Intrinsics.checkNotNullParameter(channelLinkUser, "channelLinkUser");
        Intrinsics.checkNotNullParameter(volumeLevel, "volumeLevel");
        this.LIZ = channelLinkUser;
        this.LIZIZ = volumeLevel;
    }

    public static C2381691I5c LIZJ(C2381691I5c c2381691I5c, IChannelLinkUser channelLinkUser, IChannelLinkService.IOnlineUserLinkerStatus.VolumeLevel volumeLevel, int i) {
        if ((i & 1) != 0) {
            channelLinkUser = c2381691I5c.LIZ;
        }
        if ((i & 2) != 0) {
            volumeLevel = c2381691I5c.LIZIZ;
        }
        Intrinsics.checkNotNullParameter(channelLinkUser, "channelLinkUser");
        Intrinsics.checkNotNullParameter(volumeLevel, "volumeLevel");
        return new C2381691I5c(channelLinkUser, volumeLevel);
    }
}
