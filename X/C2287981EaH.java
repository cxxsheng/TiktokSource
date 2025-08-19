package X;

import com.lynx.tasm.behavior.event.EventTarget;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.event.EventsListener;
import com.lynx.tasm.event.LynxCustomEvent;
import java.util.Map;

/* renamed from: X.1EaH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2287981EaH {
    public static final void LIZ(EventTarget eventTarget) {
        LynxBaseUI lynxBaseUI;
        Map<String, EventsListener> events;
        if (eventTarget == null) {
            return;
        }
        if ((eventTarget instanceof LynxBaseUI) && (events = (lynxBaseUI = (LynxBaseUI) eventTarget).getEvents()) != null && events.containsKey("stickTab")) {
            lynxBaseUI.getLynxContext().getEventEmitter().sendCustomEvent(new LynxCustomEvent(lynxBaseUI.getSign(), "stickTab"));
        }
        LIZ(eventTarget.parent());
    }
}
