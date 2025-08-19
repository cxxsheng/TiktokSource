package X;

import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0E6c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public class C363310E6c extends C0E6Y {
    public static final /* synthetic */ int LJI = 0;
    public InterfaceC363420E6n LIZLLL;
    public List<InterfaceC363420E6n> LJ;
    public final String LJFF;

    @Override // X.InterfaceC363420E6n
    public List<InterfaceC363420E6n> getChildren() {
        return this.LJ;
    }

    @Override // X.C0E6Y, X.InterfaceC363420E6n
    public String getKey() {
        return this.LJFF;
    }

    @Override // X.InterfaceC363420E6n
    public InterfaceC363420E6n getParent() {
        return this.LIZLLL;
    }

    @Override // X.C0E6Y
    public C0E6Y LJIIIIZZ() {
        return new C363310E6c(getKey(), getNodeInfo().LIZJ(), LJIJJLI());
    }

    @Override // X.InterfaceC363420E6n
    public void LJ(InterfaceC363420E6n interfaceC363420E6n) {
        this.LIZLLL = interfaceC363420E6n;
    }

    public void LJJIIJZLJL(List<InterfaceC363420E6n> list) {
        this.LJ = list;
    }

    public C363310E6c(String str, InterfaceC363410E6m interfaceC363410E6m, InterfaceC363080E5f interfaceC363080E5f) {
        super(str, interfaceC363410E6m, interfaceC363080E5f);
        this.LJFF = str;
        this.LJ = new ArrayList();
    }
}
