package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.salamander.bridge.common.Json;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aih, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C950000aih {
    public static void LIZ(C949990aig params) {
        DefaultXReadableMapImpl defaultXReadableMapImpl;
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(params, "params");
        try {
            Map<String, Object> map = params.LIZJ;
            if (map != null) {
                defaultXReadableMapImpl = new DefaultXReadableMapImpl(Json.LIZ.LIZ(MapsKt__MapsKt.toMap(map)));
            } else {
                defaultXReadableMapImpl = null;
            }
            Event event = new Event(params.LIZ, (long) params.LIZIZ, defaultXReadableMapImpl);
            Boolean bool = params.LIZLLL;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = false;
            }
            event.setBroadcast(zBooleanValue);
            EventCenter.enqueueEvent(event);
            new C949850aiS("Success");
        } catch (Error e) {
            CatcherTrace.reportThrowable(e, "c.b.sal1.br.PublishEventImplKt", "publishEventImpl", "java/lang/Error", ProfileManager.VERSION);
            String message = e.getMessage();
            if (message == null) {
                message = "Fail";
            }
            new C949850aiS(message);
        }
    }
}
