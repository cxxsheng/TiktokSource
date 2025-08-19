package X;

import android.app.Activity;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.ies.xbridge.utils.XReadableJSONUtils;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.ss.android.ugc.aweme.sec.SecApiImpl;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Mv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21315018Mv extends XCoreBridgeMethod implements StatefulMethod {
    public final String a = "x.popTuringVerifyView";

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final String getName() {
        return this.a;
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final void handle(XReadableMap params, final XBridgeMethod.Callback callback, XBridgePlatformType type) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        XReadableMap xReadableMapOptMap = XCollectionsKt.optMap(params, "decision", null);
        if (xReadableMapOptMap == null) {
            XCoreBridgeMethod.onFailure$default(this, callback, -1, "decision is empty", null, 8, null);
            return;
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(XReadableJSONUtils.INSTANCE.xReadableMapToJSONObject(xReadableMapOptMap));
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        if (TextUtils.isEmpty(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString)) {
            XCoreBridgeMethod.onFailure$default(this, callback, -1, "decision is empty", null, 8, null);
            return;
        }
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity == null) {
            XCoreBridgeMethod.onFailure$default(this, callback, -1, "no host activity", null, 8, null);
        } else {
            SecApiImpl.LIZ().popCaptchaV2(currentActivity, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, new C825810WKy() { // from class: X.18Mu
                @Override // X.C825810WKy
                public final void onResult(boolean z, int i) {
                    HashMap map = new HashMap();
                    map.put("code", Integer.valueOf(i));
                    map.put("success", Boolean.valueOf(z));
                    this.LIZ.onSuccess(callback, map, "success");
                }
            });
        }
    }
}
