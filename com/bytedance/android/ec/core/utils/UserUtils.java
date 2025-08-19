package com.bytedance.android.ec.core.utils;

import com.bytedance.android.ec.sdk.helper.ECUserService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class UserUtils {
    public static final UserUtils INSTANCE = new UserUtils();

    public final boolean isSelf(String str) {
        if (str != null) {
            return Intrinsics.areEqual(ECUserService.INSTANCE.getCurrentSecUserId(), str);
        }
        return false;
    }
}
