package com.bytedance.android.live.liveinteract.component.api.multilink.dynamiclink;

import X.C0PCI;
import X.C0PCL;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class MultiLinkHybMediaGetAction implements C0PCI {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MultiLinkHybMediaGetAction[] $VALUES;
    public static final C0PCL Companion;
    public static final MultiLinkHybMediaGetAction GetIsRtcEngineOn;
    public static final MultiLinkHybMediaGetAction GetIsSingleViewMode;
    public static final MultiLinkHybMediaGetAction GetLiveCoreInfo;
    public static final MultiLinkHybMediaGetAction GetRTCLocalMediaStatus;
    public static final MultiLinkHybMediaGetAction GetRtcExtInfo;
    public static final MultiLinkHybMediaGetAction GetRtcStreamMixType;
    public final String actionType;

    public static EnumEntries<MultiLinkHybMediaGetAction> getEntries() {
        return $ENTRIES;
    }

    public final String getActionType() {
        return this.actionType;
    }

    public static MultiLinkHybMediaGetAction[] values() {
        return (MultiLinkHybMediaGetAction[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [X.0PCL] */
    static {
        MultiLinkHybMediaGetAction multiLinkHybMediaGetAction = new MultiLinkHybMediaGetAction("GetLiveCoreInfo", 0, "get_live_core_info");
        GetLiveCoreInfo = multiLinkHybMediaGetAction;
        MultiLinkHybMediaGetAction multiLinkHybMediaGetAction2 = new MultiLinkHybMediaGetAction("GetRtcExtInfo", 1, "get_rtc_ext_info");
        GetRtcExtInfo = multiLinkHybMediaGetAction2;
        MultiLinkHybMediaGetAction multiLinkHybMediaGetAction3 = new MultiLinkHybMediaGetAction("GetRTCLocalMediaStatus", 2, "get_local_media_status");
        GetRTCLocalMediaStatus = multiLinkHybMediaGetAction3;
        MultiLinkHybMediaGetAction multiLinkHybMediaGetAction4 = new MultiLinkHybMediaGetAction("GetIsRtcEngineOn", 3, "rtc_is_rtc_engine_on");
        GetIsRtcEngineOn = multiLinkHybMediaGetAction4;
        MultiLinkHybMediaGetAction multiLinkHybMediaGetAction5 = new MultiLinkHybMediaGetAction("GetIsSingleViewMode", 4, "rtc_is_single_view_mode");
        GetIsSingleViewMode = multiLinkHybMediaGetAction5;
        MultiLinkHybMediaGetAction multiLinkHybMediaGetAction6 = new MultiLinkHybMediaGetAction("GetRtcStreamMixType", 5, "get_rtc_stream_mix_type");
        GetRtcStreamMixType = multiLinkHybMediaGetAction6;
        MultiLinkHybMediaGetAction[] multiLinkHybMediaGetActionArr = {multiLinkHybMediaGetAction, multiLinkHybMediaGetAction2, multiLinkHybMediaGetAction3, multiLinkHybMediaGetAction4, multiLinkHybMediaGetAction5, multiLinkHybMediaGetAction6};
        $VALUES = multiLinkHybMediaGetActionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(multiLinkHybMediaGetActionArr);
        Companion = new Object() { // from class: X.0PCL
        };
    }

    public static MultiLinkHybMediaGetAction valueOf(String str) {
        return (MultiLinkHybMediaGetAction) Enum.valueOf(MultiLinkHybMediaGetAction.class, str);
    }

    public MultiLinkHybMediaGetAction(String str, int i, String str2) {
        this.actionType = str2;
    }
}
