package Y;

import X.C2325851FuG;
import android.content.DialogInterface;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.middle.expend.DetailTextDialog;
import com.ss.android.ugc.aweme.sticker.types.DiyPropUploadPicHandler;
import com.ss.android.ugc.aweme.sticker.types.ar.uploadpicsticker.UploadPicStickerARPresenter;

/* loaded from: classes47.dex */
public class ADListenerS729S0100000_50 implements DialogInterface.OnDismissListener {
    public final int $t;
    public Object l0;

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        switch (this.$t) {
            case 0:
                onDismiss$0(this, dialogInterface);
                break;
            case 1:
                onDismiss$1(this, dialogInterface);
                break;
            case 2:
                onDismiss$2(this, dialogInterface);
                break;
        }
    }

    public static final void onDismiss$1(ADListenerS729S0100000_50 aDListenerS729S0100000_50, DialogInterface dialogInterface) {
        ((UploadPicStickerARPresenter) aDListenerS729S0100000_50.l0).LJJIIJ();
    }

    public static final void onDismiss$2(ADListenerS729S0100000_50 aDListenerS729S0100000_50, DialogInterface dialogInterface) {
        ((DiyPropUploadPicHandler) aDListenerS729S0100000_50.l0).LJJIIZI();
    }

    public ADListenerS729S0100000_50(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onDismiss$0(ADListenerS729S0100000_50 aDListenerS729S0100000_50, DialogInterface dialogInterface) {
        DetailTextDialog detailTextDialog = (DetailTextDialog) aDListenerS729S0100000_50.l0;
        ImmersionBar.with(detailTextDialog.activity, detailTextDialog).destroy();
        C2325851FuG dataPrinter = ((DetailTextDialog) aDListenerS729S0100000_50.l0).getDataPrinter();
        QmiHandler.removeCallbacksAndMessages2(dataPrinter.LIZIZ, null);
        dataPrinter.LIZJ = 0;
        dataPrinter.LIZLLL = null;
        dataPrinter.LJ = null;
        ((DetailTextDialog) aDListenerS729S0100000_50.l0).getTextRender().LIZ();
    }
}
