package X;

import com.bytedance.android.live.room.api.IMatchShareService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mhD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1410360mhD extends AbstractC1410120mgp<C1410370mhE, Object> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        IMatchShareService iMatchShareService;
        boolean zBooleanValue;
        C1410370mhE params = (C1410370mhE) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        List<String> listLIZLLL = params.LIZLLL();
        if (listLIZLLL != null && (iMatchShareService = (IMatchShareService) ServiceManager.getService(IMatchShareService.class)) != null) {
            Boolean boolLIZ = params.LIZ();
            if (boolLIZ != null) {
                zBooleanValue = boolLIZ.booleanValue();
            } else {
                zBooleanValue = false;
            }
            List<String> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listLIZLLL);
            String strLIZIZ = params.LIZIZ();
            String str = "";
            if (strLIZIZ == null) {
                strLIZIZ = "";
            }
            String strLIZJ = params.LIZJ();
            if (strLIZJ != null) {
                str = strLIZJ;
            }
            iMatchShareService.launchVsMultiPosterShare(zBooleanValue, mutableList, strLIZIZ, str);
        }
        finishWithSuccess();
    }
}
