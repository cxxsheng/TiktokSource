package Y;

import X.C1HD6;
import X.C1HD8;
import X.C1HD9;
import android.content.DialogInterface;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.sdk.account.common.model.SendAuth$Response;
import com.ss.android.ugc.aweme.openauthorize.AwemeAuthSilentActivity;
import com.ss.android.ugc.aweme.openauthorize.AwemeAuthorizedActivity;
import java.util.HashMap;
import org.json.JSONException;

/* loaded from: classes48.dex */
public class ADListenerS442S0200000_51 implements DialogInterface.OnDismissListener {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) throws JSONException {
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

    public static final void onDismiss$0(ADListenerS442S0200000_51 aDListenerS442S0200000_51, DialogInterface dialogInterface) throws JSONException {
        ((AwemeAuthSilentActivity) aDListenerS442S0200000_51.l0).sendResponse((SendAuth$Response) aDListenerS442S0200000_51.l1);
    }

    public static final void onDismiss$1(ADListenerS442S0200000_51 aDListenerS442S0200000_51, DialogInterface dialogInterface) throws JSONException {
        ((AwemeAuthorizedActivity) aDListenerS442S0200000_51.l0).sendResponse((SendAuth$Response) aDListenerS442S0200000_51.l1);
    }

    public static final void onDismiss$2(ADListenerS442S0200000_51 aDListenerS442S0200000_51, DialogInterface dialogInterface) throws JSONException {
        C1HD6 c1hd6 = (C1HD6) aDListenerS442S0200000_51.l0;
        C1HD9 c1hd9 = (C1HD9) aDListenerS442S0200000_51.l1;
        c1hd6.getClass();
        BdpLogger.d("PopupManager", "onDismiss!!!");
        c1hd6.LIZJ = false;
        if (c1hd9 != null) {
            ((C1HD8) c1hd9).LIZ.callBackResult(new HashMap());
        }
    }

    public ADListenerS442S0200000_51(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
