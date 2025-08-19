package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import org.json.JSONObject;

/* renamed from: X.0IPY, reason: invalid class name */
/* loaded from: classes4.dex */
public class C0IPY implements C0IPZ {
    public final double[] LIZ = {0.54551238d, -0.03129748d, 0.19721764d, 0.24254935d, 0.01385684d, -1.56912212d, -0.40001913d, -0.57657028d, -0.63627456d, -0.13389704d, 0.0628909d, -0.13203807d, -0.08140563d, -0.09929551d, 0.10024534d, 0.31530643d};
    public String LIZIZ;
    public final double LIZJ;

    public C0IPY() {
        double dOptDouble;
        JSONObject jSONObjectLIZLLL = C0IN3.LIZ.LIZLLL("net_quality");
        if (jSONObjectLIZLLL == null) {
            dOptDouble = 1.0d;
        } else {
            dOptDouble = jSONObjectLIZLLL.optDouble("link_function_offset", 1.0d);
        }
        this.LIZJ = dOptDouble;
        if (dOptDouble < 0.0d) {
            this.LIZJ = 1.0d;
        }
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("link function offset: ");
            sb.append(this.LIZJ);
            TTVideoEngineLog.i("PortraitNetworkScore", StringBuilderCache.release(sb));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0258  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final double LIZ(java.util.List<java.lang.Integer> r26, java.util.List<java.lang.Float> r27) {
        /*
            Method dump skipped, instructions count: 679
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0IPY.LIZ(java.util.List, java.util.List):double");
    }
}
