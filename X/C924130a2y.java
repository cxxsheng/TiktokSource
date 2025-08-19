package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a2y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C924130a2y implements InterfaceC924160a31 {
    public static final C924130a2y LIZ = new C924130a2y();
    public static boolean LIZIZ;

    @Override // X.InterfaceC924160a31
    public final void LIZ(Map<String, ? extends Object> property) {
        Intrinsics.checkNotNullParameter(property, "property");
    }

    @Override // X.InterfaceC924160a31
    public final boolean onLevelChange(int i) {
        boolean z;
        if (i < 0) {
            z = true;
        } else {
            z = false;
        }
        LIZIZ = z;
        return z;
    }
}
