package com.bytedance.android.live.profile.monitor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class LifecycleType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LifecycleType[] $VALUES;
    public static final LifecycleType BindUserData;
    public static final LifecycleType InitView;
    public static final LifecycleType LoadSkin;
    public static final LifecycleType OnComponentDestroy;
    public static final LifecycleType OnComponentShow;
    public final String description;
    public final String key;

    public static EnumEntries<LifecycleType> getEntries() {
        return $ENTRIES;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getKey() {
        return this.key;
    }

    public static LifecycleType[] values() {
        return (LifecycleType[]) $VALUES.clone();
    }

    static {
        LifecycleType lifecycleType = new LifecycleType("InitView", 0, "data_init_view_cost", "initView回调");
        InitView = lifecycleType;
        LifecycleType lifecycleType2 = new LifecycleType("BindUserData", 1, "data_bind_user_data_cost", "bindUserData回调");
        BindUserData = lifecycleType2;
        LifecycleType lifecycleType3 = new LifecycleType("OnComponentShow", 2, "data_on_component_show_cost", "onComponentShow回调");
        OnComponentShow = lifecycleType3;
        LifecycleType lifecycleType4 = new LifecycleType("LoadSkin", 3, "data_load_skin_cost", "loadSkin回调");
        LoadSkin = lifecycleType4;
        LifecycleType lifecycleType5 = new LifecycleType("OnComponentDestroy", 4, "data_on_component_destroy_cost", "onComponentDestroy回调");
        OnComponentDestroy = lifecycleType5;
        LifecycleType[] lifecycleTypeArr = {lifecycleType, lifecycleType2, lifecycleType3, lifecycleType4, lifecycleType5};
        $VALUES = lifecycleTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(lifecycleTypeArr);
    }

    public static LifecycleType valueOf(String str) {
        return (LifecycleType) Enum.valueOf(LifecycleType.class, str);
    }

    public LifecycleType(String str, int i, String str2, String str3) {
        this.key = str2;
        this.description = str3;
    }
}
