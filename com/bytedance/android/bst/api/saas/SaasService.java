package com.bytedance.android.bst.api.saas;

import X.C04SC;
import X.C1758700vl3;
import X.C1F2O;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.view.View;
import com.bytedance.android.bst.api.ext.ExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS48S0001000_35;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class SaasService {
    public volatile boolean LIZ;
    public final Map<C04SC<Activity>, List<C1758700vl3>> LIZIZ = new LinkedHashMap();

    public final synchronized void LIZIZ(View view) {
        if (this.LIZ) {
            return;
        }
        this.LIZ = true;
        Context context = view.getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "view.context");
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            if (!(applicationContext instanceof Application)) {
                return;
            }
            C1F2O c1f2o = new C1F2O(null);
            ((Application) applicationContext).registerActivityLifecycleCallbacks(c1f2o.LIZJ);
            c1f2o.LIZ(new ALambdaS934S0100000_50(this, 3));
            c1f2o.LIZIZ(new ALambdaS934S0100000_50(this, 4));
        }
    }

    public final void LIZ(View view, int i) {
        if ((i >>> 24) >= 2) {
            if (i != -1) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("--clearViewStatusCache--\n businessTag:");
                sb.append(view.getResources().getResourceEntryName(i));
                ExtKt.bstLog("SaasService", StringBuilderCache.release(sb));
                Activity activity = ExtKt.getActivity(view);
                if (activity != null) {
                    List list = (List) ((LinkedHashMap) this.LIZIZ).get(new C04SC(activity));
                    if (list != null) {
                        CollectionsKt__MutableCollectionsKt.removeAll(list, (Function1) new ALambdaS48S0001000_35(i, 0));
                        return;
                    }
                    return;
                }
                return;
            }
            "The key must can not be empty business tag".toString();
            throw new IllegalArgumentException("The key must can not be empty business tag");
        }
        "The key must be an application-specific resource id.".toString();
        throw new IllegalArgumentException("The key must be an application-specific resource id.");
    }
}
