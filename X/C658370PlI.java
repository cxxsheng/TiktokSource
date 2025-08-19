package X;

import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0PlI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C658370PlI implements InterfaceC661260Ppx {
    public final /* synthetic */ C658290PlA LIZ;

    @Override // X.InterfaceC661260Ppx
    public final InterfaceC661230Ppu LIZIZ() {
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        return new InterfaceC661230Ppu() { // from class: X.0PlJ
            @Override // X.InterfaceC661230Ppu
            public final boolean LIZ() {
                InterfaceC650530PWu interfaceC650530PWu;
                C658370PlI c658370PlI = this.LIZ;
                InterfaceC650530PWu interfaceC650530PWu2 = c658370PlI.LIZ.LIZ;
                if (interfaceC650530PWu2 == null || !interfaceC650530PWu2.isInRealTimeChorus() || (interfaceC650530PWu = c658370PlI.LIZ.LIZ) == null || !interfaceC650530PWu.LJIIL()) {
                    return false;
                }
                Ref.BooleanRef booleanRef2 = booleanRef;
                if (!booleanRef2.element) {
                    booleanRef2.element = true;
                    ToastUtil.centerToast(R.string.__res_0x7f11937b);
                    UtilityKotlinExtentionsKt.LJIIZILJ(PageSessionHandleDelay.DEFAULT, false, false, new ALambdaS846S0100000_15(booleanRef, 397));
                }
                return true;
            }
        };
    }

    @Override // X.InterfaceC661260Ppx
    public final int LIZJ() {
        InterfaceC650530PWu interfaceC650530PWu = this.LIZ.LIZ;
        if (interfaceC650530PWu != null) {
            return interfaceC650530PWu.LJJJIL();
        }
        return 100;
    }

    @Override // X.InterfaceC661260Ppx
    public final int LIZLLL() {
        InterfaceC650530PWu interfaceC650530PWu = this.LIZ.LIZ;
        if (interfaceC650530PWu != null) {
            return (int) interfaceC650530PWu.LIZJ();
        }
        return 50;
    }

    @Override // X.InterfaceC661260Ppx
    public final String LIZ() {
        InterfaceC650530PWu interfaceC650530PWu = this.LIZ.LIZ;
        if (interfaceC650530PWu != null && interfaceC650530PWu.isInRealTimeChorus()) {
            return C1621630sBy.LJJIII(R.string.__res_0x7f119e52);
        }
        return C1621630sBy.LJJIII(R.string.__res_0x7f119f36);
    }

    public C658370PlI(C658290PlA c658290PlA) {
        this.LIZ = c658290PlA;
    }

    @Override // X.InterfaceC661260Ppx
    public final void onProgressChanged(int i) {
        InterfaceC650530PWu interfaceC650530PWu = this.LIZ.LIZ;
        if (interfaceC650530PWu != null) {
            interfaceC650530PWu.LJJIJIIJIL(i, true, true);
        }
    }
}
