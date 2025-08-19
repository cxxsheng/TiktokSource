package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.uikit.base.LiveFlavorUtils;

/* loaded from: classes8.dex */
public final class LIVE_LINKMIC_DISTRIBUTION_ENABLE extends SSettingKey<Boolean> {
    public static final LIVE_LINKMIC_DISTRIBUTION_ENABLE INSTANCE = new LIVE_LINKMIC_DISTRIBUTION_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_LINKMIC_DISTRIBUTION_ENABLE() {
        boolean z;
        if (!LiveFlavorUtils.isDouyin && !LiveFlavorUtils.isDylite) {
            z = false;
        } else {
            z = true;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        Boolean bool = Boolean.TRUE;
        super("live_linkmic_weak_distribution_enabled", "有/无用户连线分发的状态实验开关", (Boolean) OtherwiseKt.otherwise(ThenKt.then(boolValueOf, bool), Boolean.FALSE), bool, true);
    }
}
