package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.fifa.core.IChannelLinkService;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1I5e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2381711I5e implements IChannelLinkService.ICurrentUserLinkStatus {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public final IBaseUser LIZ;
    public final String LIZIZ;
    public final IChannelLinkService.ICurrentUserLinkStatus.RtcUserRole LIZJ;
    public final IChannelLinkService.ICurrentUserLinkStatus.AudioCaptureState LIZLLL;
    public final IChannelLinkService.ICurrentUserLinkStatus.AudioPublishState LJ;
    public final int LJFF;
    public final int LJI;
    public final IChannelLinkService.IOnlineUserLinkerStatus.VolumeLevel LJII;

    static {
        new C2381701I5d();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChannelCurrentUserLinkStatus(user=");
        sb.append(this.LIZ);
        sb.append(", rtcUserId=");
        sb.append(this.LIZIZ);
        sb.append(", rtcUserRole=");
        sb.append(this.LIZJ);
        sb.append(", localAudioCaptureState=");
        sb.append(this.LIZLLL);
        sb.append(", localAudioPublishState=");
        sb.append(this.LJ);
        sb.append(", linkStatus=");
        sb.append(this.LJFF);
        sb.append(", silenceStatus=");
        sb.append(this.LJI);
        sb.append(", volumeLevel=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.live.fifa.core.IChannelLinkService.ICurrentUserLinkStatus
    public final IChannelLinkService.IOnlineUserLinkerStatus.VolumeLevel LIZ() {
        return this.LJII;
    }

    @Override // com.bytedance.android.live.fifa.core.IChannelLinkService.ICurrentUserLinkStatus
    public final IChannelLinkService.ICurrentUserLinkStatus.RtcUserRole LIZIZ() {
        return this.LIZJ;
    }

    @Override // com.bytedance.android.live.fifa.core.IChannelLinkService.ICurrentUserLinkStatus
    public final IChannelLinkService.ICurrentUserLinkStatus.AudioPublishState LIZJ() {
        return this.LJ;
    }

    @Override // com.bytedance.android.live.fifa.core.IChannelLinkService.ICurrentUserLinkStatus
    public final IChannelLinkService.ICurrentUserLinkStatus.AudioCaptureState LIZLLL() {
        return this.LIZLLL;
    }

    @Override // com.bytedance.android.live.fifa.core.IChannelLinkService.ICurrentUserLinkStatus
    public final int getLinkStatus() {
        return this.LJFF;
    }

    @Override // com.bytedance.android.live.fifa.core.IChannelLinkService.ICurrentUserLinkStatus
    public final String getRtcUserId() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.live.fifa.core.IChannelLinkService.ICurrentUserLinkStatus
    public final int getSilenceStatus() {
        return this.LJI;
    }

    @Override // com.bytedance.android.live.fifa.core.IChannelLinkService.ICurrentUserLinkStatus
    public final IBaseUser getUser() {
        return this.LIZ;
    }

    public final int hashCode() {
        return (((((((((((((this.LIZ.getIdString().hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF) * 31) + this.LJI) * 31) + this.LJII.hashCode();
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C2381711I5e.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.channel.model.ChannelCurrentUserLinkStatus");
        C2381711I5e c2381711I5e = (C2381711I5e) obj;
        if (Intrinsics.areEqual(this.LIZ.getIdString(), c2381711I5e.LIZ.getIdString()) && Intrinsics.areEqual(this.LIZIZ, c2381711I5e.LIZIZ) && this.LIZJ == c2381711I5e.LIZJ && this.LIZLLL == c2381711I5e.LIZLLL && this.LJ == c2381711I5e.LJ && this.LJFF == c2381711I5e.LJFF && this.LJI == c2381711I5e.LJI && this.LJII == c2381711I5e.LJII) {
            return true;
        }
        return false;
    }

    public C2381711I5e(IBaseUser user, String rtcUserId, IChannelLinkService.ICurrentUserLinkStatus.RtcUserRole rtcUserRole, IChannelLinkService.ICurrentUserLinkStatus.AudioCaptureState localAudioCaptureState, IChannelLinkService.ICurrentUserLinkStatus.AudioPublishState localAudioPublishState, int i, int i2, IChannelLinkService.IOnlineUserLinkerStatus.VolumeLevel volumeLevel) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(rtcUserId, "rtcUserId");
        Intrinsics.checkNotNullParameter(rtcUserRole, "rtcUserRole");
        Intrinsics.checkNotNullParameter(localAudioCaptureState, "localAudioCaptureState");
        Intrinsics.checkNotNullParameter(localAudioPublishState, "localAudioPublishState");
        Intrinsics.checkNotNullParameter(volumeLevel, "volumeLevel");
        this.LIZ = user;
        this.LIZIZ = rtcUserId;
        this.LIZJ = rtcUserRole;
        this.LIZLLL = localAudioCaptureState;
        this.LJ = localAudioPublishState;
        this.LJFF = i;
        this.LJI = i2;
        this.LJII = volumeLevel;
    }

    public static C2381711I5e LJ(C2381711I5e c2381711I5e, String str, IChannelLinkService.ICurrentUserLinkStatus.RtcUserRole rtcUserRole, IChannelLinkService.ICurrentUserLinkStatus.AudioCaptureState audioCaptureState, IChannelLinkService.ICurrentUserLinkStatus.AudioPublishState audioPublishState, int i, int i2, IChannelLinkService.IOnlineUserLinkerStatus.VolumeLevel volumeLevel, int i3) {
        IBaseUser user;
        IChannelLinkService.IOnlineUserLinkerStatus.VolumeLevel volumeLevel2 = volumeLevel;
        int i4 = i2;
        int i5 = i;
        IChannelLinkService.ICurrentUserLinkStatus.AudioPublishState localAudioPublishState = audioPublishState;
        IChannelLinkService.ICurrentUserLinkStatus.AudioCaptureState localAudioCaptureState = audioCaptureState;
        IChannelLinkService.ICurrentUserLinkStatus.RtcUserRole rtcUserRole2 = rtcUserRole;
        String rtcUserId = str;
        if ((i3 & 1) != 0) {
            user = c2381711I5e.LIZ;
        } else {
            user = null;
        }
        if ((i3 & 2) != 0) {
            rtcUserId = c2381711I5e.LIZIZ;
        }
        if ((i3 & 4) != 0) {
            rtcUserRole2 = c2381711I5e.LIZJ;
        }
        if ((i3 & 8) != 0) {
            localAudioCaptureState = c2381711I5e.LIZLLL;
        }
        if ((i3 & 16) != 0) {
            localAudioPublishState = c2381711I5e.LJ;
        }
        if ((i3 & 32) != 0) {
            i5 = c2381711I5e.LJFF;
        }
        if ((i3 & 64) != 0) {
            i4 = c2381711I5e.LJI;
        }
        if ((i3 & 128) != 0) {
            volumeLevel2 = c2381711I5e.LJII;
        }
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(rtcUserId, "rtcUserId");
        Intrinsics.checkNotNullParameter(rtcUserRole2, "rtcUserRole");
        Intrinsics.checkNotNullParameter(localAudioCaptureState, "localAudioCaptureState");
        Intrinsics.checkNotNullParameter(localAudioPublishState, "localAudioPublishState");
        Intrinsics.checkNotNullParameter(volumeLevel2, "volumeLevel");
        return new C2381711I5e(user, rtcUserId, rtcUserRole2, localAudioCaptureState, localAudioPublishState, i5, i4, volumeLevel2);
    }
}
