package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.biz.mob.ETkitException;
import com.bytedance.locallife.biz.mob.EventType;
import com.bytedance.qss.common.catcher.CatcherTrace;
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

/* renamed from: X.0cPz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1015280cPz {
    public static void LIZ(C1909230zfq c1909230zfq, EventType eventType) {
        Intrinsics.checkNotNullParameter(c1909230zfq, "<this>");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        String strValueOf = String.valueOf(eventType.getType());
        c1909230zfq.getClass();
        c1909230zfq.LJ("life_event_type", strValueOf);
    }

    public static void LIZJ(String eventName, Map map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(map, "map");
        LIZIZ(eventName, new C1015300cQ1(MapsKt__MapsKt.toMutableMap(map)), null, null);
    }

    public static void LIZLLL(String eventName, JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        LIZIZ(eventName, new C1015290cQ0(jsonObject), null, null);
    }

    public static void LIZIZ(String str, AbstractC1015100cPh abstractC1015100cPh, Context context, List list) {
        Object objCreateFailure;
        C1014730cP6 c1014730cP6 = new C1014730cP6(abstractC1015100cPh, str);
        List<? extends InterfaceC1015310cQ2> list2 = C1014880cPL.LIZ;
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            arrayList.addAll(list);
        }
        arrayList.addAll(C1014880cPL.LIZ);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC1015310cQ2) it.next()).LIZ(context, c1014730cP6);
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.biz.mob.eve28", "pr", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                ETkitException eTkitException = new ETkitException(thM1869exceptionOrNullimpl);
                HostServiceUtilsKt.LJIIZILJ().LJIIIZ();
                HostServiceUtilsKt.LIZ().LIZIZ(eTkitException);
            }
        }
    }
}
