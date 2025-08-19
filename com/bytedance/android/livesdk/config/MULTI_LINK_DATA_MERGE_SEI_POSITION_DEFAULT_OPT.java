package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class MULTI_LINK_DATA_MERGE_SEI_POSITION_DEFAULT_OPT extends SSettingKey<Boolean> {
    public static final MULTI_LINK_DATA_MERGE_SEI_POSITION_DEFAULT_OPT INSTANCE = new MULTI_LINK_DATA_MERGE_SEI_POSITION_DEFAULT_OPT();

    /* JADX WARN: Illegal instructions before constructor call */
    public MULTI_LINK_DATA_MERGE_SEI_POSITION_DEFAULT_OPT() {
        Boolean bool = Boolean.TRUE;
        super("multi_link_data_merge_sei_position_default_opt", "是否启用WindowListHelper seiPosition默认值优化（使用server userPosition兜底）", bool, bool);
    }
}
