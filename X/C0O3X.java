package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Npth;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O3X, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O3X {
    public static final Map<String, String> LIZ = new LinkedHashMap();
    public static int LIZIZ = -1;

    public static void LIZJ(int i) {
        try {
            LIZIZ = i;
            LIZ(i);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.pl.liv199", "ureccod", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static void LIZ(int i) {
        try {
            if (i == LIZIZ) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Iterator it = ((LinkedHashMap) LIZ).keySet().iterator();
                while (it.hasNext()) {
                    linkedHashMap.put((String) it.next(), "null");
                }
                Npth.addTags(linkedHashMap);
                ((LinkedHashMap) LIZ).clear();
                Result.m1866constructorimpl(Unit.INSTANCE);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.pl.liv199", "cletag1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZIZ(int i, Map outerMap) {
        Intrinsics.checkNotNullParameter(outerMap, "outerMap");
        try {
            if (i == LIZIZ) {
                for (Map.Entry entry : outerMap.entrySet()) {
                    LIZ.put(entry.getKey(), entry.getValue());
                }
                Npth.addTags(outerMap);
                Result.m1866constructorimpl(Unit.INSTANCE);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.pl.liv199", "rec", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
