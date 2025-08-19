package X;

import android.content.Context;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.recharge.IRechargeService;
import com.bytedance.android.live.recharge.exchange.IAutoExchangeService;
import com.bytedance.android.live.recharge.model.ExchangeInfo;
import com.bytedance.android.live.recharge.model.ExchangeType;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.subjects.PublishSubject;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17nR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21177817nR implements C07VH, InterfaceC21162017kt, InterfaceC21186817ot {
    public final InterfaceC21181217nz a;
    public final PublishSubject<C21178117nU> b;
    public final InterfaceC21184517oW c;

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC21162017kt
    public final boolean LIZJ() {
        return this.c.LIZJ();
    }

    @Override // X.C07VH
    public final void onStart() {
        this.c.LIZIZ(new C21181617o3(this.a, this.b));
    }

    @Override // X.InterfaceC21162017kt
    public final boolean LIZLLL() {
        boolean zLIZLLL = this.c.LIZLLL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isExchangeEnabled: ");
        sb.append(zLIZLLL);
        C21223317um.LIZ("Incentive/IncomeExchangeService", StringBuilderCache.release(sb));
        return zLIZLLL;
    }

    @Override // X.InterfaceC21162017kt
    public final void LJFF(C21190417pT request) {
        Intrinsics.checkNotNullParameter(request, "request");
        this.a.LIZLLL(request).subscribe();
    }

    @Override // X.InterfaceC21162017kt
    public final void LIZ(C21170117mC request) {
        Intrinsics.checkNotNullParameter(request, "request");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("show exchange dialog, request = ");
        sb.append(request);
        C21223317um.LIZLLL("Incentive/IncomeExchangeService", StringBuilderCache.release(sb));
        this.c.LIZ(request);
    }

    @Override // X.InterfaceC21186817ot
    public final long LIZIZ(AbstractC21185717oi currencyType) {
        Intrinsics.checkNotNullParameter(currencyType, "currencyType");
        Long lLIZIZ = this.a.LIZIZ(currencyType);
        if (lLIZIZ != null) {
            return lLIZIZ.longValue();
        }
        return 0L;
    }

    public C21177817nR(InterfaceC21181217nz balanceRepository) {
        InterfaceC21184517oW c21177717nQ;
        Intrinsics.checkNotNullParameter(balanceRepository, "balanceRepository");
        this.a = balanceRepository;
        PublishSubject<C21178117nU> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.b = publishSubjectCreate;
        if (C21178417nX.LIZIZ) {
            c21177717nQ = new C21177717nQ();
        } else if (C21178417nX.LIZJ) {
            c21177717nQ = new InterfaceC21184517oW() { // from class: X.17lj
                public C21181617o3 LIZ;

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.InterfaceC21184517oW
                public final boolean LIZJ() {
                    if (LIZLLL() && !((Boolean) C21059817Mr.LJ.getValue(null, C21059817Mr.LIZ[3])).booleanValue()) {
                        return true;
                    }
                    return false;
                }

                @Override // X.InterfaceC21184517oW
                public final boolean LIZLLL() {
                    ExchangeInfo exchangeInfoLIZ = ((C17O8) C21171317mO.LIZJ.LIZIZ).LIZ();
                    if (((Boolean) C20470414wd.LIZLLL.getValue(null, C20470414wd.LIZ[2])).booleanValue() && !C21146617iP.LIZIZ() && !exchangeInfoLIZ.getHideCashExchange()) {
                        return true;
                    }
                    return false;
                }

                @Override // X.InterfaceC21184517oW
                public final void LIZIZ(C21181617o3 context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    this.LIZ = context;
                }

                @Override // X.InterfaceC21184517oW
                public final void LIZ(C21170117mC request) {
                    Intrinsics.checkNotNullParameter(request, "request");
                    Context context = request.LIZ;
                    ExchangeType exchangeType = request.LIZIZ;
                    long j = request.LIZJ;
                    InterfaceC21185817oj interfaceC21185817oj = request.LIZLLL;
                    IImageModel iImageModel = request.LJ;
                    Map<String, String> linkedHashMap = request.LJFF;
                    if (linkedHashMap == null) {
                        linkedHashMap = new LinkedHashMap<>();
                    }
                    C1481450oXs.LIZ().getClass();
                    InterfaceC21150917j6 interfaceC21150917j6LIZ = C21154617jh.LIZ();
                    if (interfaceC21150917j6LIZ != null) {
                        interfaceC21150917j6LIZ.fN(context, exchangeType, iImageModel, j, linkedHashMap, interfaceC21185817oj);
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.InterfaceC21184517oW
                public final boolean LJII(long j) {
                    long jLongValue;
                    if (!LIZLLL()) {
                        C21223317um.LIZLLL("Incentive/DouyinLiteIncomeExchangeStrategy", "exchange is not possible because feature is disabled");
                        return false;
                    }
                    ExchangeInfo exchangeInfoLIZ = ((C17O8) C21171317mO.LIZJ.LIZIZ).LIZ();
                    C21181617o3 c21181617o3 = null;
                    if (C20470314wc.LIZ()) {
                        C21181617o3 c21181617o32 = this.LIZ;
                        if (c21181617o32 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("context");
                        } else {
                            c21181617o3 = c21181617o32;
                        }
                        Long lLIZIZ = c21181617o3.LIZ.LIZIZ(C21188817pD.LIZ);
                        if (lLIZIZ != null) {
                            jLongValue = lLIZIZ.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        if (jLongValue / 10 >= j) {
                            return true;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("exchange is not possible because asset is not enough: fen = ");
                        sb.append(jLongValue);
                        sb.append(", diamond = ");
                        sb.append(j);
                        C21223317um.LIZLLL("Incentive/DouyinLiteIncomeExchangeStrategy", StringBuilderCache.release(sb));
                        return false;
                    }
                    if (C17OA.LIZ() != 0 && !exchangeInfoLIZ.getHideCombineExchange()) {
                        if ((exchangeInfoLIZ.getExchangeBalance() + exchangeInfoLIZ.getGoldBalance()) / 10 < j || !LIZLLL() || ((Boolean) C21059817Mr.LJ.getValue(null, C21059817Mr.LIZ[3])).booleanValue()) {
                            return false;
                        }
                        return true;
                    }
                    if (exchangeInfoLIZ.getExchangeDiamond() < j || !LIZLLL() || ((Boolean) C21059817Mr.LJ.getValue(null, C21059817Mr.LIZ[3])).booleanValue()) {
                        return false;
                    }
                    return true;
                }
            };
        } else {
            c21177717nQ = new InterfaceC21184517oW() { // from class: X.17mB
                @Override // X.InterfaceC21184517oW
                public final void LIZIZ(C21181617o3 context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                }

                @Override // X.InterfaceC21184517oW
                public final boolean LIZJ() {
                    IAutoExchangeService iAutoExchangeServiceLIZ = C21160317kc.LIZ(C21163017l3.LIZIZ());
                    if (iAutoExchangeServiceLIZ == null || !iAutoExchangeServiceLIZ.LJJJJLL()) {
                        return false;
                    }
                    return true;
                }

                @Override // X.InterfaceC21184517oW
                public final boolean LIZLLL() {
                    IAutoExchangeService iAutoExchangeServiceLIZ = C21160317kc.LIZ(C21163017l3.LIZIZ());
                    if (iAutoExchangeServiceLIZ == null || !iAutoExchangeServiceLIZ.LJJJLIIL()) {
                        return false;
                    }
                    return true;
                }

                @Override // X.InterfaceC21184517oW
                public final boolean LJII(long j) {
                    IAutoExchangeService iAutoExchangeServiceLIZ = C21160317kc.LIZ(C21163017l3.LIZIZ());
                    if (iAutoExchangeServiceLIZ != null && iAutoExchangeServiceLIZ.LJJLIIIJJI(j)) {
                        return true;
                    }
                    return false;
                }

                @Override // X.InterfaceC21184517oW
                public final void LIZ(C21170117mC request) {
                    Intrinsics.checkNotNullParameter(request, "request");
                    Context context = request.LIZ;
                    ExchangeType exchangeType = request.LIZIZ;
                    long j = request.LIZJ;
                    InterfaceC21185817oj interfaceC21185817oj = request.LIZLLL;
                    IImageModel iImageModel = request.LJ;
                    Map<String, String> linkedHashMap = request.LJFF;
                    if (linkedHashMap == null) {
                        linkedHashMap = new LinkedHashMap<>();
                    }
                    C1481450oXs.LIZ().getClass();
                    InterfaceC21150917j6 interfaceC21150917j6LIZ = C21154617jh.LIZ();
                    if (interfaceC21150917j6LIZ != null) {
                        interfaceC21150917j6LIZ.fN(context, exchangeType, iImageModel, j, linkedHashMap, interfaceC21185817oj);
                    }
                }
            };
        }
        this.c = c21177717nQ;
    }

    @Override // X.InterfaceC21162017kt
    public final boolean LJII(long j) {
        boolean zLJII = this.c.LJII(j);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isExchangePossible: ");
        sb.append(zLJII);
        sb.append(", targetDiamond = ");
        sb.append(j);
        C21223317um.LIZ("Incentive/IncomeExchangeService", StringBuilderCache.release(sb));
        return zLJII;
    }

    @Override // X.InterfaceC21186817ot
    public final void LJIIIIZZ(C21178117nU result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.LIZIZ == 0) {
            IService service = ServiceManager.getService(IRechargeService.class);
            Intrinsics.checkNotNull(service);
            InterfaceC21148917im interfaceC21148917imRechargeCenter = ((IRechargeService) service).rechargeCenter();
            long availableDiamonds = interfaceC21148917imRechargeCenter.getAvailableDiamonds();
            long j = result.LIZLLL + availableDiamonds;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updating local diamond amount: ");
            sb.append(availableDiamonds);
            sb.append(" + ");
            sb.append(result.LIZLLL);
            sb.append(" = ");
            sb.append(j);
            C21223317um.LIZLLL("Incentive/IncomeExchangeService", StringBuilderCache.release(sb));
            interfaceC21148917imRechargeCenter.setAvailableDiamonds(j);
        }
        this.b.onNext(result);
    }
}
