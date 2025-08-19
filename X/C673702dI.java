package X;

import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.compliance.protection.eldermode.lego.LaunchCountLegoTask;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.02dI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C673702dI {
    public static int LIZ() {
        AtomicBoolean atomicBoolean = LaunchCountLegoTask.a;
        if (atomicBoolean.get()) {
            C1317600kHb.LJJJJIZL.getClass();
            return C1317600kHb.LJJJJJ.getInt("key_cold_boot_count", 0);
        }
        synchronized (atomicBoolean) {
            if (!atomicBoolean.get()) {
                C1317600kHb.LJJJJIZL.getClass();
                Keva keva = C1317600kHb.LJJJJJ;
                keva.storeInt("key_cold_boot_count", keva.getInt("key_cold_boot_count", 0) + 1);
                atomicBoolean.set(true);
            }
        }
        C1317600kHb.LJJJJIZL.getClass();
        return C1317600kHb.LJJJJJ.getInt("key_cold_boot_count", 0);
    }
}
