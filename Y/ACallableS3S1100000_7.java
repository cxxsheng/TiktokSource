package Y;

import X.C0D4P;
import X.C330200CqF;
import X.C348120De3;
import X.InterfaceC330220CqH;
import android.content.Context;
import android.net.Uri;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.monitor.IMonitorService;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.core.vmsdk.VmSdkSetting;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECEventService;
import com.bytedance.android.shopping.sku.outer.business.buynow.SkuOuterBuyNowOpenHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public class ACallableS3S1100000_7 implements Callable {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            case 6:
                return call$6(this);
            default:
                return null;
        }
    }

    public static final Object call$2(ACallableS3S1100000_7 aCallableS3S1100000_7) {
        String message;
        C0D4P c0d4p = new C0D4P();
        Throwable th = (Throwable) aCallableS3S1100000_7.l1;
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        c0d4p.a = message;
        c0d4p.b = aCallableS3S1100000_7.s0;
        c0d4p.buildLogParams();
        InterfaceC330220CqH.LIZ.getClass();
        c0d4p.appendParam("async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
        return c0d4p;
    }

    public static final Object call$6(ACallableS3S1100000_7 aCallableS3S1100000_7) {
        try {
            ECEventService.INSTANCE.logV3(aCallableS3S1100000_7.s0, new JSONObject((Map) aCallableS3S1100000_7.l1));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.liv.r.ecl7", "lam6ev3$", "java/lang/Throwable", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(th);
        }
        return 1;
    }

    public static final Object call$0(ACallableS3S1100000_7 aCallableS3S1100000_7) {
        String strOptString;
        IMonitorService iMonitorService;
        JSONObject jSONObjectLJFF = C348120De3.LJFF(Uri.parse(aCallableS3S1100000_7.s0).getQueryParameter("entrance_info"));
        if (jSONObjectLJFF != null) {
            strOptString = jSONObjectLJFF.optString("product_source_page");
        } else {
            strOptString = null;
        }
        if (Intrinsics.areEqual(strOptString, "product_flow_page") && (iMonitorService = (IMonitorService) ECSdk.INSTANCE.getService(IMonitorService.class)) != null) {
            iMonitorService.monitor((Context) aCallableS3S1100000_7.l1, "inflow_feed_place_order", aCallableS3S1100000_7.s0, null, VmSdkSetting.getECOM_VMSDK_RESOURCES_CONFIG().getEcomVmsdkVerifyVideo());
        }
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS3S1100000_7 aCallableS3S1100000_7) {
        String strOptString;
        IMonitorService iMonitorService;
        JSONObject jSONObjectLJFF = C348120De3.LJFF(Uri.parse(aCallableS3S1100000_7.s0).getQueryParameter("entrance_info"));
        if (jSONObjectLJFF != null) {
            strOptString = jSONObjectLJFF.optString("product_source_page");
        } else {
            strOptString = null;
        }
        if (Intrinsics.areEqual(strOptString, "product_flow_page") && (iMonitorService = (IMonitorService) ECSdk.INSTANCE.getService(IMonitorService.class)) != null) {
            iMonitorService.monitor((Context) aCallableS3S1100000_7.l1, "inflow_feed_place_order", aCallableS3S1100000_7.s0, null, VmSdkSetting.getECOM_VMSDK_RESOURCES_CONFIG().getEcomVmsdkVerifyVideo());
        }
        return Unit.INSTANCE;
    }

    public static final Object call$3(ACallableS3S1100000_7 aCallableS3S1100000_7) {
        try {
            ((HashMap) aCallableS3S1100000_7.l1).put("data_type", "commerce_data");
            ((HashMap) aCallableS3S1100000_7.l1).put("EVENT_ORIGIN_FEATURE", "TEMAI");
            ECEventService eCEventService = ECEventService.INSTANCE;
            String str = aCallableS3S1100000_7.s0;
            Map mapEmptyMap = (HashMap) aCallableS3S1100000_7.l1;
            if (!(mapEmptyMap instanceof Map)) {
                mapEmptyMap = null;
            }
            if (mapEmptyMap == null) {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            eCEventService.logV3(str, new JSONObject(mapEmptyMap));
            return Unit.INSTANCE;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.mon.ECBusinessMonitor$postMonitorEvent$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("post event failed: ");
            sb.append(aCallableS3S1100000_7.s0);
            StringBuilderCache.release(sb);
            return 0;
        }
    }

    public static final Object call$4(ACallableS3S1100000_7 aCallableS3S1100000_7) {
        try {
            ((HashMap) aCallableS3S1100000_7.l1).put("data_type", "commerce_data");
            ((HashMap) aCallableS3S1100000_7.l1).put("EVENT_ORIGIN_FEATURE", "TEMAI");
            ECEventService eCEventService = ECEventService.INSTANCE;
            String str = aCallableS3S1100000_7.s0;
            Map mapEmptyMap = (HashMap) aCallableS3S1100000_7.l1;
            if (!(mapEmptyMap instanceof Map)) {
                mapEmptyMap = null;
            }
            if (mapEmptyMap == null) {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            eCEventService.logV3(str, new JSONObject(mapEmptyMap));
            return Unit.INSTANCE;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.mon.ECBusinessMonitor$postMonitorEventTemp$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("post event failed: ");
            sb.append(aCallableS3S1100000_7.s0);
            StringBuilderCache.release(sb);
            return 0;
        }
    }

    public static final Object call$5(ACallableS3S1100000_7 aCallableS3S1100000_7) {
        String strOptString;
        IMonitorService iMonitorService;
        JSONObject jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(Uri.parse(aCallableS3S1100000_7.s0).getQueryParameter("entrance_info"));
        if (jSONObjectOrNull != null) {
            strOptString = jSONObjectOrNull.optString("product_source_page");
        } else {
            strOptString = null;
        }
        if (Intrinsics.areEqual(strOptString, "product_flow_page") && (iMonitorService = (IMonitorService) ECSdk.INSTANCE.getService(IMonitorService.class)) != null) {
            iMonitorService.monitor(((SkuOuterBuyNowOpenHelper) aCallableS3S1100000_7.l1).LIZ, "inflow_feed_place_order", aCallableS3S1100000_7.s0, null, VmSdkSetting.getECOM_VMSDK_RESOURCES_CONFIG().getEcomVmsdkVerifyVideo());
        }
        return Unit.INSTANCE;
    }

    public ACallableS3S1100000_7(String str, Object obj, int i) {
        this.$t = i;
        this.s0 = str;
        this.l1 = obj;
    }
}
