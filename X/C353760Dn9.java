package X;

import android.content.Context;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtil;
import com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction;
import com.bytedance.android.shopping.buynow.controller.CheckPayStatusController;
import com.bytedance.android.shopping.buynow.monitor.param.BuyNowOrderNode;
import com.bytedance.android.shopping.buynow.tracker.BuyNowLog;
import com.bytedance.android.shopping.buynow.viewmodel.BuyNowViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONObject;

/* renamed from: X.0Dn9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C353760Dn9 extends AbsASyncHandleFunction {
    public final BuyNowViewModel LIZ;
    public final Context LIZIZ;
    public final CheckPayStatusController LIZJ;
    public final C350500Dht LIZLLL;
    public int LJ;
    public final List<String> LJFF;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction
    public final void LIZJ(C0E62 input, Function1<? super C0E66, Unit> chainNextCallback) {
        Object obj;
        String str;
        Object obj2;
        Object obj3;
        int iIntValue;
        JSONObject jSONObjectAnyToJSONObject;
        C353770DnA c353770DnA;
        C352400Dkx c352400Dkx;
        C353770DnA c353770DnA2;
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(chainNextCallback, "chainNextCallback");
        BuyNowLog.LIZLLL("selfPayAndCheck", "selfPayAndCheck starts");
        C353740Dn7 c353740Dn7 = this.LIZ.c;
        c353740Dn7.getClass();
        c353740Dn7.LIZ("trade_checkpoint", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("type", "pay_start")));
        Object objLJJIFFI = input.LJJIFFI("check_pay_status_params", Reflection.getOrCreateKotlinClass(Map.class));
        if (!(objLJJIFFI instanceof Map)) {
            objLJJIFFI = null;
        }
        Map map = (Map) objLJJIFFI;
        Object objLJJIFFI2 = input.LJJIFFI("check_pay_status_times", Reflection.getOrCreateKotlinClass(Integer.class));
        if (!(objLJJIFFI2 instanceof Integer)) {
            objLJJIFFI2 = null;
        }
        Integer num = (Integer) objLJJIFFI2;
        Object objLJJIFFI3 = input.LJJIFFI("check_pay_status_times_gaps", Reflection.getOrCreateKotlinClass(List.class));
        if (!(objLJJIFFI3 instanceof List)) {
            objLJJIFFI3 = null;
        }
        List list = (List) objLJJIFFI3;
        Object objLJJIFFI4 = input.LJJIFFI("skip_sdk", Reflection.getOrCreateKotlinClass(Boolean.class));
        if (!(objLJJIFFI4 instanceof Boolean)) {
            objLJJIFFI4 = null;
        }
        boolean zLJIIIIZZ = C337620D5h.LJIIIIZZ((Boolean) objLJJIFFI4);
        Object objLJJIFFI5 = input.LJJIFFI("pay_params", Reflection.getOrCreateKotlinClass(Map.class));
        if (!(objLJJIFFI5 instanceof Map)) {
            objLJJIFFI5 = null;
        }
        final Map map2 = (Map) objLJJIFFI5;
        Object objLJJIFFI6 = input.LJJIFFI("pay_with_wechat_or_alipay", Reflection.getOrCreateKotlinClass(Boolean.class));
        if (!(objLJJIFFI6 instanceof Boolean)) {
            objLJJIFFI6 = null;
        }
        Boolean bool = (Boolean) objLJJIFFI6;
        Object objLJJIFFI7 = input.LJJIFFI("service", Reflection.getOrCreateKotlinClass(Integer.class));
        if (!(objLJJIFFI7 instanceof Integer)) {
            objLJJIFFI7 = null;
        }
        final Integer num2 = (Integer) objLJJIFFI7;
        Object objLJJIFFI8 = input.LJJIFFI("is_app_pay", Reflection.getOrCreateKotlinClass(Boolean.class));
        if (!(objLJJIFFI8 instanceof Boolean)) {
            objLJJIFFI8 = null;
        }
        boolean zLJIIIIZZ2 = C337620D5h.LJIIIIZZ((Boolean) objLJJIFFI8);
        Object objLJJIFFI9 = input.LJJIFFI("need_show_insufficient_balance_toast", Reflection.getOrCreateKotlinClass(Boolean.class));
        if (!(objLJJIFFI9 instanceof Boolean)) {
            objLJJIFFI9 = null;
        }
        boolean zLJIIIIZZ3 = C337620D5h.LJIIIIZZ((Boolean) objLJJIFFI9);
        Object objLJJIFFI10 = input.LJJIFFI("is_pay_process", Reflection.getOrCreateKotlinClass(Boolean.class));
        if (!(objLJJIFFI10 instanceof Boolean)) {
            objLJJIFFI10 = null;
        }
        boolean zLJIIIIZZ4 = C337620D5h.LJIIIIZZ((Boolean) objLJJIFFI10);
        Object objLJJIFFI11 = input.LJJIFFI("is_quick_pay", Reflection.getOrCreateKotlinClass(Boolean.class));
        if (!(objLJJIFFI11 instanceof Boolean)) {
            objLJJIFFI11 = null;
        }
        boolean zLJIIIIZZ5 = C337620D5h.LJIIIIZZ((Boolean) objLJJIFFI11);
        Object objLJJIFFI12 = input.LJJIFFI("pay_type", Reflection.getOrCreateKotlinClass(Integer.class));
        if (!(objLJJIFFI12 instanceof Integer)) {
            objLJJIFFI12 = null;
        }
        Integer num3 = (Integer) objLJJIFFI12;
        Object objLJJIFFI13 = input.LJJIFFI("order_performance_common_params", Reflection.getOrCreateKotlinClass(Map.class));
        if (!(objLJJIFFI13 instanceof Map)) {
            objLJJIFFI13 = null;
        }
        Map map3 = (Map) objLJJIFFI13;
        if (map3 != null) {
            obj = map3.get("order_type");
        } else {
            obj = null;
        }
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        String strLJIIIZ = C337620D5h.LJIIIZ(str);
        if (map3 != null) {
            obj2 = map3.get("pay_type");
        } else {
            obj2 = null;
        }
        if (map3 != null) {
            obj3 = map3.get("involved_pay");
        } else {
            obj3 = null;
        }
        C350500Dht c350500Dht = this.LIZLLL;
        if (c350500Dht != null && (c353770DnA2 = c350500Dht.LIZIZ) != null) {
            c353770DnA2.LIZJ(obj2, "pay_type");
            c353770DnA2.LIZJ(obj3, "involved_pay");
            c353770DnA2.LIZJ(strLJIIIZ, "order_type");
        }
        BuyNowViewModel buyNowViewModel = this.LIZ;
        buyNowViewModel.getClass();
        buyNowViewModel.h = "TTpay";
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 3;
        }
        final C353840DnH c353840DnH = new C353840DnH(iIntValue, list, map);
        if (zLJIIIIZZ) {
            BuyNowLog.LIZLLL("selfPayAndCheck", "returned because skipSDK == true");
            LIZLLL(c353840DnH, this.LJ, this.LIZ.h, map2, Boolean.valueOf(zLJIIIIZZ2), "order_success");
            return;
        }
        Boolean bool2 = Boolean.FALSE;
        if (Intrinsics.areEqual(bool, bool2) && Intrinsics.areEqual(this.LIZ.f, bool2) && (c352400Dkx = this.LIZJ.LIZJ) != null) {
            c352400Dkx.LIZJ();
        }
        if (map2 != 0) {
            try {
                if (map2 instanceof String) {
                    jSONObjectAnyToJSONObject = new JSONObject((String) map2);
                } else {
                    jSONObjectAnyToJSONObject = FastJSONObject.anyToJSONObject(ECHybridGsonUtil.INSTANCE.getGson(), map2);
                    if (jSONObjectAnyToJSONObject == null) {
                    }
                }
                BuyNowViewModel buyNowViewModel2 = this.LIZ;
                C352440Dl1 c352440Dl1 = new C352440Dl1(c353840DnH, this.LJ, num3, buyNowViewModel2.h, map2, bool, Boolean.valueOf(zLJIIIIZZ2));
                buyNowViewModel2.n = c352440Dl1;
                String str2 = c352440Dl1.LIZLLL;
                if (str2 != null) {
                    buyNowViewModel2.h = str2;
                }
                C350500Dht c350500Dht2 = this.LIZLLL;
                if (c350500Dht2 != null && (c353770DnA = c350500Dht2.LIZIZ) != null) {
                    c353770DnA.LIZ(BuyNowOrderNode.ORDER_TTPAY_CALL_START, System.currentTimeMillis());
                }
                final Boolean boolValueOf = Boolean.valueOf(zLJIIIIZZ2);
                final Boolean boolValueOf2 = Boolean.valueOf(zLJIIIIZZ3);
                final Boolean boolValueOf3 = Boolean.valueOf(zLJIIIIZZ4);
                final Boolean boolValueOf4 = Boolean.valueOf(zLJIIIIZZ5);
                BuyNowLog.LIZLLL("selfPayAndCheck", "ttPay starts");
                this.LIZ.c.onSendTTPayEvent(map2);
                C1146150fp4.LIZ(this.LIZIZ, jSONObjectAnyToJSONObject, new Function2<Integer, String, Unit>() { // from class: com.bytedance.android.shopping.buynow.eventcenter.handle.SelfPayAndCheckFunction$realPay$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:36:0x006a  */
                    /* JADX WARN: Removed duplicated region for block: B:41:0x0083  */
                    @Override // kotlin.jvm.functions.Function2
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public /* bridge */ /* synthetic */ kotlin.Unit invoke(java.lang.Integer r10, java.lang.String r11) {
                        /*
                            Method dump skipped, instructions count: 358
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.buynow.eventcenter.handle.SelfPayAndCheckFunction$realPay$1.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
                    }
                });
                BuyNowLog.LIZLLL("selfPayAndCheck", "selfPayAndCheck finishes");
                chainNextCallback.invoke(C0E67.LIZJ(false, null, null, 7));
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.buy.eve.han3.sel14", "oexeas", "java/lang/Exception", ProfileManager.VERSION);
                BuyNowLog.LIZLLL("selfPayAndCheck", "error transforming payParams to JSONObject");
                C352810Dlc.LIZLLL(this.LIZ.c, "selfPayAndCheck", "error when transform yata fields to JSON", input);
            }
        }
        BuyNowLog.LIZLLL("selfPayAndCheck", "pay_params is null");
        C352810Dlc.LIZLLL(this.LIZ.c, "selfPayAndCheck", "pay_params is null", input);
    }

    public C353760Dn9(BuyNowViewModel viewModel, Context context, CheckPayStatusController checkPayStatusController, C350500Dht c350500Dht) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(checkPayStatusController, "checkPayStatusController");
        this.LIZ = viewModel;
        this.LIZIZ = context;
        this.LIZJ = checkPayStatusController;
        this.LIZLLL = c350500Dht;
        this.LJFF = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"Checking", "success", "Fail"});
    }

    public final void LIZLLL(C353840DnH c353840DnH, int i, String str, Map<String, ? extends Object> map, Boolean bool, String str2) {
        BuyNowLog.LIZLLL("selfPayAndCheck", "check starts");
        if (!this.LJFF.contains(this.LIZ.h)) {
            if (Intrinsics.areEqual(bool, Boolean.TRUE) || i == 119) {
                this.LIZJ.LIZ(c353840DnH, i, str, map);
                this.LIZ.c.LIZLLL(str2);
            }
        }
    }
}
