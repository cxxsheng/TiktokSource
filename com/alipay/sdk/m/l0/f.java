package com.alipay.sdk.m.l0;

import com.GlobalProxyLancet;
import java.util.regex.Pattern;

/* loaded from: classes41.dex */
public class f {
    public static final Pattern a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("([\t\r\n])+");

    /* renamed from: a, reason: collision with other method in class */
    public static boolean m176a(String str) {
        if (str != null && str.length() > 0) {
            return false;
        }
        return true;
    }

    public static int a(String str) {
        if (str.length() <= 0) {
            return 0;
        }
        int i = 0;
        for (char c : str.toCharArray()) {
            i = (i * 31) + c;
        }
        return i;
    }
}
