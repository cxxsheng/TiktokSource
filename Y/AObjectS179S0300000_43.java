package Y;

import X.AbstractC20962916ts;
import X.AbstractC21034217Cv;
import X.AbstractC21124617er;
import X.AbstractC21156117jw;
import X.C1483310oas;
import X.C1486800ogV;
import X.C1641610siC;
import X.C1647920ssN;
import X.C172A;
import X.C172B;
import X.C17AI;
import X.C17AT;
import X.C17AU;
import X.C17NQ;
import X.C20921316nA;
import X.C20943016qf;
import X.C20954716sY;
import X.C20958116t6;
import X.C20961316tc;
import X.C20986916xk;
import X.C210070172j;
import X.C21028317Ao;
import X.C21067917Pu;
import X.C21129217fb;
import X.C21129317fc;
import X.C21129417fd;
import X.C21142817hn;
import X.C21143417ht;
import X.C21148417ih;
import X.C21153517jW;
import X.C21166917lg;
import X.C21170717mI;
import X.C21177617nP;
import X.C21189517pK;
import X.C21223317um;
import X.C784530UjI;
import X.InterfaceC1641620siD;
import X.InterfaceC20901816k1;
import X.InterfaceC20910516lQ;
import X.InterfaceC20945616r5;
import X.InterfaceC210071172k;
import X.InterfaceC210086172z;
import X.InterfaceC21125117ew;
import X.InterfaceC21143217hr;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.MediatorLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.incentive.exchange.ui.IncomeExchangePopupDialog;
import com.bytedance.android.live.link.data.RevPkResult;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.recharge.jsbridge.RevenueRequestDiamondCouponInfoResultModel;
import com.bytedance.android.live.recharge.order.Order;
import com.bytedance.android.live.recharge.platform.business.model.diamond.DiamondCouponInfo;
import com.bytedance.android.live.revenue.platform.hybrid.api.HybridType;
import com.bytedance.android.live.revenue.platform.network.impl.MiddlewareConverter;
import com.bytedance.android.live.revenuelink.connect.ConnectDataContext;
import com.bytedance.android.live.revlink.impl.LynxCentralManager;
import com.bytedance.android.live.revlink.impl.pk.dialog.PkUserBanSettingDialog;
import com.bytedance.android.livesdk.link.model.IBattleConfigSetting;
import com.bytedance.android.livesdk.link.model.ILinkInviteResult;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.platform.aio.channel.RpcException;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.BehaviorSubject;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public class AObjectS179S0300000_43 implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    public static final Object invoke$11(AObjectS179S0300000_43 aObjectS179S0300000_43, Object obj) {
        return IncomeExchangePopupDialog.bindData$lambda$3((C21189517pK) aObjectS179S0300000_43.l0, (C21177617nP) aObjectS179S0300000_43.l1, (IncomeExchangePopupDialog) aObjectS179S0300000_43.l2, (View) obj);
    }

    public static final Object invoke$4(AObjectS179S0300000_43 aObjectS179S0300000_43, Object obj) {
        return PkUserBanSettingDialog.onClick$lambda$18((View) aObjectS179S0300000_43.l0, (PkUserBanSettingDialog) aObjectS179S0300000_43.l1, (HashMap) aObjectS179S0300000_43.l2, (ExtraResponse) obj);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            default:
                return null;
        }
    }

    public static final Object invoke$14(AObjectS179S0300000_43 aObjectS179S0300000_43, Object obj) {
        BehaviorSubject behaviorSubject = (BehaviorSubject) aObjectS179S0300000_43.l0;
        AbstractC21124617er abstractC21124617er = (AbstractC21124617er) aObjectS179S0300000_43.l1;
        InterfaceC21125117ew interfaceC21125117ew = (InterfaceC21125117ew) aObjectS179S0300000_43.l2;
        C17NQ createDialogAndShowOrNull = (C17NQ) obj;
        Intrinsics.checkNotNullParameter(createDialogAndShowOrNull, "$this$createDialogAndShowOrNull");
        createDialogAndShowOrNull.LJ(new AObjectS179S0300000_43(behaviorSubject, abstractC21124617er, interfaceC21125117ew, 15));
        return Unit.INSTANCE;
    }

    public static final Object invoke$2(AObjectS179S0300000_43 aObjectS179S0300000_43, Object obj) throws IllegalAccessException, InstantiationException {
        C21067917Pu c21067917Pu = (C21067917Pu) aObjectS179S0300000_43.l0;
        Type type = (Type) aObjectS179S0300000_43.l1;
        MiddlewareConverter middlewareConverter = (MiddlewareConverter) aObjectS179S0300000_43.l2;
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        c21067917Pu.LIZ(it, (Class) type, middlewareConverter);
        return Observable.error(it);
    }

    public static final Object invoke$3(AObjectS179S0300000_43 aObjectS179S0300000_43, Object obj) throws IllegalAccessException, InstantiationException {
        C21067917Pu c21067917Pu = (C21067917Pu) aObjectS179S0300000_43.l0;
        Type type = (Type) aObjectS179S0300000_43.l1;
        MiddlewareConverter middlewareConverter = (MiddlewareConverter) aObjectS179S0300000_43.l2;
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        c21067917Pu.LIZ(it, (Class) type, middlewareConverter);
        return Observable.error(it);
    }

    public static final Object invoke$0(AObjectS179S0300000_43 aObjectS179S0300000_43, Object obj) {
        C20943016qf c20943016qf = (C20943016qf) aObjectS179S0300000_43.l0;
        C20986916xk c20986916xk = (C20986916xk) aObjectS179S0300000_43.l1;
        ILinkInviteResult iLinkInviteResult = (ILinkInviteResult) aObjectS179S0300000_43.l2;
        JSONObject extra = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(extra, "extra");
        Iterator<InterfaceC20945616r5> it = c20943016qf.LIZIZ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            InterfaceC20945616r5 next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            next.LIZIZ(c20986916xk, iLinkInviteResult, extra);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS179S0300000_43 aObjectS179S0300000_43, Object obj) {
        ConnectDataContext connectDataContext = (ConnectDataContext) aObjectS179S0300000_43.l0;
        C20961316tc c20961316tc = (C20961316tc) aObjectS179S0300000_43.l1;
        Function1 function1 = (Function1) aObjectS179S0300000_43.l2;
        connectDataContext.k.LIZ(new C20958116t6(c20961316tc, null));
        function1.invoke(((ExtraResponse) obj).LIZJ);
        return Unit.INSTANCE;
    }

    public static final Object invoke$10(AObjectS179S0300000_43 aObjectS179S0300000_43, Object obj) {
        Function1 function1 = (Function1) aObjectS179S0300000_43.l0;
        LynxCentralManager lynxCentralManager = (LynxCentralManager) aObjectS179S0300000_43.l1;
        Uri uri = (Uri) aObjectS179S0300000_43.l2;
        C17NQ createCard = (C17NQ) obj;
        Intrinsics.checkNotNullParameter(createCard, "$this$createCard");
        createCard.LJ(new AObjectS204S0200000_43(lynxCentralManager, uri, 66));
        if (function1 != null) {
            function1.invoke(createCard);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$12(AObjectS179S0300000_43 aObjectS179S0300000_43, Object obj) {
        C172A c172a = (C172A) aObjectS179S0300000_43.l0;
        IRoom iRoom = (IRoom) aObjectS179S0300000_43.l1;
        C17AU c17au = (C17AU) aObjectS179S0300000_43.l2;
        C17NQ createAnnieXCardOrNull = (C17NQ) obj;
        Intrinsics.checkNotNullParameter(createAnnieXCardOrNull, "$this$createAnnieXCardOrNull");
        c172a.getClass();
        createAnnieXCardOrNull.LJFF(C172A.LIZIZ(iRoom), HybridType.LYNX, C172A.LIZ(iRoom));
        createAnnieXCardOrNull.LJ(new AObjectS204S0200000_43(c172a, c17au, 81));
        return Unit.INSTANCE;
    }

    public static final Object invoke$13(AObjectS179S0300000_43 aObjectS179S0300000_43, Object obj) {
        C172A c172a = (C172A) aObjectS179S0300000_43.l0;
        IRoom iRoom = (IRoom) aObjectS179S0300000_43.l1;
        C17AU c17au = (C17AU) aObjectS179S0300000_43.l2;
        C17NQ createCardOrNull = (C17NQ) obj;
        Intrinsics.checkNotNullParameter(createCardOrNull, "$this$createCardOrNull");
        c172a.getClass();
        createCardOrNull.LJFF(C172A.LIZIZ(iRoom), HybridType.LYNX, C172A.LIZ(iRoom));
        createCardOrNull.LJ(new AObjectS204S0200000_43(c172a, c17au, 82));
        return Unit.INSTANCE;
    }

    public static final Object invoke$15(AObjectS179S0300000_43 aObjectS179S0300000_43, Object obj) {
        BehaviorSubject behaviorSubject = (BehaviorSubject) aObjectS179S0300000_43.l0;
        AbstractC21124617er abstractC21124617er = (AbstractC21124617er) aObjectS179S0300000_43.l1;
        InterfaceC21125117ew interfaceC21125117ew = (InterfaceC21125117ew) aObjectS179S0300000_43.l2;
        InterfaceC1641620siD componentLifecycle = (InterfaceC1641620siD) obj;
        Intrinsics.checkNotNullParameter(componentLifecycle, "$this$componentLifecycle");
        componentLifecycle.LIZIZ(new AObjectS204S0200000_43(behaviorSubject, abstractC21124617er, 91));
        componentLifecycle.LIZJ(new AObjectS472S0200000_43(abstractC21124617er, behaviorSubject, 2));
        componentLifecycle.LIZ(new AObjectS159S0300000_43(behaviorSubject, abstractC21124617er, interfaceC21125117ew, 10));
        return Unit.INSTANCE;
    }

    public static final Object invoke$5(AObjectS179S0300000_43 aObjectS179S0300000_43, Object obj) {
        C20921316nA c20921316nAC2;
        C210070172j c210070172j = (C210070172j) aObjectS179S0300000_43.l0;
        InterfaceC210071172k interfaceC210071172k = (InterfaceC210071172k) aObjectS179S0300000_43.l1;
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aObjectS179S0300000_43.l2;
        C20954716sY c20954716sY = (C20954716sY) obj;
        InterfaceC20901816k1 interfaceC20901816k1 = c210070172j.a;
        if (interfaceC20901816k1 != null && (c20921316nAC2 = interfaceC20901816k1.c2()) != null) {
            c20921316nAC2.LJIJJLI(interfaceC210071172k.getMatchType(), "link_banner", c20954716sY, new AObjectS332S0100000_43(objectRef, 168));
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$6(AObjectS179S0300000_43 aObjectS179S0300000_43, Object obj) {
        C172B c172b = (C172B) aObjectS179S0300000_43.l0;
        IRoom iRoom = (IRoom) aObjectS179S0300000_43.l1;
        C17AT c17at = (C17AT) aObjectS179S0300000_43.l2;
        C17NQ createAnnieXCardOrNull = (C17NQ) obj;
        Intrinsics.checkNotNullParameter(createAnnieXCardOrNull, "$this$createAnnieXCardOrNull");
        c172b.getClass();
        createAnnieXCardOrNull.LJFF(C172B.LIZIZ(iRoom), HybridType.LYNX, C172B.LIZ(iRoom));
        createAnnieXCardOrNull.LJ(new AObjectS204S0200000_43(c172b, c17at, 33));
        return Unit.INSTANCE;
    }

    public static final Object invoke$7(AObjectS179S0300000_43 aObjectS179S0300000_43, Object obj) {
        C172B c172b = (C172B) aObjectS179S0300000_43.l0;
        IRoom iRoom = (IRoom) aObjectS179S0300000_43.l1;
        C17AT c17at = (C17AT) aObjectS179S0300000_43.l2;
        C17NQ createCardOrNull = (C17NQ) obj;
        Intrinsics.checkNotNullParameter(createCardOrNull, "$this$createCardOrNull");
        c172b.getClass();
        createCardOrNull.LJFF(C172B.LIZIZ(iRoom), HybridType.LYNX, C172B.LIZ(iRoom));
        createCardOrNull.LJ(new AObjectS204S0200000_43(c172b, c17at, 34));
        return Unit.INSTANCE;
    }

    public static final Object invoke$8(AObjectS179S0300000_43 aObjectS179S0300000_43, Object obj) {
        C21153517jW c21153517jW = (C21153517jW) aObjectS179S0300000_43.l0;
        CompositeDisposable compositeDisposable = (CompositeDisposable) aObjectS179S0300000_43.l1;
        C21143417ht c21143417ht = (C21143417ht) aObjectS179S0300000_43.l2;
        InterfaceC21143217hr createDialogAndShowOrNull = (InterfaceC21143217hr) obj;
        Intrinsics.checkNotNullParameter(createDialogAndShowOrNull, "$this$createDialogAndShowOrNull");
        createDialogAndShowOrNull.LIZIZ(new AObjectS345S0200000_43(c21153517jW, compositeDisposable, 24));
        createDialogAndShowOrNull.LJ(new AObjectS332S0100000_43(c21143417ht, 256));
        return Unit.INSTANCE;
    }

    public static final Object invoke$19(AObjectS179S0300000_43 aObjectS179S0300000_43, Object obj) {
        Object state = ((Order) aObjectS179S0300000_43.l0).getState();
        if (!(state instanceof C21170717mI)) {
            state = null;
        }
        C21170717mI c21170717mI = (C21170717mI) state;
        if (c21170717mI != null) {
            ((C21166917lg) aObjectS179S0300000_43.l1).finishWithResult(C784530UjI.LIZIZ(TuplesKt.to("code", 1), TuplesKt.to("data", C784530UjI.LIZIZ(TuplesKt.to("pay_code", Integer.valueOf(c21170717mI.LIZ)), TuplesKt.to("pay_msg", c21170717mI.LIZIZ)))));
            RxBus.LIZJ().LIZ(new C1647920ssN(((AbstractC21156117jw) aObjectS179S0300000_43.l2).LJIIIIZZ(), ((AbstractC21156117jw) aObjectS179S0300000_43.l2).LJII()));
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$16(AObjectS179S0300000_43 aObjectS179S0300000_43, Object obj) {
        Single singleDoOnSuccess;
        C21129317fc c21129317fc = (C21129317fc) aObjectS179S0300000_43.l0;
        Context context = (Context) aObjectS179S0300000_43.l1;
        C21129417fd c21129417fd = (C21129417fd) aObjectS179S0300000_43.l2;
        Throwable throwable = (Throwable) obj;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        c21129317fc.getClass();
        if (throwable instanceof RpcException) {
            RpcException rpcException = (RpcException) throwable;
            if (Intrinsics.areEqual(rpcException.getRpcCategory(), "no_such_method") || Intrinsics.areEqual(rpcException.getRpcCategory(), "no_such_service")) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("step into fallback, error is: ");
                sb.append(throwable);
                C21223317um.LIZJ(4, "lifengji", StringBuilderCache.release(sb), null);
                String str = c21129317fc.LJIIJ;
                if (str != null) {
                    singleDoOnSuccess = Single.just(str);
                    Intrinsics.checkNotNullExpressionValue(singleDoOnSuccess, "just(...)");
                } else {
                    C21129217fb c21129217fb = (C21129217fb) c21129317fc.LJIIIZ.getValue();
                    Intrinsics.checkNotNull(c21129217fb);
                    String url = c21129217fb.LIZ;
                    Intrinsics.checkNotNullParameter(url, "url");
                    Intrinsics.checkNotNullParameter(context, "context");
                    Single singleCreate = Single.create(new C1483310oas(url));
                    Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
                    singleDoOnSuccess = singleCreate.doOnSuccess(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(c21129317fc, 541), 895));
                    Intrinsics.checkNotNullExpressionValue(singleDoOnSuccess, "doOnSuccess(...)");
                }
                return singleDoOnSuccess.map(new AFunctionS475S0100000_43((Object) new AObjectS179S0300000_43(context, c21129417fd, c21129317fc, 17), 123)).toObservable();
            }
        }
        return Observable.error(throwable);
    }

    public static final Object invoke$17(AObjectS179S0300000_43 aObjectS179S0300000_43, Object obj) {
        JsonObject asJsonObject;
        String string;
        Context context = (Context) aObjectS179S0300000_43.l0;
        C21129317fc c21129317fc = (C21129317fc) aObjectS179S0300000_43.l1;
        C21129417fd c21129417fd = (C21129417fd) aObjectS179S0300000_43.l2;
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("already redirect, scheme is: ");
        sb.append(it);
        C21223317um.LIZJ(4, "lifengji", StringBuilderCache.release(sb), null);
        InterfaceC210086172z interfaceC210086172z = (InterfaceC210086172z) C1486800ogV.LIZ(C17AI.class);
        Uri uri = Uri.parse(it);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        Object obj2 = C21129317fc.LIZJ(c21129417fd, c21129317fc.LJIIIIZZ).LIZ;
        if (obj2 instanceof JsonObject) {
            asJsonObject = (JsonObject) obj2;
        } else {
            asJsonObject = GsonProtectorUtils.toJsonTree(GsonHelper.get(), obj2).getAsJsonObject();
            Intrinsics.checkNotNullExpressionValue(asJsonObject, "getAsJsonObject(...)");
        }
        C1641610siC c1641610siC = new C1641610siC(uri);
        Set<Map.Entry<String, JsonElement>> setEntrySet = asJsonObject.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "entrySet(...)");
        Iterator<T> it2 = setEntrySet.iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            Object value = entry.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
            JsonElement jsonElement = (JsonElement) value;
            if (jsonElement instanceof JsonPrimitive) {
                string = jsonElement.getAsString();
                Intrinsics.checkNotNullExpressionValue(string, "getAsString(...)");
            } else {
                string = jsonElement.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            }
            if (string.length() > 0) {
                Object key = entry.getKey();
                Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                c1641610siC.LIZIZ((String) key, string);
                C1641610siC c1641610siCLIZLLL = c1641610siC.LIZLLL("url");
                Object key2 = entry.getKey();
                Intrinsics.checkNotNullExpressionValue(key2, "<get-key>(...)");
                c1641610siCLIZLLL.LIZIZ((String) key2, string);
            }
        }
        C21142817hn c21142817hnW7 = interfaceC210086172z.W7(context, c1641610siC.LIZJ(), null);
        Intrinsics.checkNotNull(c21142817hnW7, "null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.hybrid.api.ui.ICommonHybridComponentContainer");
        return c21142817hnW7;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.17sS] */
    /* JADX WARN: Type inference failed for: r5v2, types: [X.17sR, java.lang.Object] */
    public static final Object invoke$18(AObjectS179S0300000_43 aObjectS179S0300000_43, Object obj) {
        C21148417ih c21148417ih = (C21148417ih) aObjectS179S0300000_43.l0;
        Integer num = (Integer) aObjectS179S0300000_43.l1;
        Long l = (Long) aObjectS179S0300000_43.l2;
        List<DiamondCouponInfo> list = (List) obj;
        RevenueRequestDiamondCouponInfoResultModel revenueRequestDiamondCouponInfoResultModel = new RevenueRequestDiamondCouponInfoResultModel();
        revenueRequestDiamondCouponInfoResultModel.LIZ(RevenueRequestDiamondCouponInfoResultModel.Code.Success);
        ?? r2 = new Object() { // from class: X.17sS

            @SerializedName("dealId")
            public Number LIZ;

            @SerializedName("price")
            public Number LIZIZ;

            @SerializedName("preCalcInfo")
            public String LIZJ;

            @SerializedName("coupons")
            public List<C21208817sR> LIZLLL;

            public final void LIZ(List<C21208817sR> list2) {
                this.LIZLLL = list2;
            }

            public final void LIZIZ(Number number) {
                this.LIZ = number;
            }

            public final void LIZJ(Number number) {
                this.LIZIZ = number;
            }
        };
        r2.LIZIZ(num);
        r2.LIZJ(l);
        Intrinsics.checkNotNull(list);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (DiamondCouponInfo diamondCouponInfo : list) {
            ?? r5 = new Object() { // from class: X.17sR

                @SerializedName("couponId")
                public String LIZ;

                @SerializedName("expireTimestamp")
                public Number LIZIZ;

                @SerializedName(MiPushMessage.KEY_TITLE)
                public String LIZJ;

                @SerializedName("subTitle")
                public String LIZLLL;

                @SerializedName("discountAmount")
                public String LJ;

                @SerializedName("discountCondition")
                public String LJFF;

                @SerializedName("enable")
                public Boolean LJI;

                @SerializedName("select")
                public Boolean LJII;

                public final void LIZ(String str) {
                    this.LIZ = str;
                }

                public final void LIZIZ(String str) {
                    this.LJ = str;
                }

                public final void LIZJ(String str) {
                    this.LJFF = str;
                }

                public final void LIZLLL(Boolean bool) {
                    this.LJI = bool;
                }

                public final void LJ(Number number) {
                    this.LIZIZ = number;
                }

                public final void LJFF(Boolean bool) {
                    this.LJII = bool;
                }

                public final void LJI(String str) {
                    this.LIZLLL = str;
                }

                public final void LJII(String str) {
                    this.LIZJ = str;
                }
            };
            String couponId = diamondCouponInfo.getCouponId();
            if (couponId == null) {
                couponId = "";
            }
            r5.LIZ(couponId);
            r5.LJ(diamondCouponInfo.getExpiredTime());
            r5.LJII(diamondCouponInfo.getTitle());
            r5.LJI(diamondCouponInfo.getSubTitle());
            r5.LIZIZ(diamondCouponInfo.getDiscountAmount());
            r5.LIZJ(diamondCouponInfo.getConditionTitle());
            r5.LIZLLL(Boolean.valueOf(!diamondCouponInfo.isDisable()));
            r5.LJFF(Boolean.valueOf(diamondCouponInfo.isSelected()));
            arrayList.add(r5);
        }
        r2.LIZ(arrayList);
        revenueRequestDiamondCouponInfoResultModel.LIZIZ(r2);
        c21148417ih.finishWithResult(revenueRequestDiamondCouponInfoResultModel);
        return Unit.INSTANCE;
    }

    public static final Object invoke$9(AObjectS179S0300000_43 aObjectS179S0300000_43, Object obj) throws JSONException {
        int i;
        int modType;
        String string;
        String lynxData;
        RevPkResult revPkResultLIZ;
        IBattleConfigSetting battleConfigSetting;
        C21028317Ao c21028317Ao = (C21028317Ao) aObjectS179S0300000_43.l0;
        Function0 function0 = (Function0) aObjectS179S0300000_43.l1;
        MediatorLiveData mediatorLiveData = (MediatorLiveData) aObjectS179S0300000_43.l2;
        JSONObject jSONObject = new JSONObject();
        AbstractC21034217Cv abstractC21034217Cv = c21028317Ao.LJ;
        int iOrdinal = 0;
        if (abstractC21034217Cv != null) {
            i = abstractC21034217Cv.LIZIZ;
        } else {
            i = 0;
        }
        jSONObject.put("state", i);
        InterfaceC20910516lQ interfaceC20910516lQLIZIZ = c21028317Ao.LIZIZ();
        if (interfaceC20910516lQLIZIZ != null && (battleConfigSetting = interfaceC20910516lQLIZIZ.getBattleConfigSetting()) != null) {
            modType = battleConfigSetting.getModType();
        } else {
            modType = 0;
        }
        jSONObject.put("play_mode", modType);
        jSONObject.put("skin_type", c21028317Ao.LIZLLL());
        InterfaceC20910516lQ interfaceC20910516lQLIZIZ2 = c21028317Ao.LIZIZ();
        String string2 = null;
        if (interfaceC20910516lQLIZIZ2 != null) {
            string = Long.valueOf(interfaceC20910516lQLIZIZ2.getBattleId()).toString();
        } else {
            string = null;
        }
        jSONObject.put("battle_id", string);
        InterfaceC20910516lQ interfaceC20910516lQLIZIZ3 = c21028317Ao.LIZIZ();
        if (interfaceC20910516lQLIZIZ3 != null) {
            string2 = Long.valueOf(interfaceC20910516lQLIZIZ3.getBattleId()).toString();
        }
        jSONObject.put("battle_id_str", string2);
        jSONObject.put("channel_id_str", function0.invoke());
        InterfaceC20910516lQ interfaceC20910516lQLIZIZ4 = c21028317Ao.LIZIZ();
        if (interfaceC20910516lQLIZIZ4 == null || (lynxData = interfaceC20910516lQLIZIZ4.getLynxData()) == null) {
            lynxData = "";
        }
        jSONObject.put("lynx_data", lynxData);
        AbstractC20962916ts abstractC20962916ts = c21028317Ao.LJIIJJI;
        if (abstractC20962916ts != null && (revPkResultLIZ = abstractC20962916ts.LIZ()) != null) {
            iOrdinal = revPkResultLIZ.ordinal();
        }
        jSONObject.put("pk_result", iOrdinal);
        mediatorLiveData.setValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        return Unit.INSTANCE;
    }

    public AObjectS179S0300000_43(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }

    public AObjectS179S0300000_43(Context context, C21129417fd c21129417fd, C21129317fc c21129317fc, int i) {
        this.$t = i;
        if (16 - i != 0) {
            this.l0 = context;
            this.l1 = c21129317fc;
            this.l2 = c21129417fd;
        } else {
            this.l0 = c21129317fc;
            this.l1 = context;
            this.l2 = c21129417fd;
        }
    }

    public AObjectS179S0300000_43(C20943016qf c20943016qf, C20986916xk c20986916xk, ILinkInviteResult iLinkInviteResult, long j, int i) {
        this.$t = i;
        this.l0 = c20943016qf;
        this.l1 = c20986916xk;
        this.l2 = iLinkInviteResult;
    }
}
