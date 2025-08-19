package com.bytedance.android.ec.hybrid.list.view;

import X.AbstractC586850MtE;
import X.C0N3Z;
import X.C0NFR;
import X.C0XNL;
import X.C5643021u;
import X.C586610Msq;
import X.C589380MxJ;
import X.C589820My1;
import X.C590230Myg;
import X.C590240Myh;
import X.C591970N3o;
import X.CountDownTimerC590300Myn;
import X.InterfaceC590270Myk;
import X.InterfaceC594240NCh;
import X.RunnableC590170Mya;
import android.content.Context;
import android.graphics.Canvas;
import android.os.CountDownTimer;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.card.event.ECJs2NativeEvent;
import com.bytedance.android.ec.hybrid.card.event.ECJsEventSubscriber;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.android.ec.hybrid.list.ECHybridListAdapter;
import com.bytedance.android.ec.hybrid.list.ListEngineOptConfig;
import com.bytedance.android.ec.hybrid.list.ability.AbilityManager;
import com.bytedance.android.ec.hybrid.list.ability.CardOnShowMonitorAbility;
import com.bytedance.android.ec.hybrid.list.ability.IDataResolver;
import com.bytedance.android.ec.hybrid.list.ability.LoadMoreAbility;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO;
import com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder;
import com.bytedance.android.ec.hybrid.list.holder.ECLynxCardHolder;
import com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder;
import com.bytedance.android.ec.hybrid.list.util.CommonUtilKt;
import com.bytedance.android.ec.hybrid.list.util.ECFMPLynxLoadResult;
import com.bytedance.android.ec.hybrid.list.util.ECHybridListSession;
import com.bytedance.android.ec.hybrid.list.util.SortedListWithPosition;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.ec.hybrid.monitor.HybridAppInfoService;
import com.bytedance.android.ec.vlayout.VirtualLayoutManager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.ALambdaS19S0100001_14;
import kotlin.jvm.internal.ALambdaS487S0200000_14;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.sequences.SequencesKt___SequencesKt;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public class ECHybridRecyclerView extends RecyclerView {
    public static final Lazy<Boolean> b1 = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(87));
    public final Map<BaseViewHolder, Double> A;
    public final SortedListWithPosition B;
    public final SortedListWithPosition C;
    public int D;
    public float E;
    public float F;
    public int G;
    public boolean H;
    public int H0;
    public final Set<View> I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f5313J;
    public CountDownTimer K;
    public boolean L;
    public RunnableC590170Mya L0;
    public BaseViewHolder M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public BaseViewHolder f5314O;
    public final List<BaseViewHolder> P;
    public int P0;
    public final Lazy Q;
    public C590240Myh R;
    public final Lazy S;
    public int T;
    public Integer U;
    public final List<Runnable> V;
    public long V0;
    public final ECHybridRecyclerView$cardClickSubscriber$1 W;
    public int a;
    public ECHybridListSession b;
    public int c;
    public ListEngineOptConfig d;
    public AbilityManager e;
    public boolean f;
    public String g;
    public final Lazy h;
    public int i;
    public final Map<BaseViewHolder, CountDownTimer> j;
    public boolean k;
    public C0N3Z l;

    /* renamed from: m, reason: collision with root package name */
    public List<Function3<Long, Long, ECFMPLynxLoadResult, Unit>> f5315m;
    public List<Function2<Long, ECFMPLynxLoadResult, Unit>> n;
    public List<Function2<RecyclerView, Integer, Unit>> o;
    public boolean p;
    public Long q;
    public final Map<String, Long> r;
    public Boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f5316t;
    public final List<ECHybridListItemVO> u;
    public final ECHybridRecyclerView$firstPageVisibilityChangeCompensate$1 v;
    public double w;
    public boolean x;
    public Integer y;
    public boolean z;

    public final AbilityManager getAbilityManager() {
        return this.e;
    }

    public final List<Function2<Long, ECFMPLynxLoadResult, Unit>> getAllLynxCardEndCallbacks() {
        return this.n;
    }

    public final C0N3Z getBgImage() {
        return this.l;
    }

    public final CountDownTimer getCountDownTimer() {
        return this.K;
    }

    public final int getEarlyCountForAutoLoad() {
        return this.c;
    }

    public final int getFirstItemIndex() {
        return this.H0;
    }

    public final List<Function3<Long, Long, ECFMPLynxLoadResult, Unit>> getFirstScreenCallbacks() {
        return this.f5315m;
    }

    public final boolean getFirstScreenEnd() {
        return this.z;
    }

    public final boolean getInterceptTouch() {
        return this.x;
    }

    public final int getItemHeight() {
        return this.D;
    }

    public final ListEngineOptConfig getListEngineOpt() {
        return this.d;
    }

    public final ECHybridListSession getLoadSession() {
        return this.b;
    }

    public final boolean getNeedFixCanScrollVerticallyAPI() {
        return this.N;
    }

    public final float getPlayAreaBottom() {
        return this.F;
    }

    public final float getPlayAreaTop() {
        return this.E;
    }

    public final BaseViewHolder getPlayingViewHolder() {
        return this.f5314O;
    }

    public final List<BaseViewHolder> getPlayingViewHolderList() {
        return this.P;
    }

    public final Integer getPreRequestCount() {
        return this.y;
    }

    public final List<Function2<RecyclerView, Integer, Unit>> getScrollStateChangedCallbacks() {
        return this.o;
    }

    public final boolean getTimerIsRunning() {
        return this.L;
    }

    public final boolean getTriggerChildShowStrictly() {
        return this.H;
    }

    public final BaseViewHolder getViewHolderCache() {
        return this.M;
    }

    private final int getAutoplayAvoidActivityCard() {
        return ((Number) this.Q.getValue()).intValue();
    }

    private final int getWindowHeight() {
        return ((Number) this.f5313J.getValue()).intValue();
    }

    public final void LJJJZ() {
        LJJJ(AFLambdaS368S0000000_14.get$arr$(13));
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public ECHybridListAdapter getAdapter() {
        RecyclerView.Adapter adapter = super.getAdapter();
        Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.bytedance.android.ec.hybrid.list.ECHybridListAdapter");
        return (ECHybridListAdapter) adapter;
    }

    public final C590230Myg getAutoplayConfig() {
        return (C590230Myg) this.S.getValue();
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public VirtualLayoutManager getLayoutManager() {
        RecyclerView.LayoutManager layoutManager = super.getLayoutManager();
        if (layoutManager instanceof VirtualLayoutManager) {
            return (VirtualLayoutManager) layoutManager;
        }
        return null;
    }

    public final C586610Msq getLiveStatusConfig() {
        return (C586610Msq) this.h.getValue();
    }

    public final void LJJIIJ() {
        CountDownTimer countDownTimer = this.K;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.K = null;
        this.L = false;
        this.G = -1;
    }

    public final void LJJJI() {
        LJJJ((ECHybridRecyclerView$pause$1) new Function1<BaseViewHolder, Unit>() { // from class: com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView$pause$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BaseViewHolder baseViewHolder) {
                BaseViewHolder it = baseViewHolder;
                Intrinsics.checkNotNullParameter(it, "it");
                it.lifeCycleOnPause();
                return Unit.INSTANCE;
            }
        });
        LJJIZ(false, "page", false, false);
    }

    public final void LJJJIL() {
        if (getAutoplayConfig().LJIIL(this.g)) {
            LJJIJL();
        } else {
            LJJJJIZL();
            LJJIJIL(null, new ALambdaS898S0100000_14(this, 23));
        }
    }

    public final void LJJJJIZL() {
        this.f = false;
        this.i = 0;
        this.f5314O = null;
        ((ArrayList) this.P).clear();
        ((LinkedHashMap) this.A).clear();
    }

    public final void LJJJJJL() {
        InterfaceC590270Myk interfaceC590270Myk;
        AbilityManager abilityManager = this.e;
        if (abilityManager != null && (interfaceC590270Myk = (InterfaceC590270Myk) abilityManager.getAbility(InterfaceC590270Myk.class)) != null) {
            interfaceC590270Myk.LIZ(new ALambdaS487S0200000_14(this, interfaceC590270Myk, 3), AFLambdaS368S0000000_14.get$arr$(12));
        }
    }

    public final void LJJJJL() {
        LJJJ((ECHybridRecyclerView$resume$1) new Function1<BaseViewHolder, Unit>() { // from class: com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView$resume$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BaseViewHolder baseViewHolder) {
                BaseViewHolder it = baseViewHolder;
                Intrinsics.checkNotNullParameter(it, "it");
                it.lifeCycleOnResume();
                return Unit.INSTANCE;
            }
        });
        LJJIZ(true, "page", false, false);
    }

    public final void LJJJLZIJ() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ECHybridRecyclerView_updateAutoPlayCard");
        transmitHandler.post(new Runnable() { // from class: com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView$updateAutoPlayCard$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC590270Myk interfaceC590270Myk;
                AbilityManager abilityManager = this.a.getAbilityManager();
                if (abilityManager != null && (interfaceC590270Myk = (InterfaceC590270Myk) abilityManager.getAbility(InterfaceC590270Myk.class)) != null) {
                    interfaceC590270Myk.LIZJ();
                }
                if (this.a.getAutoplayConfig().LJIIL(this.a.g)) {
                    this.a.LJJIJL();
                    return;
                }
                this.a.LJJJJIZL();
                ECHybridRecyclerView eCHybridRecyclerView = this.a;
                eCHybridRecyclerView.LJJIJIL(null, new ALambdaS898S0100000_14(eCHybridRecyclerView, 26));
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View, androidx.core.view.ScrollingView
    public final int computeHorizontalScrollOffset() {
        return ((Number) C5643021u.LIZ(0, new ALambdaS845S0100000_14(this, 32))).intValue();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View, androidx.core.view.ScrollingView
    public int computeVerticalScrollOffset() {
        return ((Number) C5643021u.LIZ(0, new ALambdaS845S0100000_14(this, 33))).intValue();
    }

    private final Pair<String, String> getDispatchDrawTimeKeys() {
        RecyclerView.Adapter adapter = super.getAdapter();
        if (!(adapter instanceof ECHybridListAdapter) || adapter == null) {
            return null;
        }
        if (Intrinsics.areEqual(getAdapter().q, "cache")) {
            return TuplesKt.to("ec_hybrid_recycle_view_draw_start", "ec_hybrid_recycle_view_draw_end");
        }
        if (getAdapter().q.length() <= 0) {
            return null;
        }
        return TuplesKt.to("ec_hybrid_recycle_view_real_data_draw_start", "ec_hybrid_recycle_view_real_data_draw_end");
    }

    private final Pair<String, String> getLayoutTimeKeys() {
        RecyclerView.Adapter adapter = super.getAdapter();
        if (!(adapter instanceof ECHybridListAdapter) || adapter == null) {
            return null;
        }
        if (Intrinsics.areEqual(getAdapter().q, "cache")) {
            return TuplesKt.to("ec_hybrid_recycle_view_layout_start", "ec_hybrid_recycle_view_layout_end");
        }
        if (getAdapter().q.length() <= 0) {
            return null;
        }
        return TuplesKt.to("ec_hybrid_recycle_view_real_data_layout_start", "ec_hybrid_recycle_view_real_data_layout_end");
    }

    public List<BaseViewHolder> LJJIIZI() {
        ArrayList arrayList = new ArrayList();
        Pair<Integer, Integer> pairLJJIJ = LJJIJ(getLayoutManager());
        int iIntValue = pairLJJIJ.getFirst().intValue();
        int iIntValue2 = pairLJJIJ.getSecond().intValue();
        if (iIntValue <= iIntValue2) {
            while (true) {
                BaseViewHolder baseViewHolderLJJIJIIJI = LJJIJIIJI(iIntValue);
                if (baseViewHolderLJJIJIIJI != null) {
                    arrayList.add(baseViewHolderLJJIJIIJI);
                }
                if (iIntValue == iIntValue2) {
                    break;
                }
                iIntValue++;
            }
        }
        return arrayList;
    }

    public final void LJJIII() throws Throwable {
        Object objCreateFailure;
        BaseViewHolder baseViewHolder;
        if (this.H && !this.I.isEmpty()) {
            System.currentTimeMillis();
            try {
                Iterator<View> it = this.I.iterator();
                while (it.hasNext()) {
                    View next = it.next();
                    if (Intrinsics.areEqual(next.getParent(), this)) {
                        RecyclerView.ViewHolder childViewHolder = getChildViewHolder(next);
                        if (childViewHolder instanceof BaseViewHolder) {
                            baseViewHolder = (BaseViewHolder) childViewHolder;
                        } else {
                            baseViewHolder = null;
                        }
                        if (LJJJLL(baseViewHolder)) {
                            it.remove();
                        }
                    }
                }
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.hy.lis.v.ech", "chwaitrischi", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                EnsureManager.ensureNotReachHere("ECHybridRecyclerView#checkWaitingTriggerShowChildren");
                if (!HybridAppInfoService.INSTANCE.isLocalTest()) {
                    this.I.clear();
                } else {
                    throw thM1869exceptionOrNullimpl;
                }
            }
            System.currentTimeMillis();
        }
    }

    public final void LJJJJZ() {
        if (getAutoplayConfig().LJIIL(this.g)) {
            Iterator<BaseViewHolder> it = this.C.iterator();
            while (it.hasNext()) {
                LJJJJZI(it.next(), false);
            }
            this.C.clear();
            return;
        }
        if (Intrinsics.areEqual(getAutoplayConfig().LIZ(), Boolean.TRUE) && getAutoplayConfig().LJFF() != null) {
            for (CountDownTimer countDownTimer : ((LinkedHashMap) this.j).values()) {
                if (countDownTimer != null) {
                    countDownTimer.cancel();
                }
            }
            ((LinkedHashMap) this.j).clear();
        }
        LJJJ(new ALambdaS898S0100000_14(this, 25));
    }

    public final void LJJIJL() {
        int height;
        int iIntValue;
        Function1 aLambdaS898S0100000_14;
        double dDoubleValue;
        double dDoubleValue2;
        double dDoubleValue3;
        View view;
        if (getAutoplayConfig().LJIIL(this.g) && this.z && !this.B.isEmpty()) {
            RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) CollectionsKt___CollectionsKt.firstOrNull((List) this.B);
            if (viewHolder != null && (view = viewHolder.itemView) != null) {
                height = view.getHeight();
            } else {
                height = 0;
            }
            this.D = height;
            Boolean boolLIZ = getAutoplayConfig().LIZ();
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.areEqual(boolLIZ, bool) && getAutoplayConfig().LJIIL(this.g)) {
                double d = 1;
                Double dLJ = getAutoplayConfig().LJ();
                if (dLJ != null) {
                    dDoubleValue = dLJ.doubleValue();
                } else {
                    dDoubleValue = this.w;
                }
                this.E = getY() - ((int) ((d - dDoubleValue) * this.D));
                if (Intrinsics.areEqual(getAutoplayConfig().LJIIIIZZ(), bool)) {
                    dDoubleValue3 = 0.0d;
                } else {
                    Double dLIZLLL = getAutoplayConfig().LIZLLL();
                    if (dLIZLLL != null) {
                        dDoubleValue3 = dLIZLLL.doubleValue();
                    } else {
                        Double dLJ2 = getAutoplayConfig().LJ();
                        if (dLJ2 != null) {
                            dDoubleValue2 = dLJ2.doubleValue();
                        } else {
                            dDoubleValue2 = this.w;
                        }
                        dDoubleValue3 = d - dDoubleValue2;
                    }
                }
                this.F = (getY() + getHeight()) - ((int) (dDoubleValue3 * this.D));
            }
            Integer numLJFF = getAutoplayConfig().LJFF();
            if (numLJFF != null) {
                iIntValue = numLJFF.intValue();
            } else {
                iIntValue = 2;
            }
            SortedListWithPosition sortedListWithPosition = new SortedListWithPosition();
            float y = getY();
            if (Intrinsics.areEqual(getAutoplayConfig().LJIIJJI(), bool)) {
                aLambdaS898S0100000_14 = new ALambdaS19S0100001_14(this, y, 1);
            } else {
                aLambdaS898S0100000_14 = new ALambdaS898S0100000_14(this, 22);
            }
            Iterator it = SequencesKt___SequencesKt.take(SequencesKt___SequencesKt.filter(CollectionsKt___CollectionsKt.asSequence(this.B), aLambdaS898S0100000_14), iIntValue).iterator();
            while (it.hasNext()) {
                sortedListWithPosition.add((BaseViewHolder) it.next());
            }
            if (sortedListWithPosition.size() < iIntValue && Intrinsics.areEqual(getAutoplayConfig().LJIIJJI(), Boolean.TRUE)) {
                Iterator it2 = SequencesKt___SequencesKt.take(SequencesKt___SequencesKt.filter(CollectionsKt___CollectionsKt.asSequence(CollectionsKt___CollectionsKt.reversed(this.B)), new ALambdaS19S0100001_14(this, y, 0)), iIntValue - sortedListWithPosition.size()).iterator();
                while (it2.hasNext()) {
                    sortedListWithPosition.add((BaseViewHolder) it2.next());
                }
            }
            if (sortedListWithPosition.isEmpty()) {
                LJJJJZ();
                return;
            }
            if (Intrinsics.areEqual(sortedListWithPosition, this.C)) {
                Iterator<BaseViewHolder> it3 = this.C.iterator();
                while (it3.hasNext()) {
                    LJJJJ(it3.next(), true);
                }
                return;
            }
            SortedListWithPosition sortedListWithPosition2 = this.C;
            ArrayList arrayList = new ArrayList();
            Iterator<BaseViewHolder> it4 = sortedListWithPosition.iterator();
            while (it4.hasNext()) {
                BaseViewHolder next = it4.next();
                if (!sortedListWithPosition2.contains((Object) next)) {
                    arrayList.add(next);
                }
            }
            SortedListWithPosition sortedListWithPosition3 = this.C;
            ArrayList arrayList2 = new ArrayList();
            Iterator<BaseViewHolder> it5 = sortedListWithPosition3.iterator();
            while (it5.hasNext()) {
                BaseViewHolder next2 = it5.next();
                if (!sortedListWithPosition.contains((Object) next2)) {
                    arrayList2.add(next2);
                }
            }
            Iterator it6 = arrayList.iterator();
            while (it6.hasNext()) {
                BaseViewHolder baseViewHolder = (BaseViewHolder) it6.next();
                Intrinsics.checkNotNull(baseViewHolder);
                LJJJJ(baseViewHolder, true);
            }
            Iterator it7 = arrayList2.iterator();
            while (it7.hasNext()) {
                BaseViewHolder baseViewHolder2 = (BaseViewHolder) it7.next();
                Intrinsics.checkNotNull(baseViewHolder2);
                LJJJJZI(baseViewHolder2, true);
            }
            this.C.clear();
            this.C.addAll(sortedListWithPosition);
        }
    }

    public final void changeExposureLimit(double d) {
        this.w = d;
    }

    public final void setAbilityManager(AbilityManager abilityManager) {
        this.e = abilityManager;
    }

    public final void setAllLynxCardEndCallbacks(List<Function2<Long, ECFMPLynxLoadResult, Unit>> list) {
        this.n = list;
    }

    public final void setBgImage(C0N3Z c0n3z) {
        this.l = c0n3z;
    }

    public final void setCountDownTimer(CountDownTimer countDownTimer) {
        this.K = countDownTimer;
    }

    public final void setEarlyCountForAutoLoad(int i) {
        this.c = i;
    }

    public final void setFirstItemIndex(int i) {
        this.H0 = i;
    }

    public final void setFirstScreenCallbacks(List<Function3<Long, Long, ECFMPLynxLoadResult, Unit>> list) {
        this.f5315m = list;
    }

    public final void setFirstScreenEnd(boolean z) {
        this.z = z;
    }

    public final void setInterceptTouch(boolean z) {
        this.x = z;
    }

    public final void setItemHeight(int i) {
        this.D = i;
    }

    public final void setListEngineOpt(ListEngineOptConfig listEngineOptConfig) {
        this.d = listEngineOptConfig;
    }

    public final void setLoadSession(ECHybridListSession eCHybridListSession) {
        this.b = eCHybridListSession;
    }

    public final void setNeedFixCanScrollVerticallyAPI(boolean z) {
        this.N = z;
    }

    public final void setPageName(String str) {
        this.g = str;
    }

    public final void setPlayAreaBottom(float f) {
        this.F = f;
    }

    public final void setPlayAreaTop(float f) {
        this.E = f;
    }

    public final void setPreRequestCount(Integer num) {
        this.y = num;
    }

    public final void setScrollStateChangedCallbacks(List<Function2<RecyclerView, Integer, Unit>> list) {
        this.o = list;
    }

    public final void setTimerIsRunning(boolean z) {
        this.L = z;
    }

    public final void setViewHolderCache(BaseViewHolder baseViewHolder) {
        this.M = baseViewHolder;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void scrollToPosition(int i) {
        super.scrollToPosition(i);
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView.scrollToPosition.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (ECHybridRecyclerView.this.getAutoplayConfig().LJIIL(ECHybridRecyclerView.this.g)) {
                    ECHybridRecyclerView.this.LJJIJL();
                    return;
                }
                ECHybridRecyclerView.this.LJJJJIZL();
                ECHybridRecyclerView eCHybridRecyclerView = ECHybridRecyclerView.this;
                eCHybridRecyclerView.LJJIJIL(null, new ALambdaS898S0100000_14(eCHybridRecyclerView, 24));
            }
        });
    }

    public final void setTriggerChildShowStrictly(boolean z) {
        this.H = z;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnScrollChangedListener(getViewTreeObserver(), new ViewTreeObserver.OnScrollChangedListener() { // from class: X.0Myo
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() throws Throwable {
                this.a.LJJIII();
            }
        });
    }

    public static long LJJII(ECLynxCardHolder eCLynxCardHolder) {
        Long l = (Long) ((LinkedHashMap) eCLynxCardHolder.z.LJ).get("card_create_view_time");
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    public static long LJJIFFI(ECLynxCardHolder eCLynxCardHolder) {
        long jLongValue;
        LinkedHashMap linkedHashMap = (LinkedHashMap) eCLynxCardHolder.z.LJ;
        long jLongValue2 = 0;
        if (linkedHashMap.get("card_load_end_time") == null || linkedHashMap.get("card_load_start_time") == null) {
            return 0L;
        }
        Long l = (Long) linkedHashMap.get("card_load_end_time");
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        Long l2 = (Long) linkedHashMap.get("card_load_start_time");
        if (l2 != null) {
            jLongValue2 = l2.longValue();
        }
        return jLongValue - jLongValue2;
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0Myn, android.os.CountDownTimer, java.lang.Object] */
    public static CountDownTimerC590300Myn LJJIIZ(final BaseViewHolder baseViewHolder) {
        Integer num;
        int iIntValue;
        ECHybridListItemVO itemData = baseViewHolder.getItemData();
        if (itemData != null && (num = itemData.l) != null && (iIntValue = num.intValue()) > 0) {
            final long j = iIntValue * 1000;
            ?? r0 = new CountDownTimer(j) { // from class: X.0Myn
                public AsyncContext _async_context;

                @Override // android.os.CountDownTimer
                public final void onTick(long j2) {
                }

                @Override // android.os.CountDownTimer
                public final void onFinish() {
                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                    try {
                        cancel();
                        if (baseViewHolder.getAdapterPosition() >= 0) {
                            baseViewHolder.stopVideo();
                            baseViewHolder.onVideoComplete();
                        }
                    } finally {
                        CallbackContextCarrier.restore(zReplay);
                    }
                }
            };
            CallbackContextCarrier.captureAndSet(r0);
            r0.start();
            return r0;
        }
        return null;
    }

    public final void LJJJJI(BaseViewHolder baseViewHolder) {
        this.f = true;
        this.i++;
        this.f5314O = baseViewHolder;
        ((ArrayList) this.P).add(baseViewHolder);
        ECHybridListItemVO itemData = baseViewHolder.getItemData();
        if (itemData != null && itemData.M == null) {
            itemData.M = Long.valueOf(System.currentTimeMillis());
        }
    }

    public final void LJJJJJ(BaseViewHolder baseViewHolder) {
        C589820My1 c589820My1;
        AbilityManager abilityManager;
        AbstractC586850MtE abstractC586850MtE;
        ECHybridListItemVO itemData = baseViewHolder.getItemData();
        if (itemData != null && (c589820My1 = itemData.C) != null && (abilityManager = this.e) != null && (abstractC586850MtE = (AbstractC586850MtE) abilityManager.getAbility(AbstractC586850MtE.class)) != null) {
            int iLIZ = abstractC586850MtE.LIZ();
            int i = c589820My1.a;
            if (iLIZ == i && i != this.T && c589820My1.b == 0) {
                this.T = i;
                abstractC586850MtE.LIZIZ();
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean zOnInterceptTouchEvent;
        if (this.x) {
            zOnInterceptTouchEvent = true;
        } else {
            zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.hy.lis.v.ech", "com_bytedance_android_ec_hybrid_list_view_ECHybridRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.hy.lis.v.ech", "com_bytedance_android_ec_hybrid_list_view_ECHybridRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setCurrentListOnScreen(boolean z) {
        this.s = Boolean.valueOf(z);
        if (z && this.f5316t && (!this.u.isEmpty())) {
            LJJJ(new Function1<BaseViewHolder, Unit>() { // from class: com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView.setCurrentListOnScreen.1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(BaseViewHolder baseViewHolder) throws Throwable {
                    BaseViewHolder it = baseViewHolder;
                    Intrinsics.checkNotNullParameter(it, "it");
                    ECHybridListItemVO itemData = it.getItemData();
                    if (itemData != null) {
                        ECHybridRecyclerView eCHybridRecyclerView = ECHybridRecyclerView.this;
                        if (((ArrayList) eCHybridRecyclerView.u).contains(itemData)) {
                            eCHybridRecyclerView.LJJJLIIL(it);
                        }
                    }
                    return Unit.INSTANCE;
                }
            });
            this.f5316t = false;
            ((ArrayList) this.u).clear();
        }
    }

    public final Pair<Integer, Integer> LJJIJ(RecyclerView.LayoutManager layoutManager) {
        int iIntValue;
        int size;
        RecyclerView.ViewHolder childViewHolder;
        Integer numValueOf;
        VirtualLayoutManager virtualLayoutManager;
        List<View> fixedViews;
        RecyclerView.ViewHolder childViewHolder2;
        Integer numValueOf2;
        int iIntValue2 = 0;
        View childAt = getChildAt(0);
        if (childAt != null && (childViewHolder2 = getChildViewHolder(childAt)) != null && (numValueOf2 = Integer.valueOf(childViewHolder2.getAdapterPosition())) != null) {
            iIntValue = numValueOf2.intValue();
        } else {
            iIntValue = 0;
        }
        if ((layoutManager instanceof VirtualLayoutManager) && (virtualLayoutManager = (VirtualLayoutManager) layoutManager) != null && (fixedViews = virtualLayoutManager.getFixedViews()) != null) {
            size = fixedViews.size();
        } else {
            size = 0;
        }
        View childAt2 = getChildAt((getChildCount() - 1) - size);
        if (childAt2 != null && (childViewHolder = getChildViewHolder(childAt2)) != null && (numValueOf = Integer.valueOf(childViewHolder.getAdapterPosition())) != null) {
            iIntValue2 = numValueOf.intValue();
        }
        return TuplesKt.to(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder LJJIJIIJI(int r7) {
        /*
            r6 = this;
            r4 = 0
            com.bytedance.android.ec.vlayout.VirtualLayoutManager r0 = r6.getLayoutManager()     // Catch: java.lang.Throwable -> L1d
            if (r0 == 0) goto L1b
            android.view.View r0 = r0.findViewByPosition(r7)     // Catch: java.lang.Throwable -> L1d
            if (r0 == 0) goto L1b
            androidx.recyclerview.widget.RecyclerView$ViewHolder r5 = r6.getChildViewHolder(r0)     // Catch: java.lang.Throwable -> L1d
            boolean r0 = r5 instanceof com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder     // Catch: java.lang.Throwable -> L1d
            if (r0 == 0) goto L1b
            com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder r5 = (com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder) r5     // Catch: java.lang.Throwable -> L1d
        L17:
            kotlin.Result.m1866constructorimpl(r5)     // Catch: java.lang.Throwable -> L1d
            goto L30
        L1b:
            r5 = r4
            goto L17
        L1d:
            r5 = move-exception
            java.lang.String r3 = "c.b.a.e.hy.lis.v.ech"
            java.lang.String r2 = "gvholatpos"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r3, r2, r1, r0)
            java.lang.Object r5 = kotlin.ResultKt.createFailure(r5)
            kotlin.Result.m1866constructorimpl(r5)
        L30:
            java.lang.Throwable r3 = kotlin.Result.m1869exceptionOrNullimpl(r5)
            if (r3 == 0) goto L5f
            kotlin.Lazy r0 = com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil.LIZ
            X.0N3o r2 = X.C591970N3o.LIZIZ
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "getViewHolderAtPosition error index:"
            r1.<init>(r0)
            r1.append(r7)
            java.lang.String r0 = " childCount:"
            r1.append(r0)
            int r0 = r6.getChildCount()
            r1.append(r0)
            java.lang.String r0 = " throwable:"
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = r1.toString()
            com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil.LIZIZ(r2, r0)
        L5f:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r5)
            if (r0 != 0) goto L66
            r4 = r5
        L66:
            com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder r4 = (com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder) r4
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView.LJJIJIIJI(int):com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder");
    }

    public final void LJJIJLIJ(BaseViewHolder baseViewHolder) {
        Integer numLJIIJ;
        ECHybridListItemVO itemData;
        if (baseViewHolder != null && (numLJIIJ = getAutoplayConfig().LJIIJ()) != null) {
            int iIntValue = numLJIIJ.intValue();
            BaseViewHolder baseViewHolderLJJIJIIJI = LJJIJIIJI(baseViewHolder.getAdapterPosition() + 1);
            if (baseViewHolderLJJIJIIJI != null && (itemData = baseViewHolderLJJIJIIJI.getItemData()) != null && itemData.k) {
                int i = this.G;
                if (i >= 0 && i <= iIntValue) {
                    return;
                }
                View itemView = baseViewHolder.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                View itemView2 = baseViewHolderLJJIJIIJI.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                Lazy lazy = CommonUtilKt.LIZ;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(itemView, new int[2]);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(itemView2, new int[2]);
                if (Math.abs(r1[1] - r0[1]) >= baseViewHolder.itemView.getHeight() * 0.25d) {
                    return;
                }
                LJJIIJ();
                LJJIIJZLJL(baseViewHolder, Integer.valueOf(iIntValue));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJJ(Function1<? super BaseViewHolder, Unit> operator) {
        List<View> fixedViews;
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(operator, "operator");
        Iterator<T> it = LJJIIZI().iterator();
        while (it.hasNext()) {
            operator.invoke(it.next());
        }
        VirtualLayoutManager layoutManager = getLayoutManager();
        if (layoutManager != null && (fixedViews = layoutManager.getFixedViews()) != null) {
            for (View view : fixedViews) {
                VirtualLayoutManager layoutManager2 = getLayoutManager();
                RecyclerView.ViewHolder childViewHolder = null;
                if (layoutManager2 != null && (recyclerView = layoutManager2.s) != null) {
                    childViewHolder = recyclerView.getChildViewHolder(view);
                }
                if ((childViewHolder instanceof BaseViewHolder) && childViewHolder != null) {
                    operator.invoke(childViewHolder);
                }
            }
        }
    }

    public final boolean LJJJLL(BaseViewHolder baseViewHolder) throws Throwable {
        if (baseViewHolder == null) {
            return false;
        }
        View view = baseViewHolder.itemView;
        if (view != null) {
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(view, iArr);
            if (iArr[1] < getWindowHeight()) {
                LJJJLIIL(baseViewHolder);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("trigger card on show, cardIndex = ");
                sb.append(baseViewHolder.getAdapterPosition());
                StringBuilderCache.release(sb);
                return true;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("can not trigger card on show, cardIndex = ");
        sb2.append(baseViewHolder.getAdapterPosition());
        StringBuilderCache.release(sb2);
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        String first;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Pair<String, String> dispatchDrawTimeKeys = getDispatchDrawTimeKeys();
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        String second = null;
        if (iHybridHostServiceObtainECHostService != null) {
            if (dispatchDrawTimeKeys != null) {
                first = dispatchDrawTimeKeys.getFirst();
            } else {
                first = null;
            }
            iHybridHostServiceObtainECHostService.recordPerformanceTimestamp(first);
        }
        super.dispatchDraw(canvas);
        if (this.p) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.q = Long.valueOf(jCurrentTimeMillis);
            this.r.put(getAdapter().q, Long.valueOf(jCurrentTimeMillis));
            Lazy lazy = ECMallLogUtil.LIZ;
            C0NFR c0nfr = C0NFR.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ECHybridRecyclerView#dispatchDraw(), dataFlag = ");
            sb.append(getAdapter().q);
            sb.append(", timestamp = ");
            sb.append(jCurrentTimeMillis);
            ECMallLogUtil.LIZLLL(c0nfr, StringBuilderCache.release(sb));
            this.p = false;
        }
        if (iHybridHostServiceObtainECHostService != null) {
            if (dispatchDrawTimeKeys != null) {
                second = dispatchDrawTimeKeys.getSecond();
            }
            iHybridHostServiceObtainECHostService.recordPerformanceTimestamp(second);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v26, types: [com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView$cardClickSubscriber$1] */
    public ECHybridRecyclerView(final Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(90));
        this.j = new LinkedHashMap();
        this.r = new LinkedHashMap();
        this.u = new ArrayList();
        this.v = new ECHybridRecyclerView$firstPageVisibilityChangeCompensate$1(new Ref.BooleanRef(), this);
        this.w = 0.8d;
        this.A = new LinkedHashMap();
        this.B = new SortedListWithPosition();
        this.C = new SortedListWithPosition();
        this.G = -1;
        this.I = new LinkedHashSet();
        this.f5313J = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(context, 4));
        this.P = new ArrayList();
        this.Q = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(88));
        this.S = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(89));
        this.T = -1;
        this.V = new ArrayList();
        this.W = new ECJsEventSubscriber() { // from class: com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView$cardClickSubscriber$1
            @Override // com.bytedance.android.ec.hybrid.card.event.ECJsEventSubscriber
            public void onReceiveJsEvent(ECJs2NativeEvent jsEvent) {
                Boolean bool;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                Map<String, Object> params = jsEvent.getParams();
                Object objLJ = null;
                if (params != null) {
                    objLJ = CommonUtilKt.LJ(Boolean.FALSE, "enable", params);
                }
                if ((objLJ instanceof Boolean) && (bool = (Boolean) objLJ) != null && bool.booleanValue()) {
                    this.LIZ.LJJJ(AFLambdaS368S0000000_14.get$arr$(11));
                }
            }
        };
        setLayoutManager(new ECVirtualLayoutManager(context));
        VirtualLayoutManager layoutManager = getLayoutManager();
        if (layoutManager != null) {
            layoutManager.F = new InterfaceC594240NCh() { // from class: X.0Myl
                @Override // X.InterfaceC594240NCh
                public final View generateLayoutView(Context it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new FrameLayout(context);
                }
            };
        }
        this.H0 = -1;
    }

    public final void LJJJLIIL(final BaseViewHolder baseViewHolder) throws Throwable {
        Object objCreateFailure;
        final int iIntValue;
        final int indexInSectionByPosition;
        IDataResolver iDataResolver;
        final ECHybridListItemVO itemData = baseViewHolder.getItemData();
        if (itemData != null) {
            Object obj = null;
            try {
                VirtualLayoutManager layoutManager = getLayoutManager();
                if (layoutManager != null) {
                    objCreateFailure = Integer.valueOf(layoutManager.findLastVisibleItemPosition());
                } else {
                    objCreateFailure = null;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.hy.lis.v.ech", "tricaros", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                Lazy lazy = ECMallLogUtil.LIZ;
                C589380MxJ c589380MxJ = C589380MxJ.LIZIZ;
                String message = thM1869exceptionOrNullimpl.getMessage();
                if (message == null) {
                    message = "";
                }
                ECMallLogUtil.LIZIZ(c589380MxJ, message);
                if (HybridAppInfoService.INSTANCE.isLocalTest()) {
                    throw thM1869exceptionOrNullimpl;
                }
            }
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            Integer num = (Integer) obj;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            final int adapterPosition = baseViewHolder.getAdapterPosition();
            AbilityManager abilityManager = this.e;
            if (abilityManager != null && (iDataResolver = (IDataResolver) abilityManager.getAbility(IDataResolver.class)) != null) {
                indexInSectionByPosition = iDataResolver.getIndexInSectionByPosition(baseViewHolder.getAdapterPosition());
            } else {
                indexInSectionByPosition = 0;
            }
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            Runnable runnable = new Runnable() { // from class: X.0MyP
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    CardOnShowMonitorAbility cardOnShowMonitorAbility;
                    AbilityManager abilityManager2 = this.a.getAbilityManager();
                    if (abilityManager2 != null && (cardOnShowMonitorAbility = (CardOnShowMonitorAbility) abilityManager2.getAbility(CardOnShowMonitorAbility.class)) != null) {
                        cardOnShowMonitorAbility.DM(baseViewHolder, itemData, adapterPosition, indexInSectionByPosition, iIntValue, booleanRef.element);
                    }
                }
            };
            if (itemData.getTrackData() != null) {
                runnable.run();
            } else {
                booleanRef.element = true;
                ((ArrayList) this.V).add(runnable);
            }
        }
        baseViewHolder.onShow();
        baseViewHolder.setShowing(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x006b  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean canScrollVertically(int r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 247
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView.canScrollVertically(int):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0137  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJJJJLL(int r7) {
        /*
            Method dump skipped, instructions count: 330
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView.LJJJJLL(int):boolean");
    }

    public final void LJJJJLI(final long j, final ECFMPLynxLoadResult eCFMPLynxLoadResult) {
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0Myj
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                List<Function2<Long, ECFMPLynxLoadResult, Unit>> allLynxCardEndCallbacks = this.a.getAllLynxCardEndCallbacks();
                if (allLynxCardEndCallbacks != null) {
                    long j2 = j;
                    ECFMPLynxLoadResult eCFMPLynxLoadResult2 = eCFMPLynxLoadResult;
                    Iterator<T> it = allLynxCardEndCallbacks.iterator();
                    while (it.hasNext()) {
                        ((Function2) it.next()).invoke(Long.valueOf(j2), eCFMPLynxLoadResult2);
                    }
                }
            }
        });
        Lazy lazy = ECMallLogUtil.LIZ;
        C591970N3o c591970N3o = C591970N3o.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("all lynx card end: ");
        sb.append(eCFMPLynxLoadResult);
        ECMallLogUtil.LIZLLL(c591970N3o, StringBuilderCache.release(sb));
    }

    public final void LJJJJZI(BaseViewHolder baseViewHolder, boolean z) {
        CountDownTimer countDownTimerRemove;
        if (baseViewHolder.getPlayState() == IHybridListViewHolder.ECCardPlayState.PLAYING || baseViewHolder.k) {
            baseViewHolder.stopVideo();
            if (z && (countDownTimerRemove = this.j.remove(baseViewHolder)) != null) {
                countDownTimerRemove.cancel();
            }
        }
    }

    public final void LJJIIJZLJL(final BaseViewHolder baseViewHolder, Integer num) {
        int iIntValue;
        ECHybridListItemVO itemData;
        if (this.K == null) {
            if ((num != null || ((itemData = baseViewHolder.getItemData()) != null && (num = itemData.l) != null)) && (iIntValue = num.intValue()) > 0) {
                final long j = iIntValue * 1000;
                this.K = new CountDownTimer(j) { // from class: X.0Mym
                    public AsyncContext _async_context;

                    @Override // android.os.CountDownTimer
                    public final void onFinish() {
                        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                        try {
                            this.LIZ.LJJIIJ();
                            baseViewHolder.stopVideo();
                            baseViewHolder.onVideoComplete();
                        } finally {
                            CallbackContextCarrier.restore(zReplay);
                        }
                    }

                    @Override // android.os.CountDownTimer
                    public final void onTick(long j2) {
                        this.LIZ.G = ((int) j2) / 1000;
                    }
                };
            }
            CountDownTimer countDownTimer = this.K;
            if (countDownTimer != null) {
                CallbackContextCarrier.captureAndSet(countDownTimer);
                countDownTimer.start();
                this.L = true;
            }
        }
    }

    public final void LJJJJ(BaseViewHolder baseViewHolder, boolean z) {
        if (baseViewHolder.getPlayState() == IHybridListViewHolder.ECCardPlayState.IDLE && baseViewHolder.itemView.getVisibility() == 0) {
            baseViewHolder.LLLILZLLLI(Long.valueOf(this.V0));
            if (z) {
                LinkedHashMap linkedHashMap = (LinkedHashMap) this.j;
                if (linkedHashMap.get(baseViewHolder) == null) {
                    linkedHashMap.put(baseViewHolder, LJJIIZ(baseViewHolder));
                }
            } else {
                LJJIIJ();
                LJJIIJZLJL(baseViewHolder, null);
            }
        }
        LJJJJI(baseViewHolder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final boolean fling(int i, int i2) {
        Integer numLJFF;
        Float fLIZLLL;
        Float fLIZJ;
        C590240Myh c590240Myh = this.R;
        if (c590240Myh == null) {
            return super.fling(i, i2);
        }
        float fFloatValue = 1.0f;
        Integer numLIZIZ = c590240Myh.LIZIZ();
        if (numLIZIZ != null && i2 < numLIZIZ.intValue()) {
            float f = i2;
            C590240Myh c590240Myh2 = this.R;
            if (c590240Myh2 != null && (fLIZJ = c590240Myh2.LIZJ()) != null) {
                fFloatValue = fLIZJ.floatValue();
            }
            return super.fling(i, Math.max(i2, (int) (f * fFloatValue)));
        }
        C590240Myh c590240Myh3 = this.R;
        Integer numLJ = null;
        if (c590240Myh3 != null) {
            numLJFF = c590240Myh3.LJFF();
        } else {
            numLJFF = null;
        }
        C590240Myh c590240Myh4 = this.R;
        if (c590240Myh4 != null) {
            numLJ = c590240Myh4.LJ();
        }
        if (numLJFF != null && numLJ != null) {
            int iIntValue = numLJ.intValue();
            if (i2 > numLJFF.intValue()) {
                if (iIntValue <= 0) {
                    iIntValue = getMaxFlingVelocity();
                }
                float f2 = i2;
                C590240Myh c590240Myh5 = this.R;
                if (c590240Myh5 != null && (fLIZLLL = c590240Myh5.LIZLLL()) != null) {
                    fFloatValue = fLIZLLL.floatValue();
                }
                return super.fling(i, Math.max(-iIntValue, Math.min((int) (f2 * fFloatValue), iIntValue)));
            }
        }
        return super.fling(i, i2);
    }

    public final void LJJIJIL(Integer num, Function1<? super BaseViewHolder, Unit> function1) {
        LJJJ(function1);
        if ((num == null || num.intValue() == 0) && Intrinsics.areEqual(getAutoplayConfig().LIZ(), Boolean.TRUE) && getAutoplayConfig().LJFF() == null) {
            Double dLIZJ = getAutoplayConfig().LIZJ();
            if ((!this.A.isEmpty()) && this.f5314O == null && dLIZJ != null) {
                Map<BaseViewHolder, Double> map = this.A;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                    if (((Number) entry.getValue()).doubleValue() >= dLIZJ.doubleValue()) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                BaseViewHolder baseViewHolder = (BaseViewHolder) CollectionsKt___CollectionsKt.firstOrNull(linkedHashMap.keySet());
                if (baseViewHolder != null || (baseViewHolder = (BaseViewHolder) CollectionsKt___CollectionsKt.firstOrNull(((LinkedHashMap) this.A).keySet())) != null) {
                    this.A.remove(baseViewHolder);
                    LJJJJ(baseViewHolder, false);
                }
                Iterator it = ((LinkedHashMap) this.A).keySet().iterator();
                while (it.hasNext()) {
                    LJJJJZI((BaseViewHolder) it.next(), false);
                }
            }
            LJJIJLIJ(this.f5314O);
        }
    }

    public void LJJIL(int i, int i2) throws Throwable {
        AbilityManager abilityManager;
        LoadMoreAbility loadMoreAbility;
        AbilityManager abilityManager2;
        LoadMoreAbility loadMoreAbility2;
        Pair<Integer, Integer> pairLJJIJ = LJJIJ(getLayoutManager());
        int iIntValue = pairLJJIJ.getFirst().intValue();
        int iIntValue2 = pairLJJIJ.getSecond().intValue();
        this.H0 = iIntValue;
        if (iIntValue <= iIntValue2) {
            while (true) {
                BaseViewHolder baseViewHolderLJJIJIIJI = LJJIJIIJI(iIntValue);
                if (baseViewHolderLJJIJIIJI != null && baseViewHolderLJJIJIIJI.needScrollEvent()) {
                    baseViewHolderLJJIJIIJI.onListScroll(i, i2, baseViewHolderLJJIJIIJI.getExposurePercent());
                }
                if (iIntValue == iIntValue2) {
                    break;
                } else {
                    iIntValue++;
                }
            }
        }
        if (i == 0 && i2 == 0) {
            ListEngineOptConfig listEngineOptConfig = this.d;
            if ((listEngineOptConfig == null || listEngineOptConfig.LJI == null || (listEngineOptConfig != null && Intrinsics.areEqual(listEngineOptConfig.LJI, Boolean.FALSE))) && LJJJJLL(iIntValue2) && LJJIJIIJI(iIntValue2) != null && (abilityManager2 = this.e) != null && (loadMoreAbility2 = (LoadMoreAbility) abilityManager2.getAbility(LoadMoreAbility.class)) != null) {
                loadMoreAbility2.loadMore();
            }
        } else if (LJJJJLL(iIntValue2) && LJJIJIIJI(iIntValue2) != null && (abilityManager = this.e) != null && (loadMoreAbility = (LoadMoreAbility) abilityManager.getAbility(LoadMoreAbility.class)) != null) {
            loadMoreAbility.loadMore();
        }
        if (Intrinsics.areEqual(getAutoplayConfig().LJIIIZ(), Boolean.TRUE) && (i != 0 || i2 != 0)) {
            LJJIJL();
        }
        LJJIII();
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0179, code lost:
    
        r1 = ((java.util.LinkedHashMap) r11.A).keySet().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0189, code lost:
    
        if (r1.hasNext() == false) goto L152;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x018b, code lost:
    
        LJJJJZI((com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder) r1.next(), false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0195, code lost:
    
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0197, code lost:
    
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0199, code lost:
    
        LJJJJ(r12, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x019c, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x019d, code lost:
    
        r11.A.put(r12, java.lang.Double.valueOf(r7.LIZ));
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x01a8, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x01a9, code lost:
    
        LJJJJ(r12, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x01ac, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x01ad, code lost:
    
        LJJJJZI(r12, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x01b0, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00b5, code lost:
    
        if (r7.LIZ > r3) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00b9, code lost:
    
        if (r11.U != null) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00bb, code lost:
    
        r1 = getAdapter().d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00c1, code lost:
    
        if (r1 == null) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00c3, code lost:
    
        r0 = r1.LIZLLL(0, "favorite_section");
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00c9, code lost:
    
        if (r0 == null) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00cb, code lost:
    
        r1 = r0.P;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00cd, code lost:
    
        if (r1 == null) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00d1, code lost:
    
        if ((r1 instanceof com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder) == false) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00d3, code lost:
    
        r1 = (androidx.recyclerview.widget.RecyclerView.ViewHolder) r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00d5, code lost:
    
        if (r1 == null) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00d7, code lost:
    
        r0 = java.lang.Integer.valueOf(r1.getAdapterPosition());
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00df, code lost:
    
        r11.U = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00e1, code lost:
    
        r0 = r11.U;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00e3, code lost:
    
        if (r0 == null) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00e5, code lost:
    
        r3 = r0.intValue();
        r1 = r3 + 1;
        r0 = r12.getAdapterPosition();
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00ef, code lost:
    
        if (r3 > r0) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00f1, code lost:
    
        if (r0 > r1) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00ff, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(getAutoplayConfig().LJII(), r9) == false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0101, code lost:
    
        LJJJJ(r12, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0104, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0105, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0111, code lost:
    
        if (r0 > r3) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0122, code lost:
    
        r5 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0123, code lost:
    
        r0 = getAutoplayConfig().LIZJ();
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x012b, code lost:
    
        if (r0 == null) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x012d, code lost:
    
        r9 = r0.doubleValue();
        r0 = getAutoplayConfig().LIZIZ();
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0139, code lost:
    
        if (r0 == null) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x013b, code lost:
    
        r8 = r0.intValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0147, code lost:
    
        if (getAutoplayConfig().LJI() == null) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0149, code lost:
    
        if (r5 == false) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x014b, code lost:
    
        r0 = getAutoplayConfig().LJI();
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0153, code lost:
    
        if (r0 == null) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0155, code lost:
    
        r8 = r0.intValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0159, code lost:
    
        r4 = java.lang.System.currentTimeMillis();
        r0 = r12.getItemData();
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0161, code lost:
    
        if (r0 == null) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0163, code lost:
    
        r2 = r0.M;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0169, code lost:
    
        if (r7.LIZ < r9) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x016b, code lost:
    
        if (r2 == null) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0177, code lost:
    
        if ((r4 - r2.longValue()) >= (r8 * 1000)) goto L108;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJIIJIL(com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 564
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView.LJJIJIIJIL(com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, boolean):void");
    }

    public final void LJJIZ(final boolean z, final String source, final boolean z2, final boolean z3) {
        boolean z4;
        InterfaceC590270Myk interfaceC590270Myk;
        Intrinsics.checkNotNullParameter(source, "source");
        if (!z2 && !z3) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (Intrinsics.areEqual(source, "page")) {
            if (z) {
                AbilityManager abilityManager = this.e;
                if (abilityManager != null && (interfaceC590270Myk = (InterfaceC590270Myk) abilityManager.getAbility(InterfaceC590270Myk.class)) != null) {
                    interfaceC590270Myk.LIZJ();
                }
                if (getAutoplayConfig().LJIIL(this.g)) {
                    LJJIJL();
                } else {
                    LJJJJIZL();
                    LJJIJIL(null, new Function1<BaseViewHolder, Unit>() { // from class: com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView$onPageVisibleChange$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(BaseViewHolder baseViewHolder) {
                            BaseViewHolder it = baseViewHolder;
                            Intrinsics.checkNotNullParameter(it, "it");
                            ECHybridRecyclerView eCHybridRecyclerView = this.this$0;
                            if (eCHybridRecyclerView.k) {
                                eCHybridRecyclerView.LJJIJIIJIL(it, false);
                            }
                            return Unit.INSTANCE;
                        }
                    });
                    if (!this.f && z4) {
                        LJJIJIL(null, new Function1<BaseViewHolder, Unit>() { // from class: com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView$onPageVisibleChange$2
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(BaseViewHolder baseViewHolder) {
                                BaseViewHolder it = baseViewHolder;
                                Intrinsics.checkNotNullParameter(it, "it");
                                ECHybridRecyclerView eCHybridRecyclerView = this.this$0;
                                if (eCHybridRecyclerView.k) {
                                    eCHybridRecyclerView.LJJIJIIJIL(it, true);
                                }
                                return Unit.INSTANCE;
                            }
                        });
                    }
                }
            } else {
                LJJJJZ();
            }
        }
        LJJJ(new Function1<BaseViewHolder, Unit>() { // from class: com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView$onPageVisibleChange$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BaseViewHolder baseViewHolder) {
                String str;
                BaseViewHolder it = baseViewHolder;
                Intrinsics.checkNotNullParameter(it, "it");
                if (z2) {
                    str = "top_tab";
                } else if (z3) {
                    str = "bottom_tab";
                } else if (Intrinsics.areEqual(source, "page")) {
                    str = "other";
                } else {
                    str = "";
                }
                it.onPageVisibleChange(z, source, str);
                return Unit.INSTANCE;
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(final boolean z, final int i, final int i2, final int i3, final int i4) {
        final IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        final Pair<String, String> layoutTimeKeys = getLayoutTimeKeys();
        C5643021u.LIZIZ(new Function0<Unit>() { // from class: com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView.onLayout.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                String first;
                IHybridHostService iHybridHostService = iHybridHostServiceObtainECHostService;
                String second = null;
                if (iHybridHostService != null) {
                    Pair<String, String> pair = layoutTimeKeys;
                    if (pair != null) {
                        first = pair.getFirst();
                    } else {
                        first = null;
                    }
                    iHybridHostService.recordPerformanceTimestamp(first);
                }
                ECHybridRecyclerView.super.onLayout(z, i, i2, i3, i4);
                IHybridHostService iHybridHostService2 = iHybridHostServiceObtainECHostService;
                if (iHybridHostService2 != null) {
                    Pair<String, String> pair2 = layoutTimeKeys;
                    if (pair2 != null) {
                        second = pair2.getSecond();
                    }
                    iHybridHostService2.recordPerformanceTimestamp(second);
                }
                return Unit.INSTANCE;
            }
        });
    }
}
