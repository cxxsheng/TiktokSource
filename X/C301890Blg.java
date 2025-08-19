package X;

import com.bytedance.android.live.browser.jsbridge.base.CreateVipEmojiByTemplateResultModel;
import com.bytedance.android.live.profit.api.IProfitServiceExternal;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Blg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C301890Blg extends AbstractC301900Blh<C301910Bli, CreateVipEmojiByTemplateResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        C301910Bli params = (C301910Bli) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        IProfitServiceExternal iProfitServiceExternal = (IProfitServiceExternal) ServiceManager.LJIIJ(IProfitServiceExternal.class);
        String strLIZIZ = params.LIZIZ();
        String str = "";
        if (strLIZIZ == null) {
            strLIZIZ = "";
        }
        String strLIZ = params.LIZ();
        if (strLIZ != null) {
            str = strLIZ;
        }
        iProfitServiceExternal.showVipEmojiTemplatePanel(strLIZIZ, str);
        CreateVipEmojiByTemplateResultModel createVipEmojiByTemplateResultModel = new CreateVipEmojiByTemplateResultModel();
        createVipEmojiByTemplateResultModel.LIZ(CreateVipEmojiByTemplateResultModel.Code.Success);
        createVipEmojiByTemplateResultModel.LIZIZ("success");
        finishWithResult(createVipEmojiByTemplateResultModel);
    }
}
