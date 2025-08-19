package X;

import com.bytedance.ies.bullet.core.container.IBulletContainer;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pmW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1528970pmW {
    public static final C1528970pmW LIZIZ = new C1528970pmW();
    public final Map<String, Map<String, IBulletContainer>> LIZ = new LinkedHashMap();

    public final Map<String, IBulletContainer> LIZ(String str) {
        return (Map) ((LinkedHashMap) this.LIZ).get(str);
    }

    public final void LIZIZ(IBulletContainer bulletContainer, String str) {
        Intrinsics.checkNotNullParameter(bulletContainer, "bulletContainer");
        Map<String, IBulletContainer> mapLIZ = LIZ(str);
        if (mapLIZ != null) {
            mapLIZ.remove(String.valueOf(bulletContainer.hashCode()));
        }
        Iterator it = ((LinkedHashMap) this.LIZ).entrySet().iterator();
        while (it.hasNext()) {
            ((Map) ((Map.Entry) it.next()).getValue()).remove(String.valueOf(bulletContainer.hashCode()));
        }
    }
}
