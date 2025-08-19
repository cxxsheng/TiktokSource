package Y;

import X.C1351460lAD;
import X.C1679070tgc;
import X.C1883160yzn;
import android.content.DialogInterface;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.impl.UIKitEventMonitorHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;

/* loaded from: classes45.dex */
public class ADListenerS103S0101000_4 implements DialogInterface.OnDismissListener {
    public final int $t;
    public int i1;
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

    public static final void onDismiss$1(ADListenerS103S0101000_4 aDListenerS103S0101000_4, DialogInterface dialogInterface) {
        int iHashCode;
        C1679070tgc c1679070tgc = (C1679070tgc) aDListenerS103S0101000_4.l0;
        int i = aDListenerS103S0101000_4.i1;
        c1679070tgc.getClass();
        FragmentActivity activity = c1679070tgc.getActivity();
        if (activity != null) {
            iHashCode = activity.hashCode();
        } else {
            iHashCode = 0;
        }
        EventBusWrapper.post(new C1351460lAD(false, i, 0, iHashCode));
    }

    public static final void onDismiss$2(ADListenerS103S0101000_4 aDListenerS103S0101000_4, DialogInterface dialogInterface) {
        int iHashCode;
        C1679070tgc c1679070tgc = (C1679070tgc) aDListenerS103S0101000_4.l0;
        int i = aDListenerS103S0101000_4.i1;
        c1679070tgc.getClass();
        FragmentActivity activity = c1679070tgc.getActivity();
        if (activity != null) {
            iHashCode = activity.hashCode();
        } else {
            iHashCode = 0;
        }
        EventBusWrapper.post(new C1351460lAD(false, i, 0, iHashCode));
    }

    public static final void onDismiss$0(ADListenerS103S0101000_4 aDListenerS103S0101000_4, DialogInterface dialogInterface) {
        int i;
        C1883160yzn c1883160yzn = ((CreativeStyleProgressBuilder) aDListenerS103S0101000_4.l0).LIZ;
        int i2 = c1883160yzn.LJIIL;
        String str = c1883160yzn.LIZJ;
        if (c1883160yzn.LIZIZ) {
            i = 2;
        } else {
            i = 1;
        }
        UIKitEventMonitorHelper.LIZIZ(2, i2, i, aDListenerS103S0101000_4.i1, str);
        DialogInterface.OnDismissListener onDismissListener = ((CreativeStyleProgressBuilder) aDListenerS103S0101000_4.l0).LIZ.LJ;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialogInterface);
        }
    }

    public ADListenerS103S0101000_4(Object obj, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.i1 = i;
    }
}
