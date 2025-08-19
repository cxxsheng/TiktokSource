package Y;

import android.content.DialogInterface;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes34.dex */
public class ACListenerS199S0000000_3 implements DialogInterface.OnClickListener {
    public final int $t;

    public static final void onClick$5(ACListenerS199S0000000_3 aCListenerS199S0000000_3, DialogInterface dialogInterface, int i) {
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                dialogInterface.dismiss();
                break;
            case 1:
                dialogInterface.dismiss();
                break;
            case 2:
                onClick$2(this, dialogInterface, i);
                break;
            case 3:
                dialogInterface.dismiss();
                break;
            case 4:
                dialogInterface.dismiss();
                break;
            case 5:
                onClick$5(this, dialogInterface, i);
                break;
        }
    }

    public ACListenerS199S0000000_3(int i) {
        this.$t = i;
    }

    public static final void onClick$2(ACListenerS199S0000000_3 aCListenerS199S0000000_3, DialogInterface dialogInterface, int i) {
        try {
            dialogInterface.dismiss();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.uti.syn5", "lam51ssywardia9", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
