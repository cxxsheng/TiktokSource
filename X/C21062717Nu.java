package X;

import Y.AConsumerS130S0100000_43;
import Y.AObjectS134S0000000_43;
import Y.AObjectS332S0100000_43;
import Y.AObjectS46S0000000_43;
import Y.AObjectS80S0101000_43;
import com.bytedance.android.annie.api.bridge.IJSBridgeManager;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.recharge.exchange.jsbridge.GetMemAutoExchangeStatusResultModel;
import com.bytedance.android.live.recharge.exchange.model.GetAutoExchangeStatusResult;
import com.bytedance.android.live.recharge.platform.business.IExchangeStatusService;
import com.bytedance.android.live.revenue.platform.network.api.INetworkService;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.17Nu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21062717Nu implements C07VH, IExchangeStatusService {
    public final CompositeDisposable a = new CompositeDisposable();
    public final Lazy b = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new AObjectS46S0000000_43(341));

    public final C21062817Nv LIZ() {
        return (C21062817Nv) this.b.getValue();
    }

    @Override // com.bytedance.android.live.recharge.platform.business.IExchangeStatusService
    public final int getAutoExchangeStatus() {
        return LIZ().b.c.intValue();
    }

    @Override // com.bytedance.android.live.recharge.platform.business.IExchangeStatusService
    public final boolean isExchangeStatusUnsync() {
        return LIZ().Yk1();
    }

    @Override // X.C07VH
    public final void onStop() {
        this.a.clear();
        LIZ().a.clear();
    }

    @Override // X.C07VH
    public final void onStart() {
        RxUtilKt.LIZIZ(((C17AI) C1486800ogV.LIZ(C17AI.class)).qk(new InterfaceC1417900mtN() { // from class: X.0mtB
            @Override // X.InterfaceC1417910mtO
            public final Map<String, InterfaceC1418390muA<Object, ?>> LIZ(IJSBridgeManager iJSBridgeManager) {
                return C1417660msz.LIZ(iJSBridgeManager);
            }

            @Override // X.InterfaceC1417910mtO
            public final Map<String, BaseStatelessMethod<Object, ?>> LIZIZ(IJSBridgeManager iJSBridgeManager) {
                return C1417660msz.LIZIZ(iJSBridgeManager);
            }

            @Override // X.InterfaceC1417900mtN
            public final Map<String, BaseStatelessMethod<?, ?>> LIZJ(IJSBridgeManager manager) {
                Intrinsics.checkNotNullParameter(manager, "manager");
                return MapsKt__MapsKt.emptyMap();
            }

            @Override // X.InterfaceC1417900mtN
            public final Map<String, BaseStatefulMethod.Provider> LIZLLL(IJSBridgeManager manager) {
                Intrinsics.checkNotNullParameter(manager, "manager");
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("getMemAutoExchangeStatus", new BaseStatefulMethod.Provider() { // from class: X.0mtC
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new AbstractC1414940mob<JsonObject, GetMemAutoExchangeStatusResultModel>() { // from class: X.0nwr
                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r0v8, types: [X.0PF5] */
                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                            public final void invoke(Object params, CallContext context) {
                                Integer numValueOf;
                                Intrinsics.checkNotNullParameter(params, "params");
                                Intrinsics.checkNotNullParameter(context, "context");
                                C1481450oXs.LIZ().getClass();
                                InterfaceC15980067j.LJJLIL.getClass();
                                IExchangeStatusService iExchangeStatusService = (IExchangeStatusService) ((InterfaceC1458510nws) C1486800ogV.LJ(C15979067i.LIZ(), IExchangeStatusService.class));
                                if (iExchangeStatusService != null) {
                                    numValueOf = Integer.valueOf(iExchangeStatusService.getAutoExchangeStatus());
                                } else {
                                    numValueOf = null;
                                }
                                GetMemAutoExchangeStatusResultModel getMemAutoExchangeStatusResultModel = new GetMemAutoExchangeStatusResultModel();
                                ?? r0 = new Object() { // from class: X.0PF5

                                    @SerializedName("status")
                                    public Number LIZ;

                                    public final void LIZ(Number number) {
                                        this.LIZ = number;
                                    }
                                };
                                r0.LIZ(numValueOf);
                                getMemAutoExchangeStatusResultModel.LIZIZ(r0);
                                getMemAutoExchangeStatusResultModel.LIZ(GetMemAutoExchangeStatusResultModel.Code.Success);
                                finishWithResult(getMemAutoExchangeStatusResultModel);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("return autoExchangeStatus: ");
                                sb.append(numValueOf);
                                ALogger.i("GetAutoExchangeStatusMethod", StringBuilderCache.release(sb));
                            }
                        };
                    }
                }));
            }
        }), this.a);
        RxUtilKt.LIZIZ(((C17AI) C1486800ogV.LIZ(C17AI.class)).JP0("auto_exchange_switch_changed").observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 413), 741)), this.a);
    }

    @Override // com.bytedance.android.live.recharge.platform.business.IExchangeStatusService
    public final Observable<Integer> fetchExchangeStatus(int i) {
        if (!(!LIZ().Yk1())) {
            return null;
        }
        C21062817Nv c21062817NvLIZ = LIZ();
        c21062817NvLIZ.getClass();
        if (!((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).isLogin()) {
            return null;
        }
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        Observable observableLJJIZ = ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/growth/income_exchange/get_auto_exchange_status/", TypesJVMKt.getJavaType(Reflection.typeOf(GetAutoExchangeStatusResult.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(observableLJJIZ.compose(new C945080aal()).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS80S0101000_43(i, c21062817NvLIZ, 6), 681), new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(175), 682)), c21062817NvLIZ.a);
        return c21062817NvLIZ.c;
    }

    @Override // com.bytedance.android.live.recharge.platform.business.IExchangeStatusService
    public final void syncExchangeStatus(int i, boolean z) {
        LIZ().syncExchangeStatus(i, z);
    }
}
