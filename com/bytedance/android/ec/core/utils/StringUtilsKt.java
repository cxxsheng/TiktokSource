package com.bytedance.android.ec.core.utils;

import android.text.TextUtils;
import com.bytedance.common.utility.StringUtils;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes53.dex */
public final class StringUtilsKt {
    public static final String takeIfNotEmpty(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return str;
    }

    public static final boolean isNonNullOrEmpty(String str) {
        if (str != null && str.length() > 0) {
            return true;
        }
        return false;
    }

    public static final String takeIfNotBlank(String str) {
        if (str == null || StringsKt__StringsKt.isBlank(str)) {
            return null;
        }
        return str;
    }

    public static final boolean equal(String str, String s2) {
        Intrinsics.checkNotNullParameter(s2, "s2");
        if (!StringUtils.isEmpty(str) || !StringUtils.isEmpty(s2)) {
            if (str != null && Intrinsics.areEqual(str, s2)) {
                return true;
            }
            return false;
        }
        return true;
    }
}
