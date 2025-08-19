package X;

import com.bytedance.android.livesdk.livecommerce.actionrecord.event.EventType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yt2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1878970yt2 {
    public final List<InterfaceC1878940ysz> LIZ = new ArrayList();
    public final C1878990yt4 LIZIZ = new C1878990yt4();

    public final void LIZ(C1878960yt1 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C1878990yt4 c1878990yt4 = this.LIZIZ;
        c1878990yt4.getClass();
        Map<String, String> newParams = event.LJFF;
        Intrinsics.checkNotNullParameter(newParams, "newParams");
        String name = event.LIZ;
        EventType type = event.LIZIZ;
        String module = event.LIZJ;
        String action = event.LIZLLL;
        String str = event.LJ;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(action, "action");
        C1878960yt1 c1878960yt1 = new C1878960yt1(name, type, module, action, str);
        ((LinkedHashMap) c1878960yt1.LJFF).clear();
        c1878960yt1.LJFF.putAll(newParams);
        Iterator<InterfaceC1879000yt5> it = c1878990yt4.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZ(c1878960yt1);
        }
        Iterator it2 = ((ArrayList) this.LIZ).iterator();
        while (it2.hasNext()) {
            InterfaceC1878940ysz interfaceC1878940ysz = (InterfaceC1878940ysz) it2.next();
            if (interfaceC1878940ysz.LIZ().contains(event.LIZIZ)) {
                interfaceC1878940ysz.LIZJ(c1878960yt1);
            }
        }
    }
}
