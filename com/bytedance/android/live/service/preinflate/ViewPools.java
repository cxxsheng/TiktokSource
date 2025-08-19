package com.bytedance.android.live.service.preinflate;

import X.C955870asA;
import X.InterfaceC955770as0;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ViewPools {
    public static final Map<FragmentActivity, InterfaceC955770as0> LIZ = new LinkedHashMap();

    public static InterfaceC955770as0 LIZ(FragmentActivity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Map<FragmentActivity, InterfaceC955770as0> map = LIZ;
        if (map.containsKey(context)) {
            Object obj = ((LinkedHashMap) map).get(context);
            Intrinsics.checkNotNull(obj);
            return (InterfaceC955770as0) obj;
        }
        C955870asA c955870asA = new C955870asA(context);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ViewPool init, context hashcode = ");
        sb.append(c955870asA.a.hashCode());
        ALogger.i("NewUserProfile_PreLayout", StringBuilderCache.release(sb));
        c955870asA.a.getLifecycle().addObserver(c955870asA);
        map.put(context, c955870asA);
        AFLambdaS380S0000000_22 destroyAction = AFLambdaS380S0000000_22.get$arr$(61);
        Intrinsics.checkNotNullParameter(destroyAction, "destroyAction");
        c955870asA.g = destroyAction;
        return c955870asA;
    }
}
