package X;

import com.bytedance.android.ec.sdk.log.ECLogService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D4A, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D4A {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str, Throwable th) {
        if (th != null) {
            ECLogService.INSTANCE.tag("EcomPdp").e(str, th);
        }
    }

    public static void LIZIZ(Object message, String str, int i) {
        if ((i & 2) != 0) {
            str = null;
        }
        Intrinsics.checkNotNullParameter(message, "message");
        C2214481Bf1.LIZ.getClass();
        C2214471Bf0 c2214471Bf0LIZ = C2214481Bf1.LIZ("EcomPdp");
        C2214451Bey c2214451Bey = new C2214451Bey();
        c2214451Bey.LIZ = str;
        c2214451Bey.LIZIZ = null;
        c2214451Bey.LIZJ = message;
        c2214471Bf0LIZ.LJ(4, c2214451Bey.LIZ());
    }
}
