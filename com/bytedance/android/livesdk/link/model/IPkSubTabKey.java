package com.bytedance.android.livesdk.link.model;

import X.C267910AVe;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IPkSubTabKey extends FlexModel<IPkSubTabKey> {
    public static final C267910AVe Companion = C267910AVe.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getActivityId();

    long getFlexActivityId();

    int getGroupRivalsType();

    int getInviteType();

    int getType();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class TabType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ TabType[] $VALUES;
        public static final TabType CommonPanel;
        public static final TabType FlexActivity;
        public static final TabType GroupRivals;
        public static final TabType Near;

        public static EnumEntries<TabType> getEntries() {
            return $ENTRIES;
        }

        public static TabType[] values() {
            return (TabType[]) $VALUES.clone();
        }

        static {
            TabType tabType = new TabType("GroupRivals", 0);
            GroupRivals = tabType;
            TabType tabType2 = new TabType("FlexActivity", 1);
            FlexActivity = tabType2;
            TabType tabType3 = new TabType("Near", 2);
            Near = tabType3;
            TabType tabType4 = new TabType("CommonPanel", 3);
            CommonPanel = tabType4;
            TabType[] tabTypeArr = {tabType, tabType2, tabType3, tabType4};
            $VALUES = tabTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(tabTypeArr);
        }

        public static TabType valueOf(String str) {
            return (TabType) Enum.valueOf(TabType.class, str);
        }

        public TabType(String str, int i) {
        }
    }
}
