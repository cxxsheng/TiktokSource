package com.bytedance.android.live.recharge;

import X.C0A4S;
import X.C1407960mdL;
import X.C1481450oXs;
import X.C1485860oez;
import X.C1486800ogV;
import X.C1621630sBy;
import X.C1635670sYc;
import X.C1637570sbg;
import X.C1641000shD;
import X.C1643180skj;
import X.C17HY;
import X.C17OY;
import X.C19913212ox;
import X.C21068417Pz;
import X.C21150717j4;
import X.C21151617jD;
import X.C21154617jh;
import X.C21155217jn;
import X.C21160317kc;
import X.C21163017l3;
import X.C21198317qk;
import X.C945080aal;
import X.InterfaceC1648280ssx;
import X.InterfaceC21148917im;
import X.InterfaceC21150917j6;
import X.InterfaceC21151317jA;
import X.InterfaceC21151817jF;
import X.InterfaceC275950Akw;
import Y.AConsumerS130S0100000_43;
import Y.AFunctionS475S0100000_43;
import Y.AObjectS332S0100000_43;
import Y.AObjectS67S1200000_43;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.ai.api.model.RechargeCurrentCacheData;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.recharge.core.RechargeScope;
import com.bytedance.android.live.recharge.exchange.IAutoExchangeService;
import com.bytedance.android.live.recharge.order.BusinessType;
import com.bytedance.android.live.recharge.platform.business.IExchangeStatusService;
import com.bytedance.android.live.recharge.platform.business.model.diamond.ICustomDiamond;
import com.bytedance.android.live.recharge.platform.model.NoPasswordPayType;
import com.bytedance.android.live.recharge.view.CJShadowNode;
import com.bytedance.android.live.recharge.view.RechargeCjComponentView;
import com.bytedance.android.live.revenue.platform.network.api.INetworkService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.event.ShowPayCancelChargePanelEvent;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.shadow.ShadowNode;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.functions.Consumer;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.TypesJVMKt;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public class RechargeService implements IRechargeService {
    public C17OY mPayCancelRecoverService;
    public RechargeCurrentCacheData rechargeCurrentCacheData;

    @Override // com.bytedance.android.live.recharge.IRechargeService
    public void clearCurrentRechargeCacheDataObject() {
        this.rechargeCurrentCacheData = null;
    }

    @Override // com.bytedance.android.live.recharge.IRechargeService
    public InterfaceC275950Akw getCJExternalService() {
        return C1407960mdL.LIZ;
    }

    @Override // com.bytedance.android.live.recharge.IRechargeService
    public boolean isRechargeDialogShowing() {
        return C21150717j4.LIZ;
    }

    @Override // com.bytedance.android.live.recharge.IRechargeService
    public InterfaceC21151317jA getRechargeJsFactory() {
        return new InterfaceC21151317jA() { // from class: X.17j2
        };
    }

    @Override // com.bytedance.android.live.recharge.IRechargeService, X.InterfaceC21151417jB
    public InterfaceC21148917im rechargeCenter() {
        return RechargeCenter.getInstance();
    }

    public RechargeService() {
        ServiceManager.registerService(IRechargeService.class, this);
    }

    @Override // com.bytedance.android.live.recharge.IRechargeService, X.InterfaceC21151417jB
    public RechargeCurrentCacheData getCurrentRechargeCacheDataObject() {
        if (this.rechargeCurrentCacheData == null) {
            this.rechargeCurrentCacheData = new RechargeCurrentCacheData();
        }
        return this.rechargeCurrentCacheData;
    }

    @Override // com.bytedance.android.live.recharge.IRechargeService
    public IAutoExchangeService getExchangeUtils() {
        IAutoExchangeService iAutoExchangeServiceLIZ = C21160317kc.LIZ(C21163017l3.LIZIZ());
        if (iAutoExchangeServiceLIZ == null) {
            return new IAutoExchangeService() { // from class: X.17j3
                @Override // com.bytedance.android.live.recharge.exchange.IAutoExchangeService
                public final boolean LJJJJLL() {
                    return false;
                }

                @Override // com.bytedance.android.live.recharge.exchange.IAutoExchangeService
                public final boolean LJJJLIIL() {
                    return false;
                }

                @Override // com.bytedance.android.live.recharge.exchange.IAutoExchangeService
                public final boolean LJJLIIIJJI(long j) {
                    return false;
                }
            };
        }
        return iAutoExchangeServiceLIZ;
    }

    @Override // com.bytedance.android.live.recharge.IRechargeService, X.InterfaceC21151417jB
    public List getRechargeLynxBehaviorList() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Behavior() { // from class: X.17oT
            @Override // com.lynx.tasm.behavior.Behavior
            public final ShadowNode createShadowNode() {
                return new CJShadowNode();
            }

            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new RechargeCjComponentView(context);
            }
        });
        return arrayList;
    }

    @Override // com.bytedance.android.live.recharge.IRechargeService, X.InterfaceC21151417jB
    public void fetchAutoExchangeStatus(int i) {
        boolean zKx0;
        C21154617jh c21154617jhLIZ = C1481450oXs.LIZ();
        c21154617jhLIZ.getClass();
        if (C21154617jh.LIZ() == null) {
            zKx0 = false;
        } else {
            zKx0 = C21154617jh.LIZ().Kx0();
        }
        if (C1641000shD.LIZIZ() && zKx0) {
            RechargeScope rechargeScopeLIZLLL = c21154617jhLIZ.LIZLLL();
            ScopeManager.LIZ.getClass();
            IExchangeStatusService iExchangeStatusService = (IExchangeStatusService) ScopeManager.LJFF(rechargeScopeLIZLLL, IExchangeStatusService.class);
            if (iExchangeStatusService != null) {
                iExchangeStatusService.fetchExchangeStatus(i);
            }
        }
    }

    public static /* synthetic */ Map lambda$getRechargeJsFactory$0(WeakReference weakReference, IESJsBridge iESJsBridge) {
        HashMap map = new HashMap();
        map.put("crossplatformOpenLiveRecharge", new C1485860oez(weakReference, iESJsBridge));
        return map;
    }

    @Override // com.bytedance.android.live.recharge.IRechargeService
    public void showPayCancelChargePanel(final Context context, final ShowPayCancelChargePanelEvent event) {
        if (this.mPayCancelRecoverService == null) {
            this.mPayCancelRecoverService = new C17OY();
        }
        final C17OY c17oy = this.mPayCancelRecoverService;
        c17oy.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(event, "event");
        C21198317qk.LIZIZ(C1621630sBy.LJJIII(R.string.__res_0x7f11a9ae), 1000);
        if (!c17oy.LIZ) {
            c17oy.LIZ = true;
            final Ref.LongRef longRef = new Ref.LongRef();
            String orderId = event.getOrderId();
            if (StringUtils.isEmpty(orderId)) {
                C21198317qk.LIZIZ(C1621630sBy.LJJIII(R.string.__res_0x7f11a9ad), 0);
                return;
            }
            C17HY c17hy = C17HY.LIZ;
            C1643180skj c1643180skj = new C1643180skj();
            c17hy.getClass();
            new C1635670sYc(c1643180skj.LIZIZ).LIZ("order_id", orderId);
            C21068417Pz.LIZ(c1643180skj, false);
            Observable observableFlatMap = ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/wallet_api/query_order/", TypesJVMKt.getJavaType(Reflection.typeOf(C19913212ox.class)), C0A4S.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ).flatMap(new AFunctionS475S0100000_43((Object) new AObjectS67S1200000_43(longRef, orderId, c17oy, 0), 7));
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            observableFlatMap.compose(new C945080aal()).subscribe(new Consumer() { // from class: X.17lD
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    Context context2;
                    Object next;
                    C21165317lQ c21165317lQLJIIIZ;
                    Ref.LongRef longRef2 = longRef;
                    C17OY c17oy2 = c17oy;
                    ShowPayCancelChargePanelEvent showPayCancelChargePanelEvent = event;
                    Context context3 = context;
                    if (obj instanceof ExtraResponse) {
                        EXTRA extra = ((ExtraResponse) obj).LIZLLL;
                        Intrinsics.checkNotNull(extra, "null cannot be cast to non-null type com.bytedance.android.live.recharge.model.diamond.DealSetExtra");
                        Iterator<T> it = ((C21164617lJ) extra).f.iterator();
                        while (true) {
                            context2 = null;
                            if (it.hasNext()) {
                                next = it.next();
                                long minPrice = ((ICustomDiamond) next).getMinPrice();
                                long j = longRef2.element;
                                if (minPrice <= j && j <= r11.getMaxPrice()) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        ICustomDiamond iCustomDiamond = (ICustomDiamond) next;
                        if (iCustomDiamond != null && (c21165317lQLJIIIZ = C21165317lQ.LJIIIZ(C21173417mj.LIZ(iCustomDiamond), longRef2.element, false, 1021)) != null) {
                            C21166217lZ c21166217lZ = new C21166217lZ();
                            c21166217lZ.LJ("pay_cancel_recover");
                            String gs = showPayCancelChargePanelEvent.getGs();
                            if (gs.length() == 0) {
                                gs = "ctnpay";
                            }
                            c21166217lZ.h.LIZIZ(c21166217lZ, gs, C21166217lZ.i[6]);
                            C21167817lp c21167817lp = new C21167817lp(c21166217lZ, (String) null, false, 0, false, false, 0, 0, (JSONObject) null, (NoPasswordPayType) null, (Map) null, 4094);
                            InterfaceC21154717ji interfaceC21154717jiLIZIZ = C21163017l3.LIZIZ();
                            Intrinsics.checkNotNullParameter(interfaceC21154717jiLIZIZ, "<this>");
                            C21160917ki c21160917ki = (C21160917ki) interfaceC21154717jiLIZIZ.LJIIIZ(Reflection.getOrCreateKotlinClass(C21160917ki.class));
                            if (context3 instanceof Activity) {
                                context2 = context3;
                            }
                            c21160917ki.LIZIZ(context2);
                            C21160317kc.LJII(C21163017l3.LIZIZ()).LJIJ(c21165317lQLJIIIZ, c21167817lp, BusinessType.Generic);
                        }
                    }
                    c17oy2.LIZ = false;
                }
            }, new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(c17oy, 45), 58));
        }
    }

    @Override // com.bytedance.android.live.recharge.IRechargeService
    public DialogFragment showRechargeDialogFragment(Context context, C21155217jn c21155217jn, InterfaceC21151817jF interfaceC21151817jF) {
        if (!(context instanceof FragmentActivity)) {
            return null;
        }
        return C21151617jD.LIZ(context, c21155217jn, interfaceC21151817jF);
    }

    @Override // com.bytedance.android.live.recharge.IRechargeService
    public DialogFragment showRechargeDialogFragment(Context context, Bundle bundle, InterfaceC21151817jF interfaceC21151817jF) {
        boolean z;
        if (!(context instanceof FragmentActivity)) {
            return null;
        }
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        String string = bundle.getString("KEY_CHARGE_REASON");
        String str = "";
        if (string == null) {
            string = "";
        }
        String string2 = bundle.getString("key_charge_scene");
        if (string2 == null) {
            string2 = "";
        }
        String string3 = bundle.getString("KEY_REQUEST_PAGE");
        if (string3 == null) {
            string3 = "live_detail";
        }
        String string4 = bundle.getString("key_show_type");
        if (string4 != null) {
            str = string4;
        }
        long j = bundle.getLong("key_bundle_lack_money_number", 0L);
        if (bundle.getLong("key_bundle_lack_money_number", 0L) > 0) {
            z = true;
        } else {
            z = false;
        }
        return C21151617jD.LIZ(context, new C21155217jn(false, string, string3, j, z, bundle.getInt("KEY_CHARGE_ORDER_BUSINESS_SCENE", -1), bundle.getInt("KEY_CHARGE_ORDER_SOURCE", -1), string2, str, null, null, null, null, 32256), interfaceC21151817jF);
    }

    @Override // com.bytedance.android.live.recharge.IRechargeService
    public InterfaceC1648280ssx getCashExchangeDelegate(View view, List<View> list, TextView textView, Function1<Integer, Unit> function1, int i, Context context) {
        C1481450oXs.LIZ().getClass();
        InterfaceC21150917j6 interfaceC21150917j6LIZ = C21154617jh.LIZ();
        if (interfaceC21150917j6LIZ != null) {
            return interfaceC21150917j6LIZ.getCashExchangeDelegate(view, list, textView, function1, i, context);
        }
        return null;
    }
}
