package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.event.AppEvent;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Klw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C531370Klw {
    public static final /* synthetic */ int LIZ = 0;

    public static AppEvent LIZ(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        try {
            AppEvent.Companion.getClass();
            for (AppEvent appEvent : AppEvent.values()) {
                if (Intrinsics.areEqual(name, appEvent.getEventName())) {
                    return appEvent;
                }
            }
        } catch (IllegalArgumentException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.xb.ev.eve15", "getEvent", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
        }
        return null;
    }
}
