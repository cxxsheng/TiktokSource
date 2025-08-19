package com.bytedance.android.live.broadcast.preview.viewmodel;

import X.AbstractC1441160nUt;
import X.C1233504lO;
import X.C12M5;
import X.C1408880mep;
import X.C1440740nUD;
import X.C1440900nUT;
import X.C1441130nUq;
import X.C1441170nUu;
import X.C1441220nUz;
import X.C1606420rnR;
import X.C1606450rnU;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C2524509o8;
import X.C2524709oA;
import X.C302980BnR;
import X.C635680Opn;
import X.C791560Uud;
import X.C941030aUE;
import X.C944130aZE;
import X.C944660aa5;
import X.C945080aal;
import X.C945880ac3;
import X.C951570alE;
import X.C953180anp;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1485280oe3;
import X.InterfaceC1616790s4A;
import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.LiveGroupData;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.api.model.GetExemptionListResponse;
import com.bytedance.android.live.broadcast.api.model.StartLiveVisibilityUserList;
import com.bytedance.android.live.broadcast.api.model.UpdateStatus;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.api.StartLiveVisibilityApi;
import com.bytedance.android.live.broadcast.preview.base.PreviewDataContext;
import com.bytedance.android.live.broadcast.utils.LiveBroadcastBaseClient;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.viewmodel.ListViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS108S0400000_30;
import kotlin.jvm.internal.ALambdaS144S0201000_30;
import kotlin.jvm.internal.ALambdaS245S0300000_22;
import kotlin.jvm.internal.ALambdaS2S2301000_30;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.ALambdaS555S0200000_30;
import kotlin.jvm.internal.ALambdaS606S0200000_30;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.ALambdaS967S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONException;

/* loaded from: classes25.dex */
public class StartLiveVisibilityContext extends ListViewModel<Object> {
    public static final /* synthetic */ KProperty<Object>[] T;
    public final C951570alE A;
    public final C951570alE B;
    public final Lazy C;
    public final List<C1441220nUz> D;
    public final List<C1441220nUz> E;
    public final List<C953180anp> F;
    public final List<Object> G;
    public final C1441170nUu H;
    public final FriendsRepository I;

    /* renamed from: J, reason: collision with root package name */
    public final GroupRepository f5634J;
    public final List<C1440900nUT> K;
    public boolean L;
    public boolean M;
    public int N;

    /* renamed from: O, reason: collision with root package name */
    public final C951570alE f5635O;
    public final C951570alE P;
    public final C951570alE Q;
    public final C951570alE R;
    public final C951570alE S;
    public final String h;
    public final Integer i;
    public final C951570alE j;
    public final C951570alE k;
    public final C951570alE l;

    /* renamed from: m, reason: collision with root package name */
    public final C951570alE f5636m;
    public final C951570alE n;
    public final C951570alE o;
    public final C951570alE p;
    public final C951570alE q;
    public final C951570alE r;
    public final C951570alE s;

    /* renamed from: t, reason: collision with root package name */
    public final C951570alE f5637t;
    public final C951570alE u;
    public final C951570alE v;
    public final C951570alE w;
    public final C951570alE x;
    public final C951570alE y;
    public final C951570alE z;

    public boolean Ql1(List<? extends User> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        return false;
    }

    public boolean Rl1(List<? extends User> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        return false;
    }

    public static StartLiveVisibilityApi il1() {
        return (StartLiveVisibilityApi) LiveBroadcastBaseClient.LIZ(StartLiveVisibilityApi.class);
    }

    public final InterfaceC1616790s4A<C1441220nUz> jl1() {
        return (InterfaceC1616790s4A) this.Q.LIZ(this, T[22]);
    }

    public final InterfaceC1162204Zt<List<User>> kl1() {
        return (InterfaceC1162204Zt) this.y.LIZ(this, T[16]);
    }

    public final InterfaceC1162204Zt<List<User>> ll1() {
        return (InterfaceC1162204Zt) this.x.LIZ(this, T[15]);
    }

    public final InterfaceC1616790s4A<Unit> ml1() {
        return (InterfaceC1616790s4A) this.R.LIZ(this, T[23]);
    }

    public final InterfaceC1162204Zt<Set<C1441220nUz>> nl1() {
        return (InterfaceC1162204Zt) this.j.LIZ(this, T[0]);
    }

    public final InterfaceC1162204Zt<List<User>> ol1() {
        return (InterfaceC1162204Zt) this.u.LIZ(this, T[11]);
    }

    public final InterfaceC1616790s4A<Unit> pl1() {
        return (InterfaceC1616790s4A) this.P.LIZ(this, T[21]);
    }

    public final InterfaceC1162704Zy<List<LiveGroupData>> ql1() {
        return (InterfaceC1162704Zy) this.n.LIZ(this, T[4]);
    }

    public final InterfaceC1162204Zt<List<User>> rl1() {
        return (InterfaceC1162204Zt) this.k.LIZ(this, T[1]);
    }

    public final InterfaceC1162204Zt<Integer> sl1() {
        return (InterfaceC1162204Zt) this.f5636m.LIZ(this, T[3]);
    }

    public final InterfaceC1162204Zt<List<User>> tl1() {
        return (InterfaceC1162204Zt) this.p.LIZ(this, T[6]);
    }

    public final InterfaceC1162204Zt<Integer> ul1() {
        return (InterfaceC1162204Zt) this.r.LIZ(this, T[8]);
    }

    public final InterfaceC1162204Zt<List<User>> vl1() {
        return (InterfaceC1162204Zt) this.s.LIZ(this, T[9]);
    }

    public final InterfaceC1162204Zt<Integer> wl1() {
        return (InterfaceC1162204Zt) this.w.LIZ(this, T[13]);
    }

    public final boolean yl1() {
        for (Object obj : this.K) {
            if (((C1440900nUT) obj).LIZ == 4) {
                if (obj != null) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    public final void Bl1() {
        Observable<C12M5<GetExemptionListResponse>> roomUserExemptionList = il1().getRoomUserExemptionList(null);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = roomUserExemptionList.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS906S0100000_22(this, 65), 136), new AConsumerS117S0100000_30((Function1) new ALambdaS906S0100000_22(this, 66), 136));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        Zk1(disposableSubscribe);
    }

    public final boolean xl1() {
        List<Object> list = this.G;
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (next instanceof C1441220nUz) {
                arrayList.add(next);
            }
        }
        return arrayList.isEmpty();
    }

    public void Cl1() {
        StartLiveVisibilityApi startLiveVisibilityApiIl1 = il1();
        Integer visibilityMaxCount = this.i;
        Intrinsics.checkNotNullExpressionValue(visibilityMaxCount, "visibilityMaxCount");
        Observable<C941030aUE<StartLiveVisibilityUserList>> visibleList = startLiveVisibilityApiIl1.getVisibleList(0, visibilityMaxCount.intValue(), 77, "create_room", "visible");
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = visibleList.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS906S0100000_22(this, 67), 136), new AConsumerS117S0100000_30((Function1) new ALambdaS906S0100000_22(this, 68), 136));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        Zk1(disposableSubscribe);
    }

    public void Dl1() {
        StartLiveVisibilityApi startLiveVisibilityApiIl1 = il1();
        Integer visibilityMaxCount = this.i;
        Intrinsics.checkNotNullExpressionValue(visibilityMaxCount, "visibilityMaxCount");
        Observable<C941030aUE<StartLiveVisibilityUserList>> visibleList = startLiveVisibilityApiIl1.getVisibleList(0, visibilityMaxCount.intValue(), 79, "create_room", "invisible");
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = visibleList.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS906S0100000_22(this, 69), 136), new AConsumerS117S0100000_30((Function1) new ALambdaS906S0100000_22(this, 70), 136));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        Zk1(disposableSubscribe);
    }

    public final void El1() {
        StartLiveVisibilityApi startLiveVisibilityApiIl1 = il1();
        Integer visibilityMaxCount = this.i;
        Intrinsics.checkNotNullExpressionValue(visibilityMaxCount, "visibilityMaxCount");
        Observable<C941030aUE<StartLiveVisibilityUserList>> visibleList = startLiveVisibilityApiIl1.getVisibleList(0, visibilityMaxCount.intValue(), NitaOptAB.OPEN_ALL, "create_room", "trial_visible");
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = visibleList.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS906S0100000_22(this, 71), 136), new AConsumerS117S0100000_30((Function1) new ALambdaS906S0100000_22(this, 72), 136));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        Zk1(disposableSubscribe);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0025, code lost:
    
        r2 = r10.K;
        r6 = r10.f5634J;
        r1 = r10.F;
        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, "null cannot be cast to non-null type kotlin.collections.MutableList<com.bytedance.android.live.broadcast.preview.ui.chooseuser.viewbinder.UserViewItem>");
        r2.add(0, new X.C1440900nUT(4, r6, kotlin.jvm.internal.TypeIntrinsics.asMutableList(r1), new kotlin.jvm.internal.ALambdaS861S0100000_30(r10, 212), com.ss.android.ugc.aweme.R.string.__res_0x7f11b02e));
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0047, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void hl1() {
        /*
            r10 = this;
            java.lang.Boolean r0 = X.C635680Opn.LIZ()
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L47
            java.util.List<X.0nUT> r0 = r10.K
            java.util.Iterator r4 = r0.iterator()
        L10:
            boolean r0 = r4.hasNext()
            r3 = 0
            if (r0 == 0) goto L25
            java.lang.Object r2 = r4.next()
            r0 = r2
            X.0nUT r0 = (X.C1440900nUT) r0
            int r1 = r0.LIZ
            r0 = 4
            if (r1 != r0) goto L10
            if (r2 != 0) goto L47
        L25:
            java.util.List<X.0nUT> r2 = r10.K
            X.0nUT r4 = new X.0nUT
            r5 = 4
            com.bytedance.android.live.broadcast.preview.viewmodel.GroupRepository r6 = r10.f5634J
            java.util.List<X.0anp> r1 = r10.F
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.collections.MutableList<com.bytedance.android.live.broadcast.preview.ui.chooseuser.viewbinder.UserViewItem>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            java.util.List r7 = kotlin.jvm.internal.TypeIntrinsics.asMutableList(r1)
            kotlin.jvm.internal.ALambdaS861S0100000_30 r8 = new kotlin.jvm.internal.ALambdaS861S0100000_30
            r0 = 212(0xd4, float:2.97E-43)
            r8.<init>(r10, r0)
            r9 = 2131865646(0x7f11b02e, float:1.9365284E38)
            r4.<init>(r5, r6, r7, r8, r9)
            r2.add(r3, r4)
        L47:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.preview.viewmodel.StartLiveVisibilityContext.hl1():void");
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(StartLiveVisibilityContext.class, "localSelectedUser", "getLocalSelectedUser()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(StartLiveVisibilityContext.class, "somePeopleCanList", "getSomePeopleCanList()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(StartLiveVisibilityContext.class, "somePeopleCanListRespTime", "getSomePeopleCanListRespTime()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(StartLiveVisibilityContext.class, "somePeopleCanListTotalCount", "getSomePeopleCanListTotalCount()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(StartLiveVisibilityContext.class, "someGroupCanList", "getSomeGroupCanList()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(StartLiveVisibilityContext.class, "someGroupCanListTotalCount", "getSomeGroupCanListTotalCount()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(StartLiveVisibilityContext.class, "somePeopleCanNotList", "getSomePeopleCanNotList()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(StartLiveVisibilityContext.class, "somePeopleCanNotListRespTime", "getSomePeopleCanNotListRespTime()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(StartLiveVisibilityContext.class, "somePeopleCanNotListTotalCount", "getSomePeopleCanNotListTotalCount()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(StartLiveVisibilityContext.class, "trialList", "getTrialList()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(StartLiveVisibilityContext.class, "trialListRespTime", "getTrialListRespTime()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(StartLiveVisibilityContext.class, "roomMemberLimitWhiteList", "getRoomMemberLimitWhiteList()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl12);
        PropertyReference1Impl propertyReference1Impl13 = new PropertyReference1Impl(StartLiveVisibilityContext.class, "roomMemberLimitWhiteListRespTime", "getRoomMemberLimitWhiteListRespTime()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl13);
        PropertyReference1Impl propertyReference1Impl14 = new PropertyReference1Impl(StartLiveVisibilityContext.class, "trialListTotalCount", "getTrialListTotalCount()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl14);
        PropertyReference1Impl propertyReference1Impl15 = new PropertyReference1Impl(StartLiveVisibilityContext.class, "jsbSelectedUser", "getJsbSelectedUser()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl15);
        PropertyReference1Impl propertyReference1Impl16 = new PropertyReference1Impl(StartLiveVisibilityContext.class, "jsbPeopleCanNotList", "getJsbPeopleCanNotList()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl16);
        PropertyReference1Impl propertyReference1Impl17 = new PropertyReference1Impl(StartLiveVisibilityContext.class, "jsbPeopleCanList", "getJsbPeopleCanList()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl17);
        PropertyReference1Impl propertyReference1Impl18 = new PropertyReference1Impl(StartLiveVisibilityContext.class, "roomMemberMaxCountText", "getRoomMemberMaxCountText()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl18);
        PropertyReference1Impl propertyReference1Impl19 = new PropertyReference1Impl(StartLiveVisibilityContext.class, "roomMemberCountLimitEndTimeText", "getRoomMemberCountLimitEndTimeText()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl19);
        PropertyReference1Impl propertyReference1Impl20 = new PropertyReference1Impl(StartLiveVisibilityContext.class, "roomMemberCountConfigChangeEvent", "getRoomMemberCountConfigChangeEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl20);
        PropertyReference1Impl propertyReference1Impl21 = new PropertyReference1Impl(StartLiveVisibilityContext.class, "listFragmentScrollEvent", "getListFragmentScrollEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl21);
        PropertyReference1Impl propertyReference1Impl22 = new PropertyReference1Impl(StartLiveVisibilityContext.class, "selectedUserChangeByListFragmentEvent", "getSelectedUserChangeByListFragmentEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl22);
        PropertyReference1Impl propertyReference1Impl23 = new PropertyReference1Impl(StartLiveVisibilityContext.class, "headViewUnSelectUserOperation", "getHeadViewUnSelectUserOperation()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl23);
        PropertyReference1Impl propertyReference1Impl24 = new PropertyReference1Impl(StartLiveVisibilityContext.class, "listChooseCompleteOperation", "getListChooseCompleteOperation()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl24);
        PropertyReference1Impl propertyReference1Impl25 = new PropertyReference1Impl(StartLiveVisibilityContext.class, "listChooseReturnOperation", "getListChooseReturnOperation()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl25);
        T = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12, propertyReference1Impl13, propertyReference1Impl14, propertyReference1Impl15, propertyReference1Impl16, propertyReference1Impl17, propertyReference1Impl18, propertyReference1Impl19, propertyReference1Impl20, propertyReference1Impl21, propertyReference1Impl22, propertyReference1Impl23, propertyReference1Impl24, propertyReference1Impl25};
    }

    public StartLiveVisibilityContext() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StartLiveVisibilityContext[");
        sb.append(hashCode());
        sb.append(']');
        this.h = StringBuilderCache.release(sb);
        this.i = C1408880mep.LIZ.getValue();
        this.j = C1606420rnR.LIZ(this, new LinkedHashSet(), AFLambdaS390S0000000_32.get$arr$(332));
        this.k = C1606420rnR.LIZ(this, new ArrayList(), AFLambdaS390S0000000_32.get$arr$(332));
        this.l = C1606420rnR.LIZ(this, 0L, AFLambdaS390S0000000_32.get$arr$(332));
        this.f5636m = C1606420rnR.LIZ(this, 0, AFLambdaS390S0000000_32.get$arr$(332));
        this.n = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.o = C1606420rnR.LIZ(this, 0, AFLambdaS390S0000000_32.get$arr$(332));
        this.p = C1606420rnR.LIZ(this, new ArrayList(), AFLambdaS390S0000000_32.get$arr$(332));
        this.q = C1606420rnR.LIZ(this, 0L, AFLambdaS390S0000000_32.get$arr$(332));
        this.r = C1606420rnR.LIZ(this, 0, AFLambdaS390S0000000_32.get$arr$(332));
        this.s = C1606420rnR.LIZ(this, new ArrayList(), AFLambdaS390S0000000_32.get$arr$(332));
        this.f5637t = C1606420rnR.LIZ(this, 0L, AFLambdaS390S0000000_32.get$arr$(332));
        this.u = C1606420rnR.LIZ(this, new ArrayList(), AFLambdaS390S0000000_32.get$arr$(332));
        this.v = C1606420rnR.LIZ(this, 0L, AFLambdaS390S0000000_32.get$arr$(332));
        this.w = C1606420rnR.LIZ(this, 0, AFLambdaS390S0000000_32.get$arr$(332));
        C1606420rnR.LIZ(this, new ArrayList(), AFLambdaS390S0000000_32.get$arr$(332));
        this.x = C1606420rnR.LIZ(this, new ArrayList(), AFLambdaS390S0000000_32.get$arr$(332));
        this.y = C1606420rnR.LIZ(this, new ArrayList(), AFLambdaS390S0000000_32.get$arr$(332));
        this.z = C1606420rnR.LIZ(this, "", AFLambdaS390S0000000_32.get$arr$(332));
        this.A = C1606420rnR.LIZ(this, "", AFLambdaS390S0000000_32.get$arr$(332));
        this.B = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.C = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(11));
        ArrayList arrayList = new ArrayList();
        this.D = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.E = arrayList2;
        this.F = new ArrayList();
        new ArrayList();
        this.G = new ArrayList();
        C1441170nUu c1441170nUu = new C1441170nUu();
        this.H = c1441170nUu;
        FriendsRepository friendsRepository = new FriendsRepository(c1441170nUu);
        this.I = friendsRepository;
        FollowerRepository followerRepository = new FollowerRepository(c1441170nUu);
        new FollowingRepository(c1441170nUu);
        this.f5634J = new GroupRepository(c1441170nUu);
        this.K = CollectionsKt__CollectionsKt.mutableListOf(new C1440900nUT(1, friendsRepository, arrayList, new ALambdaS861S0100000_30(this, 213), R.string.__res_0x7f11b02c), new C1440900nUT(2, followerRepository, arrayList2, new ALambdaS853S0100000_22(this, 272), R.string.__res_0x7f11b028));
        this.L = true;
        this.M = true;
        this.f5635O = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.P = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.Q = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.R = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.S = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
    }

    public final void Nl1(C1441220nUz c1441220nUz) {
        Iterator<T> it = nl1().getValue().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(next, c1441220nUz)) {
                if (next != null) {
                    nl1().getValue().remove(next);
                    return;
                }
            }
        }
        if (c1441220nUz == null) {
            return;
        }
        nl1().getValue().add(c1441220nUz);
    }

    public final void Ol1(boolean z) {
        if (this.M == z) {
            return;
        }
        String str = this.h;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("change mCurrentHasMore from [");
        sb.append(this.M);
        sb.append("] to [");
        sb.append(z);
        sb.append(']');
        ALogger.d(str, StringBuilderCache.release(sb));
        this.M = z;
    }

    public final void Pl1(int i) {
        String str = this.h;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set mCurrentLoadType form [");
        sb.append(this.N);
        sb.append("](");
        sb.append(C1233504lO.LIZ(this.N));
        sb.append(") to [");
        sb.append(i);
        sb.append("](");
        sb.append(C1233504lO.LIZ(i));
        sb.append(')');
        ALogger.d(str, StringBuilderCache.release(sb));
        this.N = i;
    }

    public final void zl1(int i) {
        Object next;
        Object next2;
        String str = this.h;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadMoreLimitList:start load for ");
        sb.append(i);
        ALogger.d(str, StringBuilderCache.release(sb));
        if (i == 0) {
            Iterator<T> it = this.K.iterator();
            while (true) {
                if (it.hasNext()) {
                    next2 = it.next();
                    if (((C1440900nUT) next2).LIZ == this.N) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            final C1440900nUT c1440900nUT = (C1440900nUT) next2;
            if (c1440900nUT == null) {
                String str2 = this.h;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("loadMoreAllUserList: mCurrentLoadType = ");
                sb2.append(this.N);
                sb2.append(" and can not get loadItem");
                ALogger.e(str2, StringBuilderCache.release(sb2));
                return;
            }
            final int iIndexOf = this.K.indexOf(c1440900nUT);
            final int size = this.K.size();
            if (this.L) {
                if (C635680Opn.LIZ().booleanValue() && c1440900nUT.LIZ == 4) {
                    c1440900nUT.LIZIZ.LJFF = true;
                }
                c1440900nUT.LIZIZ.LIZJ(Al1(this, new ALambdaS606S0200000_30(this, c1440900nUT, 2)));
                return;
            }
            AbstractC1441160nUt abstractC1441160nUt = c1440900nUT.LIZIZ;
            C945880ac3 c945880ac3Al1 = Al1(this, new Function2<List<C1441220nUz>, Boolean, Unit>() { // from class: com.bytedance.android.live.broadcast.preview.viewmodel.StartLiveVisibilityContext$loadMoreAllUserList$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(List<C1441220nUz> list, Boolean bool) {
                    List<C1441220nUz> list2 = list;
                    boolean zBooleanValue = bool.booleanValue();
                    if (list2 != null) {
                        StartLiveVisibilityContext startLiveVisibilityContext = this;
                        C1440900nUT c1440900nUT2 = c1440900nUT;
                        ((ArrayList) startLiveVisibilityContext.G).addAll(list2);
                        String str3 = startLiveVisibilityContext.h;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("loadMoreAllUserList: loadMore for ");
                        sb3.append(c1440900nUT2);
                        sb3.append(" success--size:");
                        sb3.append(list2.size());
                        ALogger.d(str3, StringBuilderCache.release(sb3));
                    }
                    if (iIndexOf == size - 1) {
                        this.Ol1(zBooleanValue);
                        StartLiveVisibilityContext startLiveVisibilityContext2 = this;
                        startLiveVisibilityContext2.el1(startLiveVisibilityContext2.G, zBooleanValue);
                        if (!zBooleanValue && this.xl1()) {
                            StartLiveVisibilityContext startLiveVisibilityContext3 = this;
                            startLiveVisibilityContext3.gl1(startLiveVisibilityContext3.G, false);
                            ALogger.d(this.h, "loadMoreAllUserList: show ALLLLLL Empty");
                        }
                    } else {
                        this.Ol1(true);
                        if (!zBooleanValue) {
                            C1440900nUT c1440900nUT3 = this.K.get(iIndexOf + 1);
                            Long lInvoke = c1440900nUT3.LIZLLL.invoke();
                            if (lInvoke != null) {
                                StartLiveVisibilityContext startLiveVisibilityContext4 = this;
                                long jLongValue = lInvoke.longValue();
                                String str4 = startLiveVisibilityContext4.h;
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("refreshAllUserList: getCount for ");
                                sb4.append(c1440900nUT3);
                                sb4.append(" :[");
                                sb4.append(jLongValue);
                                sb4.append(']');
                                ALogger.d(str4, StringBuilderCache.release(sb4));
                                if (jLongValue != 0) {
                                    List<Object> list3 = startLiveVisibilityContext4.G;
                                    String strLJJIIJ = C1621630sBy.LJJIIJ(c1440900nUT3.LJ, c1440900nUT3.LIZLLL.invoke());
                                    Intrinsics.checkNotNullExpressionValue(strLJJIIJ, "getString(...)");
                                    ((ArrayList) list3).add(new C791560Uud(strLJJIIJ, false));
                                }
                            }
                            this.Pl1(c1440900nUT3.LIZ);
                            StartLiveVisibilityContext startLiveVisibilityContext5 = this;
                            startLiveVisibilityContext5.L = true;
                            if (startLiveVisibilityContext5.xl1()) {
                                ALogger.d(this.h, "load more FILTER_ALL 3");
                                this.zl1(0);
                                ALogger.d(this.h, "loadMoreAllUserList: until now empty, trigger loadMoreAll again");
                            }
                        }
                        StartLiveVisibilityContext startLiveVisibilityContext6 = this;
                        startLiveVisibilityContext6.el1(startLiveVisibilityContext6.G, true);
                    }
                    return Unit.INSTANCE;
                }
            });
            if (!abstractC1441160nUt.LIZJ) {
                c945880ac3Al1.LIZ(new ArrayList(), abstractC1441160nUt.LIZJ);
                return;
            } else {
                abstractC1441160nUt.LIZIZ(1, null, c945880ac3Al1);
                return;
            }
        }
        Iterator<T> it2 = this.K.iterator();
        while (true) {
            if (it2.hasNext()) {
                next = it2.next();
                if (((C1440900nUT) next).LIZ == i) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1440900nUT c1440900nUT2 = (C1440900nUT) next;
        if (c1440900nUT2 != null) {
            AbstractC1441160nUt abstractC1441160nUt2 = c1440900nUT2.LIZIZ;
            C945880ac3 c945880ac3Al12 = Al1(this, new ALambdaS144S0201000_30(this, c1440900nUT2, i, 0));
            if (!abstractC1441160nUt2.LIZJ) {
                c945880ac3Al12.LIZ(new ArrayList(), abstractC1441160nUt2.LIZJ);
                return;
            } else {
                abstractC1441160nUt2.LIZIZ(1, null, c945880ac3Al12);
                return;
            }
        }
        String str3 = this.h;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("loadMoreOneLimitList: can not find limitItem for ");
        sb3.append(i);
        ALogger.e(str3, StringBuilderCache.release(sb3));
    }

    public static C945880ac3 Al1(StartLiveVisibilityContext startLiveVisibilityContext, Function2 function2) {
        startLiveVisibilityContext.getClass();
        return C1441130nUq.LIZ(new ALambdaS555S0200000_30((Function0) null, (Function0<Unit>) startLiveVisibilityContext, (StartLiveVisibilityContext) 14), new ALambdaS503S0200000_30((Function1) null, (Function1<? super Throwable, Unit>) startLiveVisibilityContext, (StartLiveVisibilityContext) 31), function2);
    }

    public static void Fl1(int i, String str) throws JSONException {
        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_FETCH_VISIBLE_LIST, null, null, null);
        c944660aa5LIZJ.LJIILIIL(i);
        c944660aa5LIZJ.LIZJ("scope_custom");
        c944660aa5LIZJ.LIZLLL(str);
        c944660aa5LIZJ.LIZ().LIZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.String] */
    public final void Ul1(List<? extends User> list, Function0<Unit> dismissFunc) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(dismissFunc, "dismissFunc");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = C944130aZE.LIZJ(list);
        Observable<C12M5<C2524509o8>> observableTimeout = il1().updateRoomUserExemptionList((String) objectRef.element).timeout(5000L, TimeUnit.MILLISECONDS);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = observableTimeout.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS108S0400000_30(this, (StartLiveVisibilityContext) list, (List<? extends User>) objectRef, (Ref.ObjectRef<String>) dismissFunc, (Function0<Unit>) 2), 136), new AConsumerS117S0100000_30((Function1) new ALambdaS245S0300000_22((Function0) dismissFunc, (Function0<Unit>) this, (StartLiveVisibilityContext) objectRef, (Ref.ObjectRef<String>) 5), 136));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        Zk1(disposableSubscribe);
    }

    public static void Hl1(int i, Integer num, String str) {
        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_ROOM_MEMBER_COUNT_LIMIT_UPDATE, null, null, null);
        c944660aa5LIZJ.LJIILIIL(i);
        c944660aa5LIZJ.LJIIIIZZ(str, "list");
        c944660aa5LIZJ.LJIIIIZZ(num, "error_code");
        c944660aa5LIZJ.LIZ().LIZ();
    }

    public static void Ml1(String str, C2524509o8 c2524509o8, Function0 function0) {
        String str2;
        String str3;
        boolean z = false;
        if (c2524509o8 != null && (str3 = c2524509o8.b) != null && str3.length() == 0) {
            z = true;
        }
        Integer num = null;
        if (z) {
            str2 = "设置失败，请重新提交";
        } else if (c2524509o8 != null) {
            str2 = c2524509o8.b;
        } else {
            str2 = null;
        }
        ToastUtil.centerToast(str2);
        function0.invoke();
        if (c2524509o8 != null) {
            num = c2524509o8.a;
        }
        Hl1(1, num, str);
    }

    public final void Kl1(int i, Set<? extends C1441220nUz> set, boolean z) {
        Object next;
        IUser currentUser;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        String str = this.h;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refreshLimitList:start refresh for ");
        sb.append(i);
        ALogger.d(str, StringBuilderCache.release(sb));
        Object obj = null;
        if (i == 0) {
            ((ArrayList) this.G).clear();
            if (set != null && (!set.isEmpty())) {
                Iterator<T> it = set.iterator();
                while (it.hasNext()) {
                    ((ArrayList) this.G).add(it.next());
                }
                if (!xl1()) {
                    if (C635680Opn.LIZ().booleanValue() && yl1()) {
                        List<Object> list = this.G;
                        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11b058);
                        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                        ((ArrayList) list).add(0, new C791560Uud(strLJJIII, false));
                    } else {
                        List<Object> list2 = this.G;
                        String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11b057);
                        Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
                        ((ArrayList) list2).add(0, new C791560Uud(strLJJIII2, false));
                    }
                }
            }
            if (z) {
                IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
                if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null) {
                    currentUser = interfaceC1485280oe3User.getCurrentUser();
                } else {
                    currentUser = null;
                }
                User user = (User) currentUser;
                if (user != null) {
                    List<Object> list3 = this.G;
                    C1441220nUz c1441220nUz = new C1441220nUz(user);
                    c1441220nUz.LIZJ = true;
                    c1441220nUz.LIZIZ = true;
                    ((ArrayList) list3).add(0, c1441220nUz);
                    ((ArrayList) this.G).add(0, new C791560Uud("自己可见", false));
                }
            }
            Ol1(true);
            if (C635680Opn.LIZ().booleanValue() && yl1()) {
                Iterator<T> it2 = this.K.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next = it2.next();
                        if (((C1440900nUT) next).LIZ == 1) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C1440900nUT c1440900nUT = (C1440900nUT) next;
                if (c1440900nUT != null) {
                    c1440900nUT.LIZIZ.LIZJ(Ll1(this, new ALambdaS967S0100000_30(this, 35), null, 6));
                    return;
                }
                return;
            }
            C1440900nUT c1440900nUT2 = this.K.get(0);
            c1440900nUT2.LIZIZ.LIZJ(Ll1(this, new ALambdaS606S0200000_30(c1440900nUT2, this, 3), null, 6));
            return;
        }
        Iterator<T> it3 = this.K.iterator();
        while (true) {
            if (!it3.hasNext()) {
                break;
            }
            Object next2 = it3.next();
            if (((C1440900nUT) next2).LIZ == i) {
                obj = next2;
                break;
            }
        }
        C1440900nUT c1440900nUT3 = (C1440900nUT) obj;
        if (c1440900nUT3 != null) {
            c1440900nUT3.LIZIZ.LIZJ(Ll1(this, new ALambdaS144S0201000_30(this, c1440900nUT3, i, 1), new ALambdaS914S0100000_30(this, 247), 2));
            return;
        }
        String str2 = this.h;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("refreshOneLimitList: can not find limitItem for ");
        sb2.append(i);
        ALogger.e(str2, StringBuilderCache.release(sb2));
    }

    public static C945880ac3 Ll1(StartLiveVisibilityContext startLiveVisibilityContext, Function2 function2, Function1 function1, int i) {
        if ((i & 4) != 0) {
            function1 = null;
        }
        startLiveVisibilityContext.getClass();
        return C1441130nUq.LIZ(new ALambdaS555S0200000_30((Function0) null, (Function0<Unit>) startLiveVisibilityContext, (StartLiveVisibilityContext) 15), new ALambdaS503S0200000_30(function1, (Function1<? super Throwable, Unit>) startLiveVisibilityContext, (StartLiveVisibilityContext) 32), function2);
    }

    public static void Gl1(String str, String str2, String str3, String str4, String str5) throws JSONException {
        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_FETCH_VISIBLE_LIST, null, null, null);
        c944660aa5LIZJ.LJIILIIL(0);
        c944660aa5LIZJ.LIZJ("scope_custom");
        c944660aa5LIZJ.LIZLLL(str);
        c944660aa5LIZJ.LJIIIIZZ(str2, "list");
        c944660aa5LIZJ.LJIIIIZZ(str3, "list_count");
        if (str4 != null && str4.length() > 0 && str5 != null && str5.length() > 0) {
            c944660aa5LIZJ.LJIIIIZZ(str4, "group_list");
            c944660aa5LIZJ.LJIIIIZZ(str5, "group_list_count");
        }
        c944660aa5LIZJ.LIZ().LIZ();
    }

    public final void Sl1(int i, String str, String actionType, List list, Function0 dismissFunc) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(dismissFunc, "dismissFunc");
        Tl1(list, i, actionType, str, new ALambdaS861S0100000_30(dismissFunc, (Function0<Unit>) 214), new ALambdaS906S0100000_22(dismissFunc, (Function0<Unit>) 73));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Vl1(Function1 function1, C941030aUE c941030aUE, String str, String str2, Integer num) {
        String str3;
        InterfaceC1162204Zt<C1440740nUD> interfaceC1162204ZtDl1;
        if (C635680Opn.LIZ().booleanValue()) {
            PreviewDataContext.c.getClass();
            StartLiveViewModel startLiveViewModel = (StartLiveViewModel) C302980BnR.LIZ(StartLiveViewModel.class);
            if (startLiveViewModel != null && (interfaceC1162204ZtDl1 = startLiveViewModel.dl1()) != null) {
                interfaceC1162204ZtDl1.setValue(C1440740nUD.LIZJ);
            }
        }
        C2524709oA c2524709oA = (C2524709oA) c941030aUE.data;
        if (c2524709oA != null) {
            str3 = c2524709oA.d;
        } else {
            str3 = null;
        }
        function1.invoke(str3);
        List<Long> listEmptyList = ((C2524709oA) c941030aUE.data).a;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        String strLIZ = C944130aZE.LIZ(listEmptyList);
        List<Long> listEmptyList2 = ((C2524709oA) c941030aUE.data).b;
        if (listEmptyList2 == null) {
            listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
        }
        Il1(1, str, str2, null, strLIZ, C944130aZE.LIZ(listEmptyList2), num);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.String] */
    public final void Tl1(List<? extends User> list, final int i, final String actionType, final String str, final Function0<Unit> successedFunc, final Function1<? super String, Unit> failedFunc) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(successedFunc, "successedFunc");
        Intrinsics.checkNotNullParameter(failedFunc, "failedFunc");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = C944130aZE.LIZJ(list);
        String str2 = "";
        if (C635680Opn.LIZ().booleanValue() && str != null && str.length() > 0) {
            objectRef.element = "";
        }
        StartLiveVisibilityApi startLiveVisibilityApiIl1 = il1();
        String str3 = (String) objectRef.element;
        String str4 = (String) this.C.getValue();
        Intrinsics.checkNotNullExpressionValue(str4, "<get-currentUserId>(...)");
        if (str != null) {
            str2 = str;
        }
        Observable<C941030aUE<C2524709oA>> observableTimeout = startLiveVisibilityApiIl1.updateAllVisibilityAudienceList(str3, str4, i, actionType, str2).timeout(5000L, TimeUnit.MILLISECONDS);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = observableTimeout.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) new Function1<C941030aUE<C2524709oA>, Unit>() { // from class: com.bytedance.android.live.broadcast.preview.viewmodel.StartLiveVisibilityContext$updateAllVisibilityUsersWithTwoCallBack$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C941030aUE<C2524709oA> c941030aUE) {
                Integer num;
                List<Long> list2;
                InterfaceC1162204Zt<C1440740nUD> interfaceC1162204ZtDl1;
                InterfaceC1162204Zt<C1440740nUD> interfaceC1162204ZtDl12;
                C941030aUE<C2524709oA> c941030aUE2 = c941030aUE;
                int i2 = i;
                if (i2 != 77) {
                    if (i2 != 79) {
                        if (i2 == 127) {
                            this.El1();
                        }
                    } else {
                        this.Dl1();
                    }
                } else {
                    this.Cl1();
                }
                C2524709oA c2524709oA = c941030aUE2.data;
                if (c2524709oA != null) {
                    num = c2524709oA.c;
                } else {
                    num = null;
                }
                int value = UpdateStatus.SUCCESS.getValue();
                if (num != null && num.intValue() == value) {
                    if ((c941030aUE2.data.a != null && (!r0.isEmpty())) || ((list2 = c941030aUE2.data.b) != null && (!list2.isEmpty()))) {
                        StartLiveVisibilityContext startLiveVisibilityContext = this;
                        Function1<String, Unit> function1 = failedFunc;
                        Intrinsics.checkNotNull(c941030aUE2);
                        String str5 = actionType;
                        String str6 = objectRef.element;
                        KProperty<Object>[] kPropertyArr = StartLiveVisibilityContext.T;
                        startLiveVisibilityContext.getClass();
                        StartLiveVisibilityContext.Vl1(function1, c941030aUE2, str5, str6, null);
                    } else {
                        StartLiveVisibilityContext startLiveVisibilityContext2 = this;
                        String str7 = actionType;
                        String str8 = objectRef.element;
                        String str9 = str;
                        Function0<Unit> function0 = successedFunc;
                        startLiveVisibilityContext2.getClass();
                        if (C635680Opn.LIZ().booleanValue()) {
                            PreviewDataContext.c.getClass();
                            StartLiveViewModel startLiveViewModel = (StartLiveViewModel) C302980BnR.LIZ(StartLiveViewModel.class);
                            if (str9 != null && str9.length() > 0) {
                                if (startLiveViewModel != null && (interfaceC1162204ZtDl12 = startLiveViewModel.dl1()) != null) {
                                    interfaceC1162204ZtDl12.setValue(new C1440740nUD(1, str9));
                                }
                            } else if (startLiveViewModel != null && (interfaceC1162204ZtDl1 = startLiveViewModel.dl1()) != null) {
                                interfaceC1162204ZtDl1.setValue(C1440740nUD.LIZJ);
                            }
                        }
                        startLiveVisibilityContext2.ml1().LIZ(Unit.INSTANCE);
                        startLiveVisibilityContext2.getClass();
                        StartLiveVisibilityContext.Il1(0, str7, str8, str9, "", "", -1);
                        function0.invoke();
                    }
                } else {
                    UpdateStatus updateStatus = UpdateStatus.PARTIAL_FAILED;
                    int value2 = updateStatus.getValue();
                    if (num != null && num.intValue() == value2) {
                        StartLiveVisibilityContext startLiveVisibilityContext3 = this;
                        Function1<String, Unit> function12 = failedFunc;
                        Intrinsics.checkNotNull(c941030aUE2);
                        String str10 = actionType;
                        String str11 = objectRef.element;
                        Integer numValueOf = Integer.valueOf(updateStatus.getValue());
                        startLiveVisibilityContext3.getClass();
                        StartLiveVisibilityContext.Vl1(function12, c941030aUE2, str10, str11, numValueOf);
                    } else {
                        UpdateStatus updateStatus2 = UpdateStatus.REJECTED;
                        int value3 = updateStatus2.getValue();
                        if (num != null && num.intValue() == value3) {
                            StartLiveVisibilityContext startLiveVisibilityContext4 = this;
                            Function1<String, Unit> function13 = failedFunc;
                            Intrinsics.checkNotNull(c941030aUE2);
                            String str12 = actionType;
                            String str13 = objectRef.element;
                            Integer numValueOf2 = Integer.valueOf(updateStatus2.getValue());
                            startLiveVisibilityContext4.getClass();
                            StartLiveVisibilityContext.Vl1(function13, c941030aUE2, str12, str13, numValueOf2);
                        } else {
                            StartLiveVisibilityContext startLiveVisibilityContext5 = this;
                            Function1<String, Unit> function14 = failedFunc;
                            Intrinsics.checkNotNull(c941030aUE2);
                            String str14 = actionType;
                            String str15 = objectRef.element;
                            KProperty<Object>[] kPropertyArr2 = StartLiveVisibilityContext.T;
                            startLiveVisibilityContext5.getClass();
                            StartLiveVisibilityContext.Vl1(function14, c941030aUE2, str14, str15, null);
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        }, 136), new AConsumerS117S0100000_30((Function1) new ALambdaS2S2301000_30(i, (int) this, (StartLiveVisibilityContext) failedFunc, (Function1<? super String, Unit>) actionType, (String) objectRef, (Ref.ObjectRef<String>) str, (String) 0), 136));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        Zk1(disposableSubscribe);
    }

    public static void Il1(int i, String str, String str2, String str3, String str4, String str5, Integer num) {
        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_VISIBLE_MODIFY_SELECT_RANGE, null, null, null);
        c944660aa5LIZJ.LJIILIIL(i);
        c944660aa5LIZJ.LIZJ(str);
        c944660aa5LIZJ.LJIIIIZZ(str2, "list");
        if (str3 != null && str3.length() > 0) {
            c944660aa5LIZJ.LJIIIIZZ(str3, "chat_group_list");
        }
        c944660aa5LIZJ.LJIIIIZZ(str4, "update_failed_list");
        c944660aa5LIZJ.LJIIIIZZ(str5, "cancel_failed_list");
        c944660aa5LIZJ.LJIIIIZZ(num, "error_code");
        c944660aa5LIZJ.LIZ().LIZ();
    }
}
