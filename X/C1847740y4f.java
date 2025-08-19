package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.fund.redpacket.livebridge.idl.GetIMGroupsListResultModel;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMInternalService;
import com.ss.android.ugc.aweme.im.service.IIMInternalService;
import com.ss.android.ugc.aweme.im.service.service.IImShareService;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS509S0200000_36;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y4f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1847740y4f extends AbstractC1412770ml6<C1847730y4e, GetIMGroupsListResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        int asInt;
        IImShareService shareService;
        IImShareService shareService2;
        JsonObject jsonObjectLIZ;
        JsonElement jsonElement;
        C1847730y4e params = (C1847730y4e) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        ArrayList arrayList = new ArrayList();
        try {
            jsonObjectLIZ = params.LIZ();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.red.liv461.bri.img12", "inv1", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (jsonObjectLIZ != null && (jsonElement = jsonObjectLIZ.get("limit")) != null) {
            asInt = jsonElement.getAsInt();
        } else {
            asInt = 20;
        }
        ALambdaS509S0200000_36 aLambdaS509S0200000_36 = new ALambdaS509S0200000_36(this, (C1847740y4f) arrayList, (List<C1847750y4g>) 11);
        String strLIZIZ = params.LIZIZ();
        if (Intrinsics.areEqual(strLIZIZ, "live")) {
            IIMInternalService iIMInternalServiceCreateIIMInternalServicebyMonsterPlugin = IMInternalService.createIIMInternalServicebyMonsterPlugin(false);
            if (iIMInternalServiceCreateIIMInternalServicebyMonsterPlugin != null && (shareService2 = iIMInternalServiceCreateIIMInternalServicebyMonsterPlugin.getShareService()) != null) {
                shareService2.LJIILIIL(asInt, aLambdaS509S0200000_36);
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(strLIZIZ, "all")) {
            IIMInternalService iIMInternalServiceCreateIIMInternalServicebyMonsterPlugin2 = IMInternalService.createIIMInternalServicebyMonsterPlugin(false);
            if (iIMInternalServiceCreateIIMInternalServicebyMonsterPlugin2 == null || (shareService = iIMInternalServiceCreateIIMInternalServicebyMonsterPlugin2.getShareService()) == null) {
                return;
            }
            shareService.LJJZZIII(asInt, aLambdaS509S0200000_36);
            return;
        }
        GetIMGroupsListResultModel getIMGroupsListResultModel = new GetIMGroupsListResultModel();
        getIMGroupsListResultModel.LIZ(GetIMGroupsListResultModel.Code.Success);
        getIMGroupsListResultModel.LIZIZ(new ArrayList());
        finishWithResult(getIMGroupsListResultModel);
    }
}
