package X;

import com.bytedance.android.monitorV2.HybridMultiMonitor;
import com.bytedance.android.monitorV2.entity.CustomInfo;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.Gson;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1F5e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2305271F5e {
    public final C2305261F5d LIZ = new C2305261F5d(this);
    public final C1F5Y LIZIZ = new C1F5Y(this);
    public final C2305331F5k LIZJ = new C2305331F5k(this);

    public final void LIZ(int i, String errMsg) {
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        if (!(!Intrinsics.areEqual(this.LIZ.LIZ(), "sslocal://annie_redirect?entry=initialize"))) {
            return;
        }
        this.LIZ.LJIILIIL(0);
        this.LIZ.LJII(i);
        this.LIZ.LJIIIIZZ(errMsg);
        Gson gson = C1146850fqC.LIZ;
        String strLIZIZ = C1146850fqC.LIZIZ(this.LIZ);
        String strLIZIZ2 = C1146850fqC.LIZIZ(this.LIZJ);
        String strLIZIZ3 = C1146850fqC.LIZIZ(this.LIZIZ);
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("report Error: \n category: ");
        sb.append(strLIZIZ);
        sb.append(";\n metric: ");
        sb.append(strLIZIZ2);
        sb.append(";\n extras: ");
        sb.append(strLIZIZ3);
        sb.append(";\n");
        hybridLogger.i("AnnieXRedirectTag", StringBuilderCache.release(sb), null, null);
        HybridMultiMonitor hybridMultiMonitor = HybridMultiMonitor.getInstance();
        CustomInfo.Builder builder = new CustomInfo.Builder("annie_schema_redirect_status");
        builder.setBid("Annie");
        builder.setCategory(new JSONObject(strLIZIZ));
        builder.setMetric(new JSONObject(strLIZIZ2));
        builder.setExtra(new JSONObject(strLIZIZ3));
        builder.setSample(1);
        hybridMultiMonitor.customReport(builder.build());
        HybridMultiMonitor hybridMultiMonitor2 = HybridMultiMonitor.getInstance();
        CustomInfo.Builder builder2 = new CustomInfo.Builder("annie_schema_redirect_error");
        builder2.setBid("Annie");
        builder2.setCategory(new JSONObject(strLIZIZ));
        builder2.setMetric(new JSONObject(strLIZIZ2));
        builder2.setExtra(new JSONObject(strLIZIZ3));
        builder2.setSample(0);
        hybridMultiMonitor2.customReport(builder2.build());
    }
}
