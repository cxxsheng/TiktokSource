package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ruler.model.RuleModel;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.02kS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C718102kS {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(C718202kT c718202kT, C722102l6 c722102l6) {
        String asString;
        JsonObject asJsonObject;
        JsonElement jsonElement;
        Iterator<C722402l9> it = c722102l6.LJIIIZ.iterator();
        while (it.hasNext()) {
            JsonElement jsonElement2 = it.next().LJ;
            if (jsonElement2 != null && (asJsonObject = jsonElement2.getAsJsonObject()) != null && (jsonElement = asJsonObject.get("action")) != null) {
                asString = jsonElement.getAsString();
            } else {
                asString = null;
            }
            if (CollectionsKt___CollectionsKt.contains(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"fuse", "block", "rm"}), asString)) {
                return;
            }
        }
        String str = c718202kT.LIZLLL;
        if (str != null) {
            long jNanoTime = System.nanoTime();
            List listLIZ = C718902ka.LIZ(str);
            if (listLIZ == null) {
                listLIZ = new ArrayList();
            }
            listLIZ.add(Long.valueOf(jNanoTime));
            ((ConcurrentHashMap) C718902ka.LIZ).put(str, listLIZ);
            InterfaceC724002lP interfaceC724002lP = C718902ka.LIZIZ;
            if (interfaceC724002lP != null) {
                interfaceC724002lP.putString(str, CollectionsKt___CollectionsKt.joinToString$default(listLIZ, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
            }
        }
    }

    public static C722102l6 LIZ(Collection collection, boolean z, Map map, Map map2) {
        Object objCreateFailure;
        C027W c027wLIZ;
        InterfaceC715702k4 interfaceC715702k4;
        if (!C721202kx.LJI()) {
            return new C722102l6(203, "RulerSDK's initialization did not complete", null, null, null, null, null, null, 1020);
        }
        C722102l6 c722102l6 = new C722102l6(0, null, null, null, null, null, null, null, 1022);
        HashMap<String, Object> map3 = null;
        long j = 0;
        try {
            C5781027c c5781027c = new C5781027c(new C02AP(), map, map2);
            if (!C721202kx.LJ || (interfaceC715702k4 = C721202kx.LJI) == null || (c027wLIZ = interfaceC715702k4.LIZ()) == null) {
                c027wLIZ = c5781027c;
            }
            C718302kU c718302kU = new C718302kU(c027wLIZ);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : collection) {
                C718202kT c718202kTLIZ = C718302kU.LIZ(c718302kU.LIZ, C721202kx.LIZIZ(), (RuleModel) obj);
                if (c718202kTLIZ.LIZIZ) {
                    c722102l6.LJIIIZ.add(c718202kTLIZ.LIZ);
                }
                if (c718202kTLIZ.LIZJ) {
                    arrayList.add(c718202kTLIZ);
                }
                if (c718202kTLIZ.LIZIZ && z) {
                    break;
                }
                arrayList2.add(obj);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                LIZIZ((C718202kT) it.next(), c722102l6);
            }
            j = c5781027c.LIZ / 1000;
            C027W c027w = c5781027c.LIZJ;
            if (c027w instanceof C02AP) {
                map3 = ((C02AP) c027w).LIZ;
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.rul3.exe.RuleExecutor", "executeRules", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            c722102l6 = new C722102l6(202, "Unexpected error happened", null, null, null, thM1869exceptionOrNullimpl, null, null, 956);
        }
        c722102l6.LJI.LIZ = j;
        c722102l6.LJII = map3;
        return c722102l6;
    }
}
