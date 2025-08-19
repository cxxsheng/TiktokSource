package com.bytedance.android.live.messagewindow.framework.ability;

import X.AbstractC1625090sHY;
import X.AbstractC1625210sHk;
import X.AbstractC1625410sI4;
import X.C04YF;
import X.C07YC;
import X.C07YS;
import X.C07YY;
import X.C0ZSH;
import X.C1616760s47;
import X.C1623620sFB;
import X.C1623920sFf;
import X.C1623960sFj;
import X.C1624220sG9;
import X.C1624330sGK;
import X.C1625200sHj;
import X.C1625300sHt;
import X.C1625310sHu;
import X.C1625320sHv;
import X.C1625330sHw;
import X.C1625340sHx;
import X.C303320Bnz;
import X.InterfaceC1162204Zt;
import X.InterfaceC1591810rPs;
import X.InterfaceC1623880sFb;
import X.InterfaceC1623900sFd;
import X.InterfaceC1623990sFm;
import X.InterfaceC1624080sFv;
import X.InterfaceC1625070sHW;
import X.InterfaceC1625120sHb;
import X.InterfaceC1625280sHr;
import X.InterfaceC1625290sHs;
import X.InterfaceC1625560sIJ;
import X.InterfaceC1625680sIV;
import Y.AConsumerS119S0100000_32;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.messagewindow.framework.ability.CardAbilityImpl;
import com.bytedance.android.live.room.api.messagewindow.anim.CardAnimState;
import com.bytedance.android.live.room.api.messagewindow.anim.CardAnimType;
import com.bytedance.android.live.room.api.messagewindow.constraint.CardConstraint;
import com.bytedance.android.live.room.api.messagewindow.lifecycle.ICardLifecycle$State;
import com.bytedance.android.live.room.api.messagewindow.service.IMiddlewareMsgWindowService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdkapi.model.DSConfig;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.AFLambdaS445S0000000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes27.dex */
public final class CardAbilityImpl implements InterfaceC1625120sHb {
    public final AbstractC1625090sHY a;
    public InterfaceC1591810rPs b;
    public DataCenter c;
    public final List<InterfaceC1625680sIV> d;
    public InterfaceC1624080sFv e;
    public InterfaceC1625560sIJ<InterfaceC1625070sHW> f;
    public Disposable g;
    public final CompositeDisposable h;
    public final PropertyOwner<ICardLifecycle$State> i;
    public final Observable<ICardLifecycle$State> j;
    public final PublishSubject<AbstractC1625410sI4> k;
    public final PublishSubject l;

    /* renamed from: m, reason: collision with root package name */
    public final PublishSubject<CardAnimState> f6010m;
    public final PublishSubject n;
    public final PublishSubject<AbstractC1625210sHk> o;
    public final PublishSubject p;
    public final InterfaceC1623900sFd q;

    @Override // X.InterfaceC1625110sHa
    public final InterfaceC1624080sFv LIZ() {
        return this.e;
    }

    @Override // X.InterfaceC1625150sHe
    public final Observable<CardAnimState> LIZIZ() {
        return this.n;
    }

    @Override // X.InterfaceC1625140sHd
    public final Observable<ICardLifecycle$State> LJIIJ() {
        return this.j;
    }

    @Override // X.InterfaceC1625160sHf
    public final Observable<AbstractC1625410sI4> LJIIJJI() {
        return this.l;
    }

    @Override // X.InterfaceC1625110sHa
    public final InterfaceC1625560sIJ<InterfaceC1625070sHW> LJIILLIIL() {
        return this.f;
    }

    @Override // X.InterfaceC1625170sHg
    public final Observable<AbstractC1625210sHk> LJIJ() {
        return this.p;
    }

    @Override // X.InterfaceC1625110sHa
    public final Collection<InterfaceC1625680sIV> LJIJJ() {
        return this.d;
    }

    @Override // X.InterfaceC1625110sHa
    public final DataCenter getDataCenter() {
        return this.c;
    }

    @Override // X.InterfaceC1625110sHa
    public final InterfaceC1591810rPs getRoomContext() {
        return this.b;
    }

    @Override // X.InterfaceC1625140sHd
    public final ICardLifecycle$State LJ() {
        return this.i.c;
    }

    public final InterfaceC1625280sHr LIZJ() {
        IMiddlewareMsgWindowService iMiddlewareMsgWindowService = (IMiddlewareMsgWindowService) ServiceManager.getService(IMiddlewareMsgWindowService.class);
        if (iMiddlewareMsgWindowService != null) {
            return iMiddlewareMsgWindowService.middlewareCardCtx(this.a.getDataCenter());
        }
        return null;
    }

    @Override // X.InterfaceC1625110sHa
    public final boolean LJI() {
        InterfaceC1623880sFb<AbstractC1625090sHY, C1623620sFB> interfaceC1623880sFbNi;
        InterfaceC1625280sHr interfaceC1625280sHrLIZJ = LIZJ();
        if (interfaceC1625280sHrLIZJ != null && (interfaceC1623880sFbNi = interfaceC1625280sHrLIZJ.Ni(this.a.getPosition())) != null) {
            return interfaceC1623880sFbNi.LLJILLL(this.a);
        }
        return false;
    }

    public final C1616760s47<C0ZSH> LJII() {
        C1616760s47<C0ZSH> c1616760s47;
        C1623920sFf c1623920sFfGW0;
        InterfaceC1625280sHr interfaceC1625280sHrLIZJ = LIZJ();
        if (interfaceC1625280sHrLIZJ != null && (c1623920sFfGW0 = interfaceC1625280sHrLIZJ.GW0()) != null) {
            c1616760s47 = c1623920sFfGW0.LIZ;
        } else {
            c1616760s47 = null;
        }
        if (!(c1616760s47 instanceof C1616760s47)) {
            return null;
        }
        return c1616760s47;
    }

    @Override // X.InterfaceC1625110sHa
    public final void dismiss() {
        InterfaceC1623990sFm interfaceC1623990sFmLJJIJIIJI;
        InterfaceC1625280sHr interfaceC1625280sHrLIZJ = LIZJ();
        if (interfaceC1625280sHrLIZJ != null && (interfaceC1623990sFmLJJIJIIJI = interfaceC1625280sHrLIZJ.LJJIJIIJI()) != null) {
            interfaceC1623990sFmLJJIJIIJI.uJ0(this.a);
        }
    }

    @Override // X.InterfaceC1625110sHa
    public final void hide() {
        InterfaceC1623990sFm interfaceC1623990sFmLJJIJIIJI;
        InterfaceC1625280sHr interfaceC1625280sHrLIZJ = LIZJ();
        if (interfaceC1625280sHrLIZJ != null && (interfaceC1623990sFmLJJIJIIJI = interfaceC1625280sHrLIZJ.LJJIJIIJI()) != null) {
            interfaceC1623990sFmLJJIJIIJI.VN(this.a);
        }
    }

    @Override // X.InterfaceC1625110sHa
    public final void show() throws JSONException {
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1623990sFm interfaceC1623990sFmLJJIJIIJI;
        InterfaceC1625280sHr interfaceC1625280sHrLIZJ = LIZJ();
        if (interfaceC1625280sHrLIZJ != null && (interfaceC1623990sFmLJJIJIIJI = interfaceC1625280sHrLIZJ.LJJIJIIJI()) != null) {
            interfaceC1623990sFmLJJIJIIJI.kg1(this.a);
            return;
        }
        String strLJI = C07YC.LJI(1024);
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService != null) {
            roomDataContext = iRoomContextService.getRoomDataContext(this.c, 0L);
        } else {
            roomDataContext = null;
        }
        String strLJFF = C07YC.LJFF(roomDataContext, null);
        InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
        if (interfaceC1623900sFdLIZ != null) {
            C1624220sG9 c1624220sG9 = new C1624220sG9("livesdk_msg_card_show_fail");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("stackMsg", strLJI);
            jSONObject.put("container_loadMsg", strLJFF);
            c1624220sG9.LIZJ(TuplesKt.to("card_id", this.a.b), TuplesKt.to(MiPushCommandMessage.KEY_REASON, "CardContextNull"), TuplesKt.to("extra_msg", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)));
            interfaceC1623900sFdLIZ.LJ(c1624220sG9.LIZ());
        }
        C1625310sHu c1625310sHu = new C1625310sHu();
        c1625310sHu.LIZIZ = "the cardContext is null when invoke card.show()";
        LJIIZILJ(c1625310sHu);
        C07YY c07yyLIZIZ = C1623960sFj.LIZIZ("card_context_get_null");
        c07yyLIZIZ.LIZJ = 1000L;
        c07yyLIZIZ.LIZIZ(strLJI);
        c07yyLIZIZ.LIZJ(strLJFF, "container_load_msg");
        InterfaceC1623900sFd interfaceC1623900sFdLIZ2 = C1623960sFj.LIZ();
        if (interfaceC1623900sFdLIZ2 == null) {
            return;
        }
        interfaceC1623900sFdLIZ2.LIZIZ(new C07YS(c07yyLIZIZ));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1625110sHa
    public final void LJIIIIZZ(InterfaceC1625560sIJ<? extends InterfaceC1625070sHW> fight) {
        Intrinsics.checkNotNullParameter(fight, "fight");
        this.f = fight;
    }

    @Override // X.InterfaceC1625110sHa
    public final void LJIILL(InterfaceC1624080sFv anim) {
        Intrinsics.checkNotNullParameter(anim, "anim");
        this.e = anim;
    }

    @Override // X.InterfaceC1625110sHa
    public final void LJIILJJIL(InterfaceC1625680sIV interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        if (!((ArrayList) this.d).contains(interceptor)) {
            ((ArrayList) this.d).add(interceptor);
        }
    }

    @Override // X.InterfaceC1625150sHe
    public final void LIZLLL(CardAnimType animType) {
        C1623920sFf c1623920sFfGW0;
        Intrinsics.checkNotNullParameter(animType, "animType");
        CardAnimState cardAnimState = new CardAnimState(CardAnimState.State.END, animType);
        this.f6010m.onNext(cardAnimState);
        InterfaceC1625280sHr interfaceC1625280sHrLIZJ = LIZJ();
        C1616760s47<C1625320sHv> c1616760s47 = null;
        if (interfaceC1625280sHrLIZJ != null && (c1623920sFfGW0 = interfaceC1625280sHrLIZJ.GW0()) != null) {
            c1616760s47 = c1623920sFfGW0.LIZLLL;
        }
        if ((c1616760s47 instanceof C1616760s47) && c1616760s47 != null) {
            c1616760s47.LIZIZ(C1625300sHt.LIZ(this.a, cardAnimState));
        }
    }

    @Override // X.InterfaceC1625120sHb
    public final void LJIIIZ(CardConstraint newConstraint) {
        InterfaceC1625290sHs<AbstractC1625090sHY> interfaceC1625290sHsP81;
        Intrinsics.checkNotNullParameter(newConstraint, "newConstraint");
        InterfaceC1625280sHr interfaceC1625280sHrLIZJ = LIZJ();
        if (interfaceC1625280sHrLIZJ != null && (interfaceC1625290sHsP81 = interfaceC1625280sHrLIZJ.p81(this.a.getPosition())) != null) {
            interfaceC1625290sHsP81.k6(this.a, newConstraint, AFLambdaS330S0000000_32.get$arr$(8));
        }
    }

    @Override // X.InterfaceC1625150sHe
    public final void LJIIL(CardAnimType animType) {
        C1623920sFf c1623920sFfGW0;
        Intrinsics.checkNotNullParameter(animType, "animType");
        CardAnimState cardAnimState = new CardAnimState(CardAnimState.State.START, animType);
        this.f6010m.onNext(cardAnimState);
        InterfaceC1625280sHr interfaceC1625280sHrLIZJ = LIZJ();
        C1616760s47<C1625320sHv> c1616760s47 = null;
        if (interfaceC1625280sHrLIZJ != null && (c1623920sFfGW0 = interfaceC1625280sHrLIZJ.GW0()) != null) {
            c1616760s47 = c1623920sFfGW0.LIZLLL;
        }
        if ((c1616760s47 instanceof C1616760s47) && c1616760s47 != null) {
            c1616760s47.LIZIZ(C1625300sHt.LIZ(this.a, cardAnimState));
        }
    }

    @Override // X.InterfaceC1625160sHf
    /* renamed from: LJIJI, reason: merged with bridge method [inline-methods] */
    public final void LJIIZILJ(AbstractC1625410sI4 reason) {
        C1623920sFf c1623920sFfGW0;
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.k.onNext(reason);
        InterfaceC1625280sHr interfaceC1625280sHrLIZJ = LIZJ();
        C1616760s47<C1625340sHx> c1616760s47 = null;
        if (interfaceC1625280sHrLIZJ != null && (c1623920sFfGW0 = interfaceC1625280sHrLIZJ.GW0()) != null) {
            c1616760s47 = c1623920sFfGW0.LIZJ;
        }
        if ((c1616760s47 instanceof C1616760s47) && c1616760s47 != null) {
            AbstractC1625090sHY card = this.a;
            Intrinsics.checkNotNullParameter(card, "card");
            c1616760s47.LIZIZ(new C1625340sHx());
        }
    }

    @Override // X.InterfaceC1625110sHa
    public final Disposable LJIJJLI(long j) {
        Disposable disposable = this.g;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposableSubscribe = Observable.timer(j, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 27), 27));
        this.g = disposableSubscribe;
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "also(...)");
        return disposableSubscribe;
    }

    public CardAbilityImpl(AbstractC1625090sHY card) {
        InterfaceC1591810rPs roomContext;
        DataCenter dataCenter;
        Intrinsics.checkNotNullParameter(card, "card");
        this.a = card;
        InterfaceC1625280sHr interfaceC1625280sHrLIZJ = LIZJ();
        if (interfaceC1625280sHrLIZJ != null) {
            roomContext = interfaceC1625280sHrLIZJ.getRoomContext();
        } else {
            roomContext = null;
        }
        this.b = roomContext;
        InterfaceC1625280sHr interfaceC1625280sHrLIZJ2 = LIZJ();
        if (interfaceC1625280sHrLIZJ2 != null) {
            dataCenter = interfaceC1625280sHrLIZJ2.getDataCenter();
        } else {
            dataCenter = null;
        }
        this.c = dataCenter;
        this.d = new ArrayList();
        this.h = new CompositeDisposable();
        PropertyOwner<ICardLifecycle$State> propertyOwner = new PropertyOwner<>(ICardLifecycle$State.Initialized, AFLambdaS445S0000000_32.get$arr$(3));
        propertyOwner.doOnSubscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 26), 27));
        this.i = propertyOwner;
        Observable<ICardLifecycle$State> observableObserveOn = Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) ? propertyOwner : propertyOwner.observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "let(...)");
        this.j = observableObserveOn;
        PublishSubject<AbstractC1625410sI4> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.k = publishSubjectCreate;
        this.l = publishSubjectCreate;
        PublishSubject<CardAnimState> publishSubjectCreate2 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate2, "create(...)");
        this.f6010m = publishSubjectCreate2;
        this.n = publishSubjectCreate2;
        PublishSubject<AbstractC1625210sHk> publishSubjectCreate3 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate3, "create(...)");
        this.o = publishSubjectCreate3;
        this.p = publishSubjectCreate3;
        InterfaceC1625280sHr interfaceC1625280sHrLIZJ3 = LIZJ();
        this.q = interfaceC1625280sHrLIZJ3 != null ? interfaceC1625280sHrLIZJ3.monitor() : null;
    }

    @Override // X.InterfaceC1625140sHd
    public final void LJFF(Object obj) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtOn1;
        DSConfig dSConfig;
        long duration;
        C1623920sFf c1623920sFfGW0;
        ICardLifecycle$State state = (ICardLifecycle$State) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        switch (C1624330sGK.LIZ[state.ordinal()]) {
            case 1:
                break;
            case 2:
                C1616760s47<C0ZSH> c1616760s47LJII = LJII();
                if (c1616760s47LJII != null) {
                    AbstractC1625090sHY card = this.a;
                    Intrinsics.checkNotNullParameter(card, "card");
                    c1616760s47LJII.LIZIZ(new C0ZSH(card, ICardLifecycle$State.Destroyed));
                }
                this.a.LJJIIZ();
                Disposable disposable = this.g;
                if (disposable != null) {
                    disposable.dispose();
                    break;
                }
                break;
            case 3:
                this.a.LJJIIJZLJL();
                C1616760s47<C0ZSH> c1616760s47LJII2 = LJII();
                if (c1616760s47LJII2 != null) {
                    AbstractC1625090sHY card2 = this.a;
                    Intrinsics.checkNotNullParameter(card2, "card");
                    c1616760s47LJII2.LIZIZ(new C0ZSH(card2, ICardLifecycle$State.Created));
                    break;
                }
                break;
            case 4:
                C1616760s47<C0ZSH> c1616760s47LJII3 = LJII();
                if (c1616760s47LJII3 != null) {
                    AbstractC1625090sHY card3 = this.a;
                    Intrinsics.checkNotNullParameter(card3, "card");
                    c1616760s47LJII3.LIZIZ(new C0ZSH(card3, ICardLifecycle$State.Stored));
                    break;
                }
                break;
            case 5:
                this.a.LJJIJIIJI();
                C1616760s47<C0ZSH> c1616760s47LJII4 = LJII();
                if (c1616760s47LJII4 != null) {
                    AbstractC1625090sHY card4 = this.a;
                    Intrinsics.checkNotNullParameter(card4, "card");
                    c1616760s47LJII4.LIZIZ(new C0ZSH(card4, ICardLifecycle$State.Started));
                    break;
                }
                break;
            case 6:
                C07YY c07yyLIZIZ = C1623960sFj.LIZIZ("card_ability_lifecycle_show");
                InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
                if (interfaceC1623900sFdLIZ != null) {
                    interfaceC1623900sFdLIZ.LIZIZ(new C07YS(c07yyLIZIZ));
                }
                Single.create(new SingleOnSubscribe() { // from class: X.0sGI
                    @Override // io.reactivex.SingleOnSubscribe
                    public final void subscribe(SingleEmitter<Unit> it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        CardAbilityImpl cardAbilityImpl = this.LIZ;
                        InterfaceC1623900sFd interfaceC1623900sFd = cardAbilityImpl.q;
                        if (interfaceC1623900sFd != null) {
                            C1624220sG9 c1624220sG9 = new C1624220sG9("livesdk_msg_card_show_success");
                            c1624220sG9.LIZIZ(cardAbilityImpl.a.b, "card_id");
                            interfaceC1623900sFd.LJ(c1624220sG9.LIZ());
                        }
                    }
                }).subscribeOn(Schedulers.io()).subscribe();
                C04YF c04yf = MiddlewareRoomContext.y8;
                DataCenter dataCenter = this.c;
                c04yf.getClass();
                MiddlewareRoomContext middlewareRoomContextLIZ = C04YF.LIZ(0L, dataCenter);
                if (middlewareRoomContextLIZ != null && (interfaceC1162204ZtOn1 = middlewareRoomContextLIZ.On1()) != null && interfaceC1162204ZtOn1.getValue().booleanValue() && (dSConfig = C303320Bnz.LIZ) != null && dSConfig.getRightCardOPt()) {
                    if (dSConfig != null) {
                        duration = dSConfig.getDuration();
                    } else {
                        duration = PageSessionHandleDelay.DEFAULT;
                    }
                    Observable.timer(duration + 1000, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 28), 27));
                } else {
                    this.a.LJJIJ();
                }
                C1616760s47<C0ZSH> c1616760s47LJII5 = LJII();
                if (c1616760s47LJII5 != null) {
                    AbstractC1625090sHY card5 = this.a;
                    Intrinsics.checkNotNullParameter(card5, "card");
                    c1616760s47LJII5.LIZIZ(new C0ZSH(card5, ICardLifecycle$State.Showed));
                    break;
                }
                break;
            case 7:
                AbstractC1625210sHk abstractC1625210sHk = this.a.l;
                if (abstractC1625210sHk != null) {
                    this.o.onNext(abstractC1625210sHk);
                    InterfaceC1625280sHr interfaceC1625280sHrLIZJ = LIZJ();
                    C1616760s47<C1625330sHw> c1616760s47 = null;
                    if (interfaceC1625280sHrLIZJ != null && (c1623920sFfGW0 = interfaceC1625280sHrLIZJ.GW0()) != null) {
                        c1616760s47 = c1623920sFfGW0.LJ;
                    }
                    if ((c1616760s47 instanceof C1616760s47) && c1616760s47 != null) {
                        Intrinsics.checkNotNullParameter(this.a, "card");
                        c1616760s47.LIZIZ(new C1625330sHw());
                    }
                }
                this.a.l = new C1625200sHj();
                C07YY c07yyLIZIZ2 = C1623960sFj.LIZIZ("card_ability_lifecycle_hide");
                InterfaceC1623900sFd interfaceC1623900sFdLIZ2 = C1623960sFj.LIZ();
                if (interfaceC1623900sFdLIZ2 != null) {
                    interfaceC1623900sFdLIZ2.LIZIZ(new C07YS(c07yyLIZIZ2));
                }
                this.a.LJJIIZI();
                C1616760s47<C0ZSH> c1616760s47LJII6 = LJII();
                if (c1616760s47LJII6 != null) {
                    AbstractC1625090sHY card6 = this.a;
                    Intrinsics.checkNotNullParameter(card6, "card");
                    c1616760s47LJII6.LIZIZ(new C0ZSH(card6, ICardLifecycle$State.Hidden));
                    break;
                }
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        this.i.LIZJ(state);
    }

    @Override // X.InterfaceC1625120sHb
    public final void LJIILIIL(InterfaceC1591810rPs interfaceC1591810rPs, DataCenter dataCenter) {
        if (interfaceC1591810rPs != null) {
            this.b = interfaceC1591810rPs;
        }
        if (dataCenter != null) {
            this.c = dataCenter;
        }
    }
}
