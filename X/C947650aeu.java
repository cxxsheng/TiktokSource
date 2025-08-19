package X;

import com.lynx.tasm.behavior.BehaviorRegistry;
import com.lynx.tasm.behavior.XElementBehavior;
import java.util.HashMap;

/* renamed from: X.0aeu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C947650aeu {
    public final BehaviorRegistry LIZ;

    public C947650aeu() {
        HashMap map;
        C1534750pvq c1534750pvqLIZ = C1534750pvq.LIZ();
        synchronized (c1534750pvqLIZ.LIZ) {
            map = new HashMap(c1534750pvqLIZ.LIZ);
        }
        BehaviorRegistry behaviorRegistry = new BehaviorRegistry(map);
        this.LIZ = behaviorRegistry;
        behaviorRegistry.addBehaviors(new XElementBehavior().create());
    }
}
