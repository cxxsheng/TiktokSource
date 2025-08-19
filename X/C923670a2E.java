package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a2E, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C923670a2E implements InterfaceC924160a31 {
    public static final C923670a2E LIZ = new C923670a2E();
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
