package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.external.IUIService;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0KJe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C519590KJe extends C0KJG {
    public static final /* synthetic */ int d = 0;

    public static boolean LJ(C0KJI c0kji) {
        String string;
        Object obj;
        Map<String, Object> config = c0kji.getConfig();
        if (config == null || (obj = config.get("editorUIType")) == null || (string = obj.toString()) == null) {
            string = "";
        }
        return Intrinsics.areEqual("mango", string);
    }

    public static String LIZLLL(Context context, String str) {
        if (!C1900090zR6.LJIILL(str)) {
            String strLJIIJ = C1900090zR6.LJIIJ(context, str);
            Intrinsics.checkNotNull(strLJIIJ);
            return strLJIIJ;
        }
        return str;
    }

    public static void LIZIZ(AsyncAVService asyncAVService, String str) {
        IUIService iUIServiceUiService;
        IComposerService iComposerServiceComposerService;
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("creationId", str);
        jsonObject.addProperty("creationType", (Number) 0);
        String string = jsonObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Event event = new Event("AWEIMCoverCreationPublish", System.currentTimeMillis(), null);
        event.setMapParams(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("result", string)));
        EventCenter.enqueueEvent(event);
        if (asyncAVService != null && (iUIServiceUiService = asyncAVService.uiService()) != null && (iComposerServiceComposerService = iUIServiceUiService.composerService()) != null) {
            iComposerServiceComposerService.unRegisterFlowControlCallback("XStartIMCameraMethod.callback");
        }
    }

    public static Map LIZ(String str, String str2, Map map) {
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                if (entry.getValue() instanceof String) {
                    Object key = entry.getKey();
                    Object value = entry.getValue();
                    Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.String");
                    linkedHashMap.put(key, (String) value);
                }
            }
            linkedHashMap.put("button_name", str);
            linkedHashMap.put("page", str2);
            linkedHashMap.put("params_for_activity", "2025mango");
            return linkedHashMap;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fun.red.xb.idl.xst", "bubasep", "java/lang/Throwable", ProfileManager.VERSION);
            C1AYN.LJIIJ("startIMCamera", "trackParams", map.toString());
            return new LinkedHashMap();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01b9  */
    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext r32, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel r33, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock r34) {
        /*
            Method dump skipped, instructions count: 452
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C519590KJe.handle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock):void");
    }

    public static void LJFF(int i, String str, String str2, String str3) {
        C1AYN.LJIIIIZZ(i, "startIMCamera", str, str2, str3);
    }

    public static void LIZJ(AsyncAVService asyncAVService, String str, JsonArray jsonArray, JsonArray jsonArray2, JsonArray jsonArray3, String str2) {
        int i;
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("creationId", str);
        if (jsonArray.size() > 0) {
            i = 2;
        } else if (jsonArray2.size() > 0 && jsonArray3.size() > 0) {
            i = 1;
        } else if (jsonArray.size() > 0 && jsonArray2.size() > 0 && jsonArray3.size() > 0) {
            i = 3;
        } else {
            i = 0;
        }
        jsonObject.addProperty("creationType", Integer.valueOf(i));
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.add("image", jsonArray);
        jsonObject2.add(UGCMonitor.TYPE_VIDEO, jsonArray2);
        jsonObject2.add("videoInfo", jsonArray3);
        if (str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
            jsonObject2.addProperty("stickerId", str2);
        }
        jsonObject.add("creationModel", jsonObject2);
        String string = jsonObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Event event = new Event("AWEIMCoverCreationPublish", System.currentTimeMillis(), null);
        event.setMapParams(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("result", string)));
        EventCenter.enqueueEvent(event);
        asyncAVService.uiService().composerService().unRegisterFlowControlCallback("XStartIMCameraMethod.callback");
    }
}
