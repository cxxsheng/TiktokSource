package Y;

import X.C20202613uX;
import X.C20202813uZ;
import X.RunnableC20203313ue;
import android.content.DialogInterface;
import com.ss.android.ugc.aweme.listen.v2.view.ListenAwemeActivityV2;
import t.TimonTransmit;

/* loaded from: classes36.dex */
public class ADListenerS721S0100000_40 implements DialogInterface.OnDismissListener {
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
        }
    }

    public static final void onDismiss$1(ADListenerS721S0100000_40 aDListenerS721S0100000_40, DialogInterface dialogInterface) {
        ((ListenAwemeActivityV2) aDListenerS721S0100000_40.l0).finish();
    }

    public ADListenerS721S0100000_40(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onDismiss$0(ADListenerS721S0100000_40 aDListenerS721S0100000_40, DialogInterface dialogInterface) {
        RunnableC20203313ue runnableC20203313ue = C20202813uZ.c;
        if (runnableC20203313ue != null) {
            TimonTransmit.android_view_View_removeCallbacks(((C20202613uX) aDListenerS721S0100000_40.l0).LIZIZ, runnableC20203313ue);
        }
    }
}
