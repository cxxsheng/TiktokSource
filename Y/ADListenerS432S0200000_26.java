package Y;

import X.InterfaceC1214530hbM;
import android.content.DialogInterface;
import com.ss.android.ugc.aweme.discover.widget.feelgood.ECSearchFeelGoodDialog;
import com.ss.android.ugc.aweme.search.feelgood.SearchFeelGoodDialog;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class ADListenerS432S0200000_26 implements DialogInterface.OnDismissListener {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        switch (this.$t) {
            case 0:
                onDismiss$0(this, dialogInterface);
                break;
            case 1:
                onDismiss$1(this, dialogInterface);
                break;
        }
    }

    public static final void onDismiss$0(ADListenerS432S0200000_26 aDListenerS432S0200000_26, DialogInterface dialogInterface) {
        Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.widget.feelgood.ECSearchFeelGoodDialog");
        ECSearchFeelGoodDialog eCSearchFeelGoodDialog = (ECSearchFeelGoodDialog) dialogInterface;
        eCSearchFeelGoodDialog.release();
        InterfaceC1214530hbM interfaceC1214530hbM = (InterfaceC1214530hbM) aDListenerS432S0200000_26.l0;
        if (interfaceC1214530hbM != null) {
            interfaceC1214530hbM.LIZLLL(eCSearchFeelGoodDialog.getSurveyResult());
        }
        ECSearchFeelGoodDialog.isShowing = false;
    }

    public static final void onDismiss$1(ADListenerS432S0200000_26 aDListenerS432S0200000_26, DialogInterface dialogInterface) {
        Intrinsics.checkNotNull(dialogInterface, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.feelgood.SearchFeelGoodDialog");
        SearchFeelGoodDialog searchFeelGoodDialog = (SearchFeelGoodDialog) dialogInterface;
        searchFeelGoodDialog.release();
        InterfaceC1214530hbM interfaceC1214530hbM = (InterfaceC1214530hbM) aDListenerS432S0200000_26.l0;
        if (interfaceC1214530hbM != null) {
            interfaceC1214530hbM.LIZLLL(searchFeelGoodDialog.getSurveyResult());
        }
        SearchFeelGoodDialog.isShowing = false;
    }

    public ADListenerS432S0200000_26(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
