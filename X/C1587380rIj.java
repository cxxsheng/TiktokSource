package X;

import com.bytedance.android.livesdk.interactivity.api.monitor.InteractivityMonitor;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.TextMessageTracer;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rIj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1587380rIj {
    public static final C1587380rIj LIZ = new C1587380rIj();
    public static final int LIZIZ = C1621630sBy.LIZJ(100.0f);

    public final void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        TextMessageTracer textMessageTracer = TextMessageTracer.LIZ;
        TextMessageTracer.LJJIFFI(msg);
    }

    public final void LIZJ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        TextMessageTracer textMessageTracer = TextMessageTracer.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("on info ");
        sb.append(msg);
        TextMessageTracer.LJJIFFI(StringBuilderCache.release(sb));
    }

    public final void LIZIZ(C1593310rSI heightInfo, Room room, String source) {
        Intrinsics.checkNotNullParameter(heightInfo, "heightInfo");
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(source, "source");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("on height change error!! , too low !!!, height is ");
        sb.append(heightInfo.LIZ);
        LIZ(StringBuilderCache.release(sb));
        InteractivityMonitor.LIZIZ(InteractivityMonitor.Event.PublicScreenHeightError, room, 2, source, 16);
    }
}
