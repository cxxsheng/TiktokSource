package Y;

import X.AnonymousClass1231;
import X.AnonymousClass1258;
import X.C122J;
import X.C124W;
import X.C19555711We;
import X.C19556011Wh;
import X.C19556211Wj;
import X.C19573211bD;
import X.C197349123c;
import X.C19758012Bz;
import X.InterfaceC19573911bK;
import X.InterfaceC197421125w;
import X.RunnableC19572311b4;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import com.bytedance.android.gamecp.download.api.model.DownloadAlertDialogInfo;
import com.ss.android.download.api.model.DownloadAlertDialogInfo;
import com.ss.android.downloadad.api.download.AdDownloadController;
import com.ss.android.downloadad.api.download.AdDownloadEventConfig;
import com.ss.android.downloadlib.TTDownloader;
import com.ss.android.ugc.aweme.utils.FactoryPermissionUtils;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Ref;

/* loaded from: classes35.dex */
public class ACListenerS561S0100000_39 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
            case 2:
                onClick$2(this, dialogInterface, i);
                break;
            case 3:
                onClick$3(this, dialogInterface, i);
                break;
            case 4:
                onClick$4(this, dialogInterface, i);
                break;
            case 5:
                onClick$5(this, dialogInterface, i);
                break;
            case 6:
                onClick$6(this, dialogInterface, i);
                break;
            case 7:
                onClick$7(this, dialogInterface, i);
                break;
            case 8:
                onClick$8(this, dialogInterface, i);
                break;
            case 9:
                onClick$9(this, dialogInterface, i);
                break;
            case 10:
                onClick$10(this, dialogInterface, i);
                break;
            case 11:
                onClick$11(this, dialogInterface, i);
                break;
            case 12:
                onClick$12(this, dialogInterface, i);
                break;
            case 13:
                onClick$13(this, dialogInterface, i);
                break;
            case 14:
                onClick$14(this, dialogInterface, i);
                break;
        }
    }

    public ACListenerS561S0100000_39(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public ACListenerS561S0100000_39(Activity activity, int i) {
        this.$t = i;
        if (4 - i != 0) {
            this.l0 = activity;
        } else {
            this.l0 = activity;
        }
    }

    public static final void onClick$0(ACListenerS561S0100000_39 aCListenerS561S0100000_39, DialogInterface dialogInterface, int i) {
        ((C19573211bD) aCListenerS561S0100000_39.l0).LJ();
    }

    public static final void onClick$11(ACListenerS561S0100000_39 aCListenerS561S0100000_39, DialogInterface dialogInterface, int i) {
        FactoryPermissionUtils.openSettingActivity((Activity) aCListenerS561S0100000_39.l0);
    }

    public static final void onClick$4(ACListenerS561S0100000_39 aCListenerS561S0100000_39, DialogInterface dialogInterface, int i) {
        FactoryPermissionUtils.openSettingActivity((Activity) aCListenerS561S0100000_39.l0);
    }

    public static final void onClick$1(ACListenerS561S0100000_39 aCListenerS561S0100000_39, DialogInterface dialogInterface, int i) {
        ((RunnableC19572311b4) aCListenerS561S0100000_39.l0).b.LIZIZ = false;
    }

    public static final void onClick$10(ACListenerS561S0100000_39 aCListenerS561S0100000_39, DialogInterface dialogInterface, int i) {
        InterfaceC19573911bK interfaceC19573911bK = ((DownloadAlertDialogInfo) aCListenerS561S0100000_39.l0).LJII;
        if (interfaceC19573911bK != null) {
            interfaceC19573911bK.onNegativeBtnClick(dialogInterface);
        }
    }

    public static final void onClick$13(ACListenerS561S0100000_39 aCListenerS561S0100000_39, DialogInterface dialogInterface, int i) {
        InterfaceC19573911bK interfaceC19573911bK = ((DownloadAlertDialogInfo) aCListenerS561S0100000_39.l0).LJII;
        if (interfaceC19573911bK != null) {
            interfaceC19573911bK.onNegativeBtnClick(dialogInterface);
        }
    }

    public static final void onClick$14(ACListenerS561S0100000_39 aCListenerS561S0100000_39, DialogInterface dialogInterface, int i) {
        InterfaceC19573911bK interfaceC19573911bK = ((DownloadAlertDialogInfo) aCListenerS561S0100000_39.l0).LJII;
        if (interfaceC19573911bK != null) {
            interfaceC19573911bK.onPositiveBtnClick(dialogInterface);
        }
    }

    public static final void onClick$2(ACListenerS561S0100000_39 aCListenerS561S0100000_39, DialogInterface dialogInterface, int i) {
        DownloadAlertDialogInfo.OnDialogStatusChangedListener onDialogStatusChangedListener = ((com.ss.android.download.api.model.DownloadAlertDialogInfo) aCListenerS561S0100000_39.l0).mDialogStatusChangedListener;
        if (onDialogStatusChangedListener != null) {
            onDialogStatusChangedListener.onPositiveBtnClick(dialogInterface);
        }
    }

    public static final void onClick$3(ACListenerS561S0100000_39 aCListenerS561S0100000_39, DialogInterface dialogInterface, int i) {
        DownloadAlertDialogInfo.OnDialogStatusChangedListener onDialogStatusChangedListener = ((com.ss.android.download.api.model.DownloadAlertDialogInfo) aCListenerS561S0100000_39.l0).mDialogStatusChangedListener;
        if (onDialogStatusChangedListener != null) {
            onDialogStatusChangedListener.onNegativeBtnClick(dialogInterface);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onClick$7(ACListenerS561S0100000_39 aCListenerS561S0100000_39, DialogInterface dialogInterface, int i) {
        Dialog dialog = (Dialog) ((Ref.ObjectRef) aCListenerS561S0100000_39.l0).element;
        if (dialog != null) {
            C122J.LIZIZ(dialog);
        }
    }

    public static final void onClick$8(ACListenerS561S0100000_39 aCListenerS561S0100000_39, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        DialogInterface.OnClickListener onClickListener = (DialogInterface.OnClickListener) aCListenerS561S0100000_39.l0;
        if (onClickListener != null) {
            onClickListener.onClick(dialogInterface, i);
        }
    }

    public static final void onClick$9(ACListenerS561S0100000_39 aCListenerS561S0100000_39, DialogInterface dialogInterface, int i) {
        InterfaceC19573911bK interfaceC19573911bK = ((com.bytedance.android.gamecp.download.api.model.DownloadAlertDialogInfo) aCListenerS561S0100000_39.l0).LJII;
        if (interfaceC19573911bK != null) {
            interfaceC19573911bK.onPositiveBtnClick(dialogInterface);
        }
    }

    public static final void onClick$12(ACListenerS561S0100000_39 aCListenerS561S0100000_39, DialogInterface dialogInterface, int i) {
        C19556211Wj c19556211Wj = (C19556211Wj) aCListenerS561S0100000_39.l0;
        C19556011Wh c19556011Wh = c19556211Wj.a;
        AdDownloadEventConfig adDownloadEventConfig = c19556211Wj.d;
        AdDownloadController adDownloadController = c19556211Wj.e;
        Context contextLJ = c19556011Wh.LJ();
        if (contextLJ != null) {
            TTDownloader tTDownloaderInst = TTDownloader.inst(contextLJ.getApplicationContext());
            C19555711We c19555711We = c19556011Wh.LJIIIZ;
            tTDownloaderInst.action(c19555711We.LJIIJ, c19555711We.LIZ, 2, adDownloadEventConfig, adDownloadController);
        }
    }

    public static final void onClick$5(ACListenerS561S0100000_39 aCListenerS561S0100000_39, DialogInterface dialogInterface, int i) {
        C124W c124wLIZJ;
        InterfaceC197421125w interfaceC197421125w = ((AnonymousClass1258) aCListenerS561S0100000_39.l0).LIZ;
        if (interfaceC197421125w != null && (c124wLIZJ = C197349123c.LIZJ(interfaceC197421125w)) != null) {
            c124wLIZJ.LJL("livesdk_cg_screenshot_window_click", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("btn_type", "close")));
        }
        dialogInterface.dismiss();
    }

    public static final void onClick$6(ACListenerS561S0100000_39 aCListenerS561S0100000_39, DialogInterface dialogInterface, int i) {
        C124W c124wLIZIZ;
        C19758012Bz c19758012Bz = ((AnonymousClass1231) aCListenerS561S0100000_39.l0).a;
        if (c19758012Bz != null && (c124wLIZIZ = C197349123c.LIZIZ(c19758012Bz)) != null) {
            c124wLIZIZ.LJL("livesdk_cg_screenshot_window_click", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("btn_type", "close")));
        }
        dialogInterface.dismiss();
    }
}
