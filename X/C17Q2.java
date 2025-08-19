package X;

import Y.AConsumerS130S0100000_43;
import Y.AFunctionS471S0100000_39;
import Y.AFunctionS475S0100000_43;
import Y.AObjectS130S0000000_39;
import Y.AObjectS134S0000000_43;
import Y.AObjectS332S0100000_43;
import android.os.SystemClock;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.rxutils.RxCompatKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.recharge.IWalletInfo;
import com.bytedance.android.live.recharge.trace.RechargeTraceStep;
import com.bytedance.android.live.revenue.platform.network.api.INetworkService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.TypesJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.17Q2, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17Q2 implements C07VH, InterfaceC21145717iG {
    public static final C17Q1 f = new C17Q1(0, new C11II("<local>", null), C21075617St.g);
    public final C21158117kG a;
    public final C17Q4 b;
    public final C21158117kG c;
    public final C21159617kV d;
    public final C17Q0 e;

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC21145717iG
    public final C21159617kV LIZJ() {
        return this.d;
    }

    @Override // X.InterfaceC21145717iG
    public final C21158117kG LJJJJI() {
        return this.c;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.17Q0] */
    public C17Q2() {
        C21158117kG c21158117kG = new C21158117kG(f);
        this.a = c21158117kG;
        this.b = C17Q4.LIZ;
        this.c = c21158117kG;
        this.d = new C21159617kV(c21158117kG, new AObjectS134S0000000_43(239));
        this.e = new C17Q3() { // from class: X.17Q0
            @Override // X.C17Q3
            public final Observable<IWalletInfo> LIZIZ(Observable<IWalletInfo> upstream) {
                Intrinsics.checkNotNullParameter(upstream, "upstream");
                return upstream;
            }

            @Override // X.C17Q3
            public final void LJ(C1643180skj receiver) {
                Intrinsics.checkNotNullParameter(receiver, "$receiver");
            }

            @Override // X.C17Q3
            public final void LIZ(C11II request) {
                Intrinsics.checkNotNullParameter(request, "request");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("update balance begin, request = ");
                sb.append(request);
                C21223317um.LIZ("Recharge/WalletBalanceService", StringBuilderCache.release(sb));
            }

            @Override // X.C17Q3
            public final void LIZLLL(C11II request, Throwable throwable) {
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("update balance error, request = ");
                sb.append(request);
                C21223317um.LJ("Recharge/WalletBalanceService", StringBuilderCache.release(sb), throwable);
            }

            @Override // X.C17Q3
            public final void LIZJ(C11II request, IWalletInfo walletInfo) {
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(walletInfo, "walletInfo");
                C17Q1 c17q1 = new C17Q1(walletInfo.getDiamond(), request, C21075717Su.LIZIZ());
                this.LIZ.a.setValue(c17q1);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("update balance complete, request = ");
                sb.append(request);
                sb.append(", diamond = ");
                sb.append(c17q1.LIZ);
                C21223317um.LIZLLL("Recharge/WalletBalanceService", StringBuilderCache.release(sb));
            }
        };
    }

    @Override // X.C07VH
    public final void onStart() {
        C17Q4 c17q4 = this.b;
        C17Q0 processor = this.e;
        c17q4.getClass();
        Intrinsics.checkNotNullParameter(processor, "processor");
        List<C17Q3> list = C17Q4.LIZIZ;
        ((ArrayList) list).add(processor);
        C17Q4 dataSource = this.b;
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        C21066917Pk processor2 = new C17Q3() { // from class: X.17Pk
            @Override // X.C17Q3
            public final void LIZ(C11II request) {
                Intrinsics.checkNotNullParameter(request, "request");
            }

            @Override // X.C17Q3
            public final Observable<IWalletInfo> LIZIZ(Observable<IWalletInfo> upstream) {
                Intrinsics.checkNotNullParameter(upstream, "upstream");
                return RxUtilKt.LJ(RxCompatKt.LIZJ(upstream, new C21080117Um(3, PageSessionHandleDelay.DEFAULT)));
            }

            @Override // X.C17Q3
            public final void LJ(C1643180skj c1643180skj) {
                Intrinsics.checkNotNullParameter(c1643180skj, "<this>");
                C21068417Pz.LIZ(c1643180skj, true);
                c1643180skj.LIZ(new AbstractC21067417Pp() { // from class: X.17Pi
                    @Override // X.AbstractC21067417Pp
                    public final C21067617Pr LJIILIIL(String path, C21067617Pr originalRequest) {
                        Intrinsics.checkNotNullParameter(path, "path");
                        Intrinsics.checkNotNullParameter(originalRequest, "originalRequest");
                        if (!C21067517Pq.LIZ()) {
                            return originalRequest;
                        }
                        Map<String, String> map = originalRequest.LIZJ;
                        JSONObject jSONObject = new JSONObject();
                        for (Map.Entry<String, String> entry : map.entrySet()) {
                            C460901k4.LIZ(jSONObject, entry.getKey(), entry.getValue());
                        }
                        C1642870skE.LIZ("ttlive_recharge_api_check_wallet_info_request", jSONObject, new JSONObject());
                        return originalRequest;
                    }

                    @Override // X.AbstractC21067417Pp
                    public final void LJIILL(String path, C21067617Pr request, C12M6 response) {
                        Intrinsics.checkNotNullParameter(path, "path");
                        Intrinsics.checkNotNullParameter(request, "request");
                        Intrinsics.checkNotNullParameter(response, "response");
                        if (!C21067517Pq.LIZ()) {
                            return;
                        }
                        JSONObject jSONObject = new JSONObject();
                        C460901k4.LIZ(jSONObject, "data", response.LIZJ);
                        JSONObject jSONObject2 = new JSONObject();
                        DATA data = response.LIZJ;
                        if (data instanceof IWalletInfo) {
                            Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.bytedance.android.live.recharge.IWalletInfo");
                            C460901k4.LIZ(jSONObject2, "diamond", Long.valueOf(((IWalletInfo) data).getDiamond()));
                        } else {
                            C460901k4.LIZ(jSONObject2, "data_error", 0);
                        }
                        C1642870skE.LIZ("ttlive_recharge_api_check_wallet_info_response", jSONObject2, jSONObject);
                    }
                });
            }

            @Override // X.C17Q3
            public final void LIZJ(C11II request, IWalletInfo walletInfo) {
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(walletInfo, "walletInfo");
            }

            @Override // X.C17Q3
            public final void LIZLLL(C11II request, Throwable throwable) {
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(throwable, "throwable");
            }
        };
        dataSource.getClass();
        Intrinsics.checkNotNullParameter(processor2, "processor");
        ((ArrayList) list).add(processor2);
        C21066617Ph processor3 = new C17Q3() { // from class: X.17Ph
            public static final C11I6<Long> LIZIZ = new Object() { // from class: X.11I6
            };

            @Override // X.C17Q3
            public final Observable<IWalletInfo> LIZIZ(Observable<IWalletInfo> upstream) {
                Intrinsics.checkNotNullParameter(upstream, "upstream");
                return upstream;
            }

            @Override // X.C17Q3
            public final void LJ(C1643180skj receiver) {
                Intrinsics.checkNotNullParameter(receiver, "$receiver");
            }

            @Override // X.C17Q3
            public final void LIZ(C11II request) {
                Intrinsics.checkNotNullParameter(request, "request");
                C11I5 c11i5 = request.LIZJ;
                C11I6<Long> key = LIZIZ;
                Long lValueOf = Long.valueOf(SystemClock.uptimeMillis());
                c11i5.getClass();
                Intrinsics.checkNotNullParameter(key, "key");
                c11i5.LIZ.put(key, lValueOf);
            }

            @Override // X.C17Q3
            public final void LIZJ(C11II request, IWalletInfo walletInfo) throws JSONException {
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(walletInfo, "walletInfo");
                long jUptimeMillis = SystemClock.uptimeMillis();
                C11I5 c11i5 = request.LIZJ;
                Object obj = 0L;
                c11i5.getClass();
                C11I6<Long> key = LIZIZ;
                Intrinsics.checkNotNullParameter(key, "key");
                Object obj2 = ((LinkedHashMap) c11i5.LIZ).get(key);
                if (obj2 != null) {
                    obj = obj2;
                }
                long jLongValue = jUptimeMillis - ((Number) obj).longValue();
                String str = request.LIZ;
                C936910aNa.LJIIIZ(0, C1461700o21.LIZ("ttlive_charge_current_diamond_status"), jLongValue, null);
                C1148780ftJ.LIZLLL("livesdk_rd_wallet_info_success", MapsKt__MapsKt.mapOf(TuplesKt.to("source", String.valueOf(str)), TuplesKt.to("diamond", String.valueOf(Long.valueOf(walletInfo.getDiamond()))), TuplesKt.to("money", String.valueOf(Long.valueOf(walletInfo.getMoney()))), TuplesKt.to("duration", String.valueOf(jLongValue))), IRoom.class, C274780Aj3.class);
                C21066117Pc c21066117Pc = C21066017Pb.LIZ;
                RechargeTraceStep rechargeTraceStep = RechargeTraceStep.STEP_WALLET_INFO;
                str.toString();
                C21066017Pb.LIZ(rechargeTraceStep, MapsKt__MapsKt.mapOf(TuplesKt.to("entrance", str), TuplesKt.to("diamond", String.valueOf(walletInfo.getDiamond()))));
            }

            @Override // X.C17Q3
            public final void LIZLLL(C11II request, Throwable throwable) throws JSONException {
                int errorCode;
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                long jUptimeMillis = SystemClock.uptimeMillis();
                C11I5 c11i5 = request.LIZJ;
                Object obj = 0L;
                c11i5.getClass();
                C11I6<Long> key = LIZIZ;
                Intrinsics.checkNotNullParameter(key, "key");
                Object obj2 = ((LinkedHashMap) c11i5.LIZ).get(key);
                if (obj2 != null) {
                    obj = obj2;
                }
                long jLongValue = jUptimeMillis - ((Number) obj).longValue();
                String str = request.LIZ;
                HashMap map = new HashMap();
                map.put("error_msg", throwable.getMessage());
                if (throwable instanceof ApiException) {
                    errorCode = ((ApiException) throwable).getErrorCode();
                } else {
                    errorCode = -16;
                }
                map.put("error_code", Integer.valueOf(errorCode));
                C936910aNa.LJIIIZ(1, C1461700o21.LIZIZ("ttlive_charge_current_diamond_status"), jLongValue, map);
                C936910aNa.LJIIIZ(1, C1461700o21.LIZ("ttlive_charge_current_diamond_status"), jLongValue, map);
                C1148780ftJ.LIZLLL("livesdk_rd_wallet_info_error", MapsKt__MapsKt.mapOf(TuplesKt.to("source", String.valueOf(str)), TuplesKt.to("error_code", String.valueOf(errorCode)), TuplesKt.to("error_msg", String.valueOf(throwable.getMessage())), TuplesKt.to("duration", String.valueOf(jLongValue))), IRoom.class, C274780Aj3.class);
            }
        };
        Intrinsics.checkNotNullParameter(processor3, "processor");
        ((ArrayList) list).add(processor3);
    }

    @Override // X.InterfaceC21145717iG
    public final void LJJII(long j) {
        this.a.setValue(new C17Q1(j, new C11II("<local>", null), C21075717Su.LIZIZ()));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set diamond balance complete, diamond = ");
        sb.append(j);
        C21223317um.LIZLLL("Recharge/WalletBalanceService", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC21145717iG
    public final Observable<C17Q1> LJJJJJ(C11II request) {
        String secUid;
        IBaseUser currentUser;
        Intrinsics.checkNotNullParameter(request, "request");
        InterfaceC1486810ogW interfaceC1486810ogW = (InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class);
        if (interfaceC1486810ogW.isLogin() && interfaceC1486810ogW.getCurrentUser() != null) {
            this.b.getClass();
            C17HY c17hy = C17HY.LIZ;
            C1643180skj c1643180skj = new C1643180skj();
            c17hy.getClass();
            InterfaceC1486810ogW interfaceC1486810ogW2 = (InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class);
            if (!interfaceC1486810ogW2.isLogin() || (currentUser = interfaceC1486810ogW2.getCurrentUser()) == null || (secUid = currentUser.getSecUid()) == null) {
                secUid = "";
            }
            c1643180skj.LIZIZ("sec_user_id", secUid);
            c1643180skj.LIZIZ("entrance", request.LIZ);
            String str = request.LIZIZ;
            if (str != null) {
                c1643180skj.LIZIZ(MiPushMessage.KEY_EXTRA, str);
            }
            Iterator it = ((ArrayList) C17Q4.LIZIZ).iterator();
            while (it.hasNext()) {
                ((C17Q3) it.next()).LJ(c1643180skj);
            }
            Observable<IWalletInfo> map = ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/wallet/info/", TypesJVMKt.getJavaType(Reflection.typeOf(IWalletInfo.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ).map(new AFunctionS471S0100000_39((Object) new AObjectS130S0000000_39(2), 23));
            Intrinsics.checkNotNullExpressionValue(map, "map(...)");
            Iterator it2 = ((ArrayList) C17Q4.LIZIZ).iterator();
            while (it2.hasNext()) {
                map = ((C17Q3) it2.next()).LIZIZ(map);
            }
            Observable<IWalletInfo> observableDoOnError = map.doOnSubscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(request, 501), 857)).doOnNext(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(request, 502), 858)).doOnError(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(request, 503), 859));
            Intrinsics.checkNotNullExpressionValue(observableDoOnError, "doOnError(...)");
            Observable map2 = observableDoOnError.map(new AFunctionS475S0100000_43((Object) new AObjectS332S0100000_43(this, LivePhotoEditExperiments.DEFAULT), 115));
            Intrinsics.checkNotNullExpressionValue(map2, "map(...)");
            return map2;
        }
        Observable<C17Q1> observableError = Observable.error(new IllegalStateException("user is not logged in"));
        Intrinsics.checkNotNullExpressionValue(observableError, "error(throwable)");
        return observableError;
    }
}
