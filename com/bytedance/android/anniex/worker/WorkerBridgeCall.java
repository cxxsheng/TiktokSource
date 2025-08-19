package com.bytedance.android.anniex.worker;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.PlatformType;
import com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall;
import com.bytedance.vmsdk.jsbridge.utils.JavaOnlyMap;
import com.bytedance.vmsdk.jsbridge.utils.ReadableMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class WorkerBridgeCall extends BaseBridgeCall<ReadableMap> {
    public final PlatformType LJJIJL;
    public final ReadableMap LJJIJLIJ;
    public final String LJJIL;

    @Override // com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall
    public final PlatformType LIZJ() {
        return this.LJJIJL;
    }

    @Override // com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall
    public final String LIZLLL() {
        return this.LJJIL;
    }

    @Override // com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall
    public final ReadableMap getParams() {
        return this.LJJIJLIJ;
    }

    @Override // com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall
    public final JSONObject LIZ() {
        JavaOnlyMap javaOnlyMap;
        JSONObject jSONObject;
        ReadableMap readableMap = this.LJJIJLIJ;
        if (!(readableMap instanceof JavaOnlyMap) || (javaOnlyMap = (JavaOnlyMap) readableMap) == null || (jSONObject = javaOnlyMap.toJSONObject()) == null) {
            return new JSONObject();
        }
        return jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkerBridgeCall(String methodName, ReadableMap readableMap) {
        super(methodName);
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        this.LJJIJL = PlatformType.WORKER;
        if (readableMap != null) {
            try {
                if (readableMap.hasKey("namespace")) {
                    String string = readableMap.getString("namespace");
                    Intrinsics.checkNotNullExpressionValue(string, "params.getString(LynxBridgeCall.NAME_SPACE)");
                    LJ(string);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ann1.wo.wor15", "unwra1p", "java/lang/Exception", ProfileManager.VERSION);
                readableMap = new JavaOnlyMap();
            }
        }
        if (readableMap != null) {
            if (readableMap.hasKey("data")) {
                readableMap = readableMap.getMap("data");
                if (readableMap == null) {
                    readableMap = new JavaOnlyMap();
                }
            }
        } else {
            readableMap = new JavaOnlyMap();
        }
        this.LJJIJLIJ = readableMap;
        this.LJJIL = "";
    }
}
