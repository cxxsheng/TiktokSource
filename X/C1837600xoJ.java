package X;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.service.model.AddGroupMemberParams;
import com.ss.android.ugc.aweme.im.service.service.IImGroupService;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS259S0300000_36;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0xoJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1837600xoJ extends AbstractC1565830qjy {
    public long a;

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return "requestJoinImGroup";
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1837600xoJ(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
    }

    public final Map<String, String> LIZLLL(JSONObject jSONObject) {
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            map.put(next, jSONObject.get(next).toString());
        }
        return map;
    }

    public final JSONObject LIZJ(int i, String str) {
        JSONObject jSONObjectPut = new JSONObject().put("data", new JSONObject().put("status_code", i).put("status_msg", str));
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    @Override // X.AbstractC1565830qjy
    public final void LIZIZ(JSONObject params, C1565820qjx iReturn) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        this.a = System.currentTimeMillis();
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (!platformAbility.getAccount().isLogin()) {
            JSONObject jSONObjectLIZJ = LIZJ(1, "");
            iReturn.onRawSuccess(jSONObjectLIZJ);
            C553401yz.LIZ(1, "requestJoinImGroup", System.currentTimeMillis() - this.a, String.valueOf(params), String.valueOf(jSONObjectLIZJ), null);
            return;
        }
        if (!platformAbility.getNetwork().LJIIJJI(platformAbility.getApplication().getApplicationContext())) {
            JSONObject jSONObjectLIZJ2 = LIZJ(2, "");
            iReturn.onRawSuccess(jSONObjectLIZJ2);
            C553401yz.LIZ(1, "requestJoinImGroup", System.currentTimeMillis() - this.a, String.valueOf(params), String.valueOf(jSONObjectLIZJ2), null);
            return;
        }
        params.optString("conversation_short_id");
        String strOptString = params.optString("conversation_id");
        params.optLong("apply_user_id");
        String strOptString2 = params.optString("enter_from");
        Context context = getContext();
        boolean zOptBoolean = params.optBoolean("is_from_enterprise");
        int iOptInt = params.optInt("source");
        String strOptString3 = params.optString("group_type");
        if (strOptString == null) {
            JSONObject jSONObjectLIZJ3 = LIZJ(-1, "conversationId is null");
            iReturn.onRawSuccess(jSONObjectLIZJ3);
            C553401yz.LIZ(1, "requestJoinImGroup", System.currentTimeMillis() - this.a, String.valueOf(params), String.valueOf(jSONObjectLIZJ3), null);
            return;
        }
        HashMap map = new HashMap();
        JSONObject jSONObjectOptJSONObject = params.optJSONObject("extension");
        JSONObject jSONObjectOptJSONObject2 = params.optJSONObject("log_extra");
        if (jSONObjectOptJSONObject != null) {
            map.putAll(LIZLLL(jSONObjectOptJSONObject));
        }
        if (jSONObjectOptJSONObject2 != null) {
            map.putAll(LIZLLL(jSONObjectOptJSONObject2));
        }
        if (zOptBoolean && context != null) {
            IMInternalProxy.get().getGroupService().LJJIJIIJIL(context, strOptString, iOptInt, map, new HashMap(), null, null, new ALambdaS259S0300000_36(this, iReturn, params, 4));
            return;
        }
        IImGroupService groupService = IMInternalProxy.get().getGroupService();
        AddGroupMemberParams addGroupMemberParams = new AddGroupMemberParams(strOptString);
        addGroupMemberParams.LIZ(map);
        addGroupMemberParams.LIZIZ(Long.valueOf(Long.parseLong(platformAbility.getAccount().getCurUserId())));
        addGroupMemberParams.LJII("RequestJoinImGroupMethod");
        addGroupMemberParams.LJIIIIZZ = strOptString2;
        Intrinsics.checkNotNull(strOptString2);
        addGroupMemberParams.LJI(strOptString2);
        addGroupMemberParams.LJIIIZ = strOptString3;
        addGroupMemberParams.LJII = new ALambdaS259S0300000_36(iReturn, this, params, 5);
        groupService.LJIIIIZZ(addGroupMemberParams);
    }
}
