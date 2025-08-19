package com.bytedance.android.ec.common.impl.debugtool;

import X.C335760CzD;
import X.C336520D1b;
import X.C336530D1c;
import android.content.Context;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.ec.sdk.helper.ECSPService;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class JisooConfigDialog extends BaseConfigDialog {
    @Override // com.bytedance.android.ec.common.impl.debugtool.BaseConfigDialog
    public LinkedHashMap<String, Object> loadSetting() {
        Object objFromJson = GsonUtil.fromJson(GsonUtil.toJson(C336520D1b.LIZ()), (Class<Object>) LinkedHashMap.class);
        if (objFromJson instanceof LinkedHashMap) {
            return (LinkedHashMap) objFromJson;
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JisooConfigDialog(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final String buildToast(C335760CzD c335760CzD) {
        if (Intrinsics.areEqual(c335760CzD.LIZ, "enable_jisoo")) {
            Object obj = c335760CzD.LIZIZ;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
            if (((Boolean) obj).booleanValue()) {
                return "已开启 Jisoo，请重新打开商详";
            }
            return "配置已更新";
        }
        return "配置已更新";
    }

    @Override // com.bytedance.android.ec.common.impl.debugtool.BaseConfigDialog
    public void onSettingUpdate(C335760CzD item, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (map == null) {
            map = MapsKt__MapsKt.emptyMap();
        }
        Intrinsics.checkNotNullParameter(map, "map");
        ECSPService eCSPService = ECSPService.INSTANCE;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map));
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        eCSPService.putString("pdp_jisoo_config", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        Function0<Unit> function0 = C336530D1c.LJ;
        if (function0 != null) {
            function0.invoke();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(getContext(), buildToast(item), 0));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0011  */
    @Override // com.bytedance.android.ec.common.impl.debugtool.BaseConfigDialog
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public X.C335760CzD buildSettingItem(java.lang.String r3, java.lang.Object r4) {
        /*
            r2 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            int r0 = r3.hashCode()
            switch(r0) {
                case -1946318848: goto L39;
                case -1429056544: goto L2e;
                case -1353101768: goto L23;
                case 115792: goto L18;
                default: goto L11;
            }
        L11:
            r1 = 0
        L12:
            X.0CzD r0 = new X.0CzD
            r0.<init>(r3, r4, r1)
            return r0
        L18:
            java.lang.String r0 = "uid"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L11
            java.lang.String r1 = "UID"
            goto L12
        L23:
            java.lang.String r0 = "enable_jisoo"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L11
            java.lang.String r1 = "开启 Jisoo"
            goto L12
        L2e:
            java.lang.String r0 = "enable_loop"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L11
            java.lang.String r1 = "开启轮询"
            goto L12
        L39:
            java.lang.String r0 = "loop_interval"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L11
            java.lang.String r1 = "轮询时间(秒)"
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.common.impl.debugtool.JisooConfigDialog.buildSettingItem(java.lang.String, java.lang.Object):X.0CzD");
    }
}
