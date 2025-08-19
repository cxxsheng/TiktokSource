package X;

/* renamed from: X.0Xmf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C863060Xmf extends AbstractC863090Xmi {
    public final boolean a;
    public final InterfaceC863020Xmb b;
    public final InterfaceC863030Xmc c;
    public final InterfaceC863040Xmd d;

    /* JADX WARN: Multi-variable type inference failed */
    public C863060Xmf() {
        this(null, 0 == true ? 1 : 0, 15);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 1;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C863060Xmf(InterfaceC863020Xmb interfaceC863020Xmb, InterfaceC863040Xmd interfaceC863040Xmd, int i) {
        boolean z;
        if ((i & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        this(z, (i & 2) != 0 ? null : interfaceC863020Xmb, null, (i & 8) != 0 ? null : interfaceC863040Xmd);
    }

    public C863060Xmf(boolean z, InterfaceC863020Xmb interfaceC863020Xmb, InterfaceC863030Xmc interfaceC863030Xmc, InterfaceC863040Xmd interfaceC863040Xmd) {
        this.a = z;
        this.b = interfaceC863020Xmb;
        this.c = interfaceC863030Xmc;
        this.d = interfaceC863040Xmd;
    }
}
