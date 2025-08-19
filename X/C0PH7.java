package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.revenue.platform.api.serialize.Json;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PH7, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PH7 {
    public static final String LIZ(FlexModel<?> flexModel) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(flexModel, "<this>");
        try {
            objCreateFailure = Json.getGson().toJson(flexModel);
            Intrinsics.checkNotNullExpressionValue(objCreateFailure, "gson.toJson(obj)");
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.lin.mo.log.fle2", "tlstr", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1873isSuccessimpl(objCreateFailure)) {
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            String str = (String) objCreateFailure;
            if (str != null) {
                return str;
            }
        }
        return "";
    }

    public static final String LIZIZ(List<?> list) {
        String strValueOf;
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (Object obj : list) {
            if (obj instanceof FlexModel) {
                strValueOf = LIZ((FlexModel) obj);
            } else {
                strValueOf = String.valueOf(obj);
            }
            arrayList.add(strValueOf);
        }
        return arrayList.toString();
    }

    public static final String LIZJ(Map<?, ?> map) {
        String strValueOf;
        Intrinsics.checkNotNullParameter(map, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
        Iterator<T> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (Intrinsics.areEqual(value, Boolean.valueOf(value instanceof FlexModel))) {
                strValueOf = LIZ((FlexModel) value);
            } else {
                strValueOf = String.valueOf(value);
            }
            linkedHashMap.put(key, strValueOf);
        }
        return linkedHashMap.toString();
    }
}
