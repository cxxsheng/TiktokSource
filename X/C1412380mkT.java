package X;

import com.bytedance.android.live.openplatform.api.IOpenPlatformAnchorService;
import com.bytedance.android.live.openplatform.api.IOpenPlatformAudienceService;
import com.bytedance.android.live.openplatform.api.IOpenPlatformService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.JsonObject;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mkT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1412380mkT extends AbstractC1409570mfw<C1412370mkS, Object> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        Map<String, String> commonEventParams;
        Object[] objArr;
        Set<String> setKeySet;
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        C1412370mkS params = (C1412370mkS) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1702306eoIsAnchor = roomContextLIZLLL.isAnchor()) != null && !interfaceC1702306eoIsAnchor.getValue().booleanValue()) {
            commonEventParams = ((IOpenPlatformService) ServiceManager.LJIIJ(IOpenPlatformAudienceService.class)).getCommonEventParams();
        } else {
            commonEventParams = ((IOpenPlatformService) ServiceManager.LJIIJ(IOpenPlatformAnchorService.class)).getCommonEventParams();
        }
        if (roomContextLIZLLL == null) {
            objArr = new Object[0];
        } else {
            objArr = new Class[]{Room.class, C274780Aj3.class};
        }
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        String strLIZ = params.LIZ();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (commonEventParams == null) {
            commonEventParams = MapsKt__MapsKt.emptyMap();
        }
        linkedHashMap.putAll(commonEventParams);
        JsonObject jsonObjectLIZIZ = params.LIZIZ();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        if (jsonObjectLIZIZ != null && (setKeySet = jsonObjectLIZIZ.keySet()) != null) {
            for (String str : setKeySet) {
                linkedHashMap2.put(str, jsonObjectLIZIZ.get(str).getAsString());
            }
        }
        linkedHashMap.putAll(linkedHashMap2);
        iLiveLoggerLIZLLL.sendLogNoPrefix(strLIZ, linkedHashMap, objArr);
        finishWithSuccess();
    }
}
