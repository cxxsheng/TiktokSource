package X;

import com.relax.relaxframework.RelaxInstance;
import com.relax.runtime.gen.GlobalState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aez, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C947700aez {
    public static GlobalState LIZ() {
        if (C947710af0.LIZ == null) {
            RelaxInstance.Companion.getClass();
            C947710af0.LIZ = RelaxInstance.currentInstance.getMediaQuery().LIZJ();
        }
        GlobalState globalState = C947710af0.LIZ;
        Intrinsics.checkNotNull(globalState);
        return globalState;
    }
}
