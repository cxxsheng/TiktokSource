package X;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Drx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public class C356740Drx<DATA> {
    public DATA LIZ;
    public final List<InterfaceC356900DsD<DATA>> LIZIZ = new ArrayList();

    public C356740Drx(DATA data) {
        this.LIZ = data;
    }

    public final void LIZ(InterfaceC356900DsD<DATA> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        ((ArrayList) this.LIZIZ).add(observer);
    }
}
