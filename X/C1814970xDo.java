package X;

import android.os.Vibrator;
import com.bytedance.android.xferrari.context.XQContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xDo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1814970xDo {
    public static final Vibrator LIZ;

    static {
        Object systemService = XQContext.INSTANCE.getContextSecurity().getSystemService("vibrator");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.Vibrator");
        LIZ = (Vibrator) systemService;
    }
}
