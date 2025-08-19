package Y;

import X.C1499270p0c;
import android.content.DialogInterface;
import com.bytedance.sdk.xbridge.cn.runtime.depend.ShowActionSheetListener;
import com.ss.android.ugc.aweme.ad.container.container.AdContainerDialogFragment;

/* loaded from: classes26.dex */
public class ADListenerS715S0100000_31 implements DialogInterface.OnDismissListener {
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

    public ADListenerS715S0100000_31(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onDismiss$0(ADListenerS715S0100000_31 aDListenerS715S0100000_31, DialogInterface dialogInterface) {
        ((AdContainerDialogFragment) aDListenerS715S0100000_31.l0).setStatusBarColor(false);
    }

    public static final void onDismiss$1(ADListenerS715S0100000_31 aDListenerS715S0100000_31, DialogInterface dialogInterface) {
        ((ShowActionSheetListener) aDListenerS715S0100000_31.l0).onDismiss();
        C1499270p0c.LIZIZ("actionSheet dismiss callback");
    }

    public static final void onDismiss$2(ADListenerS715S0100000_31 aDListenerS715S0100000_31, DialogInterface dialogInterface) {
        ((com.bytedance.ies.xbridge.base.runtime.depend.ShowActionSheetListener) aDListenerS715S0100000_31.l0).onDismiss();
        C1499270p0c.LIZIZ("actionSheet dismiss callback");
    }
}
