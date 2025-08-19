package Y;

import X.C826300WMv;
import android.content.DialogInterface;
import android.widget.ImageView;
import com.bytedance.bdturing.verify.RiskControlService;
import com.ss.android.ugc.aweme.compliance.business.privacydialog.manager.PrivacyDialogManager;

/* loaded from: classes14.dex */
public class ADListenerS293S0000000_20 implements DialogInterface.OnDismissListener {
    public final int $t;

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
                RiskControlService.m376startVerifyV1$lambda1(dialogInterface);
                break;
        }
    }

    public ADListenerS293S0000000_20(int i) {
        this.$t = i;
    }

    public static final void onDismiss$0(ADListenerS293S0000000_20 aDListenerS293S0000000_20, DialogInterface dialogInterface) {
        PrivacyDialogManager.LIZ.LJIIIZ(dialogInterface);
    }

    public static final void onDismiss$1(ADListenerS293S0000000_20 aDListenerS293S0000000_20, DialogInterface dialogInterface) {
        ImageView imageView = C826300WMv.LIZIZ;
        if (imageView != null) {
            imageView.clearAnimation();
        }
    }
}
