package com.bytedance.android.live.profit.redpacket;

import X.C07VH;
import X.C1486800ogV;
import X.C15OF;
import X.C1641610siC;
import X.C17AI;
import X.C17MI;
import X.C17NE;
import X.C17ST;
import X.C17SY;
import X.C17T3;
import X.C17T4;
import X.C20878916gK;
import X.C21074217Sf;
import X.C21074317Sg;
import X.C21075117So;
import X.C21075517Ss;
import X.C21075617St;
import X.C21075717Su;
import X.C21102417bH;
import X.C21142717hm;
import X.InterfaceC1630620sQT;
import X.InterfaceC1642330sjM;
import Y.AActionS418S0200000_43;
import Y.AActionS602S0100000_43;
import Y.AConsumerS130S0100000_43;
import Y.AFunctionS475S0100000_43;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.net.Uri;
import android.util.Property;
import android.view.animation.LinearInterpolator;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.utils.rxutils.ConnectableObservableCompat;
import com.bytedance.android.live.core.utils.rxutils.RxCompatKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.profit.redpacket.rush.RedPacketLynxDialog;
import com.bytedance.android.livesdk.chatroom.model.ILuckyBoxReceiveResult;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import io.reactivex.Completable;
import io.reactivex.CompletableEmitter;
import io.reactivex.CompletableOnSubscribe;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.AFLambdaS402S0000000_43;
import kotlin.jvm.internal.ALambdaS266S0300000_43;
import kotlin.jvm.internal.ALambdaS516S0200000_43;
import kotlin.jvm.internal.ALambdaS70S1300000_43;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public final class RedPacketHybridService implements C07VH {
    public static final String f = (String) C17ST.LIZIZ.getValue(null, C17ST.LIZ[0]);
    public final InterfaceC1642330sjM a;
    public final RedPacketViewModel b;
    public final RedPacketRepository c;
    public final List<String> d;
    public final Lazy e;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
        ((ArrayList) this.d).clear();
    }

    public final RedPacketLynxDialog LIZIZ() {
        return (RedPacketLynxDialog) this.e.getValue();
    }

    public RedPacketHybridService(InterfaceC1642330sjM roomDataService, RedPacketViewModel redPacketViewModel, RedPacketRepository redPacketRepository) {
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        Intrinsics.checkNotNullParameter(redPacketViewModel, "redPacketViewModel");
        Intrinsics.checkNotNullParameter(redPacketRepository, "redPacketRepository");
        this.a = roomDataService;
        this.b = redPacketViewModel;
        this.c = redPacketRepository;
        this.d = new ArrayList();
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(369));
    }

    public final C21074317Sg LIZ(Uri uri, RedPacket redPacket, Context context, Function0 function0) throws Throwable {
        C17SY info;
        C17SY info2;
        C17SY info3;
        String str;
        C17SY info4;
        Disposable disposableSubscribe;
        final C17SY info5;
        RedPacketState state;
        Observable<C21074217Sf> observable;
        Observable<R> map;
        Observable observableStartWith;
        ConnectableObservableCompat connectableObservableCompatLIZIZ;
        RedPacketState state2;
        RedPacketState state3;
        C21142717hm c21142717hm = null;
        Object next = null;
        if (redPacket != null && (state3 = redPacket.getState()) != null) {
            info = state3.getInfo();
        } else {
            info = null;
        }
        String string = new C1641610siC(uri).LIZLLL("fallback_url").toString();
        C21074317Sg c21074317Sg = new C21074317Sg();
        C21142717hm c21142717hmBD = ((C17AI) C1486800ogV.LIZ(C17AI.class)).bD(context, uri, new ALambdaS70S1300000_43(info, (C17SY) string, (String) function0, (Function0<Boolean>) c21074317Sg, (C21074317Sg) 0));
        if (c21142717hmBD != null) {
            CompositeDisposable compositeDisposable = c21074317Sg.LIZJ;
            if (redPacket != null && (state2 = redPacket.getState()) != null) {
                info2 = state2.getInfo();
            } else {
                info2 = null;
            }
            if (C17ST.LIZ() == 0) {
                if (redPacket != null && (observable = redPacket.LIZIZ) != null && (map = observable.map(new AFunctionS475S0100000_43((Function1) AFLambdaS402S0000000_43.get$arr$(58), 29))) != 0 && (observableStartWith = map.startWith((Observable<R>) redPacket.getState())) != null && (connectableObservableCompatLIZIZ = RxCompatKt.LIZIZ(observableStartWith)) != null) {
                    Disposable disposableSubscribe2 = connectableObservableCompatLIZIZ.subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS516S0200000_43(info2, c21142717hmBD, 35), 129));
                    if (disposableSubscribe2 != null) {
                        RxUtilKt.LIZIZ(disposableSubscribe2, compositeDisposable);
                    }
                    connectableObservableCompatLIZIZ.connect();
                }
            } else {
                Disposable disposableSubscribe3 = this.c.p.subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(c21142717hmBD, CameraPositionSearchWaitTime.DEFAULT), 129));
                if (disposableSubscribe3 != null) {
                    RxUtilKt.LIZIZ(disposableSubscribe3, compositeDisposable);
                }
                Disposable disposableSubscribe4 = this.c.r.subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS516S0200000_43(this, c21142717hmBD, 36), 129));
                if (disposableSubscribe4 != null) {
                    RxUtilKt.LIZIZ(disposableSubscribe4, compositeDisposable);
                }
                Disposable disposableSubscribe5 = this.c.v.subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS516S0200000_43(this, c21142717hmBD, 37), 129));
                if (disposableSubscribe5 != null) {
                    RxUtilKt.LIZIZ(disposableSubscribe5, compositeDisposable);
                }
            }
            JSONObject jSONObject = new JSONObject();
            if (redPacket != null && (state = redPacket.getState()) != null) {
                info3 = state.getInfo();
            } else {
                info3 = null;
            }
            jSONObject.put("eventName", "RedEnvelopeCountDownUpdate");
            if (info3 != null) {
                str = info3.LIZ;
            } else {
                str = null;
            }
            jSONObject.put("box_id", String.valueOf(str));
            Ref.LongRef longRef = new Ref.LongRef();
            if (redPacket != null) {
                RedPacketState state4 = redPacket.getState();
                if (state4 != null && (info5 = state4.getInfo()) != null) {
                    Completable completableCreate = Completable.create(new CompletableOnSubscribe() { // from class: com.bytedance.android.live.profit.redpacket.RedPacketUtilsKt$createSpecialRedPacketTimer$1
                        @Override // io.reactivex.CompletableOnSubscribe
                        public final void subscribe(CompletableEmitter emitter) throws Throwable {
                            RedPacketCountDownBehavior redPacketCountDownBehavior;
                            Intrinsics.checkNotNullParameter(emitter, "emitter");
                            int iIntValue = ((Number) C17ST.LJI.getValue(null, C17ST.LIZ[5])).intValue();
                            if (iIntValue != 0) {
                                if (iIntValue != 1) {
                                    if (iIntValue != 2) {
                                        redPacketCountDownBehavior = RedPacketCountDownBehavior.AnimatorAsSpecialTimer;
                                    } else {
                                        redPacketCountDownBehavior = RedPacketCountDownBehavior.CountDownTimerAsSpecialTimer;
                                    }
                                } else {
                                    redPacketCountDownBehavior = RedPacketCountDownBehavior.NoSpecialTimer;
                                }
                            } else {
                                redPacketCountDownBehavior = RedPacketCountDownBehavior.AnimatorAsSpecialTimer;
                            }
                            if (redPacketCountDownBehavior == RedPacketCountDownBehavior.NoSpecialTimer) {
                                C20878916gK.LIZ("ttlive_red_packet", "special timer is disabled");
                                return;
                            }
                            C17SY c17sy = info5;
                            long j = c17sy.LIZLLL.a;
                            long j2 = C21075617St.c;
                            long j3 = j / j2;
                            if (j3 <= 0) {
                                C20878916gK.LIZ("ttlive_red_packet", "special timer wait duration is zero");
                                return;
                            }
                            long j4 = c17sy.LJ.LIZJ(C21075717Su.LIZIZ()).a;
                            long j5 = RedPacketUtilsKt.LIZ(info5).a / j2;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("special timer mode=");
                            sb.append(redPacketCountDownBehavior.getValue());
                            sb.append(" serverTime=");
                            sb.append(RedPacketUtilsKt.LJ());
                            sb.append(" waitSeconds=");
                            sb.append(j5);
                            sb.append(" remainingTime=");
                            sb.append(j4);
                            C20878916gK.LIZ("ttlive_red_packet", StringBuilderCache.release(sb));
                            long j6 = j5 * 1000;
                            if (Math.abs(j4 - j6) > PageSessionHandleDelay.DEFAULT) {
                                C20878916gK.LJIIIIZZ("ttlive_red_packet", "special timer may be inaccurate and is disabled");
                                return;
                            }
                            if (redPacketCountDownBehavior == RedPacketCountDownBehavior.AnimatorAsSpecialTimer) {
                                int i = (int) (((j3 - j5) * 100) / j3);
                                Property property = new Property<Unit, T>(Integer.TYPE, Integer.valueOf(i)) { // from class: X.17T2
                                    public T LIZ;

                                    @Override // android.util.Property
                                    public final Object get(Unit unit) {
                                        return this.LIZ;
                                    }

                                    /* JADX WARN: Multi-variable type inference failed */
                                    @Override // android.util.Property
                                    public final void set(Unit unit, Object obj) {
                                        this.LIZ = obj;
                                    }

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(TClass, "dummyProperty");
                                        Intrinsics.checkNotNullParameter(TClass, "TClass");
                                        this.LIZ = obj;
                                    }
                                };
                                final ObjectAnimator objectAnimator = new ObjectAnimator();
                                objectAnimator.setIntValues(i, 100);
                                objectAnimator.setProperty(property);
                                objectAnimator.setDuration(C21075517Ss.LIZ(j5).a);
                                objectAnimator.setInterpolator(new LinearInterpolator());
                                emitter.setCancellable(new InterfaceC1630620sQT() { // from class: X.17Sq
                                    @Override // X.InterfaceC1630620sQT
                                    public final void cancel() {
                                        objectAnimator.cancel();
                                    }
                                });
                                C15OF.LIZ(objectAnimator, new ALambdaS927S0100000_43(emitter, 227));
                                objectAnimator.start();
                                return;
                            }
                            if (redPacketCountDownBehavior != RedPacketCountDownBehavior.CountDownTimerAsSpecialTimer) {
                                return;
                            }
                            Disposable disposableSubscribe6 = RxUtilKt.LIZJ(j6, 1000L).ignoreElements().subscribe(new AActionS602S0100000_43(emitter, 9));
                            Intrinsics.checkNotNullExpressionValue(disposableSubscribe6, "subscribe(...)");
                            emitter.setDisposable(disposableSubscribe6);
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(completableCreate, "create(...)");
                    Disposable disposableSubscribe6 = completableCreate.subscribe(new AActionS418S0200000_43(jSONObject, c21142717hmBD, 8));
                    if (disposableSubscribe6 != null) {
                        RxUtilKt.LIZIZ(disposableSubscribe6, compositeDisposable);
                    }
                }
                RedPacketState state5 = redPacket.getState();
                if (state5 != null && (info4 = state5.getInfo()) != null) {
                    Observable<Long> observableLIZIZ = RedPacketUtilsKt.LIZIZ(info4);
                    Observable<C21074217Sf> observable2 = redPacket.LIZIZ;
                    final AFLambdaS402S0000000_43 aFLambdaS402S0000000_43 = AFLambdaS402S0000000_43.get$arr$(59);
                    Observable<Long> observableTakeUntil = observableLIZIZ.takeUntil(observable2.filter(new Predicate(aFLambdaS402S0000000_43) { // from class: X.17Sl
                        public final /* synthetic */ Function1 a;

                        {
                            Intrinsics.checkNotNullParameter(aFLambdaS402S0000000_43, "function");
                            this.a = aFLambdaS402S0000000_43;
                        }

                        @Override // io.reactivex.functions.Predicate
                        public final /* synthetic */ boolean test(Object obj) {
                            return ((Boolean) this.a.invoke(obj)).booleanValue();
                        }
                    }));
                    if (observableTakeUntil != null && (disposableSubscribe = observableTakeUntil.subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS266S0300000_43(longRef, jSONObject, c21142717hmBD, 14), 129))) != null) {
                        RxUtilKt.LIZIZ(disposableSubscribe, compositeDisposable);
                    }
                }
            }
            List list = (List) this.c.h.d;
            JSONObject jSONObject2 = new JSONObject();
            Ref.IntRef intRef = new Ref.IntRef();
            Iterator it = list.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    C21075617St c21075617St = ((RedPacket) next).getState().getInfo().LJFF;
                    do {
                        Object next2 = it.next();
                        C21075617St c21075617St2 = ((RedPacket) next2).getState().getInfo().LJFF;
                        if (c21075617St.compareTo(c21075617St2) < 0) {
                            next = next2;
                            c21075617St = c21075617St2;
                        }
                    } while (it.hasNext());
                }
            }
            RedPacket redPacket2 = (RedPacket) next;
            jSONObject2.put("eventName", "RedEnvelopeHeartBeat");
            if (redPacket2 != null) {
                RxUtilKt.LIZIZ(C21102417bH.LIZ(redPacket2.getState().getInfo().LJFF.LIZJ(RedPacketUtilsKt.LIZLLL()).LIZLLL(C21075517Ss.LIZ(5L)), C21075617St.h).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS266S0300000_43(jSONObject2, intRef, c21142717hmBD, 15), 129)), compositeDisposable);
            }
            Disposable disposableSubscribe7 = this.c.f6056t.subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS516S0200000_43(this, c21142717hmBD, 38), 129));
            if (disposableSubscribe7 != null) {
                RxUtilKt.LIZIZ(disposableSubscribe7, compositeDisposable);
            }
            c21142717hm = c21142717hmBD;
        }
        c21074317Sg.LIZ = c21142717hm;
        return c21074317Sg;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.ArrayList] */
    public final void LIZJ(C17MI c17mi, String str, List list, RedPacketDialogShowFrom redPacketDialogShowFrom, C21075117So c21075117So) {
        ?? Take;
        Object next;
        Object next2;
        C17T4 c17t4LJI;
        RedPacketState state;
        C17SY info;
        String strLIZIZ;
        String strLIZ;
        if (redPacketDialogShowFrom == RedPacketDialogShowFrom.REWARD) {
            String str2 = "";
            if (c21075117So == null || (strLIZIZ = c21075117So.LIZIZ()) == null) {
                strLIZIZ = "";
            }
            C17T3 c17t3 = new C17T3("", "", "", "", "", false);
            List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            if (c21075117So != null && (strLIZ = c21075117So.LIZ()) != null) {
                str2 = strLIZ;
            }
            C17T4 c17t4 = new C17T4(strLIZIZ, 0, 0, 0, c17t3, listEmptyList, "", 0L, "", "", "", "", "", "", "", null, "false", "true", str2, "");
            C17NE<?> c17neM8 = c17mi.m8();
            if (c17neM8 != null) {
                c17neM8.updateGlobalProps(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("redPackets", GsonProtectorUtils.toJson(GsonHelper.get(), CollectionsKt__CollectionsJVMKt.listOf(c17t4)))));
                return;
            }
            return;
        }
        List<RedPacket> list2 = (List) this.b.a.h.d;
        if (!(!list2.isEmpty())) {
            return;
        }
        if (redPacketDialogShowFrom == RedPacketDialogShowFrom.RECEIVE) {
            Take = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ILuckyBoxReceiveResult.LuckyBoxResult luckyBoxResult = (ILuckyBoxReceiveResult.LuckyBoxResult) it.next();
                Iterator it2 = list2.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next2 = it2.next();
                        if (Intrinsics.areEqual(((RedPacket) next2).getState().getInfo().LIZ, luckyBoxResult.getBoxIdStr())) {
                            break;
                        }
                    } else {
                        next2 = null;
                        break;
                    }
                }
                RedPacket redPacket = (RedPacket) next2;
                if (redPacket != null && (state = redPacket.getState()) != null && (info = state.getInfo()) != null) {
                    c17t4LJI = RedPacketUtilsKt.LJI(info, str, luckyBoxResult, redPacketDialogShowFrom);
                } else {
                    c17t4LJI = null;
                }
                Take.add(c17t4LJI);
            }
        } else {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            for (RedPacket redPacket2 : list2) {
                Iterator it3 = list.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        next = it3.next();
                        if (Intrinsics.areEqual(((ILuckyBoxReceiveResult.LuckyBoxResult) next).getBoxIdStr(), redPacket2.getState().getInfo().LIZ)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                arrayList.add(RedPacketUtilsKt.LJI(redPacket2.getState().getInfo(), str, (ILuckyBoxReceiveResult.LuckyBoxResult) next, redPacketDialogShowFrom));
            }
            Take = CollectionsKt___CollectionsKt.take(arrayList, 10);
        }
        C17NE<?> c17neM82 = c17mi.m8();
        if (c17neM82 == null) {
            return;
        }
        c17neM82.updateGlobalProps(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("redPackets", GsonProtectorUtils.toJson(GsonHelper.get(), CollectionsKt___CollectionsKt.filterNotNull(Take)))));
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(android.content.Context r21, com.bytedance.android.live.profit.redpacket.RedPacket r22, java.lang.Long r23, com.bytedance.android.livesdkapi.depend.model.live.IRoom r24, java.util.List r25, com.bytedance.android.live.profit.redpacket.RedPacketDialogShowFrom r26, X.C21075117So r27, kotlin.jvm.functions.Function0 r28) {
        /*
            Method dump skipped, instructions count: 324
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.profit.redpacket.RedPacketHybridService.LIZLLL(android.content.Context, com.bytedance.android.live.profit.redpacket.RedPacket, java.lang.Long, com.bytedance.android.livesdkapi.depend.model.live.IRoom, java.util.List, com.bytedance.android.live.profit.redpacket.RedPacketDialogShowFrom, X.17So, kotlin.jvm.functions.Function0):void");
    }
}
