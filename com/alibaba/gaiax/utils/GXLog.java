package com.alibaba.gaiax.utils;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class GXLog {
    public static final GXLog INSTANCE = new GXLog();

    public final boolean isLog() {
        return GXPropUtils.INSTANCE.isLog();
    }

    public final void e(String str) {
        if (str == null) {
            str = "";
        }
        longE("[GaiaX]", str);
    }

    public final void e(String str, String str2) {
        if (str == null) {
            str = "[GaiaX]";
        }
        if (str2 == null) {
            str2 = "";
        }
        longE(str, str2);
    }

    private final void longE(String str, String str2) {
        int length = str2.length() / 1000;
        if (length >= 0) {
            int i = 0;
            while (true) {
                int i2 = i * 1000;
                int i3 = i + 1;
                int length2 = i3 * 1000;
                if (length2 > str2.length()) {
                    length2 = str2.length();
                }
                Intrinsics.checkNotNullExpressionValue(str2.substring(i2, length2), "(this as java.lang.Strin…ing(startIndex, endIndex)");
                if (i != length) {
                    i = i3;
                } else {
                    return;
                }
            }
        }
    }
}
