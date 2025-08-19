package Y;

import X.C04YE;
import X.C271180AdF;
import android.content.DialogInterface;
import com.bytedance.android.live.broadcast.api.model.ToolbarPermissionAlertResponse;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Ref;

/* loaded from: classes51.dex */
public class ACListenerS534S0100000_5 implements DialogInterface.OnClickListener {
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
        }
    }

    public ACListenerS534S0100000_5(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onClick$1(ACListenerS534S0100000_5 aCListenerS534S0100000_5, DialogInterface dialogInterface, int i) {
        LiveDialog liveDialog = (LiveDialog) ((Ref.ObjectRef) aCListenerS534S0100000_5.l0).element;
        if (liveDialog != null) {
            liveDialog.dismiss();
        }
    }

    public static final void onClick$0(ACListenerS534S0100000_5 aCListenerS534S0100000_5, DialogInterface dialogInterface, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPermissionCheckResult: ");
        sb.append(((ToolbarPermissionAlertResponse) aCListenerS534S0100000_5.l0).a);
        ALogger.i("LiveToolbarPermissionCheckHelper", StringBuilderCache.release(sb));
        dialogInterface.dismiss();
    }

    public static final void onClick$2(ACListenerS534S0100000_5 aCListenerS534S0100000_5, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        ((C04YE) aCListenerS534S0100000_5.l0).accept(Boolean.FALSE);
        C271180AdF.LIZ("cancel");
    }

    public static final void onClick$3(ACListenerS534S0100000_5 aCListenerS534S0100000_5, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        ((C04YE) aCListenerS534S0100000_5.l0).accept(Boolean.FALSE);
        C271180AdF.LIZ("cancel");
    }
}
