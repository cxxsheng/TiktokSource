package com.bytedance.android.live.fifa.core;

import X.InterfaceC1579000r5D;
import X.InterfaceC1579180r5V;
import android.content.Context;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.plantform.model.IChannelLinkUser;
import com.bytedance.android.livesdkapi.depend.model.live.roomchannel.RoomChannelRtcExtInfo;
import io.reactivex.subjects.BehaviorSubject;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes27.dex */
public interface IChannelLinkService {
    void LIZ(int i);

    void LIZJ(int i);

    void LIZLLL(String str, String str2, boolean z);

    void LJ();

    int LJFF();

    void LJI(String str, String str2);

    long LJII();

    void LJIIIIZZ(Context context, InterfaceC1579000r5D interfaceC1579000r5D, InterfaceC1579180r5V interfaceC1579180r5V, RoomChannelRtcExtInfo roomChannelRtcExtInfo);

    BehaviorSubject<ICurrentUserLinkStatus> LJIIIZ();

    void LJIIJ(String str, String str2);

    boolean LJIIJJI(String str);

    boolean LJIIL();

    void LJIILIIL(boolean z);

    BehaviorSubject<List<IOnlineUserLinkerStatus>> LJIILJJIL();

    boolean LJIILL();

    void LJIIZILJ(String str, String str2, boolean z);

    void LJIJ();

    void LJIJI(ReleaseReason releaseReason);

    void LJIJJ();

    void LJIJJLI(String str);

    void LJIL(String str, String str2);

    BehaviorSubject<List<IChannelLinkUser>> LJJ();

    void LJJI(String str);

    void LJJIFFI(String str, String str2, boolean z);

    public interface ICurrentUserLinkStatus {
        IOnlineUserLinkerStatus.VolumeLevel LIZ();

        RtcUserRole LIZIZ();

        AudioPublishState LIZJ();

        AudioCaptureState LIZLLL();

        int getLinkStatus();

        String getRtcUserId();

        int getSilenceStatus();

        IBaseUser getUser();

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* loaded from: classes13.dex */
        public static final class AudioCaptureState {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ AudioCaptureState[] $VALUES;
            public static final AudioCaptureState CLOSE;
            public static final AudioCaptureState OPEN;

            public static EnumEntries<AudioCaptureState> getEntries() {
                return $ENTRIES;
            }

            public static AudioCaptureState[] values() {
                return (AudioCaptureState[]) $VALUES.clone();
            }

            static {
                AudioCaptureState audioCaptureState = new AudioCaptureState("CLOSE", 0);
                CLOSE = audioCaptureState;
                AudioCaptureState audioCaptureState2 = new AudioCaptureState("OPEN", 1);
                OPEN = audioCaptureState2;
                AudioCaptureState[] audioCaptureStateArr = {audioCaptureState, audioCaptureState2};
                $VALUES = audioCaptureStateArr;
                $ENTRIES = EnumEntriesKt.enumEntries(audioCaptureStateArr);
            }

            public static AudioCaptureState valueOf(String str) {
                return (AudioCaptureState) Enum.valueOf(AudioCaptureState.class, str);
            }

            public AudioCaptureState(String str, int i) {
            }
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* loaded from: classes13.dex */
        public static final class AudioPublishState {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ AudioPublishState[] $VALUES;
            public static final AudioPublishState CLOSE;
            public static final AudioPublishState OPEN;

            public static EnumEntries<AudioPublishState> getEntries() {
                return $ENTRIES;
            }

            public static AudioPublishState[] values() {
                return (AudioPublishState[]) $VALUES.clone();
            }

            static {
                AudioPublishState audioPublishState = new AudioPublishState("CLOSE", 0);
                CLOSE = audioPublishState;
                AudioPublishState audioPublishState2 = new AudioPublishState("OPEN", 1);
                OPEN = audioPublishState2;
                AudioPublishState[] audioPublishStateArr = {audioPublishState, audioPublishState2};
                $VALUES = audioPublishStateArr;
                $ENTRIES = EnumEntriesKt.enumEntries(audioPublishStateArr);
            }

            public static AudioPublishState valueOf(String str) {
                return (AudioPublishState) Enum.valueOf(AudioPublishState.class, str);
            }

            public AudioPublishState(String str, int i) {
            }
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* loaded from: classes13.dex */
        public static final class RtcUserRole {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ RtcUserRole[] $VALUES;
            public static final RtcUserRole ChannelUser;
            public static final RtcUserRole RtcGoneUser;
            public static final RtcUserRole RtcVisibleUser;
            public static final RtcUserRole Unknown;

            public static EnumEntries<RtcUserRole> getEntries() {
                return $ENTRIES;
            }

            public static RtcUserRole[] values() {
                return (RtcUserRole[]) $VALUES.clone();
            }

            static {
                RtcUserRole rtcUserRole = new RtcUserRole("Unknown", 0);
                Unknown = rtcUserRole;
                RtcUserRole rtcUserRole2 = new RtcUserRole("ChannelUser", 1);
                ChannelUser = rtcUserRole2;
                RtcUserRole rtcUserRole3 = new RtcUserRole("RtcGoneUser", 2);
                RtcGoneUser = rtcUserRole3;
                RtcUserRole rtcUserRole4 = new RtcUserRole("RtcVisibleUser", 3);
                RtcVisibleUser = rtcUserRole4;
                RtcUserRole[] rtcUserRoleArr = {rtcUserRole, rtcUserRole2, rtcUserRole3, rtcUserRole4};
                $VALUES = rtcUserRoleArr;
                $ENTRIES = EnumEntriesKt.enumEntries(rtcUserRoleArr);
            }

            public static RtcUserRole valueOf(String str) {
                return (RtcUserRole) Enum.valueOf(RtcUserRole.class, str);
            }

            public RtcUserRole(String str, int i) {
            }
        }
    }

    public interface IOnlineUserLinkerStatus {
        VolumeLevel LIZ();

        IChannelLinkUser LIZIZ();

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class VolumeLevel {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ VolumeLevel[] $VALUES;
            public static final VolumeLevel LEVEL_1;
            public static final VolumeLevel LEVEL_2;
            public static final VolumeLevel LEVEL_3;
            public static final VolumeLevel LEVEL_4;
            public static final VolumeLevel LEVEL_5;
            public static final VolumeLevel SILENT;

            public static EnumEntries<VolumeLevel> getEntries() {
                return $ENTRIES;
            }

            public static VolumeLevel[] values() {
                return (VolumeLevel[]) $VALUES.clone();
            }

            static {
                VolumeLevel volumeLevel = new VolumeLevel("SILENT", 0);
                SILENT = volumeLevel;
                VolumeLevel volumeLevel2 = new VolumeLevel("LEVEL_1", 1);
                LEVEL_1 = volumeLevel2;
                VolumeLevel volumeLevel3 = new VolumeLevel("LEVEL_2", 2);
                LEVEL_2 = volumeLevel3;
                VolumeLevel volumeLevel4 = new VolumeLevel("LEVEL_3", 3);
                LEVEL_3 = volumeLevel4;
                VolumeLevel volumeLevel5 = new VolumeLevel("LEVEL_4", 4);
                LEVEL_4 = volumeLevel5;
                VolumeLevel volumeLevel6 = new VolumeLevel("LEVEL_5", 5);
                LEVEL_5 = volumeLevel6;
                VolumeLevel[] volumeLevelArr = {volumeLevel, volumeLevel2, volumeLevel3, volumeLevel4, volumeLevel5, volumeLevel6};
                $VALUES = volumeLevelArr;
                $ENTRIES = EnumEntriesKt.enumEntries(volumeLevelArr);
            }

            public static VolumeLevel valueOf(String str) {
                return (VolumeLevel) Enum.valueOf(VolumeLevel.class, str);
            }

            public VolumeLevel(String str, int i) {
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class ReleaseReason {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ReleaseReason[] $VALUES;
        public static final ReleaseReason AudioSwitchClose;
        public static final ReleaseReason Normal;
        public static final ReleaseReason RoomEnd;

        public static EnumEntries<ReleaseReason> getEntries() {
            return $ENTRIES;
        }

        public static ReleaseReason[] values() {
            return (ReleaseReason[]) $VALUES.clone();
        }

        static {
            ReleaseReason releaseReason = new ReleaseReason("Normal", 0);
            Normal = releaseReason;
            ReleaseReason releaseReason2 = new ReleaseReason("AudioSwitchClose", 1);
            AudioSwitchClose = releaseReason2;
            ReleaseReason releaseReason3 = new ReleaseReason("RoomEnd", 2);
            RoomEnd = releaseReason3;
            ReleaseReason[] releaseReasonArr = {releaseReason, releaseReason2, releaseReason3};
            $VALUES = releaseReasonArr;
            $ENTRIES = EnumEntriesKt.enumEntries(releaseReasonArr);
        }

        public static ReleaseReason valueOf(String str) {
            return (ReleaseReason) Enum.valueOf(ReleaseReason.class, str);
        }

        public ReleaseReason(String str, int i) {
        }
    }
}
