package X;

import android.os.Vibrator;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0p2Y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1500470p2Y {
    public static Vibrator LIZ;

    public static void LIZ() {
        if (LIZ == null) {
            Object systemService = HostServiceUtilsKt.LJJII().getApplicationContext().getSystemService("vibrator");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.Vibrator");
            LIZ = (Vibrator) systemService;
        }
        Vibrator vibrator = LIZ;
        if (vibrator == null) {
            return;
        }
        vibrator.vibrate(20L);
    }
}
