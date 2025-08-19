package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.PlatformType;
import com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0pFC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1508310pFC extends BaseBridgeCall<ReadableMap> {
    public final ReadableMap LJJIJL;
    public final String LJJIJLIJ;
    public final PlatformType LJJIL;
    public final ReadableMap LJJIZ;
    public final String LJJJ;

    @Override // com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall
    public final PlatformType LIZJ() {
        return this.LJJIL;
    }

    @Override // com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall
    public final String LIZLLL() {
        return this.LJJJ;
    }

    @Override // com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall
    public final ReadableMap getParams() {
        return this.LJJIZ;
    }

    @Override // com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall
    public final JSONObject LIZ() {
        JavaOnlyMap javaOnlyMap;
        JSONObject jSONObject;
        ReadableMap readableMap = this.LJJIZ;
        if (!(readableMap instanceof JavaOnlyMap) || (javaOnlyMap = (JavaOnlyMap) readableMap) == null || (jSONObject = javaOnlyMap.toJSONObject()) == null) {
            return new JSONObject();
        }
        return jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1508310pFC(String methodName, ReadableMap readableMap, String pageUrl) {
        super(methodName);
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        this.LJJIJL = readableMap;
        this.LJJIJLIJ = pageUrl;
        this.LJJIL = PlatformType.LYNX;
        if (readableMap != null) {
            try {
                if (readableMap.hasKey("namespace")) {
                    String string = readableMap.getString("namespace");
                    Intrinsics.checkNotNullExpressionValue(string, "params.getString(NAME_SPACE)");
                    LJ(string);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.sd.xb.cn.pla.ly.lyn91", "unwra1p", "java/lang/Exception", ProfileManager.VERSION);
                readableMap = new JavaOnlyMap();
            }
        }
        if (readableMap != null && readableMap.hasKey("bigIntStrategy")) {
            this.LJJIIZ = readableMap.getInt("bigIntStrategy", 0);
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
        this.LJJIZ = readableMap;
        this.LJJJ = this.LJJIJLIJ;
    }
}
