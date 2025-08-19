package X;

import X.C354770Dom;
import X.C355030DpC;
import X.C355440Dpr;
import X.C355590Dq6;
import X.C355810DqS;
import X.InterfaceC355460Dpt;
import X.InterfaceC355890Dqa;
import com.bytedance.android.shopping.abscontainer.commonbiz.constant.CheckOrderTriggerOrigin;
import com.bytedance.android.shopping.abscontainer.commonbiz.constant.CheckStatus;
import com.bytedance.android.shopping.abscontainer.commonbiz.constant.track.TradeCheckPoint$Node;
import com.bytedance.android.shopping.skubuy.constant.TTPayCode;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DpC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C355030DpC<STATE extends InterfaceC355460Dpt & InterfaceC355890Dqa, PROPS extends C355810DqS> extends AbstractC354900Doz<STATE, PROPS> {
    public final String LIZIZ;
    public final List<CheckStatus> LIZJ;

    @Override // X.AbstractC354900Doz
    public final String LIZLLL() {
        return this.LIZIZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C355030DpC(C355550Dq2<STATE, PROPS> containerContext) {
        super(containerContext);
        Intrinsics.checkNotNullParameter(containerContext, "containerContext");
        this.LIZIZ = "selfPayAndCheck";
        this.LIZJ = CollectionsKt__CollectionsKt.listOf((Object[]) new CheckStatus[]{CheckStatus.CHECKING, CheckStatus.SUCCESS, CheckStatus.FAIL});
    }

    @Override // X.AbstractC354900Doz
    public final void LJ(C354880Dox eventData) {
        Object obj;
        Map map;
        Object obj2;
        Integer num;
        Object obj3;
        List list;
        Object obj4;
        Boolean bool;
        boolean zBooleanValue;
        Object obj5;
        Map mapEmptyMap;
        Object obj6;
        boolean zBooleanValue2;
        Object obj7;
        final Integer num2;
        Object obj8;
        final boolean zBooleanValue3;
        Object obj9;
        Integer num3;
        Object obj10;
        int iIntValue;
        Boolean bool2;
        Boolean bool3;
        Intrinsics.checkNotNullParameter(eventData, "eventData");
        this.LIZ.LIZLLL.LIZ().LIZ("trade_checkpoint", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("type", TradeCheckPoint$Node.PAY_START.getRawValue())));
        Map<String, Object> mapLIZ = eventData.LIZ();
        Map map2 = null;
        if (mapLIZ != null) {
            obj = mapLIZ.get("check_pay_status_params");
        } else {
            obj = null;
        }
        if (obj instanceof Map) {
            map = (Map) obj;
        } else {
            map = null;
        }
        if (mapLIZ != null) {
            obj2 = mapLIZ.get("check_pay_status_times");
        } else {
            obj2 = null;
        }
        if (obj2 instanceof Integer) {
            num = (Integer) obj2;
        } else {
            num = null;
        }
        if (mapLIZ != null) {
            obj3 = mapLIZ.get("check_pay_status_times_gaps");
        } else {
            obj3 = null;
        }
        if (obj3 instanceof List) {
            list = (List) obj3;
        } else {
            list = null;
        }
        if (mapLIZ != null) {
            obj4 = mapLIZ.get("skip_sdk");
        } else {
            obj4 = null;
        }
        if (obj4 instanceof Boolean) {
            bool = (Boolean) obj4;
        } else {
            bool = null;
        }
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        if (mapLIZ != null) {
            obj5 = mapLIZ.get("pay_params");
        } else {
            obj5 = null;
        }
        if (!(obj5 instanceof Map) || (mapEmptyMap = (Map) obj5) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        if (mapLIZ != null) {
            obj6 = mapLIZ.get("pay_with_wechat_or_alipay");
        } else {
            obj6 = null;
        }
        if ((obj6 instanceof Boolean) && (bool3 = (Boolean) obj6) != null) {
            zBooleanValue2 = bool3.booleanValue();
        } else {
            zBooleanValue2 = false;
        }
        if (mapLIZ != null) {
            obj7 = mapLIZ.get("service");
        } else {
            obj7 = null;
        }
        if (obj7 instanceof Integer) {
            num2 = (Integer) obj7;
        } else {
            num2 = null;
        }
        if (mapLIZ != null) {
            obj8 = mapLIZ.get("is_app_pay");
        } else {
            obj8 = null;
        }
        if ((obj8 instanceof Boolean) && (bool2 = (Boolean) obj8) != null) {
            zBooleanValue3 = bool2.booleanValue();
        } else {
            zBooleanValue3 = false;
        }
        if (mapLIZ != null) {
            obj9 = mapLIZ.get("pay_type");
        } else {
            obj9 = null;
        }
        if (obj9 instanceof Integer) {
            num3 = (Integer) obj9;
        } else {
            num3 = null;
        }
        if (mapLIZ != null) {
            obj10 = mapLIZ.get("order_performance_common_params");
        } else {
            obj10 = null;
        }
        if (obj10 instanceof Map) {
            map2 = (Map) obj10;
        }
        ((InterfaceC355460Dpt) this.LIZ.LIZ).LJJ(CheckStatus.TTPAY);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 3;
        }
        ((InterfaceC355460Dpt) this.LIZ.LIZ).LJJII(new C355440Dpr(new C355500Dpx(iIntValue, list, map), 0, num3, mapEmptyMap, zBooleanValue2, zBooleanValue3));
        if (zBooleanValue) {
            LJFF(zBooleanValue3, Integer.valueOf(TTPayCode.SUCCESS.getRawValue()), CheckOrderTriggerOrigin.ORDER_SUCCESS);
            return;
        }
        if (!((InterfaceC355460Dpt) this.LIZ.LIZ).LJIJJ() && !zBooleanValue2) {
            ((InterfaceC355890Dqa) this.LIZ.LIZ).LJIIL().LIZJ(new C354970Dp6(false, false, false, false, 14));
        }
        ((InterfaceC355460Dpt) this.LIZ.LIZ).LJI().LIZJ(new C354740Doj(map2));
        C354710Dog.LIZIZ(this.LIZ.LJFF, mapEmptyMap, new Function2<Integer, String, Unit>(this) { // from class: com.bytedance.android.shopping.abscontainer.commonbiz.customevent.SelfPayAndCheckEvent$realPay$1
            public final /* synthetic */ C355030DpC<InterfaceC355460Dpt, C355810DqS> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
                this.this$0 = this;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Integer num4, String str) {
                int iIntValue2;
                Integer num5 = num4;
                String str2 = str;
                ((InterfaceC355460Dpt) this.this$0.LIZ.LIZ).LJI().LIZJ(new C354770Dom(str2));
                C355440Dpr c355440DprLJJI = ((InterfaceC355460Dpt) this.this$0.LIZ.LIZ).LJJI();
                if (c355440DprLJJI != null) {
                    c355440DprLJJI.LIZIZ = num5;
                }
                int iIntValue3 = 0;
                if (num5 != null && num5.intValue() == 0) {
                    boolean z = zBooleanValue3;
                    if (!z) {
                        this.this$0.LJFF(z, num5, CheckOrderTriggerOrigin.CASHIER_CALLBACK);
                    } else {
                        C355030DpC<InterfaceC355460Dpt, C355810DqS> c355030DpC = this.this$0;
                        Integer num6 = num2;
                        C355590Dq6 c355590Dq6LIZ = c355030DpC.LIZ.LIZLLL.LIZ();
                        Pair[] pairArr = new Pair[4];
                        pairArr[0] = TuplesKt.to("error_code", "");
                        pairArr[1] = TuplesKt.to(PushMessageHelper.ERROR_MESSAGE, "");
                        pairArr[2] = TuplesKt.to("result", 1);
                        if (num6 != null) {
                            iIntValue3 = num6.intValue();
                        }
                        pairArr[3] = TuplesKt.to("service", Integer.valueOf(iIntValue3));
                        c355590Dq6LIZ.LIZ("wallet_cashier_sdk_by_ds", MapsKt__MapsKt.mapOf(pairArr));
                        this.this$0.LJFF(zBooleanValue3, num5, CheckOrderTriggerOrigin.ORDER_SUCCESS);
                    }
                } else {
                    int rawValue = TTPayCode.INSUFFICIENT_BALANCE.getRawValue();
                    if (num5 != null && num5.intValue() == rawValue) {
                        this.this$0.LIZ.LIZLLL.uiAbility().showToast("余额不足，请切换其他支付方式");
                    }
                    C355030DpC<InterfaceC355460Dpt, C355810DqS> c355030DpC2 = this.this$0;
                    Integer num7 = num2;
                    C355590Dq6 c355590Dq6LIZ2 = c355030DpC2.LIZ.LIZLLL.LIZ();
                    Pair[] pairArr2 = new Pair[4];
                    if (num5 != null) {
                        iIntValue2 = num5.intValue();
                    } else {
                        iIntValue2 = -1;
                    }
                    pairArr2[0] = TuplesKt.to("error_code", Integer.valueOf(iIntValue2));
                    if (str2 == null) {
                        str2 = "";
                    }
                    pairArr2[1] = TuplesKt.to(PushMessageHelper.ERROR_MESSAGE, str2);
                    pairArr2[2] = TuplesKt.to("result", 0);
                    if (num7 != null) {
                        iIntValue3 = num7.intValue();
                    }
                    pairArr2[3] = TuplesKt.to("service", Integer.valueOf(iIntValue3));
                    c355590Dq6LIZ2.LIZ("wallet_cashier_sdk_by_ds", MapsKt__MapsKt.mapOf(pairArr2));
                    this.this$0.LJFF(zBooleanValue3, num5, CheckOrderTriggerOrigin.CASHIER_CALLBACK);
                }
                return Unit.INSTANCE;
            }
        });
        eventData.LIZIZ(new C354910Dp0(30, null, null, true, false));
    }

    public final void LJFF(boolean z, Integer num, CheckOrderTriggerOrigin checkOrderTriggerOrigin) {
        if (!z) {
            int rawValue = TTPayCode.WECHAT_NOT_INSTALLED.getRawValue();
            if (num == null || num.intValue() != rawValue) {
                return;
            }
        }
        if (!this.LIZJ.contains(((InterfaceC355460Dpt) this.LIZ.LIZ).LIZJ())) {
            ((InterfaceC355460Dpt) this.LIZ.LIZ).LJIJI().LIZJ(new C356040Dqp<>(checkOrderTriggerOrigin));
        }
    }
}
