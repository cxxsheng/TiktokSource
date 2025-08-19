package X;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ark, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2196891Ark {
    /* JADX WARN: Type inference failed for: r0v1, types: [X.1ArX] */
    public static final C2196761ArX LIZ(final Function1 onDiversion) {
        Intrinsics.checkNotNullParameter(onDiversion, "onDiversion");
        return new InterfaceC2197941AtR() { // from class: X.1ArX
            @Override // X.InterfaceC2197941AtR
            public final void LIZ(C2196101AqT c2196101AqT) {
                onDiversion.invoke(c2196101AqT);
            }
        };
    }
}
