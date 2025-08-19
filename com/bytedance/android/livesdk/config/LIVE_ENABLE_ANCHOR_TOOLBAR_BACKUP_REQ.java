package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes25.dex */
public final class LIVE_ENABLE_ANCHOR_TOOLBAR_BACKUP_REQ extends SettingKey<Boolean> {
    public static final LIVE_ENABLE_ANCHOR_TOOLBAR_BACKUP_REQ INSTANCE = new LIVE_ENABLE_ANCHOR_TOOLBAR_BACKUP_REQ();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_ENABLE_ANCHOR_TOOLBAR_BACKUP_REQ() {
        Boolean bool = Boolean.TRUE;
        super("live_enable_anchor_toolbar_backup_req", "主播侧toolbar兜底逻辑", bool, bool);
    }
}
