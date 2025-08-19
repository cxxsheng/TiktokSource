package X;

import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nhq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1449190nhq {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String closeType) {
        Intrinsics.checkNotNullParameter(closeType, "closeType");
        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_ANCHOR_ANNOUNCEMENT_HIGHLIGHT_AUDIENCE_CLOSE, null, null, null);
        c944660aa5LIZJ.LIZJ(closeType);
        c944660aa5LIZJ.LIZ().LIZ();
    }

    public static void LIZJ(int i) {
        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_ANCHOR_ANNOUNCEMENT_HIGHLIGHT_PUBLISH_STATUS, null, null, null);
        c944660aa5LIZJ.LJIILIIL(i);
        c944660aa5LIZJ.LIZ().LIZ();
    }

    public static void LJ(int i) {
        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_ANCHOR_ANNOUNCEMENT_HIGHLIGHT_UN_PUBLISH_STATUS, null, null, null);
        c944660aa5LIZJ.LJIILIIL(i);
        c944660aa5LIZJ.LIZ().LIZ();
    }

    public static void LIZLLL(String reason, boolean z) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_ANCHOR_ANNOUNCEMENT_HIGHLIGHT_SHOW, null, null, null);
        c944660aa5LIZJ.LIZJ(String.valueOf(z));
        c944660aa5LIZJ.LIZLLL(reason);
        c944660aa5LIZJ.LIZ().LIZ();
    }

    public static void LIZIZ(String reason, String conflictItems, boolean z) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(conflictItems, "conflictItems");
        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_ANCHOR_ANNOUNCEMENT_HIGHLIGHT_HIDE, null, null, null);
        c944660aa5LIZJ.LIZJ(String.valueOf(z));
        c944660aa5LIZJ.LIZLLL(reason);
        c944660aa5LIZJ.LJIIIIZZ(conflictItems, "conflict");
        c944660aa5LIZJ.LIZ().LIZ();
    }
}
