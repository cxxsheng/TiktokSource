package X;

import android.app.ActivityManager;
import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SAL, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SAL {
    public static final long LIZ(Context c) {
        Intrinsics.checkNotNullParameter(c, "c");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        Object systemService = c.getSystemService("activity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        ((ActivityManager) systemService).getMemoryInfo(memoryInfo);
        return memoryInfo.totalMem;
    }
}
