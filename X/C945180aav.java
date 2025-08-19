package X;

import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aav, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C945180aav {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(LiveMode liveMode, String clickFrom) {
        Intrinsics.checkNotNullParameter(clickFrom, "clickFrom");
        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_CLICK_REPLACE_COVER, null, liveMode, null);
        c944660aa5LIZJ.LJIILIIL(0);
        c944660aa5LIZJ.LJIIIIZZ(clickFrom, "click_from");
        c944660aa5LIZJ.LIZ().LIZ();
    }
}
