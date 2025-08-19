package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.ReadableMapImpl;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0pGc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1509190pGc {
    public static void LIZ(String eventName, Object obj) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (obj != null) {
            try {
                ReadableMapImpl readableMapImpl = null;
                Map map = null;
                if (obj instanceof Map) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (obj instanceof Map) {
                        map = (Map) obj;
                    }
                    EventCenter.enqueueEvent(new Event(eventName, jCurrentTimeMillis, C616710O0s.LIZ(map)));
                } else if (obj instanceof String) {
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    JSONObject jSONObjectLIZJ = C2339251Gam.LIZJ((String) obj);
                    if (jSONObjectLIZJ != null) {
                        readableMapImpl = new ReadableMapImpl(jSONObjectLIZJ);
                    }
                    EventCenter.enqueueEvent(new Event(eventName, jCurrentTimeMillis2, readableMapImpl));
                } else if (obj instanceof JSONObject) {
                    EventCenter.enqueueEvent(new Event(eventName, System.currentTimeMillis(), new ReadableMapImpl((JSONObject) obj)));
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.mar.sd.im.act6.act58", "pube", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return;
            }
        }
        Result.m1866constructorimpl(Unit.INSTANCE);
    }
}
