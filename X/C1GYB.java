package X;

import X.C1GYV;
import com.lynx.tasm.LynxView;
import java.util.Map;
import java.util.WeakHashMap;

/* renamed from: X.1GYB, reason: invalid class name */
/* loaded from: classes48.dex */
public abstract class C1GYB<C extends C1GYV> {
    public final Map<LynxView, C> LIZ = new WeakHashMap();

    public final C LIZ(LynxView lynxView) {
        return (C) ((WeakHashMap) this.LIZ).get(lynxView);
    }
}
