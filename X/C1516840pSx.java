package X;

import com.bytedance.android.anniex.utils.LynxViexExtKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.lynx.util.JsonConvertHelper;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.TemplateData;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pSx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1516840pSx {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String eventName, Object obj, LynxView lynxView, String bid, String sessionId) throws JSONException {
        Object objCreateFailure;
        String strValueOf;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        TemplateData templateDataFromMap = null;
        if (Intrinsics.areEqual(eventName, "__updateData")) {
            if (obj != null) {
                if (obj instanceof CharSequence) {
                    strValueOf = String.valueOf(obj);
                } else if (obj instanceof JSONObject) {
                    strValueOf = String.valueOf(((JSONObject) obj).put("bullet_update_type", 1));
                } else if (obj instanceof JSONArray) {
                    strValueOf = String.valueOf(obj);
                } else if (obj instanceof ReadableMap) {
                    JsonConvertHelper.INSTANCE.getClass();
                    strValueOf = String.valueOf(JsonConvertHelper.LIZJ((ReadableMap) obj).put("bullet_update_type", 1));
                } else {
                    if (!(obj instanceof ReadableArray)) {
                        return;
                    }
                    JsonConvertHelper.INSTANCE.getClass();
                    strValueOf = String.valueOf(JsonConvertHelper.LIZIZ((ReadableArray) obj));
                }
                if (strValueOf != null) {
                    lynxView.updateData(strValueOf);
                    return;
                }
                return;
            }
            return;
        }
        if (Intrinsics.areEqual("__updateTemplateData", eventName)) {
            if (obj != null && (obj instanceof LynxInitDataWrapper)) {
                LynxInitDataWrapper lynxInitDataWrapper = (LynxInitDataWrapper) obj;
                String str = lynxInitDataWrapper.LIZIZ;
                if (str != null) {
                    templateDataFromMap = TemplateData.fromString(str);
                    for (Map.Entry<String, Object> entry : lynxInitDataWrapper.getDataProxy().entrySet()) {
                        if (templateDataFromMap != null) {
                            templateDataFromMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                } else {
                    templateDataFromMap = TemplateData.fromMap(lynxInitDataWrapper.getDataProxy());
                }
                if (lynxInitDataWrapper.LIZ()) {
                    if (templateDataFromMap != null) {
                        templateDataFromMap.markReadOnly();
                        templateDataFromMap.put("bullet_update_type", 1);
                    }
                } else if (templateDataFromMap != null) {
                    templateDataFromMap.put("bullet_update_type", 1);
                }
            }
            lynxView.updateData(templateDataFromMap);
            return;
        }
        JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
        JSONObject jSONObject = new JSONObject();
        if (obj != null) {
            if (!(obj instanceof CharSequence) && !(obj instanceof JSONObject) && !(obj instanceof JSONArray)) {
                if (obj instanceof ReadableMap) {
                    JsonConvertHelper.INSTANCE.getClass();
                    jSONObject.put("data", JsonConvertHelper.LIZJ((ReadableMap) obj));
                } else if (obj instanceof ReadableArray) {
                    JsonConvertHelper.INSTANCE.getClass();
                    jSONObject.put("data", JsonConvertHelper.LIZIZ((ReadableArray) obj));
                } else {
                    jSONObject.put("data", new JSONObject());
                }
            } else {
                jSONObject.put("data", obj);
            }
        }
        C1516850pSy c1516850pSy = new C1516850pSy(sessionId);
        jSONObject.put("containerID", c1516850pSy.LIZ);
        jSONObject.put("protocolVersion", c1516850pSy.LIZIZ);
        if (Intrinsics.areEqual(bid, "webcast")) {
            jSONObject.put("code", 1);
        }
        try {
            javaOnlyArray.pushMap(JsonConvertHelper.INSTANCE.jsonToReact(jSONObject));
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ann1.abi.EventHelper", "sendEventCompatible", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            HybridLogger hybridLogger = HybridLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("error===>");
            sb.append(thM1869exceptionOrNullimpl.getMessage());
            hybridLogger.e("EventHelper", StringBuilderCache.release(sb), null, null);
        }
        LynxViexExtKt.sendGlobalEventInternal(lynxView, eventName, javaOnlyArray);
    }
}
