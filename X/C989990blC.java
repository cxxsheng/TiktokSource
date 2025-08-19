package X;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0blC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C989990blC<T> {
    public static final /* synthetic */ int LIZLLL = 0;
    public final List<InterfaceC995690buO> LIZ = new ArrayList();
    public boolean LIZIZ;
    public InterfaceC995600buF<T> LIZJ;

    public final void LIZ(InterfaceC995690buO provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        if (!((ArrayList) this.LIZ).contains(provider)) {
            ((ArrayList) this.LIZ).add(provider);
        }
    }
}
