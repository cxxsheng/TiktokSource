package X;

import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.model.DiamondCardContextState;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bfa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C986510bfa extends C986790bg2 implements InterfaceC986500bfZ {
    @Override // X.InterfaceC986500bfZ
    public final void onViewAttachedToWindow() {
        for (InterfaceC986800bg3 interfaceC986800bg3 : this.a) {
            if (interfaceC986800bg3 instanceof InterfaceC986500bfZ) {
                ((InterfaceC986500bfZ) interfaceC986800bg3).onViewAttachedToWindow();
            }
        }
    }

    @Override // X.InterfaceC986500bfZ
    public final void onViewDetachedFromWindow() {
        for (InterfaceC986800bg3 interfaceC986800bg3 : this.a) {
            if (interfaceC986800bg3 instanceof InterfaceC986500bfZ) {
                ((InterfaceC986500bfZ) interfaceC986800bg3).onViewDetachedFromWindow();
            }
        }
    }

    @Override // X.InterfaceC986500bfZ
    public final void LLJJIJIL(DiamondCardContextState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        Iterator it = ((ArrayList) this.a).iterator();
        while (it.hasNext()) {
            InterfaceC986800bg3 interfaceC986800bg3 = (InterfaceC986800bg3) it.next();
            if (interfaceC986800bg3 instanceof InterfaceC986500bfZ) {
                ((InterfaceC986500bfZ) interfaceC986800bg3).LLJJIJIL(contextState);
            }
        }
    }

    @Override // X.InterfaceC986500bfZ
    public final void u0(DiamondCardContextState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        Iterator it = ((ArrayList) this.a).iterator();
        while (it.hasNext()) {
            InterfaceC986800bg3 interfaceC986800bg3 = (InterfaceC986800bg3) it.next();
            if (interfaceC986800bg3 instanceof InterfaceC986500bfZ) {
                ((InterfaceC986500bfZ) interfaceC986800bg3).u0(contextState);
            }
        }
    }
}
