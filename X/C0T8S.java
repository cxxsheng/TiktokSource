package X;

import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0T8S, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0T8S {
    @JvmStatic
    public static final void LIZ(boolean z) {
        TerminalMonitor.monitorStatusRate("aweme_reflow_keva_success_rate", z ? 1 : 0, EventJsonBuilder.newBuilder().build());
    }
}
