package X;

import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS389S0000000_31;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0olT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1489880olT {
    public static final C1489880olT LIZ = new C1489880olT();
    public static final HashMap<String, Function1<ContextProviderFactory, IBridgeMethod>> LIZIZ;

    static {
        HashMap<String, Function1<ContextProviderFactory, IBridgeMethod>> map = new HashMap<>();
        LIZIZ = map;
        AFLambdaS389S0000000_31 bridgeProvider = AFLambdaS389S0000000_31.get$arr$(53);
        Intrinsics.checkNotNullParameter(bridgeProvider, "bridgeProvider");
        map.put("cardStatus", bridgeProvider);
    }

    public final List<IBridgeMethod> LIZ(ContextProviderFactory contextProviderFactory, List<String> bridgeNames) {
        IBridgeMethod iBridgeMethodInvoke;
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        Intrinsics.checkNotNullParameter(bridgeNames, "bridgeNames");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = bridgeNames.iterator();
        while (it.hasNext()) {
            Function1<ContextProviderFactory, IBridgeMethod> function1 = LIZIZ.get(it.next());
            if (function1 != null && (iBridgeMethodInvoke = function1.invoke(contextProviderFactory)) != null) {
                arrayList.add(iBridgeMethodInvoke);
            }
        }
        return arrayList;
    }
}
