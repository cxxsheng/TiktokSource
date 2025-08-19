package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_LINK_JSON_OPERATION_TRANS_TO_IO extends SSettingKey<Boolean> {
    public static final LIVE_LINK_JSON_OPERATION_TRANS_TO_IO INSTANCE = new LIVE_LINK_JSON_OPERATION_TRANS_TO_IO();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_LINK_JSON_OPERATION_TRANS_TO_IO() {
        Boolean bool = Boolean.FALSE;
        super("live_link_json_operation_trans_to_io", "直播连线json操作放到io线程优化", bool, bool);
    }
}
