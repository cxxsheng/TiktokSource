package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mpN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1415420mpN extends AbstractC1409590mfy<C1415430mpO, Object> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        C1415430mpO params = (C1415430mpO) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
        if (iHostBusiness != null) {
            JsonObject jsonObject = new JsonObject();
            JsonArray jsonArray = new JsonArray();
            List<C1415440mpP> listLIZ = params.LIZ();
            if (listLIZ != null) {
                for (C1415440mpP c1415440mpP : listLIZ) {
                    JsonObject jsonObject2 = new JsonObject();
                    String strLIZ = c1415440mpP.LIZ();
                    if (strLIZ == null) {
                        strLIZ = "";
                    }
                    jsonObject2.addProperty("name", strLIZ);
                    jsonArray.add(jsonObject2);
                }
                jsonObject.add("topic_list", jsonArray);
                iHostBusiness.addTopicToPublish(jsonObject);
            } else {
                return;
            }
        }
        finishWithSuccess();
    }
}
