package com.alibaba.gaiax.utils;

import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class GXPropUtils {
    public static final GXPropUtils INSTANCE = new GXPropUtils();
    public static Boolean isLog;

    public final boolean isLog() {
        if (isLog == null) {
            isLog = Boolean.valueOf(Intrinsics.areEqual(ProfileManager.VERSION, GXSystemProp.INSTANCE.get("debug.com.alibaba.gaiax.log", "0")));
        }
        Boolean bool = isLog;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }
}
