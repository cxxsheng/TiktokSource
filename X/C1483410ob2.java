package X;

import android.view.View;
import android.webkit.WebView;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.log.LogLevel;
import com.bytedance.android.monitorV2.HybridMultiMonitor;
import com.bytedance.android.monitorV2.entity.CustomInfo;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0ob2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1483410ob2 implements InterfaceC1458630nx4 {
    public static final C1483410ob2 LIZ = new C1483410ob2();

    @Override // X.InterfaceC1458630nx4
    public final void LIZ(View view, String str, String str2, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, int i) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (((InterfaceC1429160nBX) Annie.LJIIIZ(InterfaceC1429160nBX.class, "host")).LJI(view)) {
            ((InterfaceC1483380oaz) Annie.LJIIIZ(InterfaceC1483380oaz.class, "host")).LJIIJ(view, str, str2, jSONObject, jSONObject2, jSONObject3, i);
        } else if (view instanceof WebView) {
            ((InterfaceC1483400ob1) Annie.LJIIIZ(InterfaceC1483400ob1.class, "host")).LJIIJ(view, str, str2, jSONObject, jSONObject2, jSONObject3, i);
        }
        List<C18N8> list = C18N3.LIZ;
        C18N3.LIZIZ(new C18N5("reportAutoCustom", LogLevel.INFO, null, str, 4));
    }

    @Override // X.InterfaceC1458630nx4
    public final void LIZIZ(View view, String str, String str2, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4, int i, String str3) {
        HybridMultiMonitor hybridMultiMonitor = HybridMultiMonitor.getInstance();
        CustomInfo.Builder builder = new CustomInfo.Builder(str);
        builder.setUrl(str2);
        builder.setCategory(jSONObject);
        builder.setMetric(jSONObject2);
        builder.setExtra(jSONObject3);
        if (jSONObject4 == null) {
            jSONObject4 = new JSONObject();
        }
        builder.setCommon(jSONObject4);
        builder.setSample(i);
        builder.setMonitor(null);
        if (str3 != null) {
            builder.setMonitorId(str3);
        }
        if (view == null && ((str2 == null || StringsKt__StringsKt.isBlank(str2)) && (str3 == null || StringsKt__StringsKt.isBlank(str3)))) {
            builder.setBid("webcast_cn_container");
        }
        hybridMultiMonitor.customReport(builder.build());
    }
}
