package X;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.unbridge.UNBridgeContext;
import java.util.HashMap;
import org.json.JSONException;

/* renamed from: X.0J8B, reason: invalid class name */
/* loaded from: classes4.dex */
public class C0J8B implements C0J8N {
    public final /* synthetic */ UNBridgeContext LIZ;

    public C0J8B(UNBridgeContext uNBridgeContext) {
        this.LIZ = uNBridgeContext;
    }

    @Override // X.C0J8N
    public final void onSuccess(int i) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSuccess, code: ");
        sb.append(i);
        BdpLogger.d("PayModule", StringBuilderCache.release(sb));
        HashMap map = new HashMap();
        map.put("code", Integer.valueOf(i));
        this.LIZ.callBackResult(map);
    }

    @Override // X.C0J8N
    public final void onFail(int i, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFail, code: ");
        sb.append(i);
        sb.append(", msg: ");
        sb.append(str);
        BdpLogger.e("PayModule", StringBuilderCache.release(sb));
        this.LIZ.callBackFailed(i, str);
    }
}
