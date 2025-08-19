package com.bytedance.android.livesdk.interactivity.chatchannel.model;

import X.C1580920r8J;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.fifa.core.IChannelLinkService;
import java.io.Serializable;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class ChannelLinkUserInfo {
    public final User LIZ;
    public C1580920r8J LIZIZ;
    public LinkUserInfo LIZJ;

    public static final class LinkUserInfo implements Serializable {
        public final int linkStatus;
        public final String rtcUserId;
        public final int silenceStatus;
        public final IChannelLinkService.IOnlineUserLinkerStatus.VolumeLevel volumeLevel;

        public final int getLinkStatus() {
            return this.linkStatus;
        }

        public final String getRtcUserId() {
            return this.rtcUserId;
        }

        public final int getSilenceStatus() {
            return this.silenceStatus;
        }

        public final IChannelLinkService.IOnlineUserLinkerStatus.VolumeLevel getVolumeLevel() {
            return this.volumeLevel;
        }

        public LinkUserInfo(String rtcUserId, int i, int i2, IChannelLinkService.IOnlineUserLinkerStatus.VolumeLevel volumeLevel) {
            Intrinsics.checkNotNullParameter(rtcUserId, "rtcUserId");
            Intrinsics.checkNotNullParameter(volumeLevel, "volumeLevel");
            this.rtcUserId = rtcUserId;
            this.linkStatus = i;
            this.silenceStatus = i2;
            this.volumeLevel = volumeLevel;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ChannelUserRole {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ChannelUserRole[] $VALUES;
        public static final ChannelUserRole Audience;
        public static final ChannelUserRole Guest;
        public static final ChannelUserRole GuestApplicant;
        public static final ChannelUserRole LinkApplicant;
        public static final ChannelUserRole LinkInvitee;
        public static final ChannelUserRole Manager;
        public static final ChannelUserRole UNKNOWN;

        public static EnumEntries<ChannelUserRole> getEntries() {
            return $ENTRIES;
        }

        public static ChannelUserRole[] values() {
            return (ChannelUserRole[]) $VALUES.clone();
        }

        static {
            ChannelUserRole channelUserRole = new ChannelUserRole("UNKNOWN", 0);
            UNKNOWN = channelUserRole;
            ChannelUserRole channelUserRole2 = new ChannelUserRole("Manager", 1);
            Manager = channelUserRole2;
            ChannelUserRole channelUserRole3 = new ChannelUserRole("Audience", 2);
            Audience = channelUserRole3;
            ChannelUserRole channelUserRole4 = new ChannelUserRole("Guest", 3);
            Guest = channelUserRole4;
            ChannelUserRole channelUserRole5 = new ChannelUserRole("LinkApplicant", 4);
            LinkApplicant = channelUserRole5;
            ChannelUserRole channelUserRole6 = new ChannelUserRole("LinkInvitee", 5);
            LinkInvitee = channelUserRole6;
            ChannelUserRole channelUserRole7 = new ChannelUserRole("GuestApplicant", 6);
            GuestApplicant = channelUserRole7;
            ChannelUserRole[] channelUserRoleArr = {channelUserRole, channelUserRole2, channelUserRole3, channelUserRole4, channelUserRole5, channelUserRole6, channelUserRole7};
            $VALUES = channelUserRoleArr;
            $ENTRIES = EnumEntriesKt.enumEntries(channelUserRoleArr);
        }

        public static ChannelUserRole valueOf(String str) {
            return (ChannelUserRole) Enum.valueOf(ChannelUserRole.class, str);
        }

        public ChannelUserRole(String str, int i) {
        }
    }

    public ChannelLinkUserInfo(User user, C1580920r8J channelUserInfo, LinkUserInfo linkUserInfo) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(channelUserInfo, "channelUserInfo");
        this.LIZ = user;
        this.LIZIZ = channelUserInfo;
        this.LIZJ = linkUserInfo;
    }
}
