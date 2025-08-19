package com.bytedance.android.atm.impl.datastore;

import X.InterfaceC21427518mc;
import android.content.Context;
import android.view.View;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* loaded from: classes6.dex */
public final class BusinessDataStore implements InterfaceC21427518mc {
    public final HashMap<String, Object> LIZ;
    public final CoroutineScope LIZIZ;

    @Override // X.InterfaceC21427518mc
    public final Map<String, Object> getBusinessData() {
        return this.LIZ;
    }

    @Override // X.InterfaceC21427518mc
    public final void LIZJ(Object obj, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (obj != null && !(obj instanceof Context) && !(obj instanceof View)) {
            this.LIZ.put(key, obj);
        }
    }

    public BusinessDataStore(String eventName, CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.LIZIZ = scope;
        Job job = (Job) scope.getCoroutineContext().get(Job.Key);
        if (job != null) {
            job.invokeOnCompletion(AFLambdaS367S0000000_13.get$arr$(16));
        }
        this.LIZ = new HashMap<>();
    }

    @Override // X.InterfaceC21427518mc
    public final void LIZLLL(Object obj, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (obj != null && !(obj instanceof Context) && !(obj instanceof View)) {
            Object obj2 = this.LIZ.get("ad_extra_data");
            if (!TypeIntrinsics.isMutableMap(obj2)) {
                obj2 = null;
            }
            Map linkedHashMap = (Map) obj2;
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap();
            }
            linkedHashMap.put(key, obj);
            this.LIZ.put("ad_extra_data", linkedHashMap);
        }
    }
}
