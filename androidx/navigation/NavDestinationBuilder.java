package androidx.navigation;

import X.C01M6;
import X.C01M7;
import androidx.navigation.ActivityNavigator;
import androidx.navigation.NavDestination;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public class NavDestinationBuilder<D extends NavDestination> {
    public final Navigator<? extends D> LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final Map<String, C01M7> LIZLLL;
    public final List<NavDeepLink> LJ;
    public final Map<Integer, C01M6> LJFF;

    public NavDestinationBuilder() {
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public D build() {
        D d = (D) this.LIZ.LIZ();
        d.c = null;
        for (Map.Entry entry : ((LinkedHashMap) this.LIZLLL).entrySet()) {
            Object argumentName = entry.getKey();
            Object argument = entry.getValue();
            Intrinsics.checkNotNullParameter(argumentName, "argumentName");
            Intrinsics.checkNotNullParameter(argument, "argument");
            d.f.put(argumentName, argument);
        }
        Iterator it = ((ArrayList) this.LJ).iterator();
        while (it.hasNext()) {
            d.LIZ((NavDeepLink) it.next());
        }
        for (Map.Entry entry2 : ((LinkedHashMap) this.LJFF).entrySet()) {
            int iIntValue = ((Number) entry2.getKey()).intValue();
            Object action = entry2.getValue();
            Intrinsics.checkNotNullParameter(action, "action");
            if (!(d instanceof ActivityNavigator.Destination)) {
                if (iIntValue != 0) {
                    d.e.put(iIntValue, action);
                } else {
                    "Cannot have an action with actionId 0".toString();
                    throw new IllegalArgumentException("Cannot have an action with actionId 0");
                }
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Cannot add action ");
                sb.append(iIntValue);
                sb.append(" to ");
                sb.append(d);
                sb.append(" as it does not support actions, indicating that it is a terminal destination in your navigation graph and will never trigger actions.");
                throw new UnsupportedOperationException(StringBuilderCache.release(sb));
            }
        }
        String str = this.LIZJ;
        if (str != null) {
            d.LJI(str);
        }
        int i = this.LIZIZ;
        if (i != -1) {
            d.g = i;
            d.b = null;
        }
        return d;
    }

    @Deprecated(message = "Use routes to build your NavDestination instead", replaceWith = @ReplaceWith(expression = "NavDestinationBuilder(navigator, route = id.toString())", imports = {}))
    public NavDestinationBuilder(Navigator<? extends D> navigator, int i) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        this.LIZ = navigator;
        this.LIZIZ = i;
        this.LIZJ = null;
        this.LIZLLL = new LinkedHashMap();
        this.LJ = new ArrayList();
        this.LJFF = new LinkedHashMap();
    }
}
