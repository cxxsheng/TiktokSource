package X;

import android.content.Intent;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.poi.dito.container.api.DitoPoiApi;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.prefetch.newsdk.PrefetchType;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zeW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1908410zeW {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String uuid, Intent intent, PoiBundle poiBundle, String poiEnterId, Bundle bundle) {
        String str;
        Map<String, String> map;
        String str2;
        Object objCreateFailure;
        int iHashCode;
        Map map2;
        Map map3;
        Map map4;
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(poiEnterId, "poiEnterId");
        String str3 = "";
        if (intent == null || intent.getExtras() == null) {
            return "";
        }
        C1903320zWJ.LIZLLL(uuid);
        if (poiBundle != null) {
            poiBundle.sessionId = poiEnterId;
        }
        C1908440zeZ c1908440zeZLJFF = C1908180ze9.LIZ(intent.getStringExtra("biz_code")).LJFF();
        InterfaceC1908420zeX interfaceC1908420zeXLJJIJLIJ = HostServiceUtilsKt.LJJIJLIJ();
        Unit unit = null;
        if (poiBundle != null) {
            str = poiBundle.bizCode;
        } else {
            str = null;
        }
        if (poiBundle != null) {
            map = poiBundle.requestHeaderParamsMap;
        } else {
            map = null;
        }
        DitoPoiApi ditoPoiApiLIZ = c1908440zeZLJFF.LIZ(uuid, interfaceC1908420zeXLJJIJLIJ.LJIIL(str, map));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String stringExtra = intent.getStringExtra("request_params");
        if (stringExtra == null) {
            stringExtra = "";
        }
        if (poiBundle != null) {
            str2 = poiBundle.requestParams;
        } else {
            str2 = null;
        }
        if (str2 == null) {
            str2 = "";
        }
        String stringExtra2 = intent.getStringExtra("ditom_extra_biz_params");
        if (stringExtra2 != null) {
            str3 = stringExtra2;
        }
        try {
            Object objLIZ = C02A8.LIZ(stringExtra, Map.class);
            if (objLIZ instanceof Map) {
                map2 = (Map) objLIZ;
            } else {
                map2 = null;
            }
            if (map2 != null) {
                linkedHashMap.putAll(map2);
            }
            Object objLIZ2 = C02A8.LIZ(str3, Map.class);
            if (objLIZ2 instanceof Map) {
                map3 = (Map) objLIZ2;
            } else {
                map3 = null;
            }
            if (map3 != null) {
                linkedHashMap.putAll(map3);
            }
            Object objLIZ3 = C02A8.LIZ(str2, Map.class);
            if (objLIZ3 instanceof Map) {
                map4 = (Map) objLIZ3;
            } else {
                map4 = null;
            }
            if (map4 != null) {
                linkedHashMap.putAll(map4);
                unit = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.p.pre3.pre67", "re", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        C1908380zeT c1908380zeT = (C1908380zeT) HostServiceUtilsKt.LJJIJLIJ().LIZLLL(intent.getExtras());
        if (c1908380zeT == null) {
            c1908380zeT = (C1908380zeT) HostServiceUtilsKt.LJJIJLIJ().LJIIJ(c1908440zeZLJFF.LIZIZ(poiBundle, "0", "0", linkedHashMap), bundle);
        }
        try {
            ditoPoiApiLIZ.LIZ(c1908380zeT, PrefetchType.INTERCEPTOR_PREFETCH);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.lo.p.pre3.pre67", "re", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            HostServiceUtilsKt.LIZ().LIZ(thM1869exceptionOrNullimpl);
        }
        String strLJIILJJIL = HostServiceUtilsKt.LJJIJLIJ().LJIILJJIL(bundle);
        if (strLJIILJJIL == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(System.currentTimeMillis());
            if (c1908380zeT != null) {
                iHashCode = c1908380zeT.hashCode();
            } else {
                iHashCode = 0;
            }
            sb.append(iHashCode);
            return StringBuilderCache.release(sb);
        }
        return strLJIILJJIL;
    }
}
