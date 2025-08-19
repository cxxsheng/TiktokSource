package X;

import com.GlobalProxyLancet;

/* renamed from: X.0jcU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1292110jcU {
    public static final int LIZ;
    public static final boolean LIZIZ;

    static {
        int iIntValue;
        boolean z = false;
        try {
            iIntValue = ((Integer) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.Build$VERSION").getField("SDK_INT").get(null)).intValue();
        } catch (Exception unused) {
            iIntValue = 0;
        }
        LIZ = iIntValue;
        if (iIntValue != 0) {
            z = true;
        }
        LIZIZ = z;
    }
}
