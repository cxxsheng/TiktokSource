package X;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.log.ReportTool;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0dh1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1064280dh1 {
    public Map<String, String> LIZ;
    public ReportTool LIZIZ;
    public String LIZJ;

    public abstract Map<String, String> LIZIZ();

    public final String LIZ() {
        JSONObject jSONObject = new JSONObject();
        String str = this.LIZJ;
        if (str != null && str.length() > 0) {
            jSONObject.put("action", str);
        }
        Map<String, String> mapLIZIZ = LIZIZ();
        if (mapLIZIZ != null) {
            C0YR2.LIZ(mapLIZIZ, jSONObject);
        }
        Map<String, String> map = this.LIZ;
        if (map != null) {
            C0YR2.LIZ(map, jSONObject);
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public final void LIZJ(ReportTool reportTool) {
        Intrinsics.checkNotNullParameter(reportTool, "<set-?>");
        this.LIZIZ = reportTool;
    }

    public AbstractC1064280dh1(String dec) {
        Intrinsics.checkNotNullParameter(dec, "dec");
        this.LIZ = new LinkedHashMap();
        this.LIZIZ = ReportTool.A_LOG;
    }
}
