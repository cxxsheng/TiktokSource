package X;

import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS132S0400000_12;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Ka4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C524010Ka4 extends AbstractC523990Ka2 {
    public C19761912Dm d;
    public InterfaceC524000Ka3 e;
    public IBDXBridgeContext f;
    public CompletionBlock<InterfaceC516350K6s> g;
    public long h = System.currentTimeMillis();
    public long i = System.currentTimeMillis();
    public long j = System.currentTimeMillis();

    public final JSONObject LIZ() throws JSONException {
        Number numberValueOf;
        String rit;
        String creatorID;
        String adFrom;
        JSONObject jSONObject = new JSONObject();
        InterfaceC524000Ka3 interfaceC524000Ka3 = this.e;
        if (interfaceC524000Ka3 == null || (numberValueOf = interfaceC524000Ka3.getTimestamp()) == null) {
            numberValueOf = Long.valueOf(System.currentTimeMillis());
        }
        jSONObject.put("openTime", numberValueOf);
        jSONObject.put("nativeHandleTime", this.h);
        InterfaceC524000Ka3 interfaceC524000Ka32 = this.e;
        String str = "";
        if (interfaceC524000Ka32 == null || (rit = interfaceC524000Ka32.getRit()) == null) {
            rit = "";
        }
        jSONObject.put("rit", rit);
        InterfaceC524000Ka3 interfaceC524000Ka33 = this.e;
        if (interfaceC524000Ka33 == null || (creatorID = interfaceC524000Ka33.getCreatorID()) == null) {
            creatorID = "";
        }
        jSONObject.put("creatorID", creatorID);
        InterfaceC524000Ka3 interfaceC524000Ka34 = this.e;
        if (interfaceC524000Ka34 != null && (adFrom = interfaceC524000Ka34.getAdFrom()) != null) {
            str = adFrom;
        }
        jSONObject.put("adFrom", str);
        return jSONObject;
    }

    public final void LIZIZ(int i, String str) {
        this.j = System.currentTimeMillis();
        CompletionBlock<InterfaceC516350K6s> completionBlock = this.g;
        if (completionBlock != null) {
            completionBlock.onFailure(i, str, new InterfaceC516350K6s(this) { // from class: X.0KTr
                public Number LIZ = 2;
                public Map<String, ? extends Object> LIZIZ = new LinkedHashMap();
                public final Map<String, Object> LIZJ;

                @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                public final Map<String, Object> convert() {
                    return this.LIZJ;
                }

                @Override // X.InterfaceC516350K6s
                public final Map<String, Object> getInfo() {
                    return this.LIZIZ;
                }

                @Override // X.InterfaceC516350K6s
                public final Number getRewardStatus() {
                    return this.LIZ;
                }

                @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
                public final JSONObject toJSON() {
                    return ECHybridGsonUtilKt.toJSONObject(this.LIZJ);
                }

                @Override // X.InterfaceC516350K6s
                public final void setInfo(Map<String, ? extends Object> map) {
                    this.LIZIZ = map;
                }

                @Override // X.InterfaceC516350K6s
                public final void setRewardStatus(Number number) {
                    this.LIZ = number;
                }

                {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    this.LIZJ = linkedHashMap;
                    linkedHashMap.put("rewardStatus", 2);
                    linkedHashMap.put("info", new LinkedHashMap());
                    linkedHashMap.put("loadFailureTime", Long.valueOf(this.j));
                }
            });
        }
        JSONObject jSONObjectLIZ = LIZ();
        jSONObjectLIZ.put("status", 2);
        jSONObjectLIZ.put("loadFailureTime", this.j);
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("mall_video_ad_event", jSONObjectLIZ, "com.ss.android.ugc.aweme.commerce.sdk.hybrid.jsb.EcMallOpenAdRewardMethod", "com.ss.android.ugc.aweme.commerce.sdk.hybrid.jsb.EcMallOpenAdRewardMethod", "reportFailure", "()V", "0");
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
        InterfaceC524000Ka3 params = (InterfaceC524000Ka3) xBaseParamModel;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            new ALambdaS132S0400000_12(this, (C524010Ka4) bridgeContext, (IBDXBridgeContext) params, (InterfaceC524000Ka3) callback, (CompletionBlock<InterfaceC516350K6s>) 5).invoke();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hy.js.ecm33", "rucat1", "java/lang/Exception", ProfileManager.VERSION);
            LIZIZ(0, "Client Exception");
        }
    }
}
