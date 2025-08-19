package X;

import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FmK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C404210FmK implements InterfaceC404300FmT, InterfaceC404320FmV {
    public final /* synthetic */ C404200FmJ LIZ;
    public final /* synthetic */ C404240FmN LIZIZ;

    @Override // X.InterfaceC404320FmV
    public final String LIZIZ() {
        return this.LIZIZ.LIZIZ();
    }

    @Override // X.InterfaceC404300FmT
    public final HashMap<String, Object> LIZLLL() {
        return this.LIZ.LIZLLL();
    }

    @Override // X.InterfaceC404300FmT
    public final List<String> getCustomParams() {
        return this.LIZ.getCustomParams();
    }

    public C404210FmK(C404200FmJ tmplModel, C404240FmN target) {
        Intrinsics.checkNotNullParameter(tmplModel, "tmplModel");
        Intrinsics.checkNotNullParameter(target, "target");
        this.LIZ = tmplModel;
        this.LIZIZ = target;
    }
}
