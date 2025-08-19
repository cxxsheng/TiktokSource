package X;

import com.bytedance.android.ec.core.monitor.ECProcessMonitor;
import com.bytedance.android.ec.core.monitor.listener.ActionRateListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0D0S, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D0S extends ActionRateListener {
    public static final /* synthetic */ int LJIIJ = 0;
    public final Function0<Unit> LJIIIZ;

    public final void LJIIIZ() {
        JSONObject jSONObject;
        ECProcessMonitor eCProcessMonitor = ECProcessMonitor.LIZ;
        String pageName = this.LIZ;
        String actionName = this.LIZIZ;
        JSONObject jSONObject2 = this.LJ;
        JSONObject jSONObject3 = this.LJFF;
        eCProcessMonitor.getClass();
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        boolean z = this.LIZLLL;
        if (jSONObject2 != null) {
            jSONObject = C280700Asb.LIZ(jSONObject2);
        } else {
            jSONObject = new JSONObject();
        }
        jSONObject.put("event_type", "rate");
        jSONObject.put("page_name", pageName);
        jSONObject.put("action_name", actionName);
        jSONObject.put("rate_type", "inner_start");
        ECProcessMonitor.LJII(z, 0, "ec_full_trade_process_monitor", jSONObject, null, jSONObject3, ECProcessMonitor.LJIILLIIL(pageName, ""));
        this.LJI = System.currentTimeMillis();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0D0S(Function0<Unit> fullFill) {
        super("ec_sku", "enter_page", fullFill);
        Intrinsics.checkNotNullParameter(fullFill, "fullFill");
        this.LJIIIZ = fullFill;
        this.LJII = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(java.lang.Integer r11, java.lang.String r12) {
        /*
            r10 = this;
            r6 = r11
            r7 = r12
            if (r6 == 0) goto L56
            int r1 = r6.intValue()
            r0 = -3
            if (r1 != r0) goto L2e
            java.lang.String r2 = "法务检查失败"
        Ld:
            com.bytedance.android.ec.core.monitor.ECProcessMonitor r1 = com.bytedance.android.ec.core.monitor.ECProcessMonitor.LIZ
            r3 = r10
            java.lang.String r4 = r3.LIZ
            java.lang.String r5 = r3.LIZIZ
            if (r7 == 0) goto L2c
            int r0 = r7.length()
            if (r0 <= 0) goto L2c
        L1c:
            org.json.JSONObject r8 = r3.LJ
            org.json.JSONObject r9 = r3.LJFF
            r1.getClass()
            com.bytedance.android.ec.core.monitor.ECProcessMonitor.LJIIJJI(r3, r4, r5, r6, r7, r8, r9)
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r3.LJIIIZ
            r0.invoke()
            return
        L2c:
            r7 = r2
            goto L1c
        L2e:
            int r1 = r6.intValue()
            r0 = -2
            if (r1 != r0) goto L38
            java.lang.String r2 = "入参合法性检查失败"
            goto Ld
        L38:
            int r1 = r6.intValue()
            r0 = -4
            if (r1 != r0) goto L42
            java.lang.String r2 = "不支持加入购物车"
            goto Ld
        L42:
            int r1 = r6.intValue()
            r0 = -5
            if (r1 != r0) goto L4c
            java.lang.String r2 = "entrance_info解析出错"
            goto Ld
        L4c:
            int r1 = r6.intValue()
            r0 = -1
            if (r1 != r0) goto L56
            java.lang.String r2 = "sku主接口请求出错"
            goto Ld
        L56:
            java.lang.String r2 = ""
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0D0S.LJIIIIZZ(java.lang.Integer, java.lang.String):void");
    }
}
