package com.bytedance.android.live.commonui;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes34.dex */
public final class UNABLE_NAME_EQUALS extends SettingKey<Boolean> {
    public static final UNABLE_NAME_EQUALS INSTANCE = new UNABLE_NAME_EQUALS();

    /* JADX WARN: Illegal instructions before constructor call */
    public UNABLE_NAME_EQUALS() {
        Boolean bool = Boolean.TRUE;
        super("unable_name_equals", "button比较时去除name比较", bool, bool);
    }
}
