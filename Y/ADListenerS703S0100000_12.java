package Y;

import X.C0HDD;
import X.C15IN;
import X.C1740710vI2;
import android.content.DialogInterface;
import com.ss.android.ugc.aweme.im.business.chat.feature.push.guide.ImOpenPushTipDialog;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuideManager;
import com.ss.android.ugc.aweme.profile.ui.CropActivity;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class ADListenerS703S0100000_12 implements DialogInterface.OnDismissListener {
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

    public static final void onDismiss$1(ADListenerS703S0100000_12 aDListenerS703S0100000_12, DialogInterface dialogInterface) {
        ((CropActivity) aDListenerS703S0100000_12.l0).getClass();
    }

    public static final void onDismiss$2(ADListenerS703S0100000_12 aDListenerS703S0100000_12, DialogInterface dialogInterface) {
        ((CropActivity) aDListenerS703S0100000_12.l0).H = false;
    }

    public ADListenerS703S0100000_12(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onDismiss$0(ADListenerS703S0100000_12 aDListenerS703S0100000_12, DialogInterface dialogInterface) {
        PushGuideManager.LIZ.getClass();
        PushGuideManager.LJI("push_remind_dialog");
        if (C0HDD.LIZJ(C1740710vI2.LIZJ()) && Intrinsics.areEqual(((ImOpenPushTipDialog) aDListenerS703S0100000_12.l0).isOpenOnClick, Boolean.FALSE)) {
            return;
        }
        ImOpenPushTipDialog.Companion.getClass();
        C15IN.LIZIZ("close", "unknown");
    }
}
