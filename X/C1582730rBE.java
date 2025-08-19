package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.interactivity.comment.newinput.framework.InputFunctionEnum;
import com.bytedance.android.livesdk.interactivity.comment.newinput.framework.InputFunctionManager;
import com.bytedance.android.livesdk.interactivity.comment.newinput.framework.InputSectionType;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rBE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1582730rBE implements InterfaceC1582650rB6<C1582740rBF, InterfaceC1582380rAf> {
    public static final C1582430rAk LJ = new InterfaceC1582380rAf() { // from class: X.0rAk
        @Override // X.InterfaceC1582380rAf
        public final void LJIILJJIL(int i) {
        }

        @Override // X.InterfaceC1582380rAf
        public final boolean LJIILLIIL() {
            return true;
        }
    };
    public AbstractC1582200rAN LIZ;
    public C1582740rBF LIZIZ;
    public final C1582790rBK LIZJ = new InterfaceC1582380rAf() { // from class: X.0rBK
        @Override // X.InterfaceC1582380rAf
        public final boolean LJIILLIIL() {
            C1582740rBF c1582740rBF = this.LIZ.LIZIZ;
            if (c1582740rBF != null) {
                return c1582740rBF.j;
            }
            return true;
        }

        @Override // X.InterfaceC1582380rAf
        public final void LJIILJJIL(int i) {
            InputFunctionManager inputFunctionManager;
            View view;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            View view2;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            C1582740rBF c1582740rBF = this.LIZ.LIZIZ;
            if (c1582740rBF != null && (inputFunctionManager = c1582740rBF.i) != null) {
                InputFunctionEnum function = InputFunctionEnum.ChatInputCarrier_Audio;
                Intrinsics.checkNotNullParameter(function, "function");
                for (Map.Entry<InputFunctionEnum, InterfaceC1582810rBM> entry : inputFunctionManager.c.entrySet()) {
                    if (entry.getKey() == function && (view2 = entry.getValue().getView()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.e7a)) != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackgroundResource(i);
                    }
                }
                for (Map.Entry<InputFunctionEnum, InterfaceC1582810rBM> entry2 : inputFunctionManager.d.entrySet()) {
                    if (entry2.getKey() == function && (view = entry2.getValue().getView()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e7a)) != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(i);
                    }
                }
            }
        }
    };
    public final InputSectionType LIZLLL = InputSectionType.CONTROL_PORTRAIT;

    @Override // X.InterfaceC1582650rB6
    public final void LIZ() {
    }

    @Override // X.InterfaceC1582650rB6
    public final void LJ() {
    }

    @Override // X.InterfaceC1582650rB6
    public final void LJFF() {
    }

    @Override // X.InterfaceC1582650rB6
    public final void LJI(boolean z) {
    }

    @Override // X.InterfaceC1582650rB6
    public final InputSectionType LIZIZ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC1582650rB6
    public final AbstractC1581920r9v LIZJ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1582650rB6
    public final void LIZLLL() {
        InputFunctionManager inputFunctionManager;
        C1582740rBF c1582740rBF = this.LIZIZ;
        if (c1582740rBF != null && (inputFunctionManager = c1582740rBF.i) != null) {
            inputFunctionManager.c.clear();
            inputFunctionManager.d.clear();
            Iterator it = ((ArrayList) inputFunctionManager.f).iterator();
            while (it.hasNext()) {
                ((InterfaceC1582810rBM) it.next()).LIZJ(inputFunctionManager.a);
            }
            ((ArrayList) inputFunctionManager.f).clear();
            inputFunctionManager.g.clear();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x055a  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0573  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x00f7 A[EDGE_INSN: B:281:0x00f7->B:45:0x00f7 BREAK  A[LOOP:8: B:32:0x00bc->B:285:0x00bc], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0161  */
    /* JADX WARN: Type inference failed for: r6v8, types: [X.0rBB, X.0rBO] */
    @Override // X.InterfaceC1582650rB6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View LJII(X.AbstractC1582200rAN r23) {
        /*
            Method dump skipped, instructions count: 1745
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1582730rBE.LJII(X.0rAN):android.view.View");
    }
}
