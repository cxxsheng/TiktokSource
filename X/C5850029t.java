package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* renamed from: X.029t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5850029t {
    public static Map LIZ(JSONObject jSONObject) {
        Object objCreateFailure;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "timingInfo.keys()");
            while (itKeys.hasNext()) {
                String it = itKeys.next();
                Intrinsics.checkNotNullExpressionValue(it, "it");
                if (StringsKt__StringsJVMKt.endsWith$default(it, "_start", false, 2, null)) {
                    String strReplace$default = StringsKt__StringsJVMKt.replace$default(it, "_start", "", false, 4, (Object) null);
                    long j = JSONObjectProtectorUtils.getLong(jSONObject, it);
                    if (j > 0) {
                        Map linkedHashMap2 = (Map) linkedHashMap.get(strReplace$default);
                        if (linkedHashMap2 == null) {
                            linkedHashMap2 = new LinkedHashMap();
                        }
                        linkedHashMap2.put("start", Long.valueOf(j));
                        linkedHashMap.put(strReplace$default, linkedHashMap2);
                    }
                } else if (StringsKt__StringsJVMKt.endsWith$default(it, "_end", false, 2, null)) {
                    String strReplace$default2 = StringsKt__StringsJVMKt.replace$default(it, "_end", "", false, 4, (Object) null);
                    long j2 = JSONObjectProtectorUtils.getLong(jSONObject, it);
                    if (j2 > 0) {
                        Map linkedHashMap3 = (Map) linkedHashMap.get(strReplace$default2);
                        if (linkedHashMap3 == null) {
                            linkedHashMap3 = new LinkedHashMap();
                        }
                        linkedHashMap3.put("end", Long.valueOf(j2));
                        linkedHashMap.put(strReplace$default2, linkedHashMap3);
                    }
                } else {
                    Map linkedHashMap4 = (Map) linkedHashMap.get(it);
                    if (linkedHashMap4 == null) {
                        linkedHashMap4 = new LinkedHashMap();
                    }
                    linkedHashMap4.put(it, Long.valueOf(JSONObjectProtectorUtils.getLong(jSONObject, it)));
                    linkedHashMap.put(it, linkedHashMap4);
                }
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.cu.im.cub4", "extset3tim", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C2333271GEw.LIZJ("extractSetupTiming error", thM1869exceptionOrNullimpl);
        }
        return linkedHashMap;
    }
}
