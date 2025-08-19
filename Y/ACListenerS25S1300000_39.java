package Y;

import X.AnonymousClass1231;
import X.C122J;
import X.C124W;
import X.C197326122f;
import X.C197347123a;
import X.C197349123c;
import X.C19758012Bz;
import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.business.IHostBusiness;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes35.dex */
public class ACListenerS25S1300000_39 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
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

    public static final void onClick$0(ACListenerS25S1300000_39 aCListenerS25S1300000_39, DialogInterface dialogInterface, int i) {
        C124W c124wLIZIZ;
        ((Ref.BooleanRef) aCListenerS25S1300000_39.l1).element = false;
        C19758012Bz c19758012Bz = ((AnonymousClass1231) aCListenerS25S1300000_39.l2).a;
        if (c19758012Bz != null && (c124wLIZIZ = C197349123c.LIZIZ(c19758012Bz)) != null) {
            c124wLIZIZ.LJL("livesdk_cg_screenshot_window_click", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("btn_type", "share")));
        }
        dialogInterface.dismiss();
        IHostBusiness hostBusiness = HostProxy.getHostService().getHostBusiness();
        FragmentActivity fragmentActivity = (FragmentActivity) aCListenerS25S1300000_39.l3;
        if (!(fragmentActivity instanceof Activity)) {
            fragmentActivity = null;
        }
        hostBusiness.LJ(fragmentActivity, aCListenerS25S1300000_39.s0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onClick$1(ACListenerS25S1300000_39 aCListenerS25S1300000_39, DialogInterface dialogInterface, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showGameUserPermissionDialog type=");
        sb.append(aCListenerS25S1300000_39.s0);
        sb.append(" 拒绝");
        C197347123a.LIZLLL("CGPermissionProvider", StringBuilderCache.release(sb));
        Dialog dialog = (Dialog) ((Ref.ObjectRef) aCListenerS25S1300000_39.l1).element;
        if (dialog != null) {
            C197326122f c197326122f = (C197326122f) aCListenerS25S1300000_39.l3;
            C122J.LIZIZ(dialog);
            c197326122f.d.remove(dialog);
        }
        ((Function1) aCListenerS25S1300000_39.l2).invoke(Boolean.FALSE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACListenerS25S1300000_39(String str, String str2, Ref.ObjectRef<Dialog> objectRef, Function1<? super Boolean, Unit> function1, C197326122f c197326122f) {
        this.$t = c197326122f;
        this.s0 = str;
        this.l1 = str2;
        this.l2 = objectRef;
        this.l3 = function1;
    }
}
