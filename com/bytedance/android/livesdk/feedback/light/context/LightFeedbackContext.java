package com.bytedance.android.livesdk.feedback.light.context;

import X.AbstractC930220aCn;
import X.C0ZSK;
import X.C0ZW0;
import X.C0ZW2;
import X.C0ZX9;
import X.C1606420rnR;
import X.C1606450rnU;
import X.C1627510sLS;
import X.C951570alE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import X.InterfaceC1616790s4A;
import X.InterfaceC1702306eo;
import X.InterfaceC905110ZVy;
import Y.AActionS585S0100000_22;
import Y.AConsumerS109S0100000_22;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.base.model.feedback.ClientImpression;
import com.bytedance.android.live.base.model.feedback.Condition;
import com.bytedance.android.live.base.model.feedback.FeedbackCard;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.feedback.light.help.FeedbackIntervalHelper;
import com.bytedance.android.livesdk.feedback.service.FeedbackHideCode;
import com.bytedance.android.livesdk.feedback.utils.FeedbackMonitor;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.keva.Keva;
import com.bytedance.live.datacontext.ConstantKt;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes16.dex */
public abstract class LightFeedbackContext extends C1627510sLS implements C0ZW2 {
    public static final /* synthetic */ KProperty<Object>[] w;
    public final C951570alE b;
    public final InterfaceC1162704Zy<FeedItem> c;
    public final C951570alE d;
    public final Observable<Unit> e;
    public final C951570alE f;
    public final InterfaceC1162204Zt<? extends Boolean> g;
    public final C951570alE h;
    public final C951570alE i;
    public final C951570alE j;
    public final C951570alE k;
    public final C951570alE l;

    /* renamed from: m, reason: collision with root package name */
    public final Observable<Unit> f6445m;
    public final Observable<Unit> n;
    public final C951570alE o;
    public final InterfaceC1162204Zt<? extends Boolean> p;
    public boolean q;
    public final CompositeDisposable r;
    public final InterfaceC1702306eo<C0ZW0> s;

    /* renamed from: t, reason: collision with root package name */
    public FeedbackHideCode f6446t;
    public final C951570alE u;
    public final Lazy v;

    @Override // X.C0ZW2
    public final Observable<Unit> FE() {
        return this.e;
    }

    @Override // X.C0ZW2
    public final InterfaceC1162204Zt<? extends Boolean> GR0() {
        return this.p;
    }

    @Override // X.C0ZW2
    public final Observable<Unit> Ha0() {
        return this.f6445m;
    }

    @Override // X.C0ZW2
    public final FeedbackHideCode L11() {
        return this.f6446t;
    }

    @Override // X.C0ZW2
    public final InterfaceC1162204Zt<? extends Boolean> ND() {
        return this.g;
    }

    @Override // X.C0ZW2
    public final Observable<Unit> vx() {
        return this.n;
    }

    @Override // X.C0ZW2
    public final InterfaceC1162704Zy<FeedItem> wM0() {
        return this.c;
    }

    public final InterfaceC1162704Zy<InterfaceC905110ZVy> Zk1() {
        return (InterfaceC1162704Zy) this.u.LIZ(this, w[11]);
    }

    public final InterfaceC1162204Zt<Boolean> al1() {
        return (InterfaceC1162204Zt) this.o.LIZ(this, w[9]);
    }

    public final InterfaceC1616790s4A<Unit> bl1() {
        return (InterfaceC1616790s4A) this.d.LIZ(this, w[1]);
    }

    @Override // X.C0ZW2
    public final Observable<Integer> Mg0() {
        return ((InterfaceC1616790s4A) this.h.LIZ(this, w[3])).onEvent();
    }

    @Override // X.C0ZW2
    public final List<Pair<String, BaseStatefulMethod.Provider>> ay() {
        return CollectionsKt__CollectionsJVMKt.listOf(TuplesKt.to(((AbstractC930220aCn) this.v.getValue()).a, new BaseStatefulMethod.Provider() { // from class: X.0ZVz
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return (BaseStatefulMethod) this.a.v.getValue();
            }
        }));
    }

    @Override // X.C0ZW2
    public final void LA0() {
        FeedbackCard feedbackCard;
        FeedItem value = this.c.getValue();
        if (value != null) {
            C0ZW0 value2 = this.s.getValue();
            Room room = value.getRoom();
            if (room != null) {
                feedbackCard = room.mFeedbackCard;
            } else {
                feedbackCard = null;
            }
            value2.LIZ(feedbackCard, value.getRoom());
        }
    }

    @Override // X.C0ZW2
    public final void OA0() {
        InterfaceC905110ZVy value;
        cl1("showFeedbackCardWithAnim", TuplesKt.to("isShowing", al1().getValue()));
        if (!al1().getValue().booleanValue()) {
            InterfaceC1162704Zy<InterfaceC905110ZVy> interfaceC1162704ZyZk1 = Zk1();
            if (interfaceC1162704ZyZk1 != null && (value = interfaceC1162704ZyZk1.getValue()) != null) {
                value.show();
                return;
            }
            return;
        }
        ALogger.e("LightFeedbackManager", "the feedback is showing");
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(LightFeedbackContext.class, "_showRoomFeedbackEvent", "get_showRoomFeedbackEvent()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(LightFeedbackContext.class, "_onJsCloseEvent", "get_onJsCloseEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(LightFeedbackContext.class, "_onJsAutoCloseEvent", "get_onJsAutoCloseEvent()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(LightFeedbackContext.class, "_onJsCloseClickEvent", "get_onJsCloseClickEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(LightFeedbackContext.class, "_dismissFeedback", "get_dismissFeedback()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(LightFeedbackContext.class, "_onShowStartEvent", "get_onShowStartEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(LightFeedbackContext.class, "_onShowEndEvent", "get_onShowEndEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(LightFeedbackContext.class, "_onHideStartEvent", "get_onHideStartEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(LightFeedbackContext.class, "_onHideEndEvent", "get_onHideEndEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(LightFeedbackContext.class, "_isFeedbackCardShowing", "get_isFeedbackCardShowing()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(LightFeedbackContext.class, "_feedbackRepository", "get_feedbackRepository()Lcom/bytedance/live/datacontext/IConstantNonNull;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(LightFeedbackContext.class, "feedbackAnimService", "getFeedbackAnimService()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl12);
        w = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12};
    }

    public LightFeedbackContext() {
        C951570alE c951570alELIZIZ = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.b = c951570alELIZIZ;
        KProperty<?>[] kPropertyArr = w;
        this.c = (InterfaceC1162704Zy) c951570alELIZIZ.LIZ(this, kPropertyArr[0]);
        this.d = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.e = bl1().onEvent();
        Boolean bool = Boolean.FALSE;
        C951570alE c951570alELIZ = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.f = c951570alELIZ;
        this.g = (InterfaceC1162204Zt) c951570alELIZ.LIZ(this, kPropertyArr[2]);
        this.h = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        ((InterfaceC1616790s4A) C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329)).LIZ(this, kPropertyArr[4])).onEvent();
        C951570alE c951570alELIZ2 = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(119));
        this.i = c951570alELIZ2;
        C951570alE c951570alELIZ3 = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(118));
        this.j = c951570alELIZ3;
        C951570alE c951570alELIZ4 = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(117));
        this.k = c951570alELIZ4;
        C951570alE c951570alELIZ5 = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(116));
        this.l = c951570alELIZ5;
        this.f6445m = ((InterfaceC1616790s4A) c951570alELIZ2.LIZ(this, kPropertyArr[5])).onEvent();
        ((InterfaceC1616790s4A) c951570alELIZ3.LIZ(this, kPropertyArr[6])).onEvent();
        ((InterfaceC1616790s4A) c951570alELIZ4.LIZ(this, kPropertyArr[7])).onEvent();
        this.n = ((InterfaceC1616790s4A) c951570alELIZ5.LIZ(this, kPropertyArr[8])).onEvent();
        this.o = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.p = al1();
        this.q = true;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.r = compositeDisposable;
        this.s = (InterfaceC1702306eo) ConstantKt.LIZ(this, new C0ZX9(), AFLambdaS390S0000000_32.get$arr$(328)).LIZ(this, kPropertyArr[10]);
        this.u = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(120));
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 378));
        RxUtilKt.LIZIZ(Zk1().onValueChanged().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 215), 89)), compositeDisposable);
        RxUtilKt.LIZIZ(Yk1().subscribe(new AActionS585S0100000_22(this, 5)), compositeDisposable);
    }

    @Override // X.C0ZW2
    public final void s90(boolean z) {
        el1(al1(), Boolean.valueOf(z));
    }

    @Override // X.C0ZW2
    public final void UJ(FeedbackHideCode code) {
        InterfaceC905110ZVy value;
        Intrinsics.checkNotNullParameter(code, "code");
        cl1("dismissFeedbackWithAnim", TuplesKt.to("isShowing", al1().getValue()));
        if (al1().getValue().booleanValue()) {
            this.f6446t = code;
            InterfaceC1162704Zy<InterfaceC905110ZVy> interfaceC1162704ZyZk1 = Zk1();
            if (interfaceC1162704ZyZk1 != null && (value = interfaceC1162704ZyZk1.getValue()) != null) {
                value.hide();
                return;
            }
            return;
        }
        ALogger.e("LightFeedbackManager", "the feedback haven't shown");
    }

    @Override // X.C0ZW2
    public final void ru(FeedItem feedItem) {
        FeedbackCard feedbackCard;
        Condition condition;
        ClientImpression clientImpression;
        long jLongValue;
        long jLongValue2;
        Intrinsics.checkNotNullParameter(feedItem, "feedItem");
        cl1("showRoomFeedback", TuplesKt.to("isShowing", al1().getValue()));
        if (!al1().getValue().booleanValue()) {
            cl1("show feed", new Pair[0]);
            Keva keva = FeedbackIntervalHelper.LIZ;
            Room room = feedItem.getRoom();
            if (room != null && (feedbackCard = room.mFeedbackCard) != null && feedbackCard.shouldRecordIgnoreAction() && (condition = feedbackCard.condition) != null && (clientImpression = condition.clientImpression) != null) {
                Long l = clientImpression.ignoreCounts;
                if (l != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = 3;
                }
                Long l2 = clientImpression.ignoreInterval;
                if (l2 != null) {
                    jLongValue2 = l2.longValue();
                } else {
                    jLongValue2 = 30;
                }
                long j = jLongValue2 * 86400000;
                C0ZSK c0zsk = FeedbackIntervalHelper.LIZ().LIZ().get(feedbackCard.feedbackId);
                if (c0zsk != null && c0zsk.LIZ() >= jLongValue && System.currentTimeMillis() - c0zsk.LIZIZ() > j) {
                    FeedbackMonitor.Monitor monitor = new FeedbackMonitor.Monitor();
                    monitor.LIZ = "FeedbackIntervalHelper";
                    monitor.LIZJ("问卷忽略的展示间隔超过频率间隔控制，重置忽略次数");
                    monitor.LIZIZ(TuplesKt.to("feedbackId", feedbackCard.feedbackId));
                    monitor.LIZLLL();
                    FeedbackIntervalHelper.LJ(feedbackCard);
                }
            }
            el1((InterfaceC1162304Zu) this.b.LIZ(this, w[0]), feedItem);
            return;
        }
        ALogger.e("LightFeedbackManager", "the feedback is showing");
    }

    public final void cl1(String msg, Pair<String, ? extends Object>... args) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(args, "args");
        FeedbackMonitor.Monitor monitor = new FeedbackMonitor.Monitor();
        monitor.LIZ = "LightFeedbackContext";
        monitor.LIZJ(msg);
        for (Pair<String, ? extends Object> pair : args) {
            Object second = pair.getSecond();
            if (second != null) {
                monitor.LIZ(second, pair.getFirst());
            }
        }
        monitor.LIZLLL();
    }

    public final <T> void dl1(InterfaceC1616790s4A<T> interfaceC1616790s4A, T data) {
        Intrinsics.checkNotNullParameter(interfaceC1616790s4A, "<this>");
        Intrinsics.checkNotNullParameter(data, "data");
        if (this.q) {
            interfaceC1616790s4A.LIZ(data);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("the LightFeedbackManager is not alive.data is ");
        sb.append(data);
        ALogger.e("LightFeedbackManager", StringBuilderCache.release(sb));
    }

    public final <T> void el1(InterfaceC1162304Zu<T> interfaceC1162304Zu, T t2) {
        Intrinsics.checkNotNullParameter(interfaceC1162304Zu, "<this>");
        if (this.q) {
            interfaceC1162304Zu.setValue(t2);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("the LightFeedbackManager is not alive.data is ");
        sb.append(t2);
        ALogger.e("LightFeedbackManager", StringBuilderCache.release(sb));
    }
}
