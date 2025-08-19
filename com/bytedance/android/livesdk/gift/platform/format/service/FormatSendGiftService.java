package com.bytedance.android.livesdk.gift.platform.format.service;

import X.C07VH;
import X.C0Q6D;
import X.C1419670mwE;
import X.C1442730nXQ;
import X.C1486800ogV;
import X.C1621630sBy;
import X.C1635670sYc;
import X.C1637570sbg;
import X.C1639390sec;
import X.C1640740sgn;
import X.C1642800sk7;
import X.C1642810sk8;
import X.C1643170ski;
import X.C1643180skj;
import X.C1644810snM;
import X.C1645230so2;
import X.C1645280so7;
import X.C1646460sq1;
import X.C1647620srt;
import X.C17AI;
import X.C17HY;
import X.C17PT;
import X.C2005707me;
import X.C21068217Px;
import X.C21150017ix;
import X.C21155217jn;
import X.C21198317qk;
import X.C21248617yr;
import X.C658270Pl8;
import X.C945080aal;
import X.C946800adX;
import X.InterfaceC1417900mtN;
import X.InterfaceC1418210mts;
import X.InterfaceC1486810ogW;
import X.InterfaceC20992016yZ;
import Y.AConsumerS117S0100000_30;
import Y.AConsumerS119S0100000_32;
import Y.AFunctionS464S0100000_32;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.bridge.IJSBridgeManager;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.base.model.MinorExtra;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.recharge.IRechargeService;
import com.bytedance.android.live.revenue.platform.network.api.INetworkService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.gift.model.GiftsDetailResponse;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.ISendGiftResult;
import com.bytedance.android.livesdk.gift.platform.core.model.SendGiftSource;
import com.bytedance.android.livesdk.gift.platform.core.model.SendGiftStrategy;
import com.bytedance.android.livesdk.gift.platform.format.jsb.FormatSendGiftResultModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.ss.android.ugc.aweme.R;
import com.ss.ttm.player.MediaPlayer;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS114S1200000_32;
import kotlin.jvm.internal.ALambdaS155S1100000_30;
import kotlin.jvm.internal.ALambdaS40S0200100_32;
import kotlin.jvm.internal.ALambdaS557S0200000_32;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.TypesJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes27.dex */
public final class FormatSendGiftService implements InterfaceC1418210mts, C07VH {
    public final CompositeDisposable a = new CompositeDisposable();
    public Map<String, String> b;
    public WeakReference<Context> c;

    @Override // X.C07VH
    public final void onStop() {
        this.a.dispose();
        this.a.clear();
    }

    @Override // X.C07VH
    public final void onStart() {
        this.a.add(((C17AI) C1486800ogV.LIZ(C17AI.class)).qk(new InterfaceC1417900mtN() { // from class: X.0mt7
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
                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("format.sendGift", new BaseStatefulMethod.Provider() { // from class: X.0mt8
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new AbstractC1412570mkm<C1418200mtr, FormatSendGiftResultModel>() { // from class: X.0mtm
                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                            public final void onTerminate() {
                            }

                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                            public final void invoke(Object obj, CallContext context) {
                                int iIntValue;
                                int iIntValue2;
                                int iIntValue3;
                                LinkedHashMap linkedHashMap;
                                Disposable disposableSubscribe;
                                C1418200mtr params = (C1418200mtr) obj;
                                Intrinsics.checkNotNullParameter(params, "params");
                                Intrinsics.checkNotNullParameter(context, "context");
                                Integer numLIZJ = params.LIZJ();
                                int iIntValue4 = 0;
                                if (numLIZJ == null || numLIZJ.intValue() <= 0) {
                                    finishWithFailure();
                                }
                                CompositeDisposable compositeDisposable = new CompositeDisposable();
                                InterfaceC1418210mts interfaceC1418210mts = (InterfaceC1418210mts) C1486800ogV.LIZ(InterfaceC1418210mts.class);
                                Context context2 = context.getContext();
                                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                                Integer numLIZJ2 = params.LIZJ();
                                if (numLIZJ2 != null) {
                                    iIntValue = numLIZJ2.intValue();
                                } else {
                                    iIntValue = 0;
                                }
                                long j = iIntValue;
                                Integer numLIZIZ = params.LIZIZ();
                                if (numLIZIZ != null) {
                                    iIntValue2 = numLIZIZ.intValue();
                                } else {
                                    iIntValue2 = 1;
                                }
                                String strLJFF = params.LJFF();
                                String str = "";
                                if (strLJFF == null) {
                                    strLJFF = "";
                                }
                                Integer numLIZLLL = params.LIZLLL();
                                if (numLIZLLL != null) {
                                    iIntValue3 = numLIZLLL.intValue();
                                } else {
                                    iIntValue3 = 0;
                                }
                                String strLJ = params.LJ();
                                if (strLJ != null) {
                                    str = strLJ;
                                }
                                Integer numLIZ = params.LIZ();
                                if (numLIZ != null) {
                                    iIntValue4 = numLIZ.intValue();
                                }
                                String strLJI = params.LJI();
                                if (strLJI != null) {
                                    try {
                                        JSONObject jSONObject = new JSONObject(strLJI);
                                        linkedHashMap = new LinkedHashMap();
                                        Iterator<String> itKeys = jSONObject.keys();
                                        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                                        while (itKeys.hasNext()) {
                                            String next = itKeys.next();
                                            linkedHashMap.put(next, jSONObject.get(next).toString());
                                        }
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.for.js.FormatSendGiftMethod", "getMapFromJsonString", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                } else {
                                    linkedHashMap = null;
                                }
                                Observable<ISendGiftResult> observableLJIILLIIL = interfaceC1418210mts.LJIILLIIL(context2, j, iIntValue2, strLJFF, iIntValue3, "", str, iIntValue4, "not_show", linkedHashMap);
                                if (observableLJIILLIIL != null && (disposableSubscribe = observableLJIILLIIL.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1120), 508), new AConsumerS117S0100000_30((Function1) new ALambdaS899S0100000_15(this, 403), 508))) != null) {
                                    RxUtilKt.LIZIZ(disposableSubscribe, compositeDisposable);
                                }
                            }
                        };
                    }
                }));
            }
        }));
    }

    /* JADX WARN: Type inference failed for: r13v0, types: [T, java.lang.Object] */
    public final void LIZ(C1645280so7 c1645280so7) {
        Context context;
        ?? r13;
        String str;
        boolean z;
        C21198317qk.LIZ(R.string.__res_0x7f11af05, 0);
        long availableDiamonds = ((IRechargeService) ServiceManager.LJIIJ(IRechargeService.class)).rechargeCenter().getAvailableDiamonds();
        int i = c1645280so7.LIZIZ;
        long j = c1645280so7.LIZJ * i;
        long j2 = j - availableDiamonds;
        if (j2 < 0) {
            j2 = 0;
        }
        C1645230so2 c1645230so2 = new C1645230so2("gift", "gift_no_balance", c1645280so7.LIZ, i, j, j2, availableDiamonds, false, (Map) null);
        c1645230so2.LJIIIZ = 1;
        if (!TextUtils.isEmpty(c1645230so2.LIZLLL) && !TextUtils.isEmpty(c1645230so2.LJ) && !((C17PT) C658270Pl8.LIZ(C17PT.class)).interceptOperation("recharge")) {
            C1647620srt c1647620srt = new C1647620srt(0);
            Map<String, String> map = c1645230so2.LJIILLIIL;
            if (map != null) {
                c1647620srt.putAll(map);
            }
            if (C1646460sq1.LIZ() == C1646460sq1.LJ) {
                String str2 = c1645230so2.LIZLLL;
                Intrinsics.checkNotNullExpressionValue(str2, "getChargeReason(...)");
                String str3 = c1645230so2.LJ;
                Intrinsics.checkNotNullExpressionValue(str3, "getChargeScene(...)");
                long j3 = c1645230so2.LJII;
                int i2 = c1645230so2.LJIIIZ;
                long j4 = c1645230so2.LJIIIIZZ;
                long j5 = c1645230so2.LJIIJ;
                long j6 = c1645230so2.LJI;
                String str4 = c1645230so2.LJIIJJI;
                Intrinsics.checkNotNullExpressionValue(str4, "getGiftSendType(...)");
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                WeakReference<Context> weakReference = this.c;
                if (weakReference != null && (r13 = weakReference.get()) != 0) {
                    if (r13 instanceof FragmentActivity) {
                        objectRef.element = r13;
                    }
                    if (objectRef.element != 0) {
                        if (TextUtils.equals("gift_recharge", str3)) {
                            str = "click";
                        } else {
                            str = "call";
                        }
                        if (j6 > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        C2005707me.LIZ(0L, false, new ALambdaS557S0200000_32(objectRef, (Ref.ObjectRef<FragmentActivity>) new C21155217jn(true, str2, null, j6, z, 0, 0, str3, str, new C21150017ix("", str4, j5, j4, j3, i2, c1647620srt, 128), null, null, null, 31844), (C21155217jn) 37), 7);
                        return;
                    }
                    return;
                }
                return;
            }
            WeakReference<Context> weakReference2 = this.c;
            if (weakReference2 == null || (context = weakReference2.get()) == null || !(context instanceof Activity)) {
                return;
            }
            ((InterfaceC20992016yZ) C658270Pl8.LIZ(InterfaceC20992016yZ.class)).openWallet((Activity) context);
        }
    }

    public final Observable<ISendGiftResult> LJIIIZ(Context context, C1645280so7 giftInfo) throws JSONException {
        Context context2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(giftInfo, "giftInfo");
        this.c = new WeakReference<>(context);
        if (!NetworkUtils.isNetworkAvailable(C1621630sBy.LJI())) {
            C21198317qk.LIZ(R.string.__res_0x7f11947c, 0);
        } else if (!((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).isLogin()) {
            Bundle bundle = new Bundle();
            WeakReference<Context> weakReference = this.c;
            if (weakReference != null && (context2 = weakReference.get()) != null) {
                this.a.add(((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).i1(context2, new ALambdaS155S1100000_30("live_detail", bundle, 23)).subscribe(new AConsumerS119S0100000_32((Function1) AFLambdaS388S0000000_30.get$arr$(299), 245), new AConsumerS119S0100000_32((Function1) AFLambdaS383S0000000_25.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO), 245)));
            }
        } else if (((InterfaceC20992016yZ) C658270Pl8.LIZ(InterfaceC20992016yZ.class)).isNeedProtectUnderage()) {
            C21198317qk.LIZ(R.string.__res_0x7f11a3fc, 0);
        } else {
            String strLJFF = C1642800sk7.LJFF();
            long jLIZIZ = C946800adX.LIZIZ();
            long j = giftInfo.LIZ;
            SendGiftSource sendGiftSource = SendGiftSource.Format;
            String str = giftInfo.LIZLLL;
            str.toString();
            C1642800sk7.LJJIJIIJIL(strLJFF, new C1642810sk8(j, sendGiftSource, str, "0", 0, 0, false, SendGiftStrategy.ONLY_SEND_ONCE, 1, false, 0L, 4096, false, "", null, null, null, null, null));
            C17HY c17hy = C17HY.LIZ;
            C1643170ski c1643170ski = new C1643170ski();
            c17hy.getClass();
            Integer num = 0;
            new C1635670sYc(c1643170ski.LIZIZ).LIZ("room_id", num.toString());
            C1644810snM c1644810snM = new C1644810snM(c1643170ski.LJ);
            c1644810snM.LIZ("gift_id", Long.valueOf(giftInfo.LIZ).toString());
            c1644810snM.LIZ("count", Integer.valueOf(giftInfo.LIZJ).toString());
            c1644810snM.LIZ("to_user_id", giftInfo.LIZLLL);
            c1644810snM.LIZ("buff_level", Integer.valueOf(giftInfo.LJI).toString());
            Integer num2 = 4096;
            c1644810snM.LIZ("send_scene", num2.toString());
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ds_alert_controller", 1);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            c1644810snM.LIZ(MiPushMessage.KEY_EXTRA, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            new C1639390sec(c1643170ski.LIZ).LIZ("rpc-persist-webcast-trace-id", strLJFF);
            c1643170ski.LIZ(new C21068217Px());
            Observable observableO1 = ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).o1(INetworkService.Biz.Revenue, "/webcast/gift/send/", TypesJVMKt.getJavaType(Reflection.typeOf(ISendGiftResult.class)), MinorExtra.class, c1643170ski.LIZLLL, c1643170ski.LIZ, c1643170ski.LIZIZ, c1643170ski.LIZJ, c1643170ski.LJ, c1643170ski.LJFF, c1643170ski.LJI);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Observable<ISendGiftResult> map = observableO1.compose(new C945080aal()).doOnNext(new AConsumerS119S0100000_32((Function1) new ALambdaS40S0200100_32(this, jLIZIZ, giftInfo, 1), 245)).doOnError(new AConsumerS119S0100000_32((Function1) new ALambdaS114S1200000_32(strLJFF, this, giftInfo, 7), 245)).map(new AFunctionS464S0100000_32((Function1) AFLambdaS388S0000000_30.get$arr$(300), 20));
            Intrinsics.checkNotNullExpressionValue(map, "map(...)");
            return map;
        }
        Observable<ISendGiftResult> observableError = Observable.error(new IllegalStateException("preCheck not pass"));
        Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
        return observableError;
    }

    public final void LIZLLL(Throwable th, C1645280so7 c1645280so7, String str) throws JSONException {
        Exception exc;
        Context contextLIZ;
        int i = c1645280so7.LIZJ;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("count", i);
        jSONObject.put("throwable", th.getMessage());
        if (str == null) {
            str = "0";
        }
        C1642800sk7.LJJIJIL(str, jSONObject);
        if ((th instanceof Exception) && (exc = (Exception) th) != null) {
            C1640740sgn c1640740sgn = C1640740sgn.LIZ;
            long j = c1645280so7.LIZ;
            IBaseUser iBaseUser = (IBaseUser) ((FlexModel) C21248617yr.LIZLLL(IBaseUser.class));
            String str2 = c1645280so7.LIZLLL;
            str2.toString();
            iBaseUser.setIdString(str2);
            c1640740sgn.LJIIJJI(j, 0L, exc, iBaseUser);
            if (exc instanceof ApiServerException) {
                if (((ApiException) exc).getErrorCode() == 40001) {
                    LIZ(c1645280so7);
                    return;
                }
                WeakReference<Context> weakReference = this.c;
                if (weakReference == null || (contextLIZ = weakReference.get()) == null) {
                    contextLIZ = C1419670mwE.LIZ();
                }
                C1442730nXQ.LIZ(contextLIZ, exc);
                return;
            }
            C21198317qk.LIZ(R.string.__res_0x7f11af09, 0);
        }
    }

    @Override // X.InterfaceC1418210mts
    public final Observable<ISendGiftResult> LJIILLIIL(final Context context, final long j, final int i, final String toUserId, int i2, final String requestPage, final String giftSourceLog, final int i3, final String giftShowFrom, final Map<String, String> map) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        Intrinsics.checkNotNullParameter(giftSourceLog, "giftSourceLog");
        Intrinsics.checkNotNullParameter(giftShowFrom, "giftShowFrom");
        if (i2 <= 0) {
            C17HY c17hy = C17HY.LIZ;
            C1643180skj c1643180skj = new C1643180skj();
            c17hy.getClass();
            C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
            c1635670sYc.LIZ("gift_ids", CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt__CollectionsKt.mutableListOf(String.valueOf(j)), Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
            Long l = 0L;
            c1635670sYc.LIZ("room_id", l.toString());
            Integer num = 3;
            c1635670sYc.LIZ("fetch_from", num.toString());
            Observable observableLJJIZ = ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(c17hy.LIZIZ(), "/webcast/gift/detail/", TypesJVMKt.getJavaType(Reflection.typeOf(GiftsDetailResponse.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Observable<ISendGiftResult> observableFlatMap = observableLJJIZ.compose(new C945080aal()).flatMap(new AFunctionS464S0100000_32((Function1) new Function1<ExtraResponse<GiftsDetailResponse, Extra>, ObservableSource<? extends ISendGiftResult>>() { // from class: com.bytedance.android.livesdk.gift.platform.format.service.FormatSendGiftService$sendGift$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ ObservableSource<? extends ISendGiftResult> invoke(ExtraResponse<GiftsDetailResponse, Extra> extraResponse) {
                    ExtraResponse<GiftsDetailResponse, Extra> it = extraResponse;
                    Intrinsics.checkNotNullParameter(it, "it");
                    List<? extends IGift> list = it.LIZJ.b;
                    if (list != null) {
                        long j2 = j;
                        FormatSendGiftService formatSendGiftService = this;
                        Context context2 = context;
                        int i4 = i;
                        String str = toUserId;
                        String str2 = requestPage;
                        String str3 = giftSourceLog;
                        int i5 = i3;
                        String str4 = giftShowFrom;
                        Map<String, String> map2 = map;
                        for (IGift iGift : list) {
                            if (iGift.getId() == j2) {
                                return formatSendGiftService.LJIIIZ(context2, new C1645280so7(j2, iGift.getDiamondCount(), i4, str, str2, str3, i5, str4, map2));
                            }
                        }
                    }
                    return Observable.error(new IllegalStateException("gift isn't exist"));
                }
            }, 20));
            Intrinsics.checkNotNullExpressionValue(observableFlatMap, "flatMap(...)");
            return observableFlatMap;
        }
        if (((Boolean) C0Q6D.LIZIZ.getValue(null, C0Q6D.LIZ[0])).booleanValue() && ((IRechargeService) ServiceManager.LJIIJ(IRechargeService.class)).rechargeCenter().isSyncWalletInfoSuccess() && ((IRechargeService) ServiceManager.LJIIJ(IRechargeService.class)).rechargeCenter().getAvailableDiamonds() < i2 * i) {
            this.c = new WeakReference<>(context);
            LIZ(new C1645280so7(j, i2, i, toUserId, requestPage, giftSourceLog, i3, giftShowFrom, map));
            Observable<ISendGiftResult> observableError = Observable.error(new IllegalStateException("money not enough"));
            Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
            return observableError;
        }
        return LJIIIZ(context, new C1645280so7(j, i2, i, toUserId, requestPage, giftSourceLog, i3, giftShowFrom, map));
    }
}
