package X;

import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.model.sku.SkuParams;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0DdZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C347820DdZ {
    public final SkuParams LIZ;

    public C347820DdZ(SkuParams skuParams) {
        Intrinsics.checkNotNullParameter(skuParams, "skuParams");
        this.LIZ = skuParams;
    }

    public final void LIZ(Map<String, String> map) {
        String transmissibleJson = this.LIZ.getTransmissibleJson();
        if (transmissibleJson != null && transmissibleJson.length() > 0) {
            try {
                JSONObject jSONObject = new JSONObject(transmissibleJson);
                Iterator<String> itKeys = jSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map.put(next, jSONObject.optString(next));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.sk.ou.bu.ult.ahe1", "putra11j", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e);
            }
        }
    }
}
