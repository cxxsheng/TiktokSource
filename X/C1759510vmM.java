package X;

import android.view.ViewStub;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0vmM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1759510vmM implements InterfaceC1721510un4 {
    public final InterfaceC1759500vmL LIZ;

    @Override // X.InterfaceC1721510un4
    public final void unbind() {
        this.LIZ.unbind();
    }

    public final void LIZIZ(Function2<? super String, ? super Boolean, Unit> function2) {
        this.LIZ.LIZIZ(function2);
    }

    public C1759510vmM(ViewStub viewStub, boolean z, int i, boolean z2) {
        this.LIZ = C1853500yDx.LIZIZ.LIZIZ(viewStub, z, i, z2);
    }

    @Override // X.InterfaceC1721510un4
    public final void LIZ(String str, boolean z, float f, float f2, Map<String, ? extends Object> map) {
        this.LIZ.LIZ(str, z, f, f2, map);
    }
}
