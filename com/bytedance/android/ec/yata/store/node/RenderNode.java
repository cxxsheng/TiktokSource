package com.bytedance.android.ec.yata.store.node;

import X.C0E6Y;
import X.C0E77;
import X.InterfaceC363080E5f;
import X.InterfaceC363410E6m;
import X.InterfaceC363420E6n;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes53.dex */
public final class RenderNode extends C0E77 {
    public static final /* synthetic */ int LJI = 0;
    public InterfaceC363420E6n LIZLLL;
    public final List<InterfaceC363420E6n> LJ;
    public final String LJFF;

    @Override // X.InterfaceC363420E6n
    public final List<InterfaceC363420E6n> getChildren() {
        return this.LJ;
    }

    @Override // X.C0E6Y, X.InterfaceC363420E6n
    public final String getKey() {
        return this.LJFF;
    }

    @Override // X.InterfaceC363420E6n
    public final InterfaceC363420E6n getParent() {
        return this.LIZLLL;
    }

    @Override // X.C0E6Y
    public final C0E6Y LJIIIIZZ() {
        return new RenderNode(this.LJFF, getNodeInfo().LIZJ(), LJIJJLI());
    }

    @Override // X.InterfaceC363420E6n
    public final void LJ(InterfaceC363420E6n interfaceC363420E6n) {
        this.LIZLLL = interfaceC363420E6n;
    }

    public RenderNode(final String str, final InterfaceC363410E6m interfaceC363410E6m, final InterfaceC363080E5f interfaceC363080E5f) {
        new C0E6Y(str, interfaceC363410E6m, interfaceC363080E5f) { // from class: X.0E77
        };
        this.LJFF = str;
        this.LJ = new ArrayList();
    }
}
