package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.ss.android.TTAccountConfig;
import com.ss.android.account.TTAccountInit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0VbH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C805040VbH extends AbstractC805050VbI {
    public final void LIZ(CompletionBlock<InterfaceC805060VbJ> completionBlock, long j, InterfaceC805070VbK interfaceC805070VbK) throws JSONException {
        boolean zBooleanValue;
        Boolean needRawData = interfaceC805070VbK.getNeedRawData();
        if (needRawData != null) {
            zBooleanValue = needRawData.booleanValue();
        } else {
            zBooleanValue = false;
        }
        CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, "handle third party auth failed", null, 4, null);
        String str = this.a;
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("platform", interfaceC805070VbK.getPlatform());
        jSONObject.put("needRawData", zBooleanValue);
        C804270Va2.LIZ(str, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), "handle third party auth failed", jCurrentTimeMillis, interfaceC805070VbK.getPlatform(), String.valueOf(zBooleanValue), 64);
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(IBDXBridgeContext iBDXBridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock completionBlock) throws JSONException {
        boolean zBooleanValue;
        InterfaceC805070VbK interfaceC805070VbK = (InterfaceC805070VbK) xBaseParamModel;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Boolean needRawData = interfaceC805070VbK.getNeedRawData();
        if (needRawData != null) {
            zBooleanValue = needRawData.booleanValue();
        } else {
            zBooleanValue = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call in, params: platform=");
        sb.append(interfaceC805070VbK.getPlatform());
        sb.append(", needRawData=");
        sb.append(zBooleanValue);
        C0VYC.LIZLLL("UcThirdPartyAuthMethod", StringBuilderCache.release(sb));
        TTAccountConfig config = TTAccountInit.getConfig();
        Intrinsics.checkExpressionValueIsNotNull(config, "TTAccountInit.getConfig()");
        C0VP8 c0vp8LJFF = config.LJFF();
        if (c0vp8LJFF != null) {
            TTAccountConfig config2 = TTAccountInit.getConfig();
            Intrinsics.checkExpressionValueIsNotNull(config2, "TTAccountInit.getConfig()");
            Context applicationContext = config2.getApplicationContext();
            Intrinsics.checkExpressionValueIsNotNull(applicationContext, "TTAccountInit.getConfig().applicationContext");
            c0vp8LJFF.LIZIZ(applicationContext, interfaceC805070VbK.getPlatform(), zBooleanValue, new C805030VbG(this, completionBlock, jCurrentTimeMillis, interfaceC805070VbK, zBooleanValue));
            return;
        }
        LIZ(completionBlock, jCurrentTimeMillis, interfaceC805070VbK);
    }
}
