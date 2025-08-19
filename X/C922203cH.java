package X;

import com.GlobalProxyLancet;

/* renamed from: X.03cH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C922203cH {
    public static final int LIZ(Number number) {
        float f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density;
        if (f == 0.0f) {
            return 0;
        }
        return (int) (number.floatValue() / f);
    }
}
