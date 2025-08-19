package Y;

import X.C0SWU;
import X.C1773190w8Q;
import X.C726880SWl;
import android.content.Context;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.teen.edit.sticker.infosticker.StickerPinLoadingDialog;
import com.ss.android.ugc.aweme.teen.edit.sticker.utils.PinHelper;
import com.ss.android.ugc.tools.view.widget.CukaieToast;

/* loaded from: classes10.dex */
public class ARunnableS14S0110000_17 implements Runnable {
    public final int $t;
    public Object l0;
    public boolean z1 = true;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS14S0110000_17 aRunnableS14S0110000_17) {
        C0SWU c0swu = (C0SWU) aRunnableS14S0110000_17.l0;
        boolean z = aRunnableS14S0110000_17.z1;
        c0swu.LIZ.T.LIZIZ();
        c0swu.LIZ.LJIILJJIL(true);
        c0swu.LIZ.LIZIZ();
        c0swu.LIZ.c.invalidate();
        if (z) {
            Context context = c0swu.LIZ.g.getContext();
            CukaieToast.LJ.getClass();
            C1773190w8Q.LIZ(R.string.__res_0x7f112c1b, 0, context).LIZ();
        }
    }

    public static final void run$1(ARunnableS14S0110000_17 aRunnableS14S0110000_17) {
        StickerPinLoadingDialog stickerPinLoadingDialog;
        C726880SWl c726880SWl = (C726880SWl) aRunnableS14S0110000_17.l0;
        boolean z = aRunnableS14S0110000_17.z1;
        PinHelper pinHelper = c726880SWl.LIZ.L;
        StickerPinLoadingDialog stickerPinLoadingDialog2 = pinHelper.LJIIIZ;
        if (stickerPinLoadingDialog2 != null && stickerPinLoadingDialog2.isShowing() && (stickerPinLoadingDialog = pinHelper.LJIIIZ) != null) {
            stickerPinLoadingDialog.dismiss();
        }
        c726880SWl.LIZ.LJIIJJI(true);
        c726880SWl.LIZ.LIZIZ();
        c726880SWl.LIZ.b.invalidate();
        if (z) {
            DmtToast.makeNegativeToast(c726880SWl.LIZ.f.getContext(), R.string.__res_0x7f11881a).show();
        }
    }

    public ARunnableS14S0110000_17(C0SWU c0swu, int i) {
        this.$t = i;
        this.l0 = c0swu;
    }

    public ARunnableS14S0110000_17(C726880SWl c726880SWl, int i) {
        this.$t = i;
        this.l0 = c726880SWl;
    }
}
