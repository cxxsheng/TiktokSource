package com.bytedance.android.live.profit.lottery;

import X.AbstractC1443570nYm;
import X.C07VH;
import X.C0AAB;
import X.C0PBC;
import X.C1443580nYn;
import X.C1485820oev;
import X.C1485830oew;
import X.C1486800ogV;
import X.C1579790r6U;
import X.C1635670sYc;
import X.C1643180skj;
import X.C1758800vlD;
import X.C17HY;
import X.C17O1;
import X.C17R1;
import X.C17RX;
import X.C17S0;
import X.C17UP;
import X.C17UQ;
import X.C17UW;
import X.C17UZ;
import X.C19872512iO;
import X.C21045617Hf;
import X.C21070117Qq;
import X.C21070817Qx;
import X.C21071117Ra;
import X.C21071417Rd;
import X.C21071617Rf;
import X.C21071917Ri;
import X.C21072017Rj;
import X.C21072517Ro;
import X.C21073217Rv;
import X.C21078917Ua;
import X.C21079717Ui;
import X.C21080117Um;
import X.C21080417Up;
import X.C21080517Uq;
import X.C21080817Ut;
import X.C21090317Yk;
import X.C658270Pl8;
import X.C776930USy;
import X.InterfaceC1460420nzx;
import X.InterfaceC1486810ogW;
import X.InterfaceC1616790s4A;
import X.InterfaceC1628320sMl;
import X.InterfaceC1641580si9;
import X.InterfaceC1642330sjM;
import Y.AConsumerS130S0100000_43;
import Y.AFunctionS475S0100000_43;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.cmc.CMCIdentifyGen;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.core.utils.rxutils.RxCompatKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.profit.lottery.LotteryApi;
import com.bytedance.android.live.profit.lottery.LotteryTraceMonitor;
import com.bytedance.android.live.revenue.platform.network.api.INetworkService;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.BehaviorSubject;
import io.reactivex.subjects.PublishSubject;
import java.util.LinkedHashMap;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS402S0000000_43;
import kotlin.jvm.internal.ALambdaS1027S0100000_43;
import kotlin.jvm.internal.ALambdaS119S0400000_43;
import kotlin.jvm.internal.ALambdaS32S0600000_43;
import kotlin.jvm.internal.ALambdaS874S0100000_43;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.ALambdaS980S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public final class LotteryRepository implements C07VH {
    public static final /* synthetic */ int s = 0;
    public final C21070117Qq a;
    public final InterfaceC1641580si9 b;
    public final InterfaceC1642330sjM c;
    public final InterfaceC1628320sMl d;
    public final String e;
    public final CompositeDisposable f;
    public final PropertyOwner<AbstractC1443570nYm<Lottery>> g;
    public final PropertyOwner h;
    public final PropertyOwner<Boolean> i;
    public final PropertyOwner j;
    public final PropertyOwner<ParticipateStatus> k;
    public final PropertyOwner l;

    /* renamed from: m, reason: collision with root package name */
    public final PropertyOwner<C21072017Rj> f6051m;
    public final PropertyOwner n;
    public final BehaviorSubject<C776930USy> o;
    public final PublishSubject<ParticipateStatus> p;
    public Function1<? super Lottery, Boolean> q;
    public long r;

    public final boolean LJFF() {
        return this.c.isAnchor();
    }

    @Override // X.C07VH
    public final void onStop() {
        this.f.dispose();
        ((LinkedHashMap) C0AAB.LIZ).clear();
    }

    public final void LIZIZ() {
        RxUtilKt.LIZIZ(C17UW.LIZ(this.c.k6().getId(), true, LotteryApi.QueryFrom.ClientEnterRoom, 12).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 169), 120), new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 170), 120)), this.f);
    }

    public final void LJIIIZ() {
        if (LJFF()) {
            String anchorId = ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUserId();
            long id = this.c.k6().getId();
            Intrinsics.checkNotNullParameter(anchorId, "anchorId");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("checkLotteryPermission roomId=");
            sb.append(id);
            sb.append(" anchorId=");
            sb.append(anchorId);
            C21078917Ua c21078917Ua = new C21078917Ua("ttlive_lottery", StringBuilderCache.release(sb));
            c21078917Ua.LIZ("begin");
            C17HY c17hy = C17HY.LIZ;
            C1643180skj c1643180skj = new C1643180skj();
            c17hy.getClass();
            c1643180skj.LIZ(C21045617Hf.a);
            C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
            c1635670sYc.LIZ("room_id", Long.valueOf(id).toString());
            c1635670sYc.LIZ("anchor_id", anchorId);
            Observable map = RxCompatKt.LIZJ(((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/lottery/melon/lottery_config/", TypesJVMKt.getJavaType(Reflection.typeOf(C21090317Yk.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ), new C21080117Um(5, PageSessionHandleDelay.DEFAULT, C17UW.LIZ)).map(new AFunctionS475S0100000_43((Function1) AFLambdaS402S0000000_43.get$arr$(37), 27));
            Intrinsics.checkNotNullExpressionValue(map, "map(...)");
            Single singleOnErrorReturnItem = RxUtilKt.LJ(map).singleOrError().doOnEvent(new C21080517Uq(new ALambdaS980S0100000_43(c21078917Ua, 24))).onErrorReturnItem(Boolean.FALSE);
            Intrinsics.checkNotNullExpressionValue(singleOnErrorReturnItem, "onErrorReturnItem(...)");
            RxUtilKt.LIZIZ(singleOnErrorReturnItem.subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 183), 120), new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 184), 120)), this.f);
        }
    }

    @Override // X.C07VH
    public final void onStart() {
        Observable observable = this.a.Yk1().toObservable();
        this.h.takeUntil(observable).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 179), 120));
        this.j.takeUntil(observable).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 180), 120));
        this.l.takeUntil(observable).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 181), 120));
        ((LinkedHashMap) C0AAB.LIZ).clear();
        RxUtilKt.LIZIZ(this.g.subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 174), 120)), this.f);
        LotteryIMDataSource lotteryIMDataSource = new LotteryIMDataSource(this.b, this.f, this.d, this.c);
        RxUtilKt.LIZIZ(lotteryIMDataSource.e.subscribe(new AConsumerS130S0100000_43((Function1) new LotteryRepository$onStart$2$1(this), 120)), this.f);
        RxUtilKt.LIZIZ(lotteryIMDataSource.g.subscribe(new AConsumerS130S0100000_43((Function1) new LotteryRepository$onStart$2$2(this), 120)), this.f);
        RxUtilKt.LIZIZ(lotteryIMDataSource.i.subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 175), 120)), this.f);
        RxUtilKt.LIZIZ(lotteryIMDataSource.k.subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 176), 120)), this.f);
        RxUtilKt.LIZIZ(lotteryIMDataSource.f6049m.subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 177), 120)), this.f);
        RxUtilKt.LIZIZ(this.p.subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 178), 120)), this.f);
        LJIIIZ();
        if (C21070817Qx.LIZ("lottery")) {
            ((C17O1) C658270Pl8.LIZ(C17O1.class)).Rq(this.c.k6().getRoomId(), IGetLotteryInfoResult.class, new ALambdaS874S0100000_43(this, 38), null, new ALambdaS1027S0100000_43(this, 5), null, this.f);
            return;
        }
        Runnable runnable = new Runnable() { // from class: X.17Uo
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZIZ();
            }
        };
        if (new SSettingKey<Boolean>() { // from class: X.0Or8
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            GlobalHandler.post(CMCIdentifyGen.genRoomIdentify(this.c.getDataCenter()), runnable);
        } else {
            runnable.run();
        }
    }

    public final void LJII(Lottery lottery) {
        C21072517Ro c21072517RoLIZ;
        long j;
        C21072517Ro c21072517RoLIZ2;
        LotteryState state = lottery.getState();
        if (state != null) {
            c21072517RoLIZ = C21071617Rf.LIZ(state);
        } else {
            c21072517RoLIZ = null;
        }
        C17RX.LIZ(c21072517RoLIZ);
        Function1<? super Lottery, Boolean> function1 = this.q;
        if (function1 == null || !function1.invoke(lottery).booleanValue()) {
            PropertyOwner<AbstractC1443570nYm<Lottery>> propertyOwner = this.g;
            if (propertyOwner.c instanceof C1443580nYn) {
                propertyOwner.LIZJ(C1579790r6U.LIZ(lottery));
            }
        }
        if (C21071917Ri.LIZ() && !LJFF()) {
            DataCenter dataCenter = this.c.getDataCenter();
            LotteryState state2 = lottery.getState();
            if (state2 != null && (c21072517RoLIZ2 = C21071617Rf.LIZ(state2)) != null) {
                j = c21072517RoLIZ2.LJ;
            } else {
                j = 0;
            }
            dataCenter.lambda$put$1("data_lottery_interest_count", Long.valueOf(j));
        }
    }

    public final void onLotteryRefreshEvent(C17UZ c17uz) {
        Long lValueOf;
        Long lValueOf2;
        LotteryState state;
        C21072517Ro c21072517RoLIZ;
        Lottery lottery = (Lottery) C0PBC.LIZ(this.h);
        LotteryState state2 = null;
        if (lottery != null && (state = lottery.getState()) != null && (c21072517RoLIZ = C21071617Rf.LIZ(state)) != null) {
            lValueOf = Long.valueOf(c21072517RoLIZ.LIZ);
        } else {
            lValueOf = null;
        }
        if (c17uz != null) {
            lValueOf2 = Long.valueOf(c17uz.LIZ);
        } else {
            lValueOf2 = null;
        }
        if (!Intrinsics.areEqual(lValueOf, lValueOf2)) {
            return;
        }
        if (lottery != null) {
            state2 = lottery.getState();
        }
        if (state2 instanceof C21073217Rv) {
            C21073217Rv c21073217Rv = (C21073217Rv) state2;
            c21073217Rv.getClass();
            Intrinsics.checkNotNullParameter(c17uz, "<set-?>");
            c21073217Rv.LIZIZ = c17uz;
        }
        if (lottery != null) {
            String str = c17uz.LIZJ;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            String str3 = c17uz.LIZLLL;
            if (str3 == null) {
                str3 = "";
            }
            String str4 = c17uz.LJ;
            if (str4 == null) {
                str4 = "";
            }
            String str5 = c17uz.LJI;
            if (str5 != null) {
                str2 = str5;
            }
            ParticipateStatus participateStatus = c17uz.LJII;
            if (participateStatus == null) {
                participateStatus = ParticipateStatus.CHOOSEING;
            }
            LIZLLL(lottery, str, str3, str4, str2, participateStatus);
        }
    }

    public final void LIZ(C21072517Ro c21072517Ro) {
        Boolean bool = (Boolean) this.c.getDataCenter().get("click_lottery_from_preview", (String) Boolean.FALSE);
        Long l = (Long) this.c.getDataCenter().get("preview_lottery_id", (String) (-1L));
        ALogger.i(this.e, "checkLotteryFromPreview ------ fromPreview is " + bool);
        ALogger.i(this.e, "checkLotteryFromPreview ------ previewLotteryId is " + l);
        try {
            if (bool.booleanValue()) {
                if (l == null || l.longValue() != -1) {
                    long j = c21072517Ro.LIZ;
                    if (l != null && l.longValue() == j && c21072517Ro.LIZIZ == 1) {
                        ALogger.i(this.e, "post(ILotteryContext.lotteryFromPreview)");
                        InterfaceC1616790s4A<Integer> interfaceC1616790s4AAl1 = this.a.al1();
                        C17R1.LJJJJZ.getClass();
                        interfaceC1616790s4AAl1.LIZ(1);
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.pro9.lot1.lot20", "chlot1fpre4", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e(this.e, "CAST ERROR: live_click_lottery_from_preview is " + bool);
            ALogger.e(this.e, "CAST ERROR: live_preview_lottery_id is " + l);
        }
    }

    public final void onLotteryParticipateSuccessEvent(C1758800vlD c1758800vlD) throws JSONException {
        LotteryState state;
        C21072517Ro c21072517Ro;
        String str;
        long j = c1758800vlD.LIZLLL;
        if (j >= this.r) {
            this.r = j;
            Lottery lottery = (Lottery) C0PBC.LIZ(this.h);
            C1485830oew c1485830oew = null;
            if (lottery != null) {
                state = lottery.getState();
            } else {
                state = null;
            }
            if (state instanceof C1485830oew) {
                c1485830oew = (C1485830oew) state;
            }
            if (Intrinsics.areEqual(((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUser().getIdString(), String.valueOf(c1758800vlD.LIZIZ)) && c1485830oew != null && (c21072517Ro = c1485830oew.LIZ) != null && c21072517Ro.LIZ == c1758800vlD.LIZ) {
                if (c1758800vlD.LIZJ) {
                    C21072517Ro c21072517RoLIZ = C21071617Rf.LIZ(lottery.getState());
                    if (c21072517RoLIZ != null) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("current_page", "live_detail");
                        int i = c21072517RoLIZ.LIZLLL;
                        String str2 = "";
                        if (i != 1) {
                            if (i != 2 && i != 4) {
                                str = "";
                            } else {
                                str = "material_benefit";
                            }
                        } else {
                            str = "douyin_coin_benefit";
                        }
                        if (c21072517RoLIZ.LJI.contains(50)) {
                            str2 = "install";
                        } else if (c21072517RoLIZ.LJI.contains(3)) {
                            str2 = UGCMonitor.EVENT_COMMENT;
                        }
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("gift_content", str);
                        jSONObject2.put("participate_way", str2);
                        ((InterfaceC1460420nzx) C658270Pl8.LIZ(InterfaceC1460420nzx.class)).LLLILZ().LIZIZ(MapsKt__MapsKt.mapOf(TuplesKt.to("location", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)), TuplesKt.to("product_type", "game_benefit_participate"), TuplesKt.to("attr", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2))));
                    }
                    this.k.LIZJ(ParticipateStatus.PARTICIPATEINSUCCESS);
                    return;
                }
                this.k.LIZJ(ParticipateStatus.PARTICIPATED);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x007d, code lost:
    
        if (r5 == null) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLotteryEvent(X.AbstractC21079817Uj r8) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 329
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.profit.lottery.LotteryRepository.onLotteryEvent(X.17Uj):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZJ(Lottery lottery, C17S0 c17s0) {
        LotteryState state;
        C21072517Ro c21072517RoLIZ;
        int i;
        C21071117Ra c21071117Ra;
        C21071417Rd c21071417Rd;
        PropertyOwner propertyOwner;
        T t2;
        Long lValueOf;
        C21071417Rd c21071417Rd2;
        LotteryState state2;
        C21072517Ro c21072517RoLIZ2;
        LotteryState state3;
        C21072517Ro c21072517RoLIZ3;
        Long lValueOf2 = null;
        if (LJFF()) {
            if (lottery != null && (state3 = lottery.getState()) != null && (c21072517RoLIZ3 = C21071617Rf.LIZ(state3)) != null) {
                i = c21072517RoLIZ3.LIZLLL;
            } else {
                i = 0;
            }
            if (C17RX.LIZIZ(String.valueOf(i)) && (c21071117Ra = C17RX.LIZ) != null && (c21071417Rd = c21071117Ra.LIZIZ) != null && Intrinsics.areEqual(c21071417Rd.LIZJ, Boolean.FALSE) && (propertyOwner = this.n) != null && (t2 = propertyOwner.c) != 0 && ((C21072017Rj) t2).LJ > 0) {
                LotteryTraceMonitor.EventName eventName = LotteryTraceMonitor.EventName.lottery_anchor_draw_refresh;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("lotteryid = ");
                if (lottery != null && (state2 = lottery.getState()) != null && (c21072517RoLIZ2 = C21071617Rf.LIZ(state2)) != null) {
                    lValueOf = Long.valueOf(c21072517RoLIZ2.LIZ);
                } else {
                    lValueOf = null;
                }
                sb.append(lValueOf);
                LotteryTraceMonitor.LIZ(eventName, StringBuilderCache.release(sb));
                C21071117Ra c21071117Ra2 = C17RX.LIZ;
                if (c21071117Ra2 != null && (c21071417Rd2 = c21071117Ra2.LIZIZ) != null) {
                    LIZLLL(lottery, c21071417Rd2.LIZ, c21071417Rd2.LIZLLL, "", "", null);
                    ReadOnlyProperty readOnlyProperty = C21071917Ri.LJI;
                    KProperty<?>[] kPropertyArr = C21071917Ri.LIZ;
                    RxUtilKt.LIZIZ(RxUtilKt.LIZJ(((Number) readOnlyProperty.getValue(null, kPropertyArr[5])).longValue(), ((Number) readOnlyProperty.getValue(null, kPropertyArr[5])).longValue()).filter(new C21080417Up((LotteryRepository$handleLotteryFinish$1$1) new Function1<Long, Boolean>() { // from class: com.bytedance.android.live.profit.lottery.LotteryRepository$handleLotteryFinish$1$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Boolean invoke(Long l) {
                            boolean z;
                            Long it = l;
                            Intrinsics.checkNotNullParameter(it, "it");
                            if (it.longValue() == 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            return Boolean.valueOf(z);
                        }
                    })).take(1L).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 172), 120)), this.f);
                    return;
                }
                lottery.LIZIZ(new C17UQ(c17s0));
                return;
            }
        }
        ALogger.i("ttlive_lottery", "LotteryAction.Finish");
        LotteryTraceMonitor.EventName eventName2 = LotteryTraceMonitor.EventName.lottery_draw_finish;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("lotteryid = ");
        if (lottery != null && (state = lottery.getState()) != null && (c21072517RoLIZ = C21071617Rf.LIZ(state)) != null) {
            lValueOf2 = Long.valueOf(c21072517RoLIZ.LIZ);
        }
        sb2.append(lValueOf2);
        LotteryTraceMonitor.LIZ(eventName2, StringBuilderCache.release(sb2));
        lottery.LIZIZ(new C17UQ(c17s0));
    }

    public LotteryRepository(C21070117Qq lotteryContext, InterfaceC1641580si9 roomMessageService, InterfaceC1642330sjM roomDataService, InterfaceC1628320sMl wrdsService) {
        Intrinsics.checkNotNullParameter(lotteryContext, "lotteryContext");
        Intrinsics.checkNotNullParameter(roomMessageService, "roomMessageService");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        Intrinsics.checkNotNullParameter(wrdsService, "wrdsService");
        this.a = lotteryContext;
        this.b = roomMessageService;
        this.c = roomDataService;
        this.d = wrdsService;
        this.e = "PreviewLotteryEncode";
        this.f = new CompositeDisposable();
        PropertyOwner<AbstractC1443570nYm<Lottery>> propertyOwner = new PropertyOwner<>(C1443580nYn.LIZ);
        this.g = propertyOwner;
        this.h = propertyOwner;
        PropertyOwner<Boolean> propertyOwner2 = new PropertyOwner<>(Boolean.FALSE);
        this.i = propertyOwner2;
        this.j = propertyOwner2;
        PropertyOwner<ParticipateStatus> propertyOwner3 = new PropertyOwner<>(ParticipateStatus.NOTPARTICIPATED);
        this.k = propertyOwner3;
        this.l = propertyOwner3;
        PropertyOwner<C21072017Rj> propertyOwner4 = new PropertyOwner<>(new C21072017Rj(0));
        this.f6051m = propertyOwner4;
        this.n = propertyOwner4;
        BehaviorSubject<C776930USy> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        this.o = behaviorSubjectCreate;
        PublishSubject<ParticipateStatus> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.p = publishSubjectCreate;
    }

    public final void LJIIIIZZ(C1485820oev lotteryState, Lottery lottery, int i, C776930USy c776930USy, C21078917Ua logCtx) {
        C21072517Ro c21072517RoLIZ;
        Long lValueOf;
        C21072517Ro c21072517RoLIZ2;
        Intrinsics.checkNotNullParameter(lotteryState, "lotteryState");
        Intrinsics.checkNotNullParameter(lottery, "lottery");
        Intrinsics.checkNotNullParameter(logCtx, "logCtx");
        if ((lotteryState instanceof C1485820oev) && (c21072517RoLIZ = C21071617Rf.LIZ(lotteryState)) != null) {
            LotteryTraceMonitor.EventName eventName = LotteryTraceMonitor.EventName.lottery_draw_compensate_request;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("lotteryid = ");
            LotteryState state = lottery.getState();
            if (state != null && (c21072517RoLIZ2 = C21071617Rf.LIZ(state)) != null) {
                lValueOf = Long.valueOf(c21072517RoLIZ2.LIZ);
            } else {
                lValueOf = null;
            }
            sb.append(lValueOf);
            LotteryTraceMonitor.LIZ(eventName, StringBuilderCache.release(sb));
            final long j = c21072517RoLIZ.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("checkCandidadteState lotterId=");
            sb2.append(j);
            final C21078917Ua c21078917Ua = new C21078917Ua("ttlive_lottery", StringBuilderCache.release(sb2));
            c21078917Ua.LIZ("begin");
            C17HY c17hy = C17HY.LIZ;
            C1643180skj c1643180skj = new C1643180skj();
            c17hy.getClass();
            c1643180skj.LIZ(C21045617Hf.a);
            c1643180skj.LIZIZ("lottery_id", String.valueOf(j));
            Observable map = ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/lottery/melon/get_candidate_state/", TypesJVMKt.getJavaType(Reflection.typeOf(C21080817Ut.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ).map(new AFunctionS475S0100000_43((Function1) AFLambdaS402S0000000_43.get$arr$(36), 27));
            Intrinsics.checkNotNullExpressionValue(map, "map(...)");
            Single singleDoOnEvent = RxUtilKt.LJ(RxCompatKt.LIZJ(map, new C21080117Um(i, 1000L, new C19872512iO() { // from class: X.17Uk
                @Override // X.C19872512iO
                public final boolean LIZ(int i2, Throwable th) {
                    if (th == null) {
                        return true;
                    }
                    if (C21236917wy.LIZ(th) != 10001 && C21236917wy.LIZ(th) != 10002 && !Intrinsics.areEqual(C284160AyB.LIZ(th), "unknown")) {
                        return true;
                    }
                    return super.LIZ(i2, th);
                }
            }))).singleOrError().doOnEvent(new C21080517Uq(new Function2<C21079717Ui, Throwable, Unit>() { // from class: com.bytedance.android.live.profit.lottery.LotteryApiDataSource$checkCandidateState$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(C21079717Ui c21079717Ui, Throwable th) {
                    Throwable th2 = th;
                    if (c21079717Ui != null) {
                        C21078917Ua c21078917Ua2 = c21078917Ua;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("lotteryId=");
                        sb3.append(j);
                        c21078917Ua2.LIZ(StringBuilderCache.release(sb3));
                    } else {
                        C21078917Ua c21078917Ua3 = c21078917Ua;
                        Intrinsics.checkNotNull(th2);
                        c21078917Ua3.LIZJ(th2);
                    }
                    return Unit.INSTANCE;
                }
            }));
            Intrinsics.checkNotNullExpressionValue(singleDoOnEvent, "doOnEvent(...)");
            RxUtilKt.LIZIZ(singleDoOnEvent.filter(new C21080417Up(new ALambdaS927S0100000_43(this, 182))).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS32S0600000_43(lottery, this, c21072517RoLIZ, logCtx, lotteryState, c776930USy, 0), 120), new AConsumerS130S0100000_43((Function1) new ALambdaS119S0400000_43(lotteryState, lottery, logCtx, this, 5), 120)), this.f);
        }
        LotteryTraceMonitor.EventName eventName2 = LotteryTraceMonitor.EventName.lottery_update_curcandidatestate;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("lotteryState = ");
        sb3.append(lotteryState);
        LotteryTraceMonitor.LIZ(eventName2, StringBuilderCache.release(sb3));
    }

    public final void LIZLLL(Lottery lottery, String str, String str2, String str3, String str4, ParticipateStatus participateStatus) {
        long j;
        C21072517Ro c21072517RoLIZ;
        LotteryState state;
        C21072517Ro c21072517RoLIZ2;
        boolean zLJFF = LJFF();
        long j2 = 0;
        if (lottery != null && (state = lottery.getState()) != null && (c21072517RoLIZ2 = C21071617Rf.LIZ(state)) != null) {
            j = c21072517RoLIZ2.LIZ;
        } else {
            j = 0;
            if (lottery != null) {
            }
            lottery.LIZIZ(new C17UP(new C17UZ(j, j2, str, str2, str3, zLJFF, str4, participateStatus)));
        }
        LotteryState state2 = lottery.getState();
        if (state2 != null && (c21072517RoLIZ = C21071617Rf.LIZ(state2)) != null) {
            j2 = c21072517RoLIZ.LIZLLL;
        }
        lottery.LIZIZ(new C17UP(new C17UZ(j, j2, str, str2, str3, zLJFF, str4, participateStatus)));
    }
}
