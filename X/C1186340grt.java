package X;

import com.lynx.tasm.base.TraceEvent;
import com.ss.android.ugc.aweme.search.utils.DynamicTool;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0grt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1186340grt {
    public static final void LIZJ(String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        if (DynamicTool.LIZIZ()) {
            TraceEvent.beginSection(label);
        }
    }

    public static final void LIZLLL(String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        if (DynamicTool.LIZIZ()) {
            TraceEvent.endSection(label);
        }
    }

    public static final void LIZIZ(String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        if (DynamicTool.LIZIZ()) {
            TraceEvent.instant(1L, label);
        }
    }

    public static final void LIZ(long j, String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        if (DynamicTool.LIZIZ()) {
            long j2 = 1000000;
            TraceEvent.instant(1L, label, ((j * j2) - ((System.currentTimeMillis() * j2) - System.nanoTime())) / 1000);
        }
    }
}
