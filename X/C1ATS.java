package X;

import android.content.Context;
import android.os.Vibrator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ATS, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1ATS {
    public final Vibrator LIZ;

    public C1ATS(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("vibrator");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.Vibrator");
        this.LIZ = (Vibrator) systemService;
    }
}
