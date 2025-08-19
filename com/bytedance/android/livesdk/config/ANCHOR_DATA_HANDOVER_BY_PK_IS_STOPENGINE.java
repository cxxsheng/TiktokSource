package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class ANCHOR_DATA_HANDOVER_BY_PK_IS_STOPENGINE extends SSettingKey<Boolean> {
    public static final ANCHOR_DATA_HANDOVER_BY_PK_IS_STOPENGINE INSTANCE = new ANCHOR_DATA_HANDOVER_BY_PK_IS_STOPENGINE();

    /* JADX WARN: Illegal instructions before constructor call */
    public ANCHOR_DATA_HANDOVER_BY_PK_IS_STOPENGINE() {
        Boolean bool = Boolean.TRUE;
        super("anchor_data_handover_by_pk_is_stopengine", "PK结束后的数据交接与否与PK是否stopEngine保持一致", bool, bool);
    }
}
