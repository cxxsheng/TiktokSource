package X;

import com.bytedance.android.live.core.monitor.LiveTracingMonitorKt;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16yG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20990116yG {
    public static C17M0 LIZ(String event, LiveTracingMonitorKt.EventModule module, Map index, int i, String str, String str2, long j, int i2) {
        long j2 = j;
        String str3 = str;
        int i3 = i;
        if ((i2 & 8) != 0) {
            i3 = 0;
        }
        String str4 = "";
        if ((i2 & 16) != 0) {
            str3 = "";
        }
        if ((i2 & 32) == 0) {
            str4 = str2;
        }
        if ((i2 & 64) != 0) {
            j2 = 0;
        }
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(index, "index");
        return new C17M0(event, module, index, i3, str3, str4, j2);
    }
}
