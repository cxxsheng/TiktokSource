package Y;

import X.C1424690n4K;
import X.C1431040nEZ;
import X.C1462070o2c;
import X.C1465310o7q;
import X.C1474650oMu;
import X.C1475040oNX;
import android.content.DialogInterface;
import com.bytedance.android.live.broadcastgame.opengame.openapi.OpenApiErrorInfo;
import com.bytedance.android.live.broadcastgame.opengame.service.OpenPlatformMonitorService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public class ACListenerS75S1100000_30 implements DialogInterface.OnClickListener {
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
        }
    }

    public ACListenerS75S1100000_30(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }

    public static final void onClick$1(ACListenerS75S1100000_30 aCListenerS75S1100000_30, DialogInterface dialogInterface, int i) {
        ((C1424690n4K) aCListenerS75S1100000_30.l1).LJFF(aCListenerS75S1100000_30.s0, "click", "cancel");
        dialogInterface.dismiss();
    }

    public static final void onClick$0(ACListenerS75S1100000_30 aCListenerS75S1100000_30, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        C1475040oNX c1475040oNX = (C1475040oNX) aCListenerS75S1100000_30.l1;
        OpenApiErrorInfo openApiErrorInfo = OpenApiErrorInfo.PAY_CANCEL;
        c1475040oNX.LJIJJ(openApiErrorInfo, aCListenerS75S1100000_30.s0, R.string.__res_0x7f11a8f3);
        C1465310o7q.LJFF("PayMethodV3", "cancel pay");
        OpenPlatformMonitorService openPlatformMonitorService = (OpenPlatformMonitorService) ((C1475040oNX) aCListenerS75S1100000_30.l1).b.getService(OpenPlatformMonitorService.class);
        ((C1475040oNX) aCListenerS75S1100000_30.l1).getClass();
        OpenPlatformMonitorService.LJIIIZ(openPlatformMonitorService, "payDiamondsV3", 1);
        C1431040nEZ.LIZLLL(((C1475040oNX) aCListenerS75S1100000_30.l1).b, 2, openApiErrorInfo, null, 0);
        C1474650oMu c1474650oMu = ((C1475040oNX) aCListenerS75S1100000_30.l1).h;
        String str = c1474650oMu.LJFF;
        String strValueOf = String.valueOf(c1474650oMu.LJ);
        String currentUserIdStr = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
        Intrinsics.checkNotNullExpressionValue(currentUserIdStr, "getCurrentUserIdStr(...)");
        C1462070o2c.LJII(str, strValueOf, currentUserIdStr, "cancel");
    }
}
