package X;

import android.text.TextUtils;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.base.core.service.depend.IGameJSBCallerListener;
import com.bytedance.android.gamecp.hybrid_impl.jsb.BindTencentGameRoleResultModel;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1HW7, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HW7 extends AbstractC1411280mih<C1HW6, BindTencentGameRoleResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        boolean zBooleanValue;
        C1HW6 params = (C1HW6) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String json = GsonProtectorUtils.toJson(new Gson(), params);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        C645650PEa.LIZ("bindTencentGameRole", json);
        if (TextUtils.isEmpty(params.LJI())) {
            BindTencentGameRoleResultModel bindTencentGameRoleResultModel = new BindTencentGameRoleResultModel();
            bindTencentGameRoleResultModel.LIZ(BindTencentGameRoleResultModel.Code.Success);
            bindTencentGameRoleResultModel.LIZJ("参数不合法，game id不能为空");
            C1HW9 c1hw9 = new C1HW9();
            c1hw9.LIZ(Boolean.FALSE);
            bindTencentGameRoleResultModel.LIZIZ(c1hw9);
            finishWithResult(bindTencentGameRoleResultModel);
            return;
        }
        if (!Intrinsics.areEqual(params.LJIIJJI(), Boolean.TRUE) && (TextUtils.isEmpty(params.LJIIIZ()) || TextUtils.isEmpty(params.LIZIZ()))) {
            BindTencentGameRoleResultModel bindTencentGameRoleResultModel2 = new BindTencentGameRoleResultModel();
            bindTencentGameRoleResultModel2.LIZ(BindTencentGameRoleResultModel.Code.Success);
            bindTencentGameRoleResultModel2.LIZJ("参数不合法，校验 scopes clientKey 字段");
            C1HW9 c1hw92 = new C1HW9();
            c1hw92.LIZ(Boolean.FALSE);
            bindTencentGameRoleResultModel2.LIZIZ(c1hw92);
            finishWithResult(bindTencentGameRoleResultModel2);
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("game_id", params.LJI());
        linkedHashMap.put("is_auth", params.LJIIJJI());
        linkedHashMap.put("scopes", params.LJIIIZ());
        linkedHashMap.put("role_update_time", params.LJII());
        linkedHashMap.put("client_key", params.LIZIZ());
        linkedHashMap.put("activity_id", params.LIZ());
        linkedHashMap.put("comment_id", params.LIZJ());
        linkedHashMap.put("route", params.LJIIIIZZ());
        linkedHashMap.put("common_params", params.LIZLLL());
        linkedHashMap.put("extra_params", params.LJFF());
        linkedHashMap.put("extra_attr", params.LJ());
        Boolean boolLJIIJ = params.LJIIJ();
        if (boolLJIIJ != null) {
            zBooleanValue = boolLJIIJ.booleanValue();
        } else {
            zBooleanValue = false;
        }
        linkedHashMap.put("single_platform", Boolean.valueOf(zBooleanValue));
        IGameCPService iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
        if (iGameCPService == null) {
            BindTencentGameRoleResultModel bindTencentGameRoleResultModel3 = new BindTencentGameRoleResultModel();
            bindTencentGameRoleResultModel3.LIZ(BindTencentGameRoleResultModel.Code.Success);
            bindTencentGameRoleResultModel3.LIZJ("service 未注入成功");
            C1HW9 c1hw93 = new C1HW9();
            c1hw93.LIZ(Boolean.FALSE);
            bindTencentGameRoleResultModel3.LIZIZ(c1hw93);
            finishWithResult(bindTencentGameRoleResultModel3);
            return;
        }
        iGameCPService.bindTencentGameRole(context.getContext(), linkedHashMap, new IGameJSBCallerListener() { // from class: X.1HW8
            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameJSBCallerListener
            public final void onSuccess(JSONObject jSONObject) {
                C1HW7 c1hw7 = this.LIZ;
                BindTencentGameRoleResultModel bindTencentGameRoleResultModel4 = new BindTencentGameRoleResultModel();
                bindTencentGameRoleResultModel4.LIZ(BindTencentGameRoleResultModel.Code.Success);
                C1HW9 c1hw94 = new C1HW9();
                c1hw94.LIZ(Boolean.TRUE);
                bindTencentGameRoleResultModel4.LIZIZ(c1hw94);
                c1hw7.finishWithResult(bindTencentGameRoleResultModel4);
            }

            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameJSBCallerListener
            public final void onError(String str) {
                C1HW7 c1hw7 = this.LIZ;
                BindTencentGameRoleResultModel bindTencentGameRoleResultModel4 = new BindTencentGameRoleResultModel();
                bindTencentGameRoleResultModel4.LIZ(BindTencentGameRoleResultModel.Code.Success);
                if (str == null) {
                    str = "unknown";
                }
                bindTencentGameRoleResultModel4.LIZJ(str);
                C1HW9 c1hw94 = new C1HW9();
                c1hw94.LIZ(Boolean.FALSE);
                bindTencentGameRoleResultModel4.LIZIZ(c1hw94);
                c1hw7.finishWithResult(bindTencentGameRoleResultModel4);
            }
        });
    }
}
