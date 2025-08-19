package X;

import android.app.Activity;
import android.content.Context;
import com.bytedance.android.live.room.api.IMatchShareService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mg9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1409700mg9 extends AbstractC1409690mg8<C1409710mgA, Object> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        Activity activity;
        IMatchShareService iMatchShareService;
        boolean zBooleanValue;
        C1409710mgA params = (C1409710mgA) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        Context context2 = context.getContext();
        if ((context2 instanceof Activity) && (activity = (Activity) context2) != null && (iMatchShareService = (IMatchShareService) ServiceManager.getService(IMatchShareService.class)) != null) {
            Boolean boolLIZJ = params.LIZJ();
            if (boolLIZJ != null) {
                zBooleanValue = boolLIZJ.booleanValue();
            } else {
                zBooleanValue = false;
            }
            String strLIZ = params.LIZ();
            String str = "";
            if (strLIZ == null) {
                strLIZ = "";
            }
            String strLIZLLL = params.LIZLLL();
            if (strLIZLLL == null) {
                strLIZLLL = "";
            }
            String strLIZIZ = params.LIZIZ();
            if (strLIZIZ != null) {
                str = strLIZIZ;
            }
            iMatchShareService.launchMatchTicketShare(activity, zBooleanValue, strLIZ, strLIZLLL, str);
        }
        finishWithSuccess();
    }
}
