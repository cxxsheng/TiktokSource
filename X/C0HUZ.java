package X;

import com.bytedance.android.ec.core.event.eventdumper.model.DumpedEvent;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HUZ, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HUZ {
    public final LinkedList<DumpedEvent> LIZ = new LinkedList<>();

    static {
        new Object() { // from class: X.0CQ6
        };
    }

    public final void LIZ(DumpedEvent dumpedEvent) {
        Intrinsics.checkNotNullParameter(dumpedEvent, "dumpedEvent");
        if (this.LIZ.size() >= 200) {
            this.LIZ.remove(0);
        }
        this.LIZ.add(dumpedEvent);
    }
}
