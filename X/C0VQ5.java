package X;

import com.ss.android.ugc.aweme.base.TerminalMonitor;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VQ5, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VQ5 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(int i, int i2, String scene, String str) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        TerminalMonitor.monitorStatusRate("monitor_logout", i, C801640VPz.LIZ(Integer.valueOf(i2), str, scene));
    }
}
