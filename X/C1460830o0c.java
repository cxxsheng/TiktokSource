package X;

import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o0c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1460830o0c implements C0C5Y, InterfaceC1460840o0d {
    public final InterfaceC1460840o0d LIZ;

    @Override // X.InterfaceC1460840o0d
    public final void LIZ(String event, HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.LIZ.LIZ(event, map);
    }

    @Override // X.InterfaceC1460840o0d
    public final String LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // X.C0C5Y, X.InterfaceC1460840o0d
    public final int LIZJ() {
        return this.LIZ.LIZJ();
    }

    @Override // X.InterfaceC1460840o0d
    public final Map<String, String> LIZLLL() {
        return this.LIZ.LIZLLL();
    }

    @Override // X.InterfaceC1460840o0d
    public final boolean LJ() {
        return this.LIZ.LJ();
    }

    @Override // X.InterfaceC1460840o0d
    public final void LJFF(boolean z) {
        this.LIZ.LJFF(z);
    }

    @Override // X.InterfaceC1460840o0d
    public final boolean LJI(int i, String guideType, Integer num, String toUserGroup, String page) {
        Intrinsics.checkNotNullParameter(guideType, "guideType");
        Intrinsics.checkNotNullParameter(toUserGroup, "toUserGroup");
        Intrinsics.checkNotNullParameter(page, "page");
        return this.LIZ.LJI(i, guideType, num, toUserGroup, page);
    }

    @Override // X.C0C5Y, X.InterfaceC1460840o0d
    public final void LJIIL(int i) {
        this.LIZ.LJIIL(i);
    }

    @Override // X.InterfaceC1460840o0d
    public final void LJIILL() {
        this.LIZ.LJIILL();
    }

    @Override // X.C0C5Y, X.InterfaceC1460840o0d
    public final boolean LJIIZILJ() {
        return this.LIZ.LJIIZILJ();
    }

    @Override // X.C0C5Y, X.InterfaceC1460840o0d
    public final boolean LJIJ() {
        return this.LIZ.LJIJ();
    }

    @Override // X.InterfaceC1460840o0d
    public final String LJJL() {
        return this.LIZ.LJJL();
    }

    @Override // X.InterfaceC1460840o0d
    public final boolean LJLILLLLZI() {
        return this.LIZ.LJLILLLLZI();
    }

    @Override // X.InterfaceC1460840o0d
    public final String getConnectionType() {
        return this.LIZ.getConnectionType();
    }

    @Override // X.InterfaceC1460840o0d
    public final int getMixStreamType() {
        return this.LIZ.getMixStreamType();
    }

    @Override // X.C0C5Y, X.InterfaceC1460840o0d
    public final void unLoadOtherWidget(int i) {
        this.LIZ.unLoadOtherWidget(i);
    }

    @Override // X.C0C5Y, X.InterfaceC1460840o0d
    public final boolean LJIJI() {
        return this.LIZ.LJIJI();
    }

    public C1460830o0c(InterfaceC1460840o0d compat) {
        Intrinsics.checkNotNullParameter(compat, "compat");
        this.LIZ = compat;
    }
}
