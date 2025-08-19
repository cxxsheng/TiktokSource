package X;

import androidx.fragment.app.FragmentActivity;
import com.minigame.merge.miniapp.game.health.ui.AbsDialog;
import com.minigame.merge.miniapp.game.health.ui.dialog.PromptDialog;
import com.minigame.merge.miniapp.game.health.ui.dialog.verifyinput.VerifyInputDialog;
import com.minigame.merge.miniapp.popup.BdpPopupService;
import com.ss.android.ugc.aweme.R;
import java.lang.ref.WeakReference;

/* renamed from: X.0wly, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1797710wly extends AbstractC1797810wm8 {
    public WeakReference<? extends AbsDialog> LIZIZ;

    public C1797710wly(C1797990wmQ c1797990wmQ) {
        super(c1797990wmQ);
    }

    public final void LIZ(AbsDialog absDialog, boolean z, String str, final InterfaceC1797370wlQ interfaceC1797370wlQ, final InterfaceC1797370wlQ interfaceC1797370wlQ2) {
        FragmentActivity currentActivity;
        CharSequence charSequenceLJIJJLI;
        if ((absDialog == null || (currentActivity = absDialog.getActivity()) == null) && (currentActivity = this.LIZ.LJIIJJI.getCurrentActivity()) == null) {
            interfaceC1797370wlQ.LIZ(null);
            return;
        }
        if ("api".equals(str)) {
            charSequenceLJIJJLI = C496360JRv.LJIJJLI(R.string.__res_0x7f11587e);
        } else {
            charSequenceLJIJJLI = C496360JRv.LJIJJLI(R.string.__res_0x7f11587d);
        }
        PromptDialog promptDialogNewInst = PromptDialog.newInst(charSequenceLJIJJLI, C496360JRv.LJIJJLI(R.string.__res_0x7f11587c), C496360JRv.LJIJJLI(R.string.__res_0x7f11587a), C496360JRv.LJIJJLI(R.string.__res_0x7f11587b), (byte) 0);
        promptDialogNewInst.clickLeft(new InterfaceC1797370wlQ() { // from class: X.0wm7
            @Override // X.InterfaceC1797370wlQ
            public final void LIZ(AbsDialog absDialog2) {
                absDialog2.dismissAllowingStateLoss();
                InterfaceC1797370wlQ interfaceC1797370wlQ3 = interfaceC1797370wlQ;
                if (interfaceC1797370wlQ3 != null) {
                    interfaceC1797370wlQ3.LIZ(absDialog2);
                }
            }
        });
        promptDialogNewInst.clickRight(new InterfaceC1797370wlQ() { // from class: X.0wm6
            @Override // X.InterfaceC1797370wlQ
            public final void LIZ(AbsDialog absDialog2) {
                absDialog2.dismissAllowingStateLoss();
                InterfaceC1797370wlQ interfaceC1797370wlQ3 = interfaceC1797370wlQ2;
                if (interfaceC1797370wlQ3 != null) {
                    interfaceC1797370wlQ3.LIZ(absDialog2);
                }
            }
        });
        if (absDialog instanceof VerifyInputDialog) {
            ((VerifyInputDialog) absDialog).markShowRetainDialog(7);
            absDialog.dismissAllowingStateLoss();
            BdpPopupService bdpPopupService = (BdpPopupService) this.LIZ.LJIIJ.getService(BdpPopupService.class);
            InterfaceC1797330wlM.LLLZZ.getClass();
            bdpPopupService.submit(new C1797280wlH(promptDialogNewInst, currentActivity, C0JJS.LJ));
        } else {
            if (absDialog != null) {
                if (!z) {
                    absDialog.fadeOut();
                } else {
                    absDialog.hideDialogView();
                }
            }
            promptDialogNewInst.show(currentActivity);
        }
        this.LIZIZ = new WeakReference<>(promptDialogNewInst);
        this.LIZ.LJIIL.mpCertAskShow(z, str);
    }
}
