package X;

import com.bytedance.bpea.basics.CertContext;
import com.bytedance.bpea.core.event.EventLevel;
import java.util.LinkedHashMap;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0iN8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1244150iN8 {
    @JvmStatic
    public static final void LIZ(C1243880iMh c1243880iMh, Throwable th, CertContext certContext) {
        EventLevel eventLevel;
        if (!c1243880iMh.LJFF) {
            return;
        }
        C1244290iNM c1244290iNM = new C1244290iNM();
        c1244290iNM.LIZJ = c1243880iMh.LIZ;
        c1244290iNM.LIZLLL = c1243880iMh.LIZIZ;
        c1244290iNM.LJI = th;
        c1244290iNM.LIZ = certContext;
        if (c1243880iMh.LIZJ) {
            eventLevel = EventLevel.ERROR;
        } else {
            eventLevel = EventLevel.WARN;
        }
        c1244290iNM.LJFF = eventLevel;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("ruler_cost", Long.valueOf(c1243880iMh.LIZLLL));
        linkedHashMap.put("bpea_ruler_input", c1243880iMh.LJ);
        c1244290iNM.LJII = linkedHashMap;
        C1244330iNQ.LIZIZ(c1244290iNM);
    }

    @JvmStatic
    public static final void LIZIZ(C1243880iMh c1243880iMh, Throwable th, String str, String str2, int i) {
        EventLevel eventLevel;
        EventLevel eventLevel2;
        C1244290iNM c1244290iNM = new C1244290iNM();
        c1244290iNM.LIZJ = c1243880iMh.LIZ;
        c1244290iNM.LIZLLL = c1243880iMh.LIZIZ;
        c1244290iNM.LJI = th;
        boolean z = c1243880iMh.LIZJ;
        if (z) {
            eventLevel = EventLevel.ERROR;
        } else {
            eventLevel = EventLevel.WARN;
        }
        c1244290iNM.LJFF = eventLevel;
        if (z) {
            eventLevel2 = EventLevel.ERROR;
        } else if (c1243880iMh.LJFF) {
            eventLevel2 = EventLevel.WARN;
        } else {
            eventLevel2 = EventLevel.INFO;
        }
        c1244290iNM.LJFF = eventLevel2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("cover", str);
        linkedHashMap.put("cert", str2);
        linkedHashMap.put("apiId", Integer.valueOf(i));
        linkedHashMap.put("intercept_result", Boolean.valueOf(c1243880iMh.LIZJ));
        linkedHashMap.put("start_time", Long.valueOf(System.currentTimeMillis()));
        c1244290iNM.LJII = linkedHashMap;
        C1244230iNG.LIZ(c1244290iNM);
    }
}
