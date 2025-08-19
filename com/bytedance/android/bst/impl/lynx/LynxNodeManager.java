package com.bytedance.android.bst.impl.lynx;

import X.C0UWZ;
import X.C1F2O;
import android.app.Activity;
import android.app.Application;
import com.bytedance.android.bst.api.ext.ExtKt;
import com.bytedance.android.bst.api.lynx.LynxInjectData;
import com.bytedance.android.bst.impl.alogemit.AppLogEmitter;
import com.bytedance.android.bst.impl.filter.PageFilter;
import com.bytedance.android.btm.api.BtmHostDependManager;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.ALambdaS63S0001000_4;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class LynxNodeManager {
    public final AppLogEmitter LIZ = new AppLogEmitter();
    public final Map<Activity, List<C0UWZ>> LIZIZ = new LinkedHashMap();

    public final void LIZIZ() {
        Application app2 = BtmHostDependManager.INSTANCE.getApp();
        if (app2 == null) {
            ExtKt.LIZJ("LynxNodeManager", AFLambdaS348S0000000_50.get$arr$(43));
            return;
        }
        C1F2O c1f2o = new C1F2O(PageFilter.LIZJ);
        app2.registerActivityLifecycleCallbacks(c1f2o.LIZJ);
        c1f2o.LIZ(new ALambdaS903S0100000_19(this, 2));
        c1f2o.LIZIZ(new ALambdaS903S0100000_19(this, 3));
    }

    public static LynxInjectData LIZ(Object obj) throws JSONException {
        int iIdentityHashCode = System.identityHashCode(obj);
        ExtKt.LIZJ("LynxNodeManager", new ALambdaS63S0001000_4(iIdentityHashCode, 0));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("is_compose", 1);
        jSONObject.put("unique_id", iIdentityHashCode);
        return new LynxInjectData(jSONObject);
    }
}
