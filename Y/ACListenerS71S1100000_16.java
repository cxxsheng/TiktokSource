package Y;

import X.C2274291DtI;
import X.C683540Qkn;
import X.C683740Ql7;
import X.C692310Qyw;
import X.C776220UQf;
import android.app.Activity;
import android.content.DialogInterface;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.ecommerce.record.ui.permission.ECRecordPermissionComponentV2;
import com.ss.android.ugc.aweme.out.AVExternalServiceImpl;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionMob;
import com.ss.android.ugc.aweme.shortvideo.scan.permission.RecordPermissionMob;
import com.ss.android.ugc.aweme.shortvideo.ui.component.RecordPermissionComponent;
import com.ss.android.ugc.route_monitor.impl.route_out.control.RouteOutCertDataHelper;
import java.util.Map;
import kotlin.Lazy;

/* loaded from: classes9.dex */
public class ACListenerS71S1100000_16 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l1;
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
            case 2:
                onClick$2(this, dialogInterface, i);
                break;
            case 3:
                onClick$3(this, dialogInterface, i);
                break;
        }
    }

    public ACListenerS71S1100000_16(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }

    public static final void onClick$0(ACListenerS71S1100000_16 aCListenerS71S1100000_16, DialogInterface dialogInterface, int i) {
        if (((Boolean) ((ECRecordPermissionComponentV2) aCListenerS71S1100000_16.l1).f9664t.getValue()).booleanValue()) {
            AVExternalServiceImpl.LIZ().openPlatformRecordEventService().postOpenPlatformEvent(new C683740Ql7("Success"));
        }
        CreativePermissionManager.LJJ(((ECRecordPermissionComponentV2) aCListenerS71S1100000_16.l1).e, null);
        Lazy lazy = CreativePermissionMob.LIZ;
        String str = aCListenerS71S1100000_16.s0;
        if (str == null) {
            str = "";
        }
        CreativePermissionMob.LJFF(str, "unknown");
    }

    public static final void onClick$1(ACListenerS71S1100000_16 aCListenerS71S1100000_16, DialogInterface dialogInterface, int i) {
        if (C776220UQf.LIZ()) {
            RouteOutCertDataHelper.INSTANCE.notifyRouteOutCertId("107843842", (Map<String, ? extends Object>) null, (Activity) null, (Map<String, ? extends Object>) null);
        }
        CreativePermissionManager.LJJ(C2274291DtI.LJ((C683540Qkn) aCListenerS71S1100000_16.l1), null);
        Lazy lazy = RecordPermissionMob.LIZ;
        String str = aCListenerS71S1100000_16.s0;
        if (str == null) {
            str = "";
        }
        RecordPermissionMob.LIZLLL(str, "unknown");
    }

    public static final void onClick$3(ACListenerS71S1100000_16 aCListenerS71S1100000_16, DialogInterface dialogInterface, int i) {
        if (((Boolean) ((RecordPermissionComponent) aCListenerS71S1100000_16.l1).A.getValue()).booleanValue()) {
            AVExternalServiceImpl.LIZ().openPlatformRecordEventService().postOpenPlatformEvent(new C683740Ql7("Success"));
        }
        CreativePermissionManager.LJJ(((RecordPermissionComponent) aCListenerS71S1100000_16.l1).e, aCListenerS71S1100000_16.s0);
        Lazy lazy = CreativePermissionMob.LIZ;
        String str = aCListenerS71S1100000_16.s0;
        if (str == null) {
            str = "";
        }
        CreativePermissionMob.LJFF(str, "unknown");
    }

    public static final void onClick$2(ACListenerS71S1100000_16 aCListenerS71S1100000_16, DialogInterface dialogInterface, int i) {
        if (((Boolean) ((RecordPermissionComponent) aCListenerS71S1100000_16.l1).A.getValue()).booleanValue()) {
            AVExternalServiceImpl.LIZ().openPlatformRecordEventService().postOpenPlatformEvent(new C683740Ql7("No album permissions"));
        }
        if (C692310Qyw.LIZ(((RecordPermissionComponent) aCListenerS71S1100000_16.l1).getShortVideoContext()) && TextUtils.equals(aCListenerS71S1100000_16.s0, "mic") && CreativePermissionManager.LJ(1, ((RecordPermissionComponent) aCListenerS71S1100000_16.l1).e)) {
            ((RecordPermissionComponent) aCListenerS71S1100000_16.l1).getClass();
            ((RecordPermissionComponent) aCListenerS71S1100000_16.l1).uf();
        }
    }
}
