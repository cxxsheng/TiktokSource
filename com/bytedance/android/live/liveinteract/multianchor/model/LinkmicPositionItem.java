package com.bytedance.android.live.liveinteract.multianchor.model;

import X.C265120AKl;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes52.dex */
public interface LinkmicPositionItem extends FlexModel<LinkmicPositionItem> {
    public static final C265120AKl Companion = C265120AKl.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getActiveName();

    long getClientUIPosition();

    long getPosition();

    int getPositionType();

    int getStatus();

    int getVerifyStatus();

    void setActiveName(String str);

    void setClientUIPosition(long j);

    void setPosition(long j);

    void setPositionType(int i);

    void setStatus(int i);

    void setVerifyStatus(int i);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class LinkmicPositionStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LinkmicPositionStatus[] $VALUES;
        public static final LinkmicPositionStatus LOCKED;
        public static final LinkmicPositionStatus NORMAL;

        public static EnumEntries<LinkmicPositionStatus> getEntries() {
            return $ENTRIES;
        }

        public static LinkmicPositionStatus[] values() {
            return (LinkmicPositionStatus[]) $VALUES.clone();
        }

        static {
            LinkmicPositionStatus linkmicPositionStatus = new LinkmicPositionStatus("NORMAL", 0);
            NORMAL = linkmicPositionStatus;
            LinkmicPositionStatus linkmicPositionStatus2 = new LinkmicPositionStatus("LOCKED", 1);
            LOCKED = linkmicPositionStatus2;
            LinkmicPositionStatus[] linkmicPositionStatusArr = {linkmicPositionStatus, linkmicPositionStatus2};
            $VALUES = linkmicPositionStatusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(linkmicPositionStatusArr);
        }

        public static LinkmicPositionStatus valueOf(String str) {
            return (LinkmicPositionStatus) Enum.valueOf(LinkmicPositionStatus.class, str);
        }

        public LinkmicPositionStatus(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class LinkmicPositionType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LinkmicPositionType[] $VALUES;
        public static final LinkmicPositionType NORMAL;
        public static final LinkmicPositionType PERFORMER;

        public static EnumEntries<LinkmicPositionType> getEntries() {
            return $ENTRIES;
        }

        public static LinkmicPositionType[] values() {
            return (LinkmicPositionType[]) $VALUES.clone();
        }

        static {
            LinkmicPositionType linkmicPositionType = new LinkmicPositionType("NORMAL", 0);
            NORMAL = linkmicPositionType;
            LinkmicPositionType linkmicPositionType2 = new LinkmicPositionType("PERFORMER", 1);
            PERFORMER = linkmicPositionType2;
            LinkmicPositionType[] linkmicPositionTypeArr = {linkmicPositionType, linkmicPositionType2};
            $VALUES = linkmicPositionTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(linkmicPositionTypeArr);
        }

        public static LinkmicPositionType valueOf(String str) {
            return (LinkmicPositionType) Enum.valueOf(LinkmicPositionType.class, str);
        }

        public LinkmicPositionType(String str, int i) {
        }
    }
}
