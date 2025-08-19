package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VMb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C800620VMb {
    public static ScheduledExecutorService LIZ;

    public static boolean LIZ() {
        return Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper());
    }
}
