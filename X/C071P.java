package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.071P, reason: invalid class name */
/* loaded from: classes34.dex */
public abstract class C071P {
    public C071X LIZ;

    public abstract void LIZIZ(Map<String, ? extends Object> map);

    public final C071X LIZ() {
        C071X c071x = this.LIZ;
        if (c071x != null) {
            return c071x;
        }
        Intrinsics.throwUninitializedPropertyAccessException("taskGraph");
        return null;
    }
}
