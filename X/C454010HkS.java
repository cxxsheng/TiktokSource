package X;

import android.app.Activity;
import com.bytedance.keva.Keva;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HkS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C454010HkS {
    public static volatile Keva LIZIZ;
    public static final C454010HkS LIZ = new C454010HkS();
    public static final C454020HkT LIZJ = new InterfaceC454340Hkz() { // from class: X.0HkT
        @Override // X.InterfaceC454340Hkz
        public final void LJIILL(Activity enterActivity) {
            Intrinsics.checkNotNullParameter(enterActivity, "enterActivity");
            long jCurrentTimeMillis = System.currentTimeMillis();
            Keva keva = C454010HkS.LIZIZ;
            if (keva != null) {
                keva.storeLong("KEY_LAST_ENTER_FOREGROUND_TIMESTAMP", jCurrentTimeMillis);
            }
        }
    };

    public final void LIZ() {
        if (LIZIZ != null) {
            return;
        }
        synchronized (this) {
            if (LIZIZ != null) {
                return;
            }
            LIZIZ = Keva.getRepo("DeepOceanProcess_DailyEnterForegroundMonitor");
        }
    }
}
