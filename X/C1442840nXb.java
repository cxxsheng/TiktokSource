package X;

import com.bytedance.android.live.broadcast.api.model.component.ComponentConfig;
import com.bytedance.android.live.broadcast.api.model.component.ComponentDescription;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nXb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1442840nXb {
    public static ComponentDescription LIZ(String str, LiveMode liveMode, Map map) {
        ComponentConfig componentConfig;
        Map<String, ComponentDescription> map2;
        Intrinsics.checkNotNullParameter(liveMode, "liveMode");
        int iLIZ = C1134804Pf.LIZ(liveMode);
        if (map != null && (componentConfig = (ComponentConfig) map.get(Integer.valueOf(iLIZ))) != null && (map2 = componentConfig.componentDescMap) != null) {
            return map2.get(str);
        }
        return null;
    }
}
