package com.bytedance.android.livesdk.chatroom.model;

import X.InterfaceC21248217yn;
import com.bytedance.android.livesdk.chatroom.model.interact.IBannerInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.IButtonInfo;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes52.dex */
public interface ILinkmicInteractEntrance extends FlexModel<ILinkmicInteractEntrance> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    IBannerInfo getBanners();

    List<IButtonInfo> getButtons();

    long getEntranceId();

    String getName();

    String getNameColor();

    String getSource();

    int getStatus();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class LinkmicEntranceStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LinkmicEntranceStatus[] $VALUES;
        public static final LinkmicEntranceStatus ENTRANCE_STATUS_NORMAL;
        public static final LinkmicEntranceStatus ENTRANCE_STATUS_PREHEAT;
        public static final LinkmicEntranceStatus ENTRANCE_STATUS_SHUTDOWN;
        public static final LinkmicEntranceStatus ENTRANCE_STATUS_TIMELIMIT;
        public static final LinkmicEntranceStatus ENTRANCE_STATUS_UNKONWN;
        public int value;

        public static EnumEntries<LinkmicEntranceStatus> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static LinkmicEntranceStatus[] values() {
            return (LinkmicEntranceStatus[]) $VALUES.clone();
        }

        static {
            LinkmicEntranceStatus linkmicEntranceStatus = new LinkmicEntranceStatus("ENTRANCE_STATUS_UNKONWN", 0, 0);
            ENTRANCE_STATUS_UNKONWN = linkmicEntranceStatus;
            LinkmicEntranceStatus linkmicEntranceStatus2 = new LinkmicEntranceStatus("ENTRANCE_STATUS_PREHEAT", 1, 1);
            ENTRANCE_STATUS_PREHEAT = linkmicEntranceStatus2;
            LinkmicEntranceStatus linkmicEntranceStatus3 = new LinkmicEntranceStatus("ENTRANCE_STATUS_TIMELIMIT", 2, 2);
            ENTRANCE_STATUS_TIMELIMIT = linkmicEntranceStatus3;
            LinkmicEntranceStatus linkmicEntranceStatus4 = new LinkmicEntranceStatus("ENTRANCE_STATUS_SHUTDOWN", 3, 3);
            ENTRANCE_STATUS_SHUTDOWN = linkmicEntranceStatus4;
            LinkmicEntranceStatus linkmicEntranceStatus5 = new LinkmicEntranceStatus("ENTRANCE_STATUS_NORMAL", 4, 4);
            ENTRANCE_STATUS_NORMAL = linkmicEntranceStatus5;
            LinkmicEntranceStatus[] linkmicEntranceStatusArr = {linkmicEntranceStatus, linkmicEntranceStatus2, linkmicEntranceStatus3, linkmicEntranceStatus4, linkmicEntranceStatus5};
            $VALUES = linkmicEntranceStatusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(linkmicEntranceStatusArr);
        }

        public final void setValue(int i) {
            this.value = i;
        }

        public static LinkmicEntranceStatus valueOf(String str) {
            return (LinkmicEntranceStatus) Enum.valueOf(LinkmicEntranceStatus.class, str);
        }

        public LinkmicEntranceStatus(String str, int i, int i2) {
            this.value = i2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class LinkmicInteractEntranceID {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LinkmicInteractEntranceID[] $VALUES;
        public static final LinkmicInteractEntranceID LINKMIC_INTERACT_ENTRANCE_ID_ADVENTURE_INVITE;
        public static final LinkmicInteractEntranceID LINKMIC_INTERACT_ENTRANCE_ID_ADVENTURE_INVITE_LIST;
        public static final LinkmicInteractEntranceID LINKMIC_INTERACT_ENTRANCE_ID_ADVENTURE_SET_MVP;
        public static final LinkmicInteractEntranceID LINKMIC_INTERACT_ENTRANCE_ID_ADVENTURE_UNSET_MVP;
        public static final LinkmicInteractEntranceID LINKMIC_INTERACT_ENTRANCE_ID_FRIENDSHIP;
        public static final LinkmicInteractEntranceID LINKMIC_INTERACT_ENTRANCE_ID_GUEST_LINK_INVITE;
        public static final LinkmicInteractEntranceID LINKMIC_INTERACT_ENTRANCE_ID_UNKNOWN;
        public final long value;

        public static EnumEntries<LinkmicInteractEntranceID> getEntries() {
            return $ENTRIES;
        }

        public final long getValue() {
            return this.value;
        }

        public static LinkmicInteractEntranceID[] values() {
            return (LinkmicInteractEntranceID[]) $VALUES.clone();
        }

        static {
            LinkmicInteractEntranceID linkmicInteractEntranceID = new LinkmicInteractEntranceID("LINKMIC_INTERACT_ENTRANCE_ID_UNKNOWN", 0, 0L);
            LINKMIC_INTERACT_ENTRANCE_ID_UNKNOWN = linkmicInteractEntranceID;
            LinkmicInteractEntranceID linkmicInteractEntranceID2 = new LinkmicInteractEntranceID("LINKMIC_INTERACT_ENTRANCE_ID_FRIENDSHIP", 1, 1L);
            LINKMIC_INTERACT_ENTRANCE_ID_FRIENDSHIP = linkmicInteractEntranceID2;
            LinkmicInteractEntranceID linkmicInteractEntranceID3 = new LinkmicInteractEntranceID("LINKMIC_INTERACT_ENTRANCE_ID_ADVENTURE_INVITE", 2, 2L);
            LINKMIC_INTERACT_ENTRANCE_ID_ADVENTURE_INVITE = linkmicInteractEntranceID3;
            LinkmicInteractEntranceID linkmicInteractEntranceID4 = new LinkmicInteractEntranceID("LINKMIC_INTERACT_ENTRANCE_ID_ADVENTURE_INVITE_LIST", 3, 3L);
            LINKMIC_INTERACT_ENTRANCE_ID_ADVENTURE_INVITE_LIST = linkmicInteractEntranceID4;
            LinkmicInteractEntranceID linkmicInteractEntranceID5 = new LinkmicInteractEntranceID("LINKMIC_INTERACT_ENTRANCE_ID_ADVENTURE_SET_MVP", 4, 4L);
            LINKMIC_INTERACT_ENTRANCE_ID_ADVENTURE_SET_MVP = linkmicInteractEntranceID5;
            LinkmicInteractEntranceID linkmicInteractEntranceID6 = new LinkmicInteractEntranceID("LINKMIC_INTERACT_ENTRANCE_ID_ADVENTURE_UNSET_MVP", 5, 5L);
            LINKMIC_INTERACT_ENTRANCE_ID_ADVENTURE_UNSET_MVP = linkmicInteractEntranceID6;
            LinkmicInteractEntranceID linkmicInteractEntranceID7 = new LinkmicInteractEntranceID("LINKMIC_INTERACT_ENTRANCE_ID_GUEST_LINK_INVITE", 6, 6L);
            LINKMIC_INTERACT_ENTRANCE_ID_GUEST_LINK_INVITE = linkmicInteractEntranceID7;
            LinkmicInteractEntranceID[] linkmicInteractEntranceIDArr = {linkmicInteractEntranceID, linkmicInteractEntranceID2, linkmicInteractEntranceID3, linkmicInteractEntranceID4, linkmicInteractEntranceID5, linkmicInteractEntranceID6, linkmicInteractEntranceID7};
            $VALUES = linkmicInteractEntranceIDArr;
            $ENTRIES = EnumEntriesKt.enumEntries(linkmicInteractEntranceIDArr);
        }

        public static LinkmicInteractEntranceID valueOf(String str) {
            return (LinkmicInteractEntranceID) Enum.valueOf(LinkmicInteractEntranceID.class, str);
        }

        public LinkmicInteractEntranceID(String str, int i, long j) {
            this.value = j;
        }
    }
}
