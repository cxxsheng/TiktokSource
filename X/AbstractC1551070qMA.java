package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qMA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public abstract class AbstractC1551070qMA implements InterfaceC1555080qSd {
    public String LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;

    @Override // X.InterfaceC1555080qSd
    public void end() {
        this.LIZJ = false;
    }

    public final String LJIJJLI() {
        String str = this.LIZ;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sessionId");
        return null;
    }

    @Override // X.InterfaceC1555080qSd
    public void LJIIJJI(String id, boolean z) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.LIZ = id;
        this.LIZIZ = z;
        this.LIZJ = true;
    }
}
