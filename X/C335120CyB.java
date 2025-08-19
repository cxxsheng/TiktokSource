package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.api.debugtool.IVisitUnit;
import com.bytedance.android.ec.common.api.debugtool.VisitActions;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.monitor.ECProcessMonitor;
import com.bytedance.android.ec.core.monitor.listener.ActionRateListener;
import com.bytedance.android.ec.host.api.core.api.IECMonitorService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.anchorv4.log.AdLogUtils;
import com.bytedance.android.shopping.anchorv4.params.V4NativeParams;
import com.bytedance.android.shopping.anchorv4.schemav2.PdpSchemaProcessor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0CyB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C335120CyB {
    public static final /* synthetic */ int LIZIZ = 0;
    public final Context LIZ;

    public static C335480Cyl LIZIZ() {
        ECProcessMonitor.LIZ.getClass();
        return ECProcessMonitor.LJIILIIL();
    }

    public C335120CyB(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(Pair param) {
        Intrinsics.checkNotNullParameter(param, "param");
        LIZIZ().LIZIZ(param);
    }

    public static void LIZJ(PdpSchemaProcessor pdpSchemaProcessor) {
        String strLJ = pdpSchemaProcessor.LJIIIIZZ().LJ();
        Pair[] pairArr = new Pair[4];
        String str = pdpSchemaProcessor.LJI().LIZLLL;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        pairArr[0] = TuplesKt.to("enter_from", str);
        String str3 = pdpSchemaProcessor.LJIIL().LJII;
        if (str3 == null) {
            str3 = "";
        }
        pairArr[1] = TuplesKt.to("shop_id", str3);
        String str4 = pdpSchemaProcessor.LJIIL().LIZLLL;
        if (str4 == null) {
            str4 = "";
        }
        pairArr[2] = TuplesKt.to("product_id", str4);
        String str5 = pdpSchemaProcessor.LJFF().LJFF;
        if (str5 != null) {
            str2 = str5;
        }
        pairArr[3] = TuplesKt.to("room_id", str2);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (strLJ != null) {
            AdLogUtils adLogUtils = AdLogUtils.LIZ;
            String strOptString = pdpSchemaProcessor.LJIIJ().LJ.optString("log_extra");
            adLogUtils.getClass();
            AdLogUtils.LJIILIIL(strLJ, strOptString, mapMutableMapOf);
        }
    }

    public static void LIZLLL(String sessionId, PdpSchemaProcessor schema, V4NativeParams nativeParams) throws JSONException {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        String str;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(nativeParams, "nativeParams");
        String strLJ = schema.LJIIIIZZ().LJ();
        if (strLJ != null) {
            AdLogUtils adLogUtils = AdLogUtils.LIZ;
            String strOptString = schema.LJIIJ().LJ.optString("log_extra");
            adLogUtils.getClass();
            AdLogUtils.LJIIJJI(strLJ, strOptString);
        }
        try {
            jSONObject = C280700Asb.LIZ(schema.LJIIIZ());
            if (nativeParams.getFullMode()) {
                str = "full";
            } else if (nativeParams.getFromLive()) {
                str = "live";
            } else {
                str = UGCMonitor.TYPE_VIDEO;
            }
            jSONObject.put("pdp_type", str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.sch1.pdp11", "oinp", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
            jSONObject = new JSONObject();
        }
        C338520D8t.LIZ.getClass();
        IECMonitorService iECMonitorService = (IECMonitorService) ECSdk.INSTANCE.getService(IECMonitorService.class);
        if (iECMonitorService != null) {
            iECMonitorService.monitorEvent("ec_perf_page_start_product_detail", jSONObject, null, null);
        }
        try {
            jSONObject2 = new JSONObject();
            jSONObject2.put("schema_v2", 1);
            jSONObject2.put("enter_from", nativeParams.getSourcePage());
            jSONObject2.put("store_type", schema.LJIIJ().LIZLLL.optString("store_type"));
            jSONObject2.put("creative_id", schema.LJIIIIZZ().LJ());
            if (ECSettingKeys.getECOM_TRAXEX_EVENT_SCHEMA()) {
                ECProcessMonitor eCProcessMonitor = ECProcessMonitor.LIZ;
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(schema.LJIIIZ());
                eCProcessMonitor.getClass();
                jSONObject2.put("schema", ECProcessMonitor.LJ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString));
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.sh.anc1.sch1.pdp11", "oinp", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e2);
            jSONObject2 = null;
        }
        C335480Cyl c335480CylLIZIZ = LIZIZ();
        if (jSONObject2 == null) {
            jSONObject2 = new JSONObject();
        }
        ActionRateListener.LIZJ(c335480CylLIZIZ, jSONObject2, null, false, 6);
        IVisitUnit iVisitUnit = (IVisitUnit) ECSdk.INSTANCE.getService(IVisitUnit.class);
        if (iVisitUnit != null) {
            iVisitUnit.hookToDirectCall(VisitActions.PDP_IN_NEW_URL.getKey(), new ALambdaS838S0100000_7(schema, 412));
        }
    }
}
