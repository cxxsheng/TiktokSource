package X;

import android.view.ViewStub;
import androidx.fragment.app.FragmentActivity;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uul, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1726280uul implements InterfaceC1297880jln {
    public C1726250uui LIZ;
    public final C1726310uuo LIZIZ;
    public final C1735910vAI LIZJ;
    public InterfaceC1726300uun LIZLLL;

    public C1726280uul(FragmentActivity owner, ViewStub viewStub) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(viewStub, "viewStub");
        this.LIZIZ = new C1726310uuo();
        C1735910vAI c1735910vAI = new C1735910vAI(owner, viewStub);
        InterfaceC569380MEr interfaceC569380MEr = new InterfaceC569380MEr() { // from class: X.0uum
            public InterfaceC1725230ut4 LIZ;

            @Override // X.InterfaceC569380MEr
            public final void LIZIZ(boolean z) {
                C1726280uul c1726280uul = this.LIZIZ;
                C1726250uui c1726250uui = c1726280uul.LIZ;
                if (c1726250uui != null) {
                    c1726250uui.LIZ(c1726280uul.LIZJ, this.LIZ, z);
                }
                InterfaceC1726300uun interfaceC1726300uun = this.LIZIZ.LIZLLL;
                if (interfaceC1726300uun != null) {
                    interfaceC1726300uun.LIZ();
                }
                this.LIZ = null;
            }

            @Override // X.InterfaceC569380MEr
            public final void LIZJ(InterfaceC1725230ut4 source) {
                String strLIZIZ;
                InterfaceC1726320uup interfaceC1726320uup;
                Intrinsics.checkNotNullParameter(source, "source");
                this.LIZIZ.LIZJ.setVisibility(8);
                InterfaceC1726300uun interfaceC1726300uun = this.LIZIZ.LIZLLL;
                if (interfaceC1726300uun != null) {
                    interfaceC1726300uun.LIZJ();
                }
                C1726280uul c1726280uul = this.LIZIZ;
                if (!(source instanceof InterfaceC1726320uup) || (interfaceC1726320uup = (InterfaceC1726320uup) source) == null || (strLIZIZ = interfaceC1726320uup.LIZIZ()) == null) {
                    strLIZIZ = "";
                }
                c1726280uul.getClass();
                C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                c1849320y7D.LJJIFFI("state", "error");
                c1849320y7D.LJJIFFI("source_name", strLIZIZ);
                C1866710yZG.LJFF("rd_im_fire_go_anim", c1849320y7D.builder());
            }

            @Override // X.InterfaceC569380MEr
            public final void LIZ(InterfaceC1725230ut4 source, int i) {
                String strLIZIZ;
                InterfaceC1726320uup interfaceC1726320uup;
                Intrinsics.checkNotNullParameter(source, "source");
                this.LIZ = source;
                C1726280uul c1726280uul = this.LIZIZ;
                if (c1726280uul.LIZ != null) {
                    C1725190ut0.LIZIZ(c1726280uul.LIZJ, source);
                }
                InterfaceC1726300uun interfaceC1726300uun = this.LIZIZ.LIZLLL;
                if (interfaceC1726300uun != null) {
                    interfaceC1726300uun.LIZIZ();
                }
                C1726280uul c1726280uul2 = this.LIZIZ;
                if (!(source instanceof InterfaceC1726320uup) || (interfaceC1726320uup = (InterfaceC1726320uup) source) == null || (strLIZIZ = interfaceC1726320uup.LIZIZ()) == null) {
                    strLIZIZ = "";
                }
                c1726280uul2.getClass();
                C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                c1849320y7D.LJJIFFI("state", "start");
                c1849320y7D.LJJIFFI("source_name", strLIZIZ);
                C1866710yZG.LJFF("rd_im_fire_go_anim", c1849320y7D.builder());
            }
        };
        Set<InterfaceC569380MEr> set = c1735910vAI.e;
        if (set != null) {
            set.add(interfaceC569380MEr);
        }
        this.LIZJ = c1735910vAI;
    }

    @Override // X.InterfaceC1297880jln
    public final void LIZ(String sourceName, InterfaceC1726300uun interfaceC1726300uun) {
        Intrinsics.checkNotNullParameter(sourceName, "sourceName");
        this.LIZLLL = interfaceC1726300uun;
        C1726250uui c1726250uui = new C1726250uui(sourceName);
        this.LIZ = c1726250uui;
        InterfaceC1726320uup source = (InterfaceC1726320uup) c1726250uui.LIZLLL(this.LIZIZ);
        this.LIZJ.getClass();
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZJ.stop();
        this.LIZJ.LIZ(source, false);
    }

    @Override // X.InterfaceC1297880jln
    public final boolean LIZIZ(String sourceName, Function1 checkSuccess, Function2 afterDownload) {
        boolean z;
        Intrinsics.checkNotNullParameter(sourceName, "sourceName");
        Intrinsics.checkNotNullParameter(checkSuccess, "checkSuccess");
        Intrinsics.checkNotNullParameter(afterDownload, "afterDownload");
        C1726250uui c1726250uui = new C1726250uui(sourceName);
        InterfaceC1725230ut4 interfaceC1725230ut4LIZLLL = c1726250uui.LIZLLL(new C1726310uuo());
        if (interfaceC1725230ut4LIZLLL.LIZ()) {
            z = true;
        } else {
            z = false;
        }
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("source_name", sourceName);
        c1849320y7D.LJI(Boolean.valueOf(z), "ready_result");
        C1866710yZG.LJFF("rd_im_fire_go_resource_check_result", c1849320y7D.builder());
        if (z) {
            checkSuccess.invoke(sourceName);
            return true;
        }
        c1726250uui.LIZIZ(afterDownload, interfaceC1725230ut4LIZLLL);
        return false;
    }
}
