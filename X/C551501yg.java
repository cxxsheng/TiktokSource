package X;

import com.bytedance.android.blender.base.core.util.Logger;
import com.bytedance.android.ec.model.BlenderErrorResponse;
import com.bytedance.android.ec.model.BlenderResponse;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.JsonUtils;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.01yg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C551501yg extends AbstractC525701uW {
    public final Map<String, Object> LIZ(JSONObject jSONObject) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objOpt = jSONObject.opt(next);
            if (objOpt instanceof Long) {
                Intrinsics.checkNotNull(next);
                linkedHashMap.put(next, Long.valueOf(jSONObject.optLong(next)));
            } else if (objOpt instanceof Double) {
                Intrinsics.checkNotNull(next);
                linkedHashMap.put(next, Double.valueOf(jSONObject.optDouble(next)));
            } else if (objOpt instanceof Integer) {
                Intrinsics.checkNotNull(next);
                linkedHashMap.put(next, Integer.valueOf(jSONObject.optInt(next)));
            } else if (objOpt instanceof String) {
                Intrinsics.checkNotNull(next);
                String strOptString = jSONObject.optString(next);
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                linkedHashMap.put(next, strOptString);
            } else if (objOpt instanceof JSONObject) {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(next);
                if (jSONObjectOptJSONObject != null) {
                    Intrinsics.checkNotNull(next);
                    linkedHashMap.put(next, LIZ(jSONObjectOptJSONObject));
                }
            } else if (objOpt instanceof JSONArray) {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(next);
                if (jSONArrayOptJSONArray != null) {
                    Intrinsics.checkNotNull(next);
                    JsonUtils.INSTANCE.getClass();
                    linkedHashMap.put(next, JsonUtils.LIZ(jSONArrayOptJSONArray));
                }
            } else if (objOpt instanceof Boolean) {
                Intrinsics.checkNotNull(next);
                linkedHashMap.put(next, Boolean.valueOf(jSONObject.optBoolean(next)));
            }
        }
        return linkedHashMap;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.01uZ] */
    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, final CompletionBlock callback) {
        InterfaceC525801uX params = (InterfaceC525801uX) xBaseParamModel;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final String requestId = params.getBlenderPrefetchId();
        C553501z0 c553501z0 = C553501z0.LIZ;
        final ?? r1 = new InterfaceC551801yj() { // from class: X.01uZ
            @Override // X.InterfaceC551801yj
            public final void onSuccess() {
            }

            @Override // X.InterfaceC551801yj
            public final void onFailed(int i, String str) {
                CompletionBlock<InterfaceC525601uV> completionBlock = callback;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("HostLocationService Fail: ");
                sb.append(str);
                CompletionBlock.DefaultImpls.onFailure$default(completionBlock, i, StringBuilderCache.release(sb), null, 4, null);
            }

            @Override // X.InterfaceC551801yj
            public final void LIZ(JSONObject jSONObject, Integer num) {
                CompletionBlock<InterfaceC525601uV> completionBlock = callback;
                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC525601uV.class);
                C551501yg c551501yg = this;
                InterfaceC525601uV interfaceC525601uV = (InterfaceC525601uV) xBaseModelCreateXModel;
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                interfaceC525601uV.setData(c551501yg.LIZ(jSONObject));
                CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
            }
        };
        c553501z0.getClass();
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        C553501z0.LIZIZ(requestId, "blender_start_jsb");
        InterfaceC551801yj interfaceC551801yj = new InterfaceC551801yj() { // from class: X.01yh
            @Override // X.InterfaceC551801yj
            public final void onFailed(int i, String str) {
            }

            @Override // X.InterfaceC551801yj
            public final void onSuccess() {
            }

            @Override // X.InterfaceC551801yj
            public final void LIZ(JSONObject jSONObject, Integer num) {
                Map<String, String> map;
                try {
                    C553501z0 c553501z02 = C553501z0.LIZ;
                    String str = requestId;
                    c553501z02.getClass();
                    C553501z0.LIZIZ(str, "blender_end_jsb");
                    if (jSONObject != null) {
                        C551901yk c551901yk = (C551901yk) ((LinkedHashMap) C553501z0.LIZIZ).get(requestId);
                        JSONObject jSONObjectLJIJ = null;
                        if (c551901yk != null && (map = c551901yk.LIZ) != null) {
                            jSONObjectLJIJ = C337620D5h.LJIJ(map);
                        }
                        jSONObject.putOpt("timing_detail", jSONObjectLJIJ);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.bl.ba.co.hy.pre3.BlenderPrefetchUtil$getPrefetchData$1", "osu", "java/lang/Throwable", ProfileManager.VERSION);
                    Logger.LIZIZ("[blender][prefetch] put timing detail error", th);
                }
                r1.LIZ(jSONObject, num);
            }
        };
        Map<String, BlenderResponse> map = C551701yi.LIZ;
        BlenderResponse blenderResponse = (BlenderResponse) ((LinkedHashMap) map).get(requestId);
        String str = Logger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[blender][prefetch] requestId: ");
        sb.append(requestId);
        sb.append(" prefetch jsb start");
        Logger.LJ(StringBuilderCache.release(sb), "PrefetchJsbStart");
        if (blenderResponse == null) {
            C551701yi.LIZIZ.put(requestId, interfaceC551801yj);
            return;
        }
        map.remove(requestId);
        if (blenderResponse instanceof BlenderErrorResponse) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[blender][prefetch] requestId: ");
            sb2.append(requestId);
            sb2.append(" prefetch jsb run failed");
            Logger.LJ(StringBuilderCache.release(sb2), "PrefetchJsbRunInFailed");
            BlenderErrorResponse blenderErrorResponse = (BlenderErrorResponse) blenderResponse;
            Integer blenderErrorCode = blenderErrorResponse.getBlenderErrorCode();
            if (blenderErrorCode != null) {
                blenderErrorCode.intValue();
            }
            blenderErrorResponse.getBlenderErrorMessage();
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("[blender][prefetch] requestId: ");
        sb3.append(requestId);
        sb3.append(" prefetch jsb run success");
        Logger.LJ(StringBuilderCache.release(sb3), "PrefetchJsbRunInSuccess");
        interfaceC551801yj.LIZ(blenderResponse.getRawJson(), Integer.valueOf(C551701yi.LIZLLL));
    }
}
