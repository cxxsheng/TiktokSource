package X;

import com.lynx.tasm.EventEmitter;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.event.LynxDetailEvent;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O5b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C617840O5b {
    public final LynxBaseUI LIZ;
    public final Set<String> LIZIZ;

    public C617840O5b(LynxBaseUI lynxUI, Set<String> eventFilter) {
        Intrinsics.checkNotNullParameter(lynxUI, "lynxUI");
        Intrinsics.checkNotNullParameter(eventFilter, "eventFilter");
        this.LIZ = lynxUI;
        this.LIZIZ = eventFilter;
    }

    public final void onEvent(String event, Map<String, ? extends Object> data, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(data, "data");
        if (this.LIZIZ.contains(event)) {
            EventEmitter eventEmitter = this.LIZ.getLynxContext().getEventEmitter();
            LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(this.LIZ.getSign(), event);
            for (Map.Entry<String, ? extends Object> entry : data.entrySet()) {
                lynxDetailEvent.addDetail(entry.getKey(), entry.getValue());
            }
            eventEmitter.sendCustomEvent(lynxDetailEvent);
            if (function0 != null) {
                function0.invoke();
            }
        }
    }
}
