package X;

import Y.AConsumerS130S0100000_43;
import Y.AFunctionS464S0100000_32;
import Y.AFunctionS475S0100000_43;
import Y.AObjectS0S0100100_32;
import Y.AObjectS134S0000000_43;
import Y.AObjectS199S0200000_32;
import Y.AObjectS1S0100100_43;
import Y.AObjectS323S0100000_32;
import Y.AObjectS332S0100000_43;
import Y.AObjectS46S0000000_43;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IUserAttr;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.profit.privilege.model.danmu.DanmakuTabList;
import com.bytedance.android.live.profit.privilege.model.danmu.IScreenChatTabResponse;
import com.bytedance.android.live.profit.privilege.model.danmu.PrivilegeBarrageResponse;
import com.bytedance.android.live.profit.privilege.model.danmu.ScreenChatSendResponse;
import com.bytedance.android.live.profit.privilege.model.danmu.SendPrivilegeBarrageArgs;
import com.bytedance.android.live.profit.privilege.model.danmu.SendPrivilegeBarrageException;
import com.bytedance.android.live.profit.privilege.model.paygrade.PayGrade;
import com.bytedance.android.live.profit.privilege.model.paygrade.PayGradeResponse;
import com.bytedance.android.live.profit.privilege.model.touch.GiftPanelTouchData;
import com.bytedance.android.live.profit.privilege.model.touch.GiftPanelTouchResponse;
import com.bytedance.android.live.profit.privilege.model.touch.GrowthTouchData$Position;
import com.bytedance.android.live.profit.privilege.model.touch.ListTouchPositionResponse;
import com.bytedance.android.live.profit.privilege.model.touch.TouchPositionData;
import com.bytedance.android.live.profit.privilege.scope.PrivilegeScope;
import com.bytedance.android.live.profit.privilege.service.PrivilegeFuncService;
import com.bytedance.android.live.recharge.model.ExchangeType;
import com.bytedance.android.live.revenue.platform.network.api.INetworkService;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdk.widget.LiveLoadingDialog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.SingleSubject;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.17s1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21206217s1 implements C07VH, InterfaceC1635730sYi {
    public final InterfaceC1605870rmY a;
    public final PrivilegeScope b;
    public final PrivilegeFuncService c;
    public final C21061917Nm d;
    public final C21206317s2 e;
    public C21206417s3 f;
    public Disposable g;

    @Override // X.C07VH
    public final void onStop() {
        this.g.dispose();
    }

    @Override // X.InterfaceC1635730sYi
    public final InterfaceC1162204Zt<Boolean> CZ0() {
        C21206417s3 c21206417s3 = this.f;
        if (c21206417s3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ctx");
            c21206417s3 = null;
        }
        return (InterfaceC1162204Zt) c21206417s3.c.LIZ(c21206417s3, C21206417s3.h[1]);
    }

    @Override // X.InterfaceC1635730sYi
    public final InterfaceC1162204Zt<? extends TouchPositionData> GO0() {
        C21206417s3 c21206417s3 = this.f;
        if (c21206417s3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ctx");
            c21206417s3 = null;
        }
        return (InterfaceC1162204Zt) c21206417s3.e.LIZ(c21206417s3, C21206417s3.h[3]);
    }

    @Override // X.InterfaceC1635730sYi
    public final InterfaceC1162204Zt<Long> WL0() {
        C21206417s3 c21206417s3 = this.f;
        if (c21206417s3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ctx");
            c21206417s3 = null;
        }
        return (InterfaceC1162204Zt) c21206417s3.d.LIZ(c21206417s3, C21206417s3.h[2]);
    }

    @Override // X.InterfaceC1635730sYi
    public final void io() {
        PrivilegeFuncService privilegeFuncService = this.c;
        privilegeFuncService.getClass();
        ((C17PT) C658270Pl8.LIZ(C17PT.class)).yC0(privilegeFuncService.a.getDataCenter());
    }

    @Override // X.InterfaceC1635730sYi
    public final InterfaceC1162204Zt<? extends DanmakuTabList> iu() {
        C21206417s3 c21206417s3 = this.f;
        if (c21206417s3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ctx");
            c21206417s3 = null;
        }
        return (InterfaceC1162204Zt) c21206417s3.b.LIZ(c21206417s3, C21206417s3.h[0]);
    }

    @Override // X.InterfaceC1635730sYi
    public final InterfaceC1162204Zt<? extends GiftPanelTouchData> kL0() {
        C21206417s3 c21206417s3 = this.f;
        if (c21206417s3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ctx");
            c21206417s3 = null;
        }
        return (InterfaceC1162204Zt) c21206417s3.g.LIZ(c21206417s3, C21206417s3.h[5]);
    }

    @Override // X.InterfaceC1635730sYi
    public final InterfaceC1162204Zt<? extends PayGrade> x10() {
        C21206417s3 c21206417s3 = this.f;
        if (c21206417s3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ctx");
            c21206417s3 = null;
        }
        return (InterfaceC1162204Zt) c21206417s3.f.LIZ(c21206417s3, C21206417s3.h[4]);
    }

    @Override // X.C07VH
    public final void onStart() {
        Pair pairLIZ = C183P.LIZ(new AObjectS46S0000000_43(180));
        C21206417s3 c21206417s3 = (C21206417s3) pairLIZ.getFirst();
        Disposable disposable = (Disposable) pairLIZ.getSecond();
        this.f = c21206417s3;
        this.g = disposable;
        C21206317s2 c21206317s2 = this.e;
        C21158117kG c21158117kG = c21206317s2.e;
        C951570alE c951570alE = c21206417s3.b;
        KProperty<?>[] kPropertyArr = C21206417s3.h;
        C21206517s4.LIZ(c21158117kG, (InterfaceC1162204Zt) c951570alE.LIZ(c21206417s3, kPropertyArr[0]));
        C21206517s4.LIZ(c21206317s2.g, (InterfaceC1162204Zt) c21206417s3.e.LIZ(c21206417s3, kPropertyArr[3]));
        C21206517s4.LIZ(c21206317s2.i, (InterfaceC1162204Zt) c21206417s3.f.LIZ(c21206417s3, kPropertyArr[4]));
        C21206517s4.LIZ(c21206317s2.k, (InterfaceC1162204Zt) c21206417s3.g.LIZ(c21206417s3, kPropertyArr[5]));
        this.a.LJ(Reflection.getOrCreateKotlinClass(InterfaceC1635730sYi.class), this.b);
    }

    @Override // X.InterfaceC1635730sYi
    public final void Z3() {
        C21206317s2 c21206317s2 = this.d.a;
        c21206317s2.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jLIZIZ = c21206317s2.LIZIZ();
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        c1635670sYc.LIZ("room_id", Long.valueOf(jLIZIZ).toString());
        Integer num = 2;
        c1635670sYc.LIZ("request_from", num.toString());
        Observable observableLJJIZ = ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/privilege/paygrade/", TypesJVMKt.getJavaType(Reflection.typeOf(PayGradeResponse.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
        Scheduler schedulerIo = Schedulers.io();
        Intrinsics.checkNotNullExpressionValue(schedulerIo, "io()");
        Observable observableSubscribeOn = observableLJJIZ.subscribeOn(schedulerIo);
        Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
        Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
        DisposableKt.bind(observableSubscribeOn.observeOn(schedulerMainThread).map(new AFunctionS475S0100000_43((Object) new AObjectS134S0000000_43(BuildConfig.VERSION_CODE), 77)).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS1S0100100_43(jCurrentTimeMillis, c21206317s2, 6), 482), new AConsumerS130S0100000_43((Object) new AObjectS323S0100000_32(c21206317s2, 31), 483)), c21206317s2.c);
    }

    @Override // X.InterfaceC1635730sYi
    public final void lU() {
        C21061917Nm c21061917Nm = this.d;
        long jLongValue = WL0().getValue().longValue();
        C21206317s2 c21206317s2 = c21061917Nm.a;
        c21206317s2.f.setValue(new TouchPositionData(null, true, null));
        long jCurrentTimeMillis = System.currentTimeMillis();
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(Long.valueOf(GrowthTouchData$Position.PositionGiftPanelTop.getValue()), Long.valueOf(GrowthTouchData$Position.PositionGiftPanelEntrance.getValue()));
        String anchorId = c21206317s2.LIZ();
        long jLIZIZ = c21206317s2.LIZIZ();
        String positions = listMutableListOf.toString();
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(positions, "positions");
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        c1635670sYc.LIZ("anchor_id", anchorId);
        c1635670sYc.LIZ("room_id", Long.valueOf(jLIZIZ).toString());
        c1635670sYc.LIZ("positions", positions);
        c1635670sYc.LIZ("ref_id", Long.valueOf(jLongValue).toString());
        Observable observableLJJIZ = ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/growth/touch_position/list/", TypesJVMKt.getJavaType(Reflection.typeOf(ListTouchPositionResponse.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
        Scheduler schedulerIo = Schedulers.io();
        Intrinsics.checkNotNullExpressionValue(schedulerIo, "io()");
        Observable observableSubscribeOn = observableLJJIZ.subscribeOn(schedulerIo);
        Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
        Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
        DisposableKt.bind(observableSubscribeOn.observeOn(schedulerMainThread).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS0S0100100_32(jCurrentTimeMillis, c21206317s2, 2), 487), new AConsumerS130S0100000_43((Object) new AObjectS323S0100000_32(c21206317s2, 33), 488)), c21206317s2.c);
    }

    @Override // X.InterfaceC1635730sYi
    public final void nx() {
        C21206317s2 c21206317s2 = this.d.a;
        c21206317s2.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jLIZIZ = c21206317s2.LIZIZ();
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        new C1635670sYc(c1643180skj.LIZIZ).LIZ("room_id", Long.valueOf(jLIZIZ).toString());
        Observable observableLJJIZ = ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/privilege/gift_panel_touch/", TypesJVMKt.getJavaType(Reflection.typeOf(GiftPanelTouchResponse.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
        Scheduler schedulerIo = Schedulers.io();
        Intrinsics.checkNotNullExpressionValue(schedulerIo, "io()");
        Observable observableSubscribeOn = observableLJJIZ.subscribeOn(schedulerIo);
        Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
        Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
        DisposableKt.bind(observableSubscribeOn.observeOn(schedulerMainThread).map(new AFunctionS475S0100000_43((Object) new AObjectS134S0000000_43(122), 78)).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS0S0100100_32(jCurrentTimeMillis, c21206317s2, 1), 485), new AConsumerS130S0100000_43((Object) new AObjectS323S0100000_32(c21206317s2, 32), 486)), c21206317s2.c);
    }

    @Override // X.InterfaceC1635730sYi
    public final void ya0() {
        boolean zIsAdmin;
        C21206317s2 c21206317s2 = this.d.a;
        c21206317s2.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        IBaseUser currentUser = c21206317s2.getCurrentUser();
        Intrinsics.checkNotNullParameter(currentUser, "<this>");
        IUserAttr userAttr = currentUser.getUserAttr();
        boolean z = false;
        if (userAttr != null) {
            zIsAdmin = userAttr.isAdmin();
        } else {
            zIsAdmin = false;
        }
        boolean zAreEqual = Intrinsics.areEqual(c21206317s2.LIZJ(), c21206317s2.LIZ());
        long jLIZIZ = c21206317s2.LIZIZ();
        String strLIZ = c21206317s2.LIZ();
        if (zIsAdmin || zAreEqual) {
            z = true;
        }
        C17HY c17hy = C17HY.LIZ;
        C1643170ski c1643170ski = new C1643170ski();
        c17hy.getClass();
        C1644810snM c1644810snM = new C1644810snM(c1643170ski.LJ);
        c1644810snM.LIZ("room_id", Long.valueOf(jLIZIZ).toString());
        c1644810snM.LIZ("anchor_id", strLIZ);
        c1644810snM.LIZ("send_admin_tab", String.valueOf(z));
        Observable observableO1 = ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).o1(INetworkService.Biz.Revenue, "/webcast/privilege/screen_chat/tab/", TypesJVMKt.getJavaType(Reflection.typeOf(IScreenChatTabResponse.class)), Extra.class, c1643170ski.LIZLLL, c1643170ski.LIZ, c1643170ski.LIZIZ, c1643170ski.LIZJ, c1643170ski.LJ, c1643170ski.LJFF, c1643170ski.LJI);
        Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
        Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
        DisposableKt.bind(observableO1.observeOn(schedulerMainThread).map(new AFunctionS475S0100000_43((Object) new AObjectS134S0000000_43(120), 76)).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS0S0100100_32(jCurrentTimeMillis, c21206317s2, 0), 480), new AConsumerS130S0100000_43((Object) new AObjectS323S0100000_32(c21206317s2, 30), 481)), c21206317s2.c);
    }

    @Override // X.InterfaceC1635730sYi
    public final void Wa1(Long l) {
        C21206317s2 c21206317s2 = this.d.a;
        c21206317s2.getClass();
        String anchorId = c21206317s2.LIZ();
        long jLIZIZ = c21206317s2.LIZIZ();
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        c1635670sYc.LIZ("anchor_id", anchorId);
        c1635670sYc.LIZ("room_id", Long.valueOf(jLIZIZ).toString());
        if (l != null) {
            c1635670sYc.LIZ("meta_id", l.toString());
        }
        Long l2 = 1L;
        c1635670sYc.LIZ("ack_type", l2.toString());
        Observable observableLJJIZ = ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/growth/touch_position/ack/", TypesJVMKt.getJavaType(Reflection.typeOf(Unit.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
        Scheduler schedulerIo = Schedulers.io();
        Intrinsics.checkNotNullExpressionValue(schedulerIo, "io()");
        Observable observableSubscribeOn = observableLJJIZ.subscribeOn(schedulerIo);
        Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
        Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
        DisposableKt.bind(observableSubscribeOn.observeOn(schedulerMainThread).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS199S0200000_32(c21206317s2, l, 10), 484), new AConsumerS130S0100000_43((Object) new AObjectS199S0200000_32(c21206317s2, l, 11), 489)), c21206317s2.c);
    }

    @Override // X.InterfaceC1635730sYi
    public final Single<PrivilegeBarrageResponse> rs(final SendPrivilegeBarrageArgs args) {
        Intrinsics.checkNotNullParameter(args, "args");
        C21061917Nm c21061917Nm = this.d;
        c21061917Nm.getClass();
        final C21206317s2 c21206317s2 = c21061917Nm.a;
        c21206317s2.getClass();
        long requiredDiamonds = args.getRequiredDiamonds();
        long availableDiamonds = c21206317s2.b.getAvailableDiamonds();
        InterfaceC1636450sZs roomDataService = c21206317s2.a;
        Function0 function0 = new Function0() { // from class: X.0sZ3
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                C21206317s2 c21206317s22 = c21206317s2;
                SendPrivilegeBarrageArgs sendPrivilegeBarrageArgs = args;
                String content = sendPrivilegeBarrageArgs.getContent();
                int style = sendPrivilegeBarrageArgs.getStyle();
                long availableDiamonds2 = c21206317s22.b.getAvailableDiamonds();
                String tagsExtra = sendPrivilegeBarrageArgs.getTagsExtra();
                String rtfContent = sendPrivilegeBarrageArgs.getRtfContent();
                Map map = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("room_id", String.valueOf(c21206317s22.LIZIZ())), TuplesKt.to("anchor_id", c21206317s22.LIZ()), TuplesKt.to(MiPushMessage.KEY_CONTENT, content), TuplesKt.to("style", String.valueOf(style)), TuplesKt.to("left_diamond", String.valueOf(availableDiamonds2)));
                if (tagsExtra != null) {
                    map.put("tags_extra", tagsExtra);
                }
                if (rtfContent != null) {
                    map.put("rtf_content", rtfContent);
                }
                Intrinsics.checkNotNullParameter(map, "map");
                C17HY c17hy = C17HY.LIZ;
                C1643170ski c1643170ski = new C1643170ski();
                c17hy.getClass();
                for (Map.Entry entry : map.entrySet()) {
                    Object key = entry.getKey();
                    Object value = entry.getValue();
                    Intrinsics.checkNotNullParameter(key, "key");
                    Intrinsics.checkNotNullParameter(value, "value");
                    c1643170ski.LJ.put(key, value);
                }
                Single singleSingleOrError = ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).o1(INetworkService.Biz.Revenue, "/webcast/privilege/screen_chat/send/", TypesJVMKt.getJavaType(Reflection.typeOf(ScreenChatSendResponse.class)), Extra.class, c1643170ski.LIZLLL, c1643170ski.LIZ, c1643170ski.LIZIZ, c1643170ski.LIZJ, c1643170ski.LJ, c1643170ski.LJFF, c1643170ski.LJI).map(new AFunctionS464S0100000_32((Object) new AObjectS323S0100000_32(c21206317s22, 34), 57)).singleOrError();
                Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
                Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
                Single singleObserveOn = singleSingleOrError.observeOn(schedulerMainThread);
                Intrinsics.checkNotNullExpressionValue(singleObserveOn, "observeOn(...)");
                return singleObserveOn;
            }
        };
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        long j = requiredDiamonds - availableDiamonds;
        if (j > 0) {
            InterfaceC921800ZzD service = C21161317km.a.getService(InterfaceC21162017kt.class);
            Intrinsics.checkNotNull(service);
            InterfaceC21162017kt interfaceC21162017kt = (InterfaceC21162017kt) service;
            if (interfaceC21162017kt.LJII(j)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("barrage request is intercepted, diamondDifference = ");
                sb.append(j);
                C21223317um.LIZLLL("PrivilegeRepository", StringBuilderCache.release(sb));
                Context context = roomDataService.getContext();
                final SingleSubject singleSubject = new SingleSubject();
                interfaceC21162017kt.LIZ(new C21170117mC(context, ExchangeType.EXCHANGE_TYPE_BARRAGE, j, new InterfaceC21185817oj() { // from class: X.0rj5
                    @Override // X.InterfaceC21185817oj
                    public final void LIZJ() {
                        singleSubject.onSuccess(Unit.INSTANCE);
                    }

                    @Override // X.InterfaceC21185817oj
                    public final void LIZIZ() {
                        SingleSubject<Unit> singleSubject2 = singleSubject;
                        SendPrivilegeBarrageException.Companion.getClass();
                        singleSubject2.onError(new SendPrivilegeBarrageException(1, "Operation is cancelled because diamond is not enough"));
                    }

                    @Override // X.InterfaceC21185817oj
                    public final void LIZ(Throwable th) {
                        singleSubject.onSuccess(Unit.INSTANCE);
                    }

                    @Override // X.InterfaceC21185817oj
                    public final void LIZLLL(InterfaceC1645410soK interfaceC1645410soK) {
                        singleSubject.onSuccess(Unit.INSTANCE);
                    }
                }, null));
                Single singleFlatMap = singleSubject.flatMap(new AFunctionS475S0100000_43((Object) new AObjectS332S0100000_43(function0, 360), 91));
                Intrinsics.checkNotNull(singleFlatMap);
                return singleFlatMap;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("diamond is not enough and request may fail, diamondDifference = ");
            sb2.append(j);
            C21223317um.LIZLLL("PrivilegeRepository", StringBuilderCache.release(sb2));
            return (Single) function0.invoke();
        }
        return (Single) function0.invoke();
    }

    @Override // X.InterfaceC1635730sYi
    public final void Rk1(long j, String str, String str2, String str3) {
        String str4;
        String str5;
        Map<String, String> map;
        String str6;
        Map<String, String> map2;
        final PrivilegeFuncService privilegeFuncService = this.c;
        privilegeFuncService.getClass();
        C17N9 c17n9LJLJJLL = ((InterfaceC20878216gD) C1486800ogV.LIZ(InterfaceC20878216gD.class)).LJLJJLL(LogCommon.PAGE_SOURCE_LOG);
        String str7 = "";
        if (c17n9LJLJJLL == null || (map2 = c17n9LJLJJLL.getMap()) == null || (str4 = map2.get("enter_from_merge")) == null) {
            str4 = "";
        }
        if (c17n9LJLJJLL != null && (map = c17n9LJLJJLL.getMap()) != null && (str6 = map.get("enter_method")) != null) {
            str7 = str6;
        }
        final IRoom iRoomK6 = privilegeFuncService.a.k6();
        final Bundle bundleQ91 = ((C17O1) C658270Pl8.LIZ(C17O1.class)).Q91(iRoomK6);
        bundleQ91.putBoolean("live_reenter_room", true);
        Object obj = ((InterfaceC1417430msc) C658270Pl8.LIZ(InterfaceC1417430msc.class)).getFeedTab(PrivilegeFuncService.f).get("feed_url");
        if (obj instanceof String) {
            str5 = (String) obj;
        } else {
            str5 = null;
        }
        bundleQ91.putString("live.intent.extra.FEED_URL", str5);
        bundleQ91.putBoolean("live.intent.extra.FROM_NEW_STYLE", true);
        Bundle bundle = new Bundle();
        bundle.putString("enter_from_merge", str4);
        bundle.putString("enter_method", str7);
        bundleQ91.putBundle("live.intent.extra.ENTER_LIVE_EXTRA", bundle);
        if (C1419620mw9.LIZ(str3)) {
            bundleQ91.putString("extra_live_enter_room_handle_schema", str3);
        }
        if (!StringsKt__StringsKt.contains$default((CharSequence) str4, (CharSequence) "general_search", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) str4, (CharSequence) "search_result", false, 2, (Object) null)) {
            if (j > 0 && C1419620mw9.LIZ(str)) {
                final LiveLoadingDialog liveLoadingDialog = new LiveLoadingDialog((Activity) privilegeFuncService.a.getContext());
                liveLoadingDialog.setCancelable(false);
                liveLoadingDialog.setCanceledOnTouchOutside(false);
                liveLoadingDialog.setLoadingText(str);
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(liveLoadingDialog);
                CompositeDisposable compositeDisposable = privilegeFuncService.c;
                Observable<Long> observableTimer = Observable.timer(j, TimeUnit.MILLISECONDS);
                Intrinsics.checkNotNullExpressionValue(observableTimer, "timer(...)");
                compositeDisposable.add(RxUtilKt.LJ(observableTimer).subscribe(new AConsumerS130S0100000_43((Object) new Function1() { // from class: X.0sYq
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        LiveLoadingDialog liveLoadingDialog2 = liveLoadingDialog;
                        PrivilegeFuncService privilegeFuncService2 = privilegeFuncService;
                        IRoom iRoom = iRoomK6;
                        Bundle bundle2 = bundleQ91;
                        if (liveLoadingDialog2.isShowing()) {
                            liveLoadingDialog2.dismiss();
                        }
                        ((InterfaceC1621560sBr) C658270Pl8.LIZ(InterfaceC1621560sBr.class)).startLive(privilegeFuncService2.a.getContext(), iRoom.getRoomId(), bundle2);
                        return Unit.INSTANCE;
                    }
                }, 128)));
                return;
            }
            ((InterfaceC1621560sBr) C658270Pl8.LIZ(InterfaceC1621560sBr.class)).startLive(privilegeFuncService.a.getContext(), iRoomK6.getRoomId(), bundleQ91);
            return;
        }
        if (!C1419620mw9.LIZ(str2)) {
            return;
        }
        C21198317qk.LIZIZ(str2, 0);
    }

    public C21206217s1(InterfaceC1605870rmY inst, PrivilegeScope myScope, PrivilegeFuncService funService, C21061917Nm dataService, C21206317s2 repository) {
        Intrinsics.checkNotNullParameter(inst, "inst");
        Intrinsics.checkNotNullParameter(myScope, "myScope");
        Intrinsics.checkNotNullParameter(funService, "funService");
        Intrinsics.checkNotNullParameter(dataService, "dataService");
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.a = inst;
        this.b = myScope;
        this.c = funService;
        this.d = dataService;
        this.e = repository;
        this.g = new CompositeDisposable();
    }
}
