package X;

import android.content.Context;
import com.bytedance.apm.perf.entity.MemoryInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0grT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1186080grT {
    public static final /* synthetic */ int LIZ = 0;

    public static C1185580gqf LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        MemoryInfo memoryInfo = new MemoryInfo();
        long j = Runtime.getRuntime().totalMemory();
        long jFreeMemory = Runtime.getRuntime().freeMemory();
        memoryInfo.javaTotalMemory = j;
        memoryInfo.javaFreeMemory = jFreeMemory;
        memoryInfo.javaUsedMemory = j - jFreeMemory;
        return new C1185580gqf(memoryInfo);
    }
}
