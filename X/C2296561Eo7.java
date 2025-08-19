package X;

import app.visly.stretch.Stretch;
import com.GlobalProxyLancet;

/* renamed from: X.1Eo7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2296561Eo7 {
    public static void LIZ() {
        if (!Stretch.didInit && !Stretch.initing && !Stretch.didInit) {
            synchronized (Stretch.class) {
                if (!Stretch.didInit && !Stretch.initing) {
                    Stretch.initing = true;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("stretch");
                    Stretch.Companion.getClass();
                    Stretch.ptr = Stretch.nInit();
                    Stretch.didInit = true;
                    Stretch.initing = false;
                }
            }
        }
    }
}
