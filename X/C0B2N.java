package X;

import Y.AConsumerS94S0100000_6;
import com.bytedance.android.live.commonui.LiveSettingKeys;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.eventbus.VSJumpCameraEvent;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import io.reactivex.Observable;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS479S0200000_6;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0B2N, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0B2N extends AbstractC287270B7q<C301930Blk, Object> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) throws NumberFormatException {
        AbstractC1816306xC abstractC1816306xC;
        long j;
        InterfaceC1162204Zt<Long> cameraId;
        Observable<Long> observableOnValueChanged;
        long j2;
        Map<String, String> map;
        String asString;
        String asString2;
        C301930Blk params = (C301930Blk) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        JsonObject jsonObjectLIZIZ = params.LIZIZ();
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        if (filter instanceof C274770Aj2) {
            abstractC1816306xC = (AbstractC1816306xC) filter;
        } else {
            abstractC1816306xC = null;
        }
        boolean z = false;
        if (abstractC1816306xC != null && (map = abstractC1816306xC.LIZ) != null && jsonObjectLIZIZ != null) {
            JsonElement jsonElement = jsonObjectLIZIZ.get("enter_from_merge");
            if (jsonElement != null) {
                asString = jsonElement.getAsString();
            } else {
                asString = null;
            }
            JsonElement jsonElement2 = jsonObjectLIZIZ.get("enter_method");
            if (jsonElement2 != null) {
                asString2 = jsonElement2.getAsString();
            } else {
                asString2 = null;
            }
            if (asString != null && asString.length() > 0) {
                map.put("enter_from_merge", asString);
            }
            if (asString2 != null && asString2.length() > 0) {
                map.put("enter_method", asString2);
            }
        }
        if (LiveSettingKeys.LIVE_MULTI_CAMERA_SERVICES.getValue().booleanValue()) {
            z = true;
        }
        if (z) {
            InterfaceC1129404Nd interfaceC1129404NdLIZ = C1756906nc.LIZ();
            if (interfaceC1129404NdLIZ != null) {
                String strLIZ = params.LIZ();
                if (strLIZ != null) {
                    j2 = Long.parseLong(strLIZ);
                } else {
                    j2 = 0;
                }
                interfaceC1129404NdLIZ.LLLLILI(Long.valueOf(j2), null, false, null, null);
            }
        } else {
            RxBus rxBusLIZJ = RxBus.LIZJ();
            VSJumpCameraEvent vSJumpCameraEvent = new VSJumpCameraEvent();
            String strLIZ2 = params.LIZ();
            if (strLIZ2 != null) {
                j = Long.parseLong(strLIZ2);
            } else {
                j = 0;
            }
            vSJumpCameraEvent.setCameraId(j);
            rxBusLIZJ.LIZ(vSJumpCameraEvent);
        }
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (cameraId = roomContextLIZLLL.getCameraId()) != null && (observableOnValueChanged = cameraId.onValueChanged()) != null) {
            observableOnValueChanged.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS479S0200000_6(params, this, 13), 24));
        }
    }
}
