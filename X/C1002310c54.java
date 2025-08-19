package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.poi.toolkit.mob.event.ETkitException;
import com.bytedance.ies.ugc.aweme.poi.toolkit.mob.event.EventType;
import com.bytedance.ies.ugc.aweme.poi.toolkit.mob.event.Params;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0c54, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1002310c54 {
    public static EventMapBuilder LIZ(EventMapBuilder eventMapBuilder, EventType eventType) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        eventMapBuilder.appendParam("life_event_type", String.valueOf(eventType.getType()));
        return eventMapBuilder;
    }

    public static void LIZJ(String eventName, Map map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(map, "map");
        if (C017I.LIZ == 1) {
            LIZIZ(eventName, new C1002340c57(MapsKt__MapsKt.toMutableMap(map)), null, null);
        } else {
            TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, (Map<String, String>) map, "com.bytedance.ies.ugc.aweme.poi.toolkit.mob.event.ETKit", "com.bytedance.ies.ugc.aweme.poi.toolkit.mob.event.ETKit$Companion", "sendEvent", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
        }
    }

    public static void LIZLLL(String eventName, JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        if (C017I.LIZ == 1) {
            LIZIZ(eventName, new C1002330c56(jsonObject), null, null);
        } else {
            TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, jsonObject, "com.bytedance.ies.ugc.aweme.poi.toolkit.mob.event.ETKit", "com.bytedance.ies.ugc.aweme.poi.toolkit.mob.event.ETKit$Companion", "sendEvent", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
        }
    }

    public static void LIZIZ(String str, Params params, Context context, List list) {
        Object objCreateFailure;
        C1002320c55 c1002320c55 = new C1002320c55(params, str);
        List<? extends InterfaceC1002360c59> list2 = C1002380c5B.LIZ;
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            arrayList.addAll(list);
        }
        arrayList.addAll(C1002380c5B.LIZ);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC1002360c59) it.next()).LIZ(context, c1002320c55);
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.p.too3.mob.ev.eve28", "pr", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                CrashlyticsWrapper.logException(new ETkitException(thM1869exceptionOrNullimpl));
            }
        }
    }
}
