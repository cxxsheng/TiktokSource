package X;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PA9, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PA9 implements C0CER {
    public int LIZ = 100;
    public final HashMap<String, Integer> LIZIZ = new HashMap<>(15);

    @Override // X.C0CER
    public final int LIZ(String interactId) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        if (this.LIZIZ.containsKey(interactId)) {
            Integer num = this.LIZIZ.get(interactId);
            if (num != null) {
                return num.intValue();
            }
            return this.LIZ;
        }
        return this.LIZ;
    }
}
