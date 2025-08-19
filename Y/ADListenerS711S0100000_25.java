package Y;

import X.C1115670f1u;
import X.C1148410fsi;
import X.C856600XcF;
import android.app.Activity;
import android.content.DialogInterface;
import androidx.fragment.app.FragmentActivity;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.android.ug.legacy.bargain.BargainStartupDialogTask;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.ss.android.ugc.aweme.utils.ActivityStack;

/* loaded from: classes19.dex */
public class ADListenerS711S0100000_25 implements DialogInterface.OnDismissListener {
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
        }
    }

    public static final void onDismiss$1(ADListenerS711S0100000_25 aDListenerS711S0100000_25, DialogInterface dialogInterface) {
        ((C856600XcF) aDListenerS711S0100000_25.l0).LIZIZ();
    }

    public static final void onDismiss$3(ADListenerS711S0100000_25 aDListenerS711S0100000_25, DialogInterface dialogInterface) {
        ((C856600XcF) aDListenerS711S0100000_25.l0).LIZIZ();
    }

    public ADListenerS711S0100000_25(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onDismiss$2(ADListenerS711S0100000_25 aDListenerS711S0100000_25, DialogInterface dialogInterface) {
        C1148410fsi c1148410fsi = (C1148410fsi) aDListenerS711S0100000_25.l0;
        if (c1148410fsi != null) {
            c1148410fsi.LIZJ();
        }
    }

    public static final void onDismiss$4(ADListenerS711S0100000_25 aDListenerS711S0100000_25, DialogInterface dialogInterface) {
        C856600XcF c856600XcF = ((C1115670f1u) aDListenerS711S0100000_25.l0).c;
        if (c856600XcF != null) {
            c856600XcF.LIZIZ();
        }
    }

    public static final void onDismiss$0(ADListenerS711S0100000_25 aDListenerS711S0100000_25, DialogInterface dialogInterface) {
        FragmentActivity fragmentActivity;
        Task.delay(15000L).continueWith(new Continuation() { // from class: X.0erB
            @Override // bolts.Continuation
            public final Object then(Task task) {
                BargainStartupDialogTask.h.getClass();
                BargainStartupDialogTask.k = false;
                return 0;
            }
        });
        AhaUtil.Companion.activity().getClass();
        Activity mainActivity = ActivityStack.getMainActivity();
        if ((mainActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) mainActivity) != null) {
            Task.call(new ACallableS412S0100000_25(fragmentActivity, 1), Task.UI_THREAD_EXECUTOR);
        }
        ((C856600XcF) aDListenerS711S0100000_25.l0).LIZIZ();
    }
}
