package com.bytedance.android.livesdk.castscreen.bytecast;

import X.C06HH;
import X.C1641006Nx;
import X.C1786206sL;
import X.InterfaceC1162204Zt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livehostapi.business.castscreen.ILiveCastSourceUIManager;
import com.bytedance.android.livesdkapi.bytecast.ILiveByteCastService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes34.dex */
public final class LiveByteCastService implements ILiveByteCastService {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(64));

    @Override // com.bytedance.android.livesdkapi.bytecast.ILiveByteCastService
    public final boolean isCasting() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
        C1641006Nx.h.getClass();
        C1641006Nx c1641006NxLIZ = C06HH.LIZ();
        if (c1641006NxLIZ != null && (interfaceC1162204ZtZk1 = c1641006NxLIZ.Zk1()) != null && interfaceC1162204ZtZk1.getValue().booleanValue()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.bytecast.ILiveByteCastService
    public final boolean LJJIJL(Room room) {
        return C1786206sL.LIZ(room, null);
    }

    @Override // com.bytedance.android.livesdkapi.bytecast.ILiveByteCastService
    public final void LJJJZ(HashMap<String, String> params) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        LIZIZ(params);
    }

    @Override // com.bytedance.android.livesdkapi.bytecast.ILiveByteCastService
    public final void appendCastSDKLogCommonParams(Map<String, String> params) throws JSONException {
        HashMap map;
        Intrinsics.checkNotNullParameter(params, "params");
        if ((params instanceof HashMap) && (map = (HashMap) params) != null) {
            LIZIZ(map);
        }
    }

    public final void LIZIZ(HashMap params) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        JSONObject jSONObject = new JSONObject();
        boolean zIsCasting = isCasting();
        TransmitHandler transmitHandler = UtilityKotlinExtentionsKt.LIZ;
        jSONObject.put("is_screencasting", zIsCasting ? 1 : 0);
        ILiveCastSourceUIManager iLiveCastSourceUIManager = (ILiveCastSourceUIManager) this.a.getValue();
        if (iLiveCastSourceUIManager != null) {
            iLiveCastSourceUIManager.appendCastSDKLogCommonParams("[default]", jSONObject);
        }
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (!params.containsKey(next)) {
                params.put(next, jSONObject.opt(next).toString());
            }
        }
    }
}
