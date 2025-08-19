package X;

import com.coremedia.iso.boxes.FreeBox;

/* renamed from: X.0u6b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public class C1695180u6b extends AbstractC1694160u4x {
    public String LIZIZ;

    @Override // X.InterfaceC1694180u4z
    public final String LIZ() {
        return "success";
    }

    @Override // X.InterfaceC1694180u4z
    public final String LIZIZ() {
        return FreeBox.TYPE;
    }

    @Override // X.AbstractC1694160u4x, X.InterfaceC1694180u4z
    public String description() {
        return this.LIZIZ;
    }

    @Override // X.AbstractC1694160u4x, X.InterfaceC1694180u4z
    public final void LIZJ() {
        this.LIZIZ = "";
    }

    public C1695180u6b(InterfaceC1694180u4z interfaceC1694180u4z) {
        super(interfaceC1694180u4z);
        this.LIZIZ = FreeBox.TYPE;
    }
}
