package com.bytedance.android.livesdk.chatroom.model.interact;

import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IKTVComponentContent extends FlexModel<IKTVComponentContent> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    int getStatus();

    void setStatus(int i);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class SwitchStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SwitchStatus[] $VALUES;
        public static final SwitchStatus SWITCH_OFF;
        public static final SwitchStatus SWITCH_ON;
        public static final SwitchStatus SWITCH_UNSET;
        public final int value;

        public static EnumEntries<SwitchStatus> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static SwitchStatus[] values() {
            return (SwitchStatus[]) $VALUES.clone();
        }

        static {
            SwitchStatus switchStatus = new SwitchStatus("SWITCH_UNSET", 0, 0);
            SWITCH_UNSET = switchStatus;
            SwitchStatus switchStatus2 = new SwitchStatus("SWITCH_ON", 1, 1);
            SWITCH_ON = switchStatus2;
            SwitchStatus switchStatus3 = new SwitchStatus("SWITCH_OFF", 2, 2);
            SWITCH_OFF = switchStatus3;
            SwitchStatus[] switchStatusArr = {switchStatus, switchStatus2, switchStatus3};
            $VALUES = switchStatusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(switchStatusArr);
        }

        public static SwitchStatus valueOf(String str) {
            return (SwitchStatus) Enum.valueOf(SwitchStatus.class, str);
        }

        public SwitchStatus(String str, int i, int i2) {
            this.value = i2;
        }
    }
}
