package X;

import android.net.Uri;
import com.bytedance.android.monitorV2.HybridMultiMonitor;
import com.bytedance.android.monitorV2.entity.CustomInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0ob3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1483420ob3 {
    public static final C1483420ob3 LIZ = new C1483420ob3();

    public static int LIZ(Uri uri, String str) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        try {
            String queryParameter = uri.getQueryParameter(str);
            Objects.requireNonNull(queryParameter);
            Intrinsics.checkNotNull(queryParameter);
            return Integer.parseInt(queryParameter);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.livehybrid.mid9.lit.im.abi.lat.AnnieXLatchUtils", "optint3", "java/lang/Exception", ProfileManager.VERSION);
            return 0;
        }
    }

    public static void LIZIZ(String str, String str2, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4, int i, String str3) {
        HybridMultiMonitor hybridMultiMonitor = HybridMultiMonitor.getInstance();
        CustomInfo.Builder builder = new CustomInfo.Builder(str);
        builder.setUrl(str2);
        builder.setCategory(jSONObject);
        builder.setMetric(jSONObject2);
        builder.setExtra(jSONObject3);
        builder.setCommon(jSONObject4);
        builder.setSample(i);
        builder.setMonitor(null);
        if (str3 != null) {
            builder.setMonitorId(str3);
        }
        if ((str2 == null || StringsKt__StringsKt.isBlank(str2)) && (str3 == null || StringsKt__StringsKt.isBlank(str3))) {
            builder.setBid("webcast_cn_container");
        }
        hybridMultiMonitor.customReport(builder.build());
    }
}
