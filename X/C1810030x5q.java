package X;

import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapphost.process.helper.AsyncIpcHandler;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0x5q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1810030x5q {
    public final String LIZ;
    public final AsyncIpcHandler LIZIZ;

    public final void LIZ(C1810090x5w shareResult) throws JSONException {
        Intrinsics.checkNotNullParameter(shareResult, "shareResult");
        if (!TextUtils.equals(this.LIZ, shareResult.LIZ)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("shareId not equal,cur = ");
            sb.append(shareResult.LIZ);
            sb.append(", origin = ");
            sb.append(this.LIZ);
            BdpLogger.e("MiniAppShareResultHandler", StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("handle share result = ");
        sb2.append(shareResult);
        BdpLogger.i("MiniAppShareResultHandler", StringBuilderCache.release(sb2));
        Bundle bundle = new Bundle();
        bundle.putBoolean("proxy_cancel", shareResult.LIZJ);
        if (!shareResult.LIZJ) {
            bundle.putBoolean("proxy_result", shareResult.LIZIZ);
        }
        JSONObject jSONObject = new JSONObject();
        C1353630lDi c1353630lDi = shareResult.LIZLLL;
        if (c1353630lDi != null) {
            jSONObject.putOpt("shareWithStickId", Boolean.valueOf(!TextUtils.isEmpty(c1353630lDi.LIZ.optString("sticker_id"))));
            if (!TextUtils.isEmpty(c1353630lDi.LIZ.optString("bgm_id"))) {
                jSONObject.put("shareWithBgmId", c1353630lDi.LIZ.optString("bgm_id"));
            }
            jSONObject.put("shareWithShareBgmStatusCode", c1353630lDi.LIZ.optInt("bdm_status_code"));
            jSONObject.put("anchorAttach", c1353630lDi.LIZ.optBoolean("anchorAttach", true));
            jSONObject.put("anchorAppId", c1353630lDi.LIZ.optString("anchorAppId", null));
        }
        bundle.putString("extra_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        this.LIZIZ.callback(bundle);
    }

    public C1810030x5q(String shareId, AsyncIpcHandler asyncIpcHandler) {
        Intrinsics.checkNotNullParameter(shareId, "shareId");
        Intrinsics.checkNotNullParameter(asyncIpcHandler, "asyncIpcHandler");
        this.LIZ = shareId;
        this.LIZIZ = asyncIpcHandler;
    }
}
