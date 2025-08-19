package X;

import com.GlobalProxyLancet;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.qrcode.handler.ScanResult;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0aWw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C942710aWw extends AbstractC942680aWt {
    @Override // X.AbstractC942680aWt
    public final String LIZJ() {
        return UGCMonitor.TYPE_VIDEO;
    }

    @Override // X.AbstractC942680aWt
    public final boolean LIZIZ(ScanResult data) throws JSONException {
        Intrinsics.checkNotNullParameter(data, "data");
        String result = data.getResult();
        if (result == null) {
            return false;
        }
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("scan_from", data.LIZJ.getSourceType()));
        String str = data.LJIILIIL;
        if (str != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("life_extra_info", str);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            mapMutableMapOf.put("feed_param_log_extra", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        }
        return C1027220cjF.LIZIZ().handleScannedSharedVideoSchemaUrl(result, Integer.parseInt(data.LJFF), data.LJI, mapMutableMapOf);
    }
}
