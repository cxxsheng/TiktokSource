package com.bytedance.android.live.profile.monitor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class TimeType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TimeType[] $VALUES;
    public static final TimeType AssemblePanelEnd;
    public static final TimeType AssemblePanelStart;
    public static final TimeType DialogOnActivityCreated;
    public static final TimeType DialogOnCreate;
    public static final TimeType DialogOnCreateDialog;
    public static final TimeType DialogOnDismiss;
    public static final TimeType DialogOnViewCreated;
    public static final TimeType EnterAnimEnd;
    public static final TimeType EnterAnimStart;
    public static final TimeType ExitAnimEnd;
    public static final TimeType ExitAnimStart;
    public static final TimeType FinalDataAvailable;
    public static final TimeType InflateViewEnd;
    public static final TimeType InflateViewStart;
    public static final TimeType OpenPreLoadPanel;
    public static final TimeType PrepareEnterAnim;
    public static final TimeType ReceiveOpenProfileEvent;
    public static final TimeType RequestEnd;
    public static final TimeType RequestStart;
    public final String description;
    public final String key;

    public static EnumEntries<TimeType> getEntries() {
        return $ENTRIES;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getKey() {
        return this.key;
    }

    public static TimeType[] values() {
        return (TimeType[]) $VALUES.clone();
    }

    static {
        TimeType timeType = new TimeType("ReceiveOpenProfileEvent", 0, "time_receive_open_profile_event", "接收到打开资料卡的事件");
        ReceiveOpenProfileEvent = timeType;
        TimeType timeType2 = new TimeType("RequestStart", 1, "time_request_start", "发起请求");
        RequestStart = timeType2;
        TimeType timeType3 = new TimeType("RequestEnd", 2, "time_request_end", "请求结束");
        RequestEnd = timeType3;
        TimeType timeType4 = new TimeType("DialogOnCreate", 3, "time_dialog_on_create", "面板onCreate回调");
        DialogOnCreate = timeType4;
        TimeType timeType5 = new TimeType("DialogOnActivityCreated", 4, "time_dialog_on_activity_created", "面板onActivityCreated");
        DialogOnActivityCreated = timeType5;
        TimeType timeType6 = new TimeType("DialogOnCreateDialog", 5, "time_dialog_on_create_dialog", "面板onCreateDialog");
        DialogOnCreateDialog = timeType6;
        TimeType timeType7 = new TimeType("DialogOnDismiss", 6, "time_dialog_on_dismiss", "面板onDismiss");
        DialogOnDismiss = timeType7;
        TimeType timeType8 = new TimeType("InflateViewStart", 7, "time_inflate_view_start", "开始解析资料卡布局");
        InflateViewStart = timeType8;
        TimeType timeType9 = new TimeType("InflateViewEnd", 8, "time_inflate_view_end", "解析资料卡布局完成");
        InflateViewEnd = timeType9;
        TimeType timeType10 = new TimeType("DialogOnViewCreated", 9, "time_dialog_on_view_created", "面板onViewCreated");
        DialogOnViewCreated = timeType10;
        TimeType timeType11 = new TimeType("AssemblePanelStart", 10, "time_assemble_panel_start", "开始组装面板");
        AssemblePanelStart = timeType11;
        TimeType timeType12 = new TimeType("AssemblePanelEnd", 11, "time_assemble_panel_end", "组装面板结束");
        AssemblePanelEnd = timeType12;
        TimeType timeType13 = new TimeType("PrepareEnterAnim", 12, "time_prepare_enter_anim", "准备入场动画");
        PrepareEnterAnim = timeType13;
        TimeType timeType14 = new TimeType("EnterAnimStart", 13, "time_enter_anim_start", "入场动画开始");
        EnterAnimStart = timeType14;
        TimeType timeType15 = new TimeType("EnterAnimEnd", 14, "time_enter_anim_end", "入场动画结束");
        EnterAnimEnd = timeType15;
        TimeType timeType16 = new TimeType("ExitAnimStart", 15, "time_exit_anim_start", "出场动画开始");
        ExitAnimStart = timeType16;
        TimeType timeType17 = new TimeType("ExitAnimEnd", 16, "time_exit_anim_end", "出场动画结束");
        ExitAnimEnd = timeType17;
        TimeType timeType18 = new TimeType("OpenPreLoadPanel", 17, "time_open_preload_panel", "打开预加载面板");
        OpenPreLoadPanel = timeType18;
        TimeType timeType19 = new TimeType("FinalDataAvailable", 18, "time_final_data_available", "最终数据可用");
        FinalDataAvailable = timeType19;
        TimeType[] timeTypeArr = {timeType, timeType2, timeType3, timeType4, timeType5, timeType6, timeType7, timeType8, timeType9, timeType10, timeType11, timeType12, timeType13, timeType14, timeType15, timeType16, timeType17, timeType18, timeType19};
        $VALUES = timeTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(timeTypeArr);
    }

    public static TimeType valueOf(String str) {
        return (TimeType) Enum.valueOf(TimeType.class, str);
    }

    public TimeType(String str, int i, String str2, String str3) {
        this.key = str2;
        this.description = str3;
    }
}
