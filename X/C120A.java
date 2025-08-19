package X;

import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.base.core.service.IGameCpCloudGameService;
import com.bytedance.android.live.browser.jsbridge.base.OpenXPlayRealNameAuthResultModel;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.120A, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C120A extends AbstractC1411840mjb<C120B, OpenXPlayRealNameAuthResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        String strLJ;
        String strLIZ;
        String strLIZIZ;
        String strLIZLLL;
        String strLJI;
        String strLJII;
        IGameCPService iGameCPService;
        IGameCpCloudGameService cloudGameService;
        long jLongValue;
        Long longOrNull;
        C120B params = (C120B) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("param ");
        sb.append(params);
        C1EWE.LIZIZ(4, "OpenXPlayRealNameAuthMethod", StringBuilderCache.release(sb));
        String strLIZJ = params.LIZJ();
        if (((strLIZJ == null || strLIZJ.length() == 0) && (((strLJ = params.LJ()) == null || strLJ.length() == 0) && (((strLIZ = params.LIZ()) == null || strLIZ.length() == 0) && (((strLIZIZ = params.LIZIZ()) == null || strLIZIZ.length() == 0) && (((strLIZLLL = params.LIZLLL()) == null || strLIZLLL.length() == 0) && (((strLJI = params.LJI()) == null || strLJI.length() == 0) && ((strLJII = params.LJII()) == null || strLJII.length() == 0))))))) || (iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class)) == null || (cloudGameService = iGameCPService.getCloudGameService()) == null) {
            return;
        }
        String strLJII2 = params.LJII();
        if (strLJII2 != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strLJII2)) != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        String strLIZJ2 = params.LIZJ();
        if (strLIZJ2 == null) {
            strLIZJ2 = "";
        }
        String strLIZLLL2 = params.LIZLLL();
        if (strLIZLLL2 == null) {
            strLIZLLL2 = "";
        }
        String strLIZ2 = params.LIZ();
        if (strLIZ2 == null) {
            strLIZ2 = "";
        }
        String strLIZIZ2 = params.LIZIZ();
        if (strLIZIZ2 == null) {
            strLIZIZ2 = "";
        }
        String strLJI2 = params.LJI();
        if (strLJI2 == null) {
            strLJI2 = "";
        }
        String strLJ2 = params.LJ();
        if (strLJ2 == null) {
            strLJ2 = "";
        }
        cloudGameService.openAuthExchange(jLongValue, strLIZJ2, strLIZLLL2, strLIZ2, strLIZIZ2, strLJI2, strLJ2, params.LJFF(), new ALambdaS899S0100000_15(this, 2));
    }
}
