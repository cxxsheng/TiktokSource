package Y;

import X.AnonymousClass1258;
import X.C124W;
import X.C197349123c;
import X.InterfaceC197421125w;
import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import com.bytedance.android.gamecp.base.core.service.depend.CloudGameCloseReason;
import com.bytedance.android.gamecp.base.core.service.depend.CloudGameCloseStatus;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.business.IHostBusiness;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudGameDialogHelper;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Ref;

/* loaded from: classes35.dex */
public class ACListenerS63S1200000_39 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onClick$0(ACListenerS63S1200000_39 aCListenerS63S1200000_39, DialogInterface dialogInterface, int i) {
        C124W c124wLIZJ;
        InterfaceC197421125w interfaceC197421125w = ((CloudGameDialogHelper) aCListenerS63S1200000_39.l1).a.LIZ;
        if (interfaceC197421125w != null && (c124wLIZJ = C197349123c.LIZJ(interfaceC197421125w)) != null) {
            c124wLIZJ.LJLI("normal_quit_window", "quit");
        }
        Dialog dialog = (Dialog) ((Ref.ObjectRef) aCListenerS63S1200000_39.l2).element;
        if (dialog != null) {
            dialog.dismiss();
        }
        InterfaceC197421125w interfaceC197421125w2 = ((CloudGameDialogHelper) aCListenerS63S1200000_39.l1).a.LIZ;
        if (interfaceC197421125w2 != null) {
            interfaceC197421125w2.LJJIIZ(CloudGameCloseReason.Companion.fromSuc(aCListenerS63S1200000_39.s0, CloudGameCloseStatus.USER_STOP));
        }
    }

    public static final void onClick$1(ACListenerS63S1200000_39 aCListenerS63S1200000_39, DialogInterface dialogInterface, int i) {
        Object objContext;
        C124W c124wLIZJ;
        ((Ref.BooleanRef) aCListenerS63S1200000_39.l1).element = false;
        InterfaceC197421125w interfaceC197421125w = ((AnonymousClass1258) aCListenerS63S1200000_39.l2).LIZ;
        if (interfaceC197421125w != null && (c124wLIZJ = C197349123c.LIZJ(interfaceC197421125w)) != null) {
            c124wLIZJ.LJL("livesdk_cg_screenshot_window_click", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("btn_type", "share")));
        }
        dialogInterface.dismiss();
        IHostBusiness hostBusiness = HostProxy.getHostService().getHostBusiness();
        InterfaceC197421125w interfaceC197421125w2 = ((AnonymousClass1258) aCListenerS63S1200000_39.l2).LIZ;
        Activity activity = null;
        if (interfaceC197421125w2 != null) {
            objContext = interfaceC197421125w2.context();
        } else {
            objContext = null;
        }
        if (objContext instanceof Activity) {
            activity = (Activity) objContext;
        }
        hostBusiness.LJ(activity, aCListenerS63S1200000_39.s0);
    }

    public ACListenerS63S1200000_39(Object obj, String str, Object obj2, int i) {
        this.$t = i;
        this.l1 = obj;
        this.l2 = obj2;
        this.s0 = str;
    }
}
