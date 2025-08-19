package X;

import com.bytedance.android.ec.common.impl.sku.SkuViewModel;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0DdV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C347780DdV {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(SkuViewModel skuViewModel, Map map) {
        String transmissibleJson = skuViewModel.b.getTransmissibleJson();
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
                CatcherTrace.reportThrowable(e, "c.b.a.e.com.im.sk.ut.liv608", "putra11j", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:152:0x02c0  */
    /* JADX WARN: Type inference failed for: r4v16, types: [java.util.Map] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(java.lang.String r25, com.bytedance.android.ec.common.impl.sku.SkuViewModel r26) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 921
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C347780DdV.LIZ(java.lang.String, com.bytedance.android.ec.common.impl.sku.SkuViewModel):java.lang.String");
    }
}
