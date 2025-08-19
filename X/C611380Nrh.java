package X;

import android.graphics.Rect;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nrh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C611380Nrh extends AbstractC611470Nrq {
    public InterfaceC611420Nrl a = null;

    @Override // X.InterfaceC611420Nrl
    public final void LJJIJ() {
        InterfaceC611420Nrl interfaceC611420Nrl = this.a;
        if (interfaceC611420Nrl != null) {
            interfaceC611420Nrl.pausePlay();
        }
    }

    @Override // X.InterfaceC611420Nrl
    public final void LJJJLL() {
        InterfaceC611420Nrl interfaceC611420Nrl = this.a;
        if (interfaceC611420Nrl != null) {
            interfaceC611420Nrl.LIZLLL();
        }
    }

    @Override // X.InterfaceC611420Nrl
    public final void LJJLIIIJILLIZJL() {
        InterfaceC611420Nrl interfaceC611420Nrl = this.a;
        if (interfaceC611420Nrl != null) {
            interfaceC611420Nrl.stopPlay();
        }
    }

    @Override // X.InterfaceC611420Nrl
    public final InterfaceC611610Ns4 LJLL() {
        InterfaceC611420Nrl interfaceC611420Nrl = this.a;
        if (interfaceC611420Nrl != null) {
            return interfaceC611420Nrl.LJLL();
        }
        return null;
    }

    @Override // X.InterfaceC611420Nrl
    public final boolean LLF() {
        Boolean boolValueOf;
        InterfaceC611420Nrl interfaceC611420Nrl = this.a;
        if (interfaceC611420Nrl != null) {
            boolValueOf = Boolean.valueOf(interfaceC611420Nrl.resumePlay());
        } else {
            boolValueOf = null;
        }
        return C337620D5h.LJIIIIZZ(boolValueOf);
    }

    @Override // X.InterfaceC611420Nrl
    public final boolean isPlaying() {
        Boolean boolValueOf;
        InterfaceC611420Nrl interfaceC611420Nrl = this.a;
        if (interfaceC611420Nrl != null) {
            boolValueOf = Boolean.valueOf(interfaceC611420Nrl.isPlaying());
        } else {
            boolValueOf = null;
        }
        return C337620D5h.LJIIIIZZ(boolValueOf);
    }

    @Override // X.InterfaceC611420Nrl
    public final boolean s() {
        Boolean boolValueOf;
        InterfaceC611420Nrl interfaceC611420Nrl = this.a;
        if (interfaceC611420Nrl != null) {
            boolValueOf = Boolean.valueOf(interfaceC611420Nrl.s());
        } else {
            boolValueOf = null;
        }
        return C337620D5h.LJIIIIZZ(boolValueOf);
    }

    @Override // X.InterfaceC611420Nrl
    public final void g0(C611450Nro c611450Nro) {
        InterfaceC611420Nrl interfaceC611420Nrl = this.a;
        if (interfaceC611420Nrl != null) {
            interfaceC611420Nrl.g0(c611450Nro);
        }
    }

    @Override // X.InterfaceC611420Nrl
    public final List<InterfaceC611420Nrl> LJJJJIZL(Rect visibleArea) {
        Intrinsics.checkNotNullParameter(visibleArea, "visibleArea");
        ArrayList arrayList = new ArrayList();
        C611430Nrm.LIZ(visibleArea, this.a, arrayList);
        return arrayList;
    }
}
