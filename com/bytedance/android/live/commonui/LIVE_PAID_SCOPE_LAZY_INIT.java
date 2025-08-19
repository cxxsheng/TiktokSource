package com.bytedance.android.live.commonui;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes34.dex */
public final class LIVE_PAID_SCOPE_LAZY_INIT extends SettingKey<Boolean> {
    public static final LIVE_PAID_SCOPE_LAZY_INIT INSTANCE = new LIVE_PAID_SCOPE_LAZY_INIT();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_PAID_SCOPE_LAZY_INIT() {
        Boolean bool = Boolean.TRUE;
        super("live_paid_scope_lazy_init", "付费Scope服务按需加载", bool, bool);
    }
}
