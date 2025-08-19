package X;

import com.bytedance.ies.bullet.service.base.ReportInfo;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qFK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1546830qFK {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(ReportInfo info, C1546750qFC monitorContext) {
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(monitorContext, "monitorContext");
        if (info.getCategory() == null) {
            info.setCategory(new JSONObject());
        }
        JSONObject category = info.getCategory();
        if (category != null) {
            C823300WBh.LIZIZ(category, monitorContext.LIZLLL);
        }
        if (info.getMetrics() == null) {
            info.setMetrics(new JSONObject());
        }
        JSONObject metrics = info.getMetrics();
        if (metrics != null) {
            C823300WBh.LIZIZ(metrics, monitorContext.LJ);
        }
    }
}
