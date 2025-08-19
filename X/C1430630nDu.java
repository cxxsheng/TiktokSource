package X;

import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.scope.BroadcastGlobalScope;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.event.OpenStickerEventKt;
import com.bytedance.android.livesdk.config.setting.NewBroadcastSharedConfig;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0nDu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1430630nDu extends BaseStatelessMethod<C0G01, JSONObject> {
    public static List LJIIIIZZ(JsonObject jsonObject) {
        if (jsonObject == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        JsonArray asJsonArray = jsonObject.getAsJsonArray("highlight");
        if (asJsonArray != null) {
            Iterator<JsonElement> it = asJsonArray.iterator();
            while (it.hasNext()) {
                String asString = it.next().getAsString();
                Intrinsics.checkNotNullExpressionValue(asString, "getAsString(...)");
                arrayList.add(asString);
            }
        }
        return arrayList;
    }

    public static void LJIIIZ(int i, C0G01 c0g01) {
        if (!Intrinsics.areEqual(c0g01.LIZ(), "newbie_task")) {
            return;
        }
        if (NewBroadcastSharedConfig.LIZ()) {
            BroadcastGlobalScope.Companion companion = BroadcastGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            InterfaceC1430650nDw interfaceC1430650nDw = (InterfaceC1430650nDw) ScopeManager.LJFF(companion, InterfaceC1430650nDw.class);
            if (interfaceC1430650nDw != null) {
                interfaceC1430650nDw.markEnterSceneFromJsb(i);
                return;
            }
            return;
        }
        IBroadcastService iBroadcastService = (IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class);
        if (iBroadcastService == null) {
            return;
        }
        iBroadcastService.markEnterSceneFromJsb(i);
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
    public final JSONObject invoke(C0G01 c0g01, CallContext callcontext) {
        Object c1430690nE0;
        String asString;
        JsonObject jsonObjectLIZIZ;
        JsonElement jsonElement;
        int asInt;
        JsonObject jsonObjectLIZIZ2;
        JsonElement jsonElement2;
        JsonObject jsonObjectLIZIZ3;
        JsonElement jsonElement3;
        C0G01 param = c0g01;
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(callcontext, "callcontext");
        String strLIZJ = param.LIZJ();
        int iHashCode = strLIZJ.hashCode();
        boolean z = true;
        int asInt2 = 0;
        if (iHashCode != -1897185795) {
            if (iHashCode != -1624529469) {
                if (iHashCode != 3579) {
                    if (iHashCode == 1787165519 && strLIZJ.equals("pkStartDialog")) {
                        JsonObject jsonObjectLIZIZ4 = param.LIZIZ();
                        if (jsonObjectLIZIZ4 != null && jsonObjectLIZIZ4.has("selectTopPanel") && (jsonObjectLIZIZ3 = param.LIZIZ()) != null && (jsonElement3 = jsonObjectLIZIZ3.get("selectTopPanel")) != null) {
                            asInt = jsonElement3.getAsInt();
                        } else {
                            asInt = -1;
                        }
                        JsonObject jsonObjectLIZIZ5 = param.LIZIZ();
                        if (jsonObjectLIZIZ5 != null && jsonObjectLIZIZ5.has("tabIndex") && (jsonObjectLIZIZ2 = param.LIZIZ()) != null && (jsonElement2 = jsonObjectLIZIZ2.get("tabIndex")) != null) {
                            asInt2 = jsonElement2.getAsInt();
                        }
                        ((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getPanelServiceExternal().LIZIZ(asInt2, asInt);
                    }
                    return null;
                }
                if (strLIZJ.equals("pk")) {
                    if (!param.LIZIZ().has("position") || (jsonObjectLIZIZ = param.LIZIZ()) == null || (jsonElement = jsonObjectLIZIZ.get("position")) == null || (asString = jsonElement.getAsString()) == null) {
                        asString = "";
                    }
                    ((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getPanelServiceExternal().LIZ(asString);
                    return null;
                }
            } else if (strLIZJ.equals("link_list")) {
                if (param.LIZIZ() == null || !param.LIZIZ().has("highlight") || param.LIZIZ().get("highlight").getAsJsonArray() == null) {
                    z = false;
                }
                ((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getPanelServiceExternal().LIZLLL(z);
                return null;
            }
        } else if (strLIZJ.equals("startPk")) {
            ((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getPanelServiceExternal().LIZJ();
            LJIIIZ(17, param);
            return null;
        }
        String strLIZJ2 = param.LIZJ();
        switch (strLIZJ2.hashCode()) {
            case -1890252483:
                if (strLIZJ2.equals("sticker")) {
                    c1430690nE0 = new OpenStickerEventKt(null);
                    break;
                }
                return null;
            case -1393028996:
                if (strLIZJ2.equals("beauty")) {
                    c1430690nE0 = new C1430690nE0(0);
                    break;
                }
                return null;
            case -810698576:
                if (strLIZJ2.equals("decoration")) {
                    c1430690nE0 = new C07BQ(LJIIIIZZ(param.LIZIZ()));
                    break;
                }
                return null;
            case -365719550:
                if (strLIZJ2.equals("audienceConnection")) {
                    c1430690nE0 = new C1430690nE0(1);
                    LJIIIZ(19, param);
                    break;
                }
                return null;
            case -195439392:
                if (strLIZJ2.equals("bgMusic")) {
                    c1430690nE0 = new C1430690nE0(3);
                    LJIIIZ(14, param);
                    break;
                }
                return null;
            case 3449699:
                strLIZJ2.equals("prop");
                return null;
            case 155698919:
                if (strLIZJ2.equals("gameCenter")) {
                    c1430690nE0 = new C1430680nDz(LJIIIIZZ(param.LIZIZ()));
                    LJIIIZ(15, param);
                    break;
                }
                return null;
            case 545099575:
                if (strLIZJ2.equals("gesture_magic")) {
                    c1430690nE0 = new C1430660nDx();
                    break;
                }
                return null;
            case 747804969:
                if (strLIZJ2.equals("position")) {
                    c1430690nE0 = new C1430690nE0(2);
                    break;
                }
                return null;
            case 1224424441:
                if (strLIZJ2.equals("webview")) {
                    JsonObject jsonObjectLIZIZ6 = param.LIZIZ();
                    Intrinsics.checkNotNullExpressionValue(jsonObjectLIZIZ6.get("type").toString(), "toString(...)");
                    Intrinsics.checkNotNullExpressionValue(jsonObjectLIZIZ6.get("url").toString(), "toString(...)");
                    jsonObjectLIZIZ6.get("level").getAsInt();
                    c1430690nE0 = new C1417050ms0();
                    break;
                }
                return null;
            case 1260517896:
                if (strLIZJ2.equals("room_intro")) {
                    c1430690nE0 = new C1430690nE0(4);
                    break;
                }
                return null;
            default:
                return null;
        }
        RxBus.LIZJ().LIZ(c1430690nE0);
        return null;
    }
}
