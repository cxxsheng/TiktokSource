package X;

import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcastgame.api.model.InteractID;
import com.bytedance.android.live.broadcastgame.api.model.ReloadPanelType;
import com.bytedance.android.live.liveinteract.api.utils.LiveSeiUtil;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0n3l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1424340n3l extends AbstractC1410110mgo<C1424350n3m, Object> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        JsonElement jsonElement;
        boolean zCloseInteractPluginCard;
        JsonElement jsonElement2;
        JsonObject jsonObjectLIZJ;
        JsonElement jsonElement3;
        C1424350n3m params = (C1424350n3m) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String strLIZIZ = params.LIZIZ();
        if (Intrinsics.areEqual(strLIZIZ, "open")) {
            JsonObject jsonObjectLIZJ2 = params.LIZJ();
            if (jsonObjectLIZJ2 != null && (jsonElement2 = jsonObjectLIZJ2.get("schema_url")) != null) {
                String asString = null;
                if (C04YG.LIZLLL(RoomContext.R9, null, 0L, 3) == null) {
                    LJIIIIZZ(jsonElement2, params, null);
                    return;
                }
                try {
                    jsonObjectLIZJ = params.LIZJ();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.j.new.ope168", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                }
                if (jsonObjectLIZJ != null && (jsonElement3 = jsonObjectLIZJ.get("interact_app_id")) != null) {
                    asString = jsonElement3.getAsString();
                    if (asString == null) {
                        finishWithFailure();
                    }
                } else {
                    finishWithFailure();
                }
                LJIIIIZZ(jsonElement2, params, asString);
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(strLIZIZ, "close")) {
            JsonObject jsonObjectLIZJ3 = params.LIZJ();
            if (jsonObjectLIZJ3 == null || (jsonElement = jsonObjectLIZJ3.get("interact_app_id")) == null) {
                return;
            }
            IBroadcastService iBroadcastService = (IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class);
            if (iBroadcastService != null) {
                zCloseInteractPluginCard = iBroadcastService.closeInteractPluginCard(jsonElement.getAsString(), true);
            } else {
                zCloseInteractPluginCard = false;
            }
            RxBus rxBusLIZJ = RxBus.LIZJ();
            String asString2 = jsonElement.getAsString();
            Intrinsics.checkNotNullExpressionValue(asString2, "getAsString(...)");
            rxBusLIZJ.LIZ(new C1463170o4O(asString2, ReloadPanelType.FROM_CAHCE, false, false, 4));
            if (zCloseInteractPluginCard) {
                finishWithSuccess();
                return;
            } else {
                finishWithFailure();
                return;
            }
        }
        finishWithFailure(new Throwable("Unsupported operation type"));
    }

    public final void LJIIIIZZ(JsonElement jsonElement, C1424350n3m c1424350n3m, String str) {
        String strOptString;
        String strOptString2;
        String strOptString3;
        String strLIZ;
        JsonObject jsonObjectLIZJ;
        JsonElement jsonElement2;
        String asString;
        IBroadcastService iBroadcastService = (IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (c1424350n3m != null && (jsonObjectLIZJ = c1424350n3m.LIZJ()) != null && (jsonElement2 = jsonObjectLIZJ.get("relate_effect_id")) != null && (asString = jsonElement2.getAsString()) != null) {
            linkedHashMap.put("relate_effect_id", asString);
        }
        String str2 = "";
        if (c1424350n3m == null || (strLIZ = c1424350n3m.LIZ()) == null) {
            strOptString = "";
            strOptString2 = "";
            strOptString3 = "";
        } else {
            try {
                JSONObject rawSeiJsonObject = LiveSeiUtil.INSTANCE.getRawSeiJsonObject(strLIZ);
                String strOptString4 = rawSeiJsonObject.optString("upload_score_id");
                Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
                try {
                    strOptString = rawSeiJsonObject.optString("event_page");
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    try {
                        strOptString3 = rawSeiJsonObject.optString("interact_tool_name");
                        Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                        try {
                            strOptString2 = rawSeiJsonObject.optString("interact_tool_info");
                            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                            str2 = strOptString4;
                        } catch (Exception e) {
                            e = e;
                            strOptString2 = "";
                            str2 = strOptString;
                            strOptString = str2;
                            str2 = strOptString4;
                            CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.j.new.ope168", "openPluginMiniApp", "java/lang/Exception", ProfileManager.VERSION);
                            if (iBroadcastService == null) {
                            }
                            finishWithFailure();
                        }
                    } catch (Exception e2) {
                        e = e2;
                        strOptString2 = "";
                        strOptString3 = "";
                    }
                } catch (Exception e3) {
                    e = e3;
                    strOptString2 = "";
                    strOptString3 = "";
                }
            } catch (Exception e4) {
                e = e4;
                strOptString = "";
                strOptString2 = "";
                strOptString3 = "";
            }
        }
        if (iBroadcastService == null && iBroadcastService.openPluginMiniApp(jsonElement.getAsString(), str, str2, linkedHashMap)) {
            if (str != null && iBroadcastService != null) {
                int value = InteractID.InteractMiniApp.getValue();
                if (!IsNotNullOrEmptyKt.isNotNullOrEmpty(strOptString)) {
                    strOptString = "interactive_extension_detailpage";
                }
                iBroadcastService.putInteractToolsMobInfo(str, new C1425110n50(strOptString3, value, strOptString, strOptString2));
            }
            finishWithSuccess();
            return;
        }
        finishWithFailure();
    }
}
