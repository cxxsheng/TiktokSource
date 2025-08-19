package X;

import com.bytedance.pia.core.plugins.BridgeDowngradePlugin;
import com.bytedance.vmsdk.jsbridge.utils.Callback;
import org.json.JSONObject;

/* renamed from: X.0pTx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1517460pTx<T> implements InterfaceC1508420pFN {
    public final /* synthetic */ C1517480pTz LIZ;
    public final /* synthetic */ BridgeDowngradePlugin LIZIZ;

    public C1517460pTx(C1517480pTz c1517480pTz, BridgeDowngradePlugin bridgeDowngradePlugin) {
        this.LIZ = c1517480pTz;
        this.LIZIZ = bridgeDowngradePlugin;
    }

    @Override // X.InterfaceC1508420pFN
    public final void accept(Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        Callback callback = this.LIZ.LIZJ;
        if (callback != null) {
            this.LIZIZ.getClass();
            callback.invoke(BridgeDowngradePlugin.LJII(jSONObject));
        }
    }
}
