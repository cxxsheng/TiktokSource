package X;

import android.os.Bundle;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.02GB, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02GB implements InterfaceC408001bX {
    public static final C02GB LIZ = new C02GB();

    @Override // X.InterfaceC408001bX
    public void onEvent(String event, JSONObject jSONObject) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Intrinsics.checkNotNullParameter(event, "event");
        TrackerAttributionWrapper.mobClickHelperOnEventV3(event, jSONObject, "com.ss.android.ugc.aweme.tea.DspTeaUtil", "com.ss.android.ugc.aweme.tea.DspTeaUtil", "onEvent", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
        if (jSONObject != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        LIZ(event, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(java.lang.String r4, java.lang.String r5) {
        /*
            java.lang.String r3 = ", params="
            java.lang.String r2 = "event="
            if (r5 == 0) goto L1c
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r2)
            r0.append(r4)
            r0.append(r3)
            r0.append(r5)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            if (r1 != 0) goto L2a
        L1c:
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r2)
            r0.append(r4)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r0)
        L2a:
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r2)
            r0.append(r4)
            r0.append(r3)
            r0.append(r1)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            r1 = 4
            java.lang.String r0 = "DspTeaUtil"
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r1, r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C02GB.LIZ(java.lang.String, java.lang.String):void");
    }

    @Override // X.InterfaceC408001bX
    public void onEvent(String event, Map<String, String> map) {
        String string;
        Intrinsics.checkNotNullParameter(event, "event");
        TrackerAttributionWrapper.mobClickHelperOnEventV3(event, map, "com.ss.android.ugc.aweme.tea.DspTeaUtil", "com.ss.android.ugc.aweme.tea.DspTeaUtil", "onEvent", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
        if (map != null) {
            StringBuilder sb = new StringBuilder();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                sb.append(entry.getKey());
                sb.append(Constants.COLON_SEPARATOR);
                sb.append(entry.getValue());
                sb.append(";");
            }
            string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        } else {
            string = null;
        }
        LIZ(event, string);
    }

    @Override // X.InterfaceC408001bX
    public void onEvent(String event, Bundle bundle) {
        String string;
        Intrinsics.checkNotNullParameter(event, "event");
        TrackerAttributionWrapper.mobClickHelperOnEventV3(event, bundle, "com.ss.android.ugc.aweme.tea.DspTeaUtil", "com.ss.android.ugc.aweme.tea.DspTeaUtil", "onEvent", "(Ljava/lang/String;Landroid/os/Bundle;)V", "0");
        if (bundle != null) {
            StringBuilder sb = new StringBuilder();
            for (String str : bundle.keySet()) {
                sb.append(str);
                sb.append(Constants.COLON_SEPARATOR);
                sb.append(bundle.get(str));
                sb.append(";");
            }
            string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        } else {
            string = null;
        }
        LIZ(event, string);
    }
}
