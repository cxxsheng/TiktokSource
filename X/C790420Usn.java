package X;

import com.ss.android.ugc.aweme.utils.FpsMonitor;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Usn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C790420Usn implements InterfaceC790470Uss {
    public static final C790420Usn LIZIZ = new C790420Usn();
    public static final Map<String, Set<String>> LIZJ = new LinkedHashMap();

    public final void LIZIZ(int i, String businessId, String scene) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(scene, "scene");
        FpsMonitor fpsMonitorCreate = FpsMonitorFactory.Companion.create(scene);
        fpsMonitorCreate.putExtra("stop_reason", Integer.valueOf(i));
        fpsMonitorCreate.stop();
        Set set = (Set) ((LinkedHashMap) LIZJ).get(businessId);
        if (set != null) {
            set.remove(scene);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(String businessId, String scene, String switchType) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(switchType, "switchType");
        Map<String, Set<String>> map = LIZJ;
        Object linkedHashSet = ((LinkedHashMap) map).get(businessId);
        if (linkedHashSet == null) {
            linkedHashSet = new LinkedHashSet();
        }
        map.put(businessId, linkedHashSet);
        Object obj = ((LinkedHashMap) map).get(businessId);
        Intrinsics.checkNotNull(obj);
        ((Set) obj).add(scene);
        FpsMonitor fpsMonitorCreate = FpsMonitorFactory.Companion.create(scene);
        fpsMonitorCreate.putExtra("switch_type", switchType);
        if (fpsMonitorCreate.getExtra("business_id") != null) {
            fpsMonitorCreate.putExtra("new_business_id", businessId);
        } else {
            fpsMonitorCreate.putExtra("business_id", businessId);
        }
        fpsMonitorCreate.putExtra("parent_business_id", C1BTA.LIZIZ.LJIJJLI(businessId));
        fpsMonitorCreate.start();
    }
}
