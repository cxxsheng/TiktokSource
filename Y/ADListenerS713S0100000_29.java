package Y;

import X.C11F6;
import X.C11F7;
import X.C1351240l9r;
import X.C1351460lAD;
import X.C1377180lph;
import X.InterfaceC1377140lpd;
import android.content.DialogInterface;
import com.ss.android.ugc.aweme.detail.ultra.component.extra.LongPressComponent;
import com.ss.android.ugc.aweme.download.component_api.DownloadServiceManager;
import com.ss.android.ugc.aweme.feedliveshare.ui.FeedShareFragmentPanel;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;

/* loaded from: classes24.dex */
public class ADListenerS713S0100000_29 implements DialogInterface.OnDismissListener {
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
            case 3:
                onDismiss$3(this, dialogInterface);
                break;
            case 4:
                onDismiss$4(this, dialogInterface);
                break;
            case 5:
                onDismiss$5(this, dialogInterface);
                break;
            case 6:
                onDismiss$6(this, dialogInterface);
                break;
            case 7:
                onDismiss$7(this, dialogInterface);
                break;
        }
    }

    public ADListenerS713S0100000_29(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onDismiss$1(ADListenerS713S0100000_29 aDListenerS713S0100000_29, DialogInterface dialogInterface) {
        C1351240l9r c1351240l9r = (C1351240l9r) aDListenerS713S0100000_29.l0;
        int i = C1351240l9r.S;
        c1351240l9r.EV(true);
    }

    public static final void onDismiss$2(ADListenerS713S0100000_29 aDListenerS713S0100000_29, DialogInterface dialogInterface) {
        ((C1351240l9r) aDListenerS713S0100000_29.l0).EV(false);
    }

    public static final void onDismiss$3(ADListenerS713S0100000_29 aDListenerS713S0100000_29, DialogInterface dialogInterface) {
        ((LongPressComponent) aDListenerS713S0100000_29.l0).LJIJJ(true);
    }

    public static final void onDismiss$4(ADListenerS713S0100000_29 aDListenerS713S0100000_29, DialogInterface dialogInterface) {
        ((LongPressComponent) aDListenerS713S0100000_29.l0).LJIJJ(false);
    }

    public static final void onDismiss$5(ADListenerS713S0100000_29 aDListenerS713S0100000_29, DialogInterface dialogInterface) {
        InterfaceC1377140lpd interfaceC1377140lpd = (InterfaceC1377140lpd) aDListenerS713S0100000_29.l0;
        if (interfaceC1377140lpd != null) {
            ((C1377180lph) interfaceC1377140lpd).LIZIZ();
        }
    }

    public ADListenerS713S0100000_29(C1351240l9r c1351240l9r, int i) {
        this.$t = i;
        if (1 - i != 0) {
            this.l0 = c1351240l9r;
        } else {
            this.l0 = c1351240l9r;
        }
    }

    public static final void onDismiss$7(ADListenerS713S0100000_29 aDListenerS713S0100000_29, DialogInterface dialogInterface) {
        C11F6.a.getClass();
        C11F7.LIZ(false);
        DialogInterface.OnDismissListener onDismissListener = (DialogInterface.OnDismissListener) aDListenerS713S0100000_29.l0;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialogInterface);
        }
    }

    public static final void onDismiss$0(ADListenerS713S0100000_29 aDListenerS713S0100000_29, DialogInterface dialogInterface) {
        Integer num = (Integer) aDListenerS713S0100000_29.l0;
        if (num != null) {
            if (DownloadServiceManager.INSTANCE.getDownloadService().isDownloading(num.intValue())) {
                DownloadServiceManager.INSTANCE.getDownloadService().cancel(((Integer) aDListenerS713S0100000_29.l0).intValue());
            }
        }
    }

    public static final void onDismiss$6(ADListenerS713S0100000_29 aDListenerS713S0100000_29, DialogInterface dialogInterface) {
        FeedShareFragmentPanel feedShareFragmentPanel = (FeedShareFragmentPanel) aDListenerS713S0100000_29.l0;
        if (feedShareFragmentPanel.getActivity() != null) {
            CrashlyticsWrapper.log(4, "DislikeAwemeEvent", "FeedShareFragmentPanel post Event from exitDislikeMode");
            EventBusWrapper.post(new C1351460lAD(false, -1, feedShareFragmentPanel.getActivity().hashCode()));
        }
    }
}
