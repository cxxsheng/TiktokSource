package com.bytedance.android.ec.hybrid.list;

import X.AbstractC586850MtE;
import X.AbstractC589180Mwz;
import X.AbstractRunnableC590370Myu;
import X.C01F5;
import X.C588070MvC;
import X.C589210Mx2;
import X.C589350MxG;
import X.C589890My8;
import X.C590350Mys;
import X.C591970N3o;
import X.C619400OBb;
import X.C619610OBw;
import X.InterfaceC586780Mt7;
import X.InterfaceC589880My7;
import X.InterfaceC590130MyW;
import X.RunnableC590170Mya;
import Y.ACallableS5S1000000_14;
import android.content.Context;
import android.os.CountDownTimer;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.card.event.ECEventCenter;
import com.bytedance.android.ec.hybrid.data.entity.ECPreloadConfigItemV3;
import com.bytedance.android.ec.hybrid.list.ECHybridListEngine;
import com.bytedance.android.ec.hybrid.list.ListEngineOptConfig;
import com.bytedance.android.ec.hybrid.list.ability.AbilityManager;
import com.bytedance.android.ec.hybrid.list.ability.DataResolver;
import com.bytedance.android.ec.hybrid.list.ability.IAbility;
import com.bytedance.android.ec.hybrid.list.ability.IDataResolver;
import com.bytedance.android.ec.hybrid.list.ability.IListDataAbility;
import com.bytedance.android.ec.hybrid.list.ability.ModelTransformer;
import com.bytedance.android.ec.hybrid.list.ability.SimpleViewHolderCreator;
import com.bytedance.android.ec.hybrid.list.ability.ViewHolderCreator;
import com.bytedance.android.ec.hybrid.list.ability.impl.ListDataPool;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridHolderUpdateParams;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridItemDataShrinkHelper;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListSectionVO;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO;
import com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder;
import com.bytedance.android.ec.hybrid.list.holder.ECLynxCardHolder;
import com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder;
import com.bytedance.android.ec.hybrid.list.util.CommonUtilKt;
import com.bytedance.android.ec.hybrid.list.util.ECFMPLynxLoadResult;
import com.bytedance.android.ec.hybrid.list.util.ECHybridListSession;
import com.bytedance.android.ec.hybrid.list.view.ECHybridListContainer;
import com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView;
import com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView$start$1;
import com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView$stop$1;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.ec.hybrid.monitor.HybridMonitorSceneWrapper;
import com.bytedance.android.ec.hybrid.monitor.HybridRecyclerViewPerformanceMonitor;
import com.bytedance.android.ec.hybrid.tools.TransitionAnimationHelper;
import com.bytedance.android.ec.vlayout.LayoutHelper;
import com.bytedance.android.ec.vlayout.layout.StickyLayoutHelper;
import com.bytedance.common.utility.Logger;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS487S0200000_14;
import kotlin.jvm.internal.ALambdaS539S0200000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes7.dex */
public final class ECHybridListEngine implements AbilityManager, InterfaceC589880My7 {
    public static final Companion Companion = new Companion();
    public static final HashMap<String, ViewHolderCreator> LJIJJ = new HashMap<>();
    public static final HashMap<Integer, ModelTransformer> LJIJJLI = new HashMap<>();
    public final String LIZ;
    public final LifecycleOwner LIZIZ;
    public final HashMap<Class<? extends Object>, Object> LIZJ;
    public final ECHybridListAdapter LIZLLL;
    public final ECHybridRecyclerView LJ;
    public final DataResolver LJFF;
    public ECHybridItemDataShrinkHelper LJI;
    public Pair<Integer, Integer> LJII;
    public Pair<Integer, Integer> LJIIIIZZ;
    public final C589210Mx2 LJIIIZ;
    public ECHybridListSession LJIIJ;
    public List<Function3<Long, Long, ECFMPLynxLoadResult, Unit>> LJIIJJI;
    public List<Function2<Long, ECFMPLynxLoadResult, Unit>> LJIIL;
    public List<Function2<RecyclerView, Integer, Unit>> LJIILIIL;
    public HybridMonitorSceneWrapper LJIILJJIL;
    public Function2<? super String, ? super Boolean, Unit> LJIILL;
    public Function3<? super String, ? super Boolean, ? super Boolean, Unit> LJIILLIIL;
    public boolean LJIIZILJ;
    public Function1<? super ECHybridHolderUpdateParams, Unit> LJIJ;
    public boolean LJIJI;

    public interface IStickySectionStateChangedListener {
        void onStickySectionStateChanged(BaseViewHolder baseViewHolder, int i, String str, boolean z);
    }

    public ECHybridListEngine() {
        throw null;
    }

    public final ECHybridListAdapter getAdapter() {
        return this.LIZLLL;
    }

    public final ECHybridRecyclerView getRecyclerView() {
        return this.LJ;
    }

    public final String getSceneId() {
        return this.LIZ;
    }

    @Override // X.InterfaceC589880My7
    public final int LJII() {
        return this.LJ.getScrollState();
    }

    public final ECHybridListVO getData() {
        return this.LJFF.i;
    }

    public final int getRealItemCount() {
        ArrayList<ECHybridListItemVO> arrayList = this.LJFF.k;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    public final void LIZIZ() {
        C589210Mx2 c589210Mx2 = this.LJIIIZ;
        c589210Mx2.getClass();
        Logger.debug();
        if (!c589210Mx2.LIZIZ) {
            Looper.myQueue().removeIdleHandler(c589210Mx2.LIZJ);
            Looper.myQueue().addIdleHandler(c589210Mx2.LIZJ);
            c589210Mx2.LIZIZ = true;
        }
    }

    public static final class Builder {
        public final Context LIZ;
        public final String LIZIZ;
        public final HashMap<Class<? extends Object>, Object> LIZJ;
        public ECHybridListContainer LIZLLL;
        public LifecycleOwner LJ;
        public int LJFF;
        public HybridMonitorSceneWrapper LJI;
        public ECHybridListSession LJII;
        public final List<Function3<Long, Long, ECFMPLynxLoadResult, Unit>> LJIIIIZZ;
        public final List<Function2<Long, ECFMPLynxLoadResult, Unit>> LJIIIZ;
        public final List<Function2<RecyclerView, Integer, Unit>> LJIIJ;
        public Function2<? super String, ? super Boolean, Unit> LJIIJJI;
        public Function3<? super String, ? super Boolean, ? super Boolean, Unit> LJIIL;
        public Function1<? super ECHybridHolderUpdateParams, Unit> LJIILIIL;
        public boolean LJIILJJIL;
        public ListEngineOptConfig LJIILL;
        public final List<Function1<String, Unit>> LJIILLIIL;

        public final ECHybridListEngine build() {
            if (this.LIZLLL != null && this.LJ != null) {
                Context context = this.LIZ;
                String str = this.LIZIZ;
                ECHybridListContainer eCHybridListContainer = this.LIZLLL;
                Intrinsics.checkNotNull(eCHybridListContainer);
                LifecycleOwner lifecycleOwner = this.LJ;
                Intrinsics.checkNotNull(lifecycleOwner);
                ECHybridListEngine eCHybridListEngine = new ECHybridListEngine(context, str, eCHybridListContainer, lifecycleOwner, this.LIZJ);
                eCHybridListEngine.LJ.setEarlyCountForAutoLoad(this.LJFF);
                eCHybridListEngine.LJ.setListEngineOpt(this.LJIILL);
                HybridMonitorSceneWrapper hybridMonitorSceneWrapper = this.LJI;
                eCHybridListEngine.LJIILJJIL = hybridMonitorSceneWrapper;
                if (hybridMonitorSceneWrapper != null) {
                    ECHybridListSession eCHybridListSession = eCHybridListEngine.LJIIJ;
                    if (eCHybridListSession != null) {
                        eCHybridListSession.LIZ = hybridMonitorSceneWrapper;
                    }
                    eCHybridListEngine.LJ.addOnScrollListener(new HybridRecyclerViewPerformanceMonitor(hybridMonitorSceneWrapper));
                }
                ECHybridListSession eCHybridListSession2 = this.LJII;
                eCHybridListEngine.LJIIJ = eCHybridListSession2;
                eCHybridListEngine.LJ.setLoadSession(eCHybridListSession2);
                eCHybridListEngine.LJFF.f = new ECHybridListEngine$loadSession$1(eCHybridListEngine.LJ);
                eCHybridListEngine.LJFF.h = new ECHybridListEngine$loadSession$2(eCHybridListEngine.LJ);
                if (eCHybridListSession2 != null) {
                    eCHybridListSession2.LIZ = eCHybridListEngine.LJIILJJIL;
                }
                List<Function3<Long, Long, ECFMPLynxLoadResult, Unit>> list = this.LJIIIIZZ;
                eCHybridListEngine.LJIIJJI = list;
                eCHybridListEngine.LJ.setFirstScreenCallbacks(list);
                List<Function2<Long, ECFMPLynxLoadResult, Unit>> list2 = this.LJIIIZ;
                eCHybridListEngine.LJIIL = list2;
                eCHybridListEngine.LJ.setAllLynxCardEndCallbacks(list2);
                List<Function2<RecyclerView, Integer, Unit>> list3 = this.LJIIJ;
                eCHybridListEngine.LJIILIIL = list3;
                eCHybridListEngine.LJ.setScrollStateChangedCallbacks(list3);
                Function2<? super String, ? super Boolean, Unit> function2 = this.LJIIJJI;
                eCHybridListEngine.LJIILL = function2;
                if (function2 != null) {
                    eCHybridListEngine.LIZLLL.f5300m = function2;
                }
                Function3<? super String, ? super Boolean, ? super Boolean, Unit> function3 = this.LJIIL;
                eCHybridListEngine.LJIILLIIL = function3;
                if (function3 != null) {
                    eCHybridListEngine.LIZLLL.n = function3;
                }
                Function1<? super ECHybridHolderUpdateParams, Unit> function1 = this.LJIILIIL;
                eCHybridListEngine.LJIJ = function1;
                if (function1 != null) {
                    eCHybridListEngine.LIZLLL.o = function1;
                }
                eCHybridListEngine.LJIIZILJ = this.LJIILJJIL;
                eCHybridListEngine.LJFF.g = this.LJIILLIIL;
                return eCHybridListEngine;
            }
            throw new IllegalArgumentException("adapter is null or lifecycle is null");
        }

        public final Builder setEarlyCountForAutoLoad(int i) {
            this.LJFF = i;
            return this;
        }

        public final Builder bindLifecycle(LifecycleOwner life) {
            Intrinsics.checkNotNullParameter(life, "life");
            this.LJ = life;
            return this;
        }

        public final Builder bindView(ECHybridListContainer view) {
            Intrinsics.checkNotNullParameter(view, "view");
            this.LIZLLL = view;
            return this;
        }

        public final Builder setLoadSession(ECHybridListSession loadSession) {
            Intrinsics.checkNotNullParameter(loadSession, "loadSession");
            this.LJII = loadSession;
            return this;
        }

        public final Builder setPerformanceTraceMonitorScene(HybridMonitorSceneWrapper sceneWrapper) {
            Intrinsics.checkNotNullParameter(sceneWrapper, "sceneWrapper");
            this.LJI = sceneWrapper;
            return this;
        }

        public final Builder addFirstScreenCallback(Function3<? super Long, ? super Long, ? super ECFMPLynxLoadResult, Unit> callback) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            ((ArrayList) this.LJIIIIZZ).add(callback);
            return this;
        }

        public final Builder registerAbility(Class<? extends Object> clazz, Object ability) {
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            Intrinsics.checkNotNullParameter(ability, "ability");
            this.LIZJ.put(clazz, ability);
            return this;
        }

        public Builder(Context context, String sceneId) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(sceneId, "sceneId");
            this.LIZ = context;
            this.LIZIZ = sceneId;
            this.LIZJ = new HashMap<>();
            this.LJIIIIZZ = new ArrayList();
            this.LJIIIZ = new ArrayList();
            this.LJIIJ = new ArrayList();
            this.LJIILLIIL = new ArrayList();
        }
    }

    public final void LIZLLL() {
        String strName;
        boolean deleteOnDestroy;
        if (!this.LJIJI) {
            this.LJIJI = true;
            for (Map.Entry<Class<? extends Object>, Object> entry : this.LIZJ.entrySet()) {
                if (entry instanceof IAbility) {
                    ((IAbility) entry).release();
                }
            }
            this.LIZJ.clear();
            ECHybridListAdapter eCHybridListAdapter = this.LIZLLL;
            Iterator<BaseViewHolder> it = eCHybridListAdapter.g.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                BaseViewHolder next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                next.onRelease();
            }
            Iterator<Map.Entry<String, Stack<ECLynxCardHolder>>> it2 = eCHybridListAdapter.h.entrySet().iterator();
            while (it2.hasNext()) {
                Stack<ECLynxCardHolder> value = it2.next().getValue();
                if (!value.isEmpty()) {
                    Iterator<ECLynxCardHolder> it3 = value.iterator();
                    Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
                    while (it3.hasNext()) {
                        it3.next().onRelease();
                    }
                }
            }
            Iterator<Map.Entry<Integer, Stack<BaseViewHolder>>> it4 = eCHybridListAdapter.i.entrySet().iterator();
            while (it4.hasNext()) {
                Stack<BaseViewHolder> value2 = it4.next().getValue();
                if (!value2.isEmpty()) {
                    Iterator<BaseViewHolder> it5 = value2.iterator();
                    Intrinsics.checkNotNullExpressionValue(it5, "iterator(...)");
                    while (it5.hasNext()) {
                        it5.next().onRelease();
                    }
                }
            }
            eCHybridListAdapter.g.clear();
            ECHybridItemDataShrinkHelper eCHybridItemDataShrinkHelper = this.LJI;
            if (eCHybridItemDataShrinkHelper != null) {
                Keva keva = eCHybridItemDataShrinkHelper.LIZJ;
                if (keva != null) {
                    strName = keva.name();
                } else {
                    strName = null;
                }
                Boolean boolLIZIZ = eCHybridItemDataShrinkHelper.LIZ.LIZIZ();
                if (boolLIZIZ != null) {
                    deleteOnDestroy = boolLIZIZ.booleanValue();
                } else {
                    ECHybridItemDataShrinkHelper.LIZLLL.getClass();
                    deleteOnDestroy = ECHybridItemDataShrinkHelper.Companion.LIZJ().getDeleteOnDestroy();
                }
                if (deleteOnDestroy && strName != null && strName.length() > 0) {
                    eCHybridItemDataShrinkHelper.LIZJ = null;
                    Single.fromCallable(new ACallableS5S1000000_14(strName, 0)).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe();
                } else {
                    Keva keva2 = eCHybridItemDataShrinkHelper.LIZJ;
                    if (keva2 != null) {
                        keva2.clear();
                    }
                    eCHybridItemDataShrinkHelper.LIZJ = null;
                }
            }
            this.LJI = null;
        }
    }

    public final ECHybridListItemVO getDataByPosition(int i) {
        return this.LJFF.LJFF(i);
    }

    public final void removeItemAtPosition(int i) {
        this.LJFF.removeItemAtPosition(i);
    }

    @Override // com.bytedance.android.ec.hybrid.list.ability.AbilityManager
    public <T> T getAbility(Class<T> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return type.cast(this.LIZJ.get(type));
    }

    public final void setStickySectionStateChangedListener(IStickySectionStateChangedListener iStickySectionStateChangedListener) {
        DataResolver dataResolver = this.LJFF;
        dataResolver.f5302m = iStickySectionStateChangedListener;
        if (iStickySectionStateChangedListener == null) {
            List<LayoutHelper> layoutHelpers = dataResolver.c.getLayoutHelpers();
            Intrinsics.checkNotNullExpressionValue(layoutHelpers, "getLayoutHelpers(...)");
            ArrayList arrayList = new ArrayList();
            for (Object obj : layoutHelpers) {
                if (obj instanceof StickyLayoutHelper) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                StickyLayoutHelper stickyLayoutHelper = (StickyLayoutHelper) it.next();
                if ((stickyLayoutHelper instanceof StickyLayoutHelper) && stickyLayoutHelper != null) {
                    stickyLayoutHelper.LJIJI = null;
                }
            }
            return;
        }
        List<LayoutHelper> layoutHelpers2 = dataResolver.c.getLayoutHelpers();
        Intrinsics.checkNotNullExpressionValue(layoutHelpers2, "getLayoutHelpers(...)");
        dataResolver.LIZ(layoutHelpers2);
    }

    public final void updateData(ECHybridListVO listVO) {
        HashMap<String, ECHybridListVO.ECHybridListItemConfig> map;
        Intrinsics.checkNotNullParameter(listVO, "listVO");
        DataResolver dataResolver = this.LJFF;
        dataResolver.getClass();
        if (dataResolver.c.getLayoutHelpers().size() <= 1) {
            dataResolver.LJIIJ(listVO, true, "default");
            return;
        }
        HashMap<String, ECHybridListVO.ECHybridListItemConfig> itemConfigs = listVO.getItemConfigs();
        if (itemConfigs != null && (map = dataResolver.d) != null) {
            map.putAll(itemConfigs);
        }
        ArrayList<ECHybridListSectionVO> sections = listVO.getSections();
        if (sections != null) {
            Iterator<ECHybridListSectionVO> it = sections.iterator();
            while (it.hasNext()) {
                dataResolver.LJIIL(it.next(), null, null);
            }
        }
        dataResolver.p++;
    }

    public final void LIZJ(C588070MvC preload) {
        Intrinsics.checkNotNullParameter(preload, "preload");
        ECHybridListAdapter eCHybridListAdapter = this.LIZLLL;
        eCHybridListAdapter.getClass();
        List<C01F5> list = preload.LIZIZ;
        if (list != null) {
            for (Object obj : list) {
                if (!(!preload.LIZ.isEmpty())) {
                    obj.getClass();
                } else {
                    return;
                }
            }
        }
        List<C589350MxG> list2 = preload.LIZJ;
        if (list2 != null) {
            for (C589350MxG c589350MxG : list2) {
                if (!(!preload.LIZ.isEmpty())) {
                    Lazy lazy = ECMallLogUtil.LIZ;
                    C591970N3o c591970N3o = C591970N3o.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("preload lynx view ");
                    sb.append(c589350MxG.LIZ);
                    sb.append(", num is ");
                    sb.append(c589350MxG.LIZIZ);
                    ECMallLogUtil.LIZLLL(c591970N3o, StringBuilderCache.release(sb));
                    int i = c589350MxG.LIZIZ;
                    for (int i2 = 0; i2 < i; i2++) {
                        if (!(!preload.LIZ.isEmpty())) {
                            eCHybridListAdapter.LLLLLL(new ALambdaS487S0200000_14(eCHybridListAdapter, c589350MxG, 2), c589350MxG.LIZ, c589350MxG.LIZJ);
                        } else {
                            return;
                        }
                    }
                } else {
                    return;
                }
            }
        }
    }

    public final void appendData(ECHybridListVO listVO) {
        int size;
        ArrayList<ECHybridListSectionVO> arrayList;
        int size2;
        ArrayList<ECHybridListItemVO> arrayList2;
        C589890My8 c589890My8;
        Pair<List<LayoutHelper>, List<LayoutHelper>> pairLIZ;
        int iIndexOf;
        HashMap<String, ECHybridListVO.ECHybridListItemConfig> map;
        Intrinsics.checkNotNullParameter(listVO, "listVO");
        DataResolver dataResolver = this.LJFF;
        dataResolver.getClass();
        if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            EnsureManager.ensureNotReachHere("DataResolver#appendData(), it's risky to invoke on non-ui thread");
        }
        int size3 = 0;
        if (dataResolver.c.getLayoutHelpers().size() <= 1) {
            dataResolver.LJIIJ(listVO, true, "default");
            Function2<? super Integer, ? super Integer, Unit> function2 = dataResolver.h;
            if (function2 != null) {
                ArrayList<ECHybridListItemVO> arrayList3 = dataResolver.k;
                if (arrayList3 != null) {
                    size3 = arrayList3.size();
                }
                function2.invoke(0, Integer.valueOf(size3));
                return;
            }
            return;
        }
        ArrayList<ECHybridListItemVO> arrayList4 = dataResolver.k;
        if (arrayList4 != null) {
            size = arrayList4.size();
        } else {
            size = 0;
        }
        ArrayList arrayList5 = new ArrayList(dataResolver.c.getLayoutHelpers());
        HashMap<String, ECHybridListVO.ECHybridListItemConfig> itemConfigs = listVO.getItemConfigs();
        if (itemConfigs != null && (map = dataResolver.d) != null) {
            map.putAll(itemConfigs);
        }
        ArrayList<ECHybridListSectionVO> sections = listVO.getSections();
        if (sections == null || (arrayList = dataResolver.e) == null) {
            return;
        }
        Object objLast = CollectionsKt___CollectionsKt.last((List<? extends Object>) arrayList);
        ECHybridListSectionVO eCHybridListSectionVO = (ECHybridListSectionVO) CollectionsKt___CollectionsKt.first((List) sections);
        if (Intrinsics.areEqual(objLast, eCHybridListSectionVO)) {
            ArrayList<ECHybridListItemVO> items = eCHybridListSectionVO.getItems();
            if (items != null && (c589890My8 = (C589890My8) ((HashMap) dataResolver.l).get(objLast)) != null && (!c589890My8.LIZJ().isEmpty()) && (pairLIZ = c589890My8.LIZ(items)) != null) {
                ArrayList<ECHybridListItemVO> arrayList6 = dataResolver.k;
                if (arrayList6 != null) {
                    List<ECHybridListItemVO> realItems = eCHybridListSectionVO.getRealItems();
                    if (realItems == null) {
                        realItems = new ArrayList<>();
                    }
                    arrayList6.addAll(realItems);
                }
                List<LayoutHelper> first = pairLIZ.getFirst();
                int iIndexOf2 = arrayList5.indexOf(CollectionsKt___CollectionsKt.first((List) first));
                if (iIndexOf2 >= 0) {
                    Iterator<T> it = first.iterator();
                    while (it.hasNext()) {
                        arrayList5.remove(it.next());
                    }
                    arrayList5.addAll(iIndexOf2, pairLIZ.getSecond());
                    if ((!pairLIZ.getSecond().isEmpty()) && (iIndexOf = arrayList5.indexOf(CollectionsKt___CollectionsKt.last((List) pairLIZ.getSecond())) + 1) > 0) {
                        int size4 = arrayList5.size();
                        for (iIndexOf = arrayList5.indexOf(CollectionsKt___CollectionsKt.last((List) pairLIZ.getSecond())) + 1; iIndexOf < size4; iIndexOf++) {
                            if (arrayList5.get(iIndexOf) instanceof C619400OBb) {
                                Object obj = arrayList5.get(iIndexOf);
                                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.ec.vlayout.layout.StaggeredGridLayoutHelper");
                                dataResolver.LJIILIIL((C619400OBb) obj, items.size());
                            }
                        }
                    }
                }
            }
            sections.remove(eCHybridListSectionVO);
        }
        arrayList.addAll(sections);
        Iterator<ECHybridListSectionVO> it2 = sections.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            ECHybridListSectionVO next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            ECHybridListSectionVO eCHybridListSectionVO2 = next;
            List<ECHybridListItemVO> realItems2 = eCHybridListSectionVO2.getRealItems();
            if (realItems2 != null && (arrayList2 = dataResolver.k) != null) {
                arrayList2.addAll(realItems2);
            }
            C589890My8 c589890My82 = new C589890My8(dataResolver.a.a, eCHybridListSectionVO2, dataResolver.j);
            ((HashMap) dataResolver.l).put(eCHybridListSectionVO2, c589890My82);
            arrayList5.addAll(arrayList5.size() - 1, c589890My82.LIZJ());
        }
        ECHybridListVO eCHybridListVO = dataResolver.i;
        if (eCHybridListVO != null) {
            eCHybridListVO.setSections(arrayList);
        }
        dataResolver.e = arrayList;
        dataResolver.LJIIJJI(arrayList5);
        ECHybridListAdapter eCHybridListAdapter = dataResolver.a;
        ArrayList<ECHybridListItemVO> arrayList7 = dataResolver.k;
        if (arrayList7 != null) {
            size2 = arrayList7.size() - size;
        } else {
            size2 = 0;
        }
        eCHybridListAdapter.notifyItemRangeInserted(size, size2);
        Function2<? super Integer, ? super Integer, Unit> function22 = dataResolver.h;
        if (function22 == null) {
            return;
        }
        Integer numValueOf = Integer.valueOf(size);
        ArrayList<ECHybridListItemVO> arrayList8 = dataResolver.k;
        if (arrayList8 != null) {
            size3 = arrayList8.size();
        }
        function22.invoke(numValueOf, Integer.valueOf(size3));
    }

    public final BaseViewHolder findViewHolderById(String str, String itemId) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        return this.LIZLLL.findViewHolderById(str, itemId);
    }

    @Override // com.bytedance.android.ec.hybrid.list.ability.AbilityManager
    public <T> void register(Class<T> type, T ability) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(ability, "ability");
        this.LIZJ.put(type, ability);
    }

    public static final class Companion {
        public static String LIZIZ(int i, String str) {
            if (StringsKt__StringsKt.isBlank(str)) {
                return String.valueOf(i);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append('_');
            sb.append(i);
            return StringBuilderCache.release(sb);
        }

        public static BaseViewHolder LIZ(ViewGroup parent, int i, String sceneID) {
            BaseViewHolder baseViewHolderCreateViewHolder;
            Intrinsics.checkNotNullParameter(sceneID, "sceneID");
            Intrinsics.checkNotNullParameter(parent, "parent");
            ViewHolderCreator viewHolderCreator = ECHybridListEngine.LJIJJ.get(LIZIZ(i, sceneID));
            if (viewHolderCreator == null || (baseViewHolderCreateViewHolder = viewHolderCreator.createViewHolder(parent)) == null) {
                final FrameLayout frameLayout = new FrameLayout(parent.getContext());
                return new BaseViewHolder(frameLayout) { // from class: X.0MxR
                    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
                    public final boolean needScrollEvent() {
                        return false;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(frameLayout);
                        Intrinsics.checkNotNullParameter(frameLayout, "itemView");
                    }
                };
            }
            return baseViewHolderCreateViewHolder;
        }

        public final void registerNativeHolder(String sceneID, int i, LifecycleOwner lifecycleOwner, SimpleViewHolderCreator holderCreator) {
            Intrinsics.checkNotNullParameter(sceneID, "sceneID");
            Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
            Intrinsics.checkNotNullParameter(holderCreator, "holderCreator");
            ModelTransformer modelTransformerCreateModelTransformer = holderCreator.createModelTransformer();
            final String strLIZIZ = LIZIZ(i, sceneID);
            ECHybridListEngine.LJIJJ.put(strLIZIZ, holderCreator);
            if (modelTransformerCreateModelTransformer != null) {
                ECHybridListEngine.LJIJJLI.put(Integer.valueOf(i), modelTransformerCreateModelTransformer);
            }
            lifecycleOwner.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0MxQ
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        destroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void destroy() {
                    ECHybridListEngine.LJIJJ.remove(strLIZIZ);
                }
            });
        }

        public final void registerNativeHolder(String sceneID, LifecycleOwner lifecycleOwner, Pair<Integer, ? extends ModelTransformer> itemDataTypeToTransformer, Map<Integer, ? extends ViewHolderCreator> itemTypeToCreators) {
            Intrinsics.checkNotNullParameter(sceneID, "sceneID");
            Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
            Intrinsics.checkNotNullParameter(itemDataTypeToTransformer, "itemDataTypeToTransformer");
            Intrinsics.checkNotNullParameter(itemTypeToCreators, "itemTypeToCreators");
            int iIntValue = itemDataTypeToTransformer.getFirst().intValue();
            ModelTransformer second = itemDataTypeToTransformer.getSecond();
            ECHybridListEngine.LJIJJLI.put(Integer.valueOf(iIntValue), second);
            final ArrayList arrayList = new ArrayList();
            for (Map.Entry<Integer, ? extends ViewHolderCreator> entry : itemTypeToCreators.entrySet()) {
                int iIntValue2 = entry.getKey().intValue();
                ViewHolderCreator value = entry.getValue();
                String strLIZIZ = LIZIZ(iIntValue2, sceneID);
                arrayList.add(strLIZIZ);
                ECHybridListEngine.LJIJJ.put(strLIZIZ, value);
            }
            lifecycleOwner.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0MxP
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        destroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void destroy() {
                    Iterator<T> it = arrayList.iterator();
                    while (it.hasNext()) {
                        ECHybridListEngine.LJIJJ.remove(it.next());
                    }
                }
            });
        }
    }

    public final BaseViewHolder LIZ(int i, String str) {
        ECHybridListItemVO eCHybridListItemVOLIZLLL;
        Object obj;
        DataResolver dataResolver = this.LIZLLL.d;
        if (dataResolver != null && (eCHybridListItemVOLIZLLL = dataResolver.LIZLLL(i, str)) != null && (obj = eCHybridListItemVOLIZLLL.P) != null && (obj instanceof BaseViewHolder)) {
            return (BaseViewHolder) obj;
        }
        return null;
    }

    public final Integer findItemIndex(String str, String itemId) {
        int iIndexOf;
        ArrayList<ECHybridListItemVO> arrayList;
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        DataResolver dataResolver = this.LJFF;
        dataResolver.getClass();
        ECHybridListItemVO eCHybridListItemVOLIZJ = dataResolver.LIZJ(str, itemId);
        if (eCHybridListItemVOLIZJ != null && (arrayList = dataResolver.k) != null) {
            iIndexOf = arrayList.indexOf(eCHybridListItemVOLIZJ);
        } else {
            iIndexOf = -1;
        }
        Integer numValueOf = Integer.valueOf(iIndexOf);
        if (numValueOf.intValue() < 0) {
            return null;
        }
        return numValueOf;
    }

    public final void setData(ECHybridListVO listVO, boolean z, String flag) {
        Intrinsics.checkNotNullParameter(listVO, "listVO");
        Intrinsics.checkNotNullParameter(flag, "flag");
        this.LJFF.LJIIJ(listVO, z, flag);
    }

    public final void updateSectionAndItemConfig(ECHybridListSectionVO section, Boolean bool, Map<String, ECHybridListVO.ECHybridListItemConfig> map) {
        Intrinsics.checkNotNullParameter(section, "section");
        this.LJFF.LJIIL(section, bool, null);
        if (map != null) {
            DataResolver dataResolver = this.LJFF;
            dataResolver.getClass();
            HashMap<String, ECHybridListVO.ECHybridListItemConfig> map2 = dataResolver.d;
            if (map2 != null) {
                map2.putAll(map);
            }
        }
    }

    public final void onPageVisibleChange(boolean z, String source, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.LJ.LJJIZ(z, source, z2, z3);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0Mx2] */
    public ECHybridListEngine(Context context, String sceneId, ECHybridListContainer eCHybridListContainer, LifecycleOwner lifecycleOwner, HashMap map) {
        this.LIZ = sceneId;
        this.LIZIZ = lifecycleOwner;
        this.LIZJ = map;
        ECHybridListAdapter eCHybridListAdapter = new ECHybridListAdapter(context, this, this);
        this.LIZLLL = eCHybridListAdapter;
        final ECHybridRecyclerView recyclerView = eCHybridListContainer.getRecyclerView();
        this.LJ = recyclerView;
        DataResolver dataResolver = new DataResolver(eCHybridListAdapter, recyclerView);
        this.LJFF = dataResolver;
        final ECHybridListAdapter eCHybridListAdapter2 = this.LIZLLL;
        this.LJIIIZ = new AbstractC589180Mwz(eCHybridListAdapter2) { // from class: X.0Mx2
            @Override // X.AbstractC589180Mwz
            public final ECHybridRecyclerView LIZ() {
                return this.LJ.getRecyclerView();
            }
        };
        eCHybridListAdapter.d = dataResolver;
        recyclerView.setAdapter(eCHybridListAdapter);
        Intrinsics.checkNotNullParameter(sceneId, "sceneId");
        recyclerView.e = this;
        register(InterfaceC590130MyW.class, new InterfaceC590130MyW() { // from class: X.0Myd
            @Override // com.bytedance.android.ec.hybrid.list.ability.IAbility
            public final void release() {
            }

            @Override // X.InterfaceC590130MyW
            public final void iC(int i) {
                ECHybridListItemVO itemData;
                boolean z;
                boolean z2;
                double dDoubleValue;
                boolean z3;
                double dDoubleValue2;
                ECHybridRecyclerView eCHybridRecyclerView = recyclerView;
                if (Intrinsics.areEqual(eCHybridRecyclerView.getAutoplayConfig().LIZ(), Boolean.TRUE)) {
                    if (eCHybridRecyclerView.getAutoplayConfig().LJFF() == null) {
                        eCHybridRecyclerView.LJJJJIZL();
                        Pair<Integer, Integer> pairLJJIJ = eCHybridRecyclerView.LJJIJ(eCHybridRecyclerView.getLayoutManager());
                        pairLJJIJ.getFirst().intValue();
                        int iIntValue = pairLJJIJ.getSecond().intValue();
                        int i2 = i + 1;
                        if (i2 > iIntValue) {
                            return;
                        }
                        while (true) {
                            BaseViewHolder baseViewHolderLJJIJIIJI = eCHybridRecyclerView.LJJIJIIJI(i2);
                            if (baseViewHolderLJJIJIIJI != null) {
                                ECHybridListItemVO itemData2 = baseViewHolderLJJIJIIJI.getItemData();
                                if (itemData2 != null) {
                                    z3 = itemData2.k;
                                } else {
                                    z3 = false;
                                }
                                Double dLIZLLL = eCHybridRecyclerView.getAutoplayConfig().LIZLLL();
                                if (dLIZLLL == null && (dLIZLLL = eCHybridRecyclerView.getAutoplayConfig().LJ()) == null) {
                                    dDoubleValue2 = eCHybridRecyclerView.w;
                                } else {
                                    dDoubleValue2 = dLIZLLL.doubleValue();
                                }
                                if (z3) {
                                    View itemView = baseViewHolderLJJIJIIJI.itemView;
                                    Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                                    if (CommonUtilKt.LIZJ(itemView).LIZ > dDoubleValue2) {
                                        baseViewHolderLJJIJIIJI.LLLILZLLLI(Long.valueOf(eCHybridRecyclerView.V0));
                                        eCHybridRecyclerView.LJJJJI(baseViewHolderLJJIJIIJI);
                                        eCHybridRecyclerView.LJJIIJ();
                                        eCHybridRecyclerView.LJJIIJZLJL(baseViewHolderLJJIJIIJI, null);
                                        eCHybridRecyclerView.LJJIJLIJ(baseViewHolderLJJIJIIJI);
                                        return;
                                    }
                                }
                            }
                            if (i2 == iIntValue) {
                                return;
                            } else {
                                i2++;
                            }
                        }
                    } else {
                        Pair<Integer, Integer> pairLJJIJ2 = eCHybridRecyclerView.LJJIJ(eCHybridRecyclerView.getLayoutManager());
                        int iIntValue2 = pairLJJIJ2.getFirst().intValue();
                        int iIntValue3 = pairLJJIJ2.getSecond().intValue();
                        if (i < iIntValue2 || i > iIntValue3) {
                            return;
                        }
                        int i3 = eCHybridRecyclerView.i - 1;
                        eCHybridRecyclerView.i = i3;
                        if (i3 > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        eCHybridRecyclerView.f = z;
                        BaseViewHolder baseViewHolderLJJIJIIJI2 = eCHybridRecyclerView.LJJIJIIJI(i);
                        if (baseViewHolderLJJIJIIJI2 != null) {
                            CountDownTimer countDownTimerRemove = eCHybridRecyclerView.j.remove(baseViewHolderLJJIJIIJI2);
                            if (countDownTimerRemove != null) {
                                countDownTimerRemove.cancel();
                            }
                            ((ArrayList) eCHybridRecyclerView.P).remove(baseViewHolderLJJIJIIJI2);
                            eCHybridRecyclerView.C.remove((Object) baseViewHolderLJJIJIIJI2);
                            eCHybridRecyclerView.B.add(baseViewHolderLJJIJIIJI2);
                        }
                        int i4 = i + 1;
                        if (i4 > iIntValue3) {
                            return;
                        }
                        while (true) {
                            BaseViewHolder baseViewHolderLJJIJIIJI3 = eCHybridRecyclerView.LJJIJIIJI(i4);
                            if (baseViewHolderLJJIJIIJI3 != null) {
                                ECHybridListItemVO itemData3 = baseViewHolderLJJIJIIJI3.getItemData();
                                if (itemData3 != null) {
                                    z2 = itemData3.k;
                                } else {
                                    z2 = false;
                                }
                                Double dLJ = eCHybridRecyclerView.getAutoplayConfig().LJ();
                                if (dLJ != null) {
                                    dDoubleValue = dLJ.doubleValue();
                                } else {
                                    dDoubleValue = eCHybridRecyclerView.w;
                                }
                                if (z2 && baseViewHolderLJJIJIIJI3.getPlayState() == IHybridListViewHolder.ECCardPlayState.IDLE) {
                                    View itemView2 = baseViewHolderLJJIJIIJI3.itemView;
                                    Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                                    if (CommonUtilKt.LIZJ(itemView2).LIZ > dDoubleValue) {
                                        baseViewHolderLJJIJIIJI3.LLLILZLLLI(Long.valueOf(eCHybridRecyclerView.V0));
                                        eCHybridRecyclerView.C.add(baseViewHolderLJJIJIIJI3);
                                        eCHybridRecyclerView.LJJJJI(baseViewHolderLJJIJIIJI3);
                                        LinkedHashMap linkedHashMap = (LinkedHashMap) eCHybridRecyclerView.j;
                                        if (linkedHashMap.get(baseViewHolderLJJIJIIJI3) != null) {
                                            return;
                                        }
                                        linkedHashMap.put(baseViewHolderLJJIJIIJI3, ECHybridRecyclerView.LJJIIZ(baseViewHolderLJJIJIIJI3));
                                        return;
                                    }
                                }
                            }
                            if (i4 == iIntValue3) {
                                return;
                            } else {
                                i4++;
                            }
                        }
                    }
                } else {
                    eCHybridRecyclerView.LJJJJIZL();
                    if (eCHybridRecyclerView.L) {
                        eCHybridRecyclerView.LJJIIJ();
                    }
                    Pair<Integer, Integer> pairLJJIJ3 = eCHybridRecyclerView.LJJIJ(eCHybridRecyclerView.getLayoutManager());
                    pairLJJIJ3.getFirst().intValue();
                    int iIntValue4 = pairLJJIJ3.getSecond().intValue();
                    int i5 = i + 1;
                    if (i5 > iIntValue4) {
                        return;
                    }
                    while (true) {
                        BaseViewHolder baseViewHolderLJJIJIIJI4 = eCHybridRecyclerView.LJJIJIIJI(i5);
                        if (baseViewHolderLJJIJIIJI4 != null && (itemData = baseViewHolderLJJIJIIJI4.getItemData()) != null && itemData.k && baseViewHolderLJJIJIIJI4.getExposurePercent() > 0.8d) {
                            baseViewHolderLJJIJIIJI4.LLLILZLLLI(Long.valueOf(eCHybridRecyclerView.V0));
                            eCHybridRecyclerView.C.add(baseViewHolderLJJIJIIJI4);
                            eCHybridRecyclerView.LJJJJI(baseViewHolderLJJIJIIJI4);
                            if (eCHybridRecyclerView.L) {
                                return;
                            }
                            eCHybridRecyclerView.LJJIIJZLJL(baseViewHolderLJJIJIIJI4, null);
                            return;
                        }
                        if (i5 == iIntValue4) {
                            return;
                        } else {
                            i5++;
                        }
                    }
                }
            }
        });
        register(InterfaceC586780Mt7.class, new InterfaceC586780Mt7() { // from class: X.0MyN
            @Override // com.bytedance.android.ec.hybrid.list.ability.IAbility
            public final void release() {
            }

            @Override // X.InterfaceC586780Mt7
            public final void H9(final BaseViewHolder baseViewHolder, final String eventName, final Map map2) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                recyclerView.LJJJ(new Function1<BaseViewHolder, Unit>() { // from class: com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView$init$2$sendGlobalCardEvent$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(BaseViewHolder baseViewHolder2) {
                        BaseViewHolder it = baseViewHolder2;
                        Intrinsics.checkNotNullParameter(it, "it");
                        if (!Intrinsics.areEqual(it, baseViewHolder)) {
                            it.onReceiveGlobalCardEvent(eventName, map2);
                        }
                        return Unit.INSTANCE;
                    }
                });
            }

            @Override // X.InterfaceC586780Mt7
            public final void bS(final BaseViewHolder baseViewHolder, final String eventName, final Map map2) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                recyclerView.LJJJ(new Function1<BaseViewHolder, Unit>() { // from class: com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView$init$2$sendCustomCardEvent$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(BaseViewHolder baseViewHolder2) {
                        BaseViewHolder it = baseViewHolder2;
                        Intrinsics.checkNotNullParameter(it, "it");
                        if (!Intrinsics.areEqual(it, baseViewHolder)) {
                            it.onReceiveCustomCardEvent(eventName, map2);
                        }
                        return Unit.INSTANCE;
                    }
                });
            }
        });
        recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: X.0MyY
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrollStateChanged(RecyclerView recyclerView2, final int i) {
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                if (recyclerView.getAutoplayConfig().LJIIL(recyclerView.g)) {
                    if (i == 0) {
                        recyclerView.LJJIJL();
                    }
                } else {
                    final ECHybridRecyclerView eCHybridRecyclerView = recyclerView;
                    if (i == 0) {
                        eCHybridRecyclerView.LJJJJIZL();
                    } else {
                        eCHybridRecyclerView.getClass();
                    }
                    eCHybridRecyclerView.LJJIJIL(Integer.valueOf(i), new Function1<BaseViewHolder, Unit>() { // from class: com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView$onScrollStateChange$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(BaseViewHolder baseViewHolder) {
                            BaseViewHolder viewHolder = baseViewHolder;
                            Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                            if (viewHolder.needScrollEvent()) {
                                viewHolder.onListScrollStateChange(i, viewHolder.getExposurePercent());
                            }
                            if (i == 0) {
                                ECHybridRecyclerView eCHybridRecyclerView2 = eCHybridRecyclerView;
                                Lazy<Boolean> lazy = ECHybridRecyclerView.b1;
                                eCHybridRecyclerView2.LJJIJIIJIL(viewHolder, false);
                            }
                            return Unit.INSTANCE;
                        }
                    });
                }
                List<Function2<RecyclerView, Integer, Unit>> scrollStateChangedCallbacks = recyclerView.getScrollStateChangedCallbacks();
                if (scrollStateChangedCallbacks != null) {
                    Iterator<T> it = scrollStateChangedCallbacks.iterator();
                    while (it.hasNext()) {
                        ((Function2) it.next()).invoke(recyclerView2, Integer.valueOf(i));
                    }
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrolled(RecyclerView recyclerView2, int i, int i2) throws Throwable {
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                recyclerView.LJJIL(i, i2);
                recyclerView.a += i2;
            }
        });
        recyclerView.addOnChildAttachStateChangeListener(new RecyclerView.OnChildAttachStateChangeListener() { // from class: com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView$init$4
            @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
            public final void onChildViewDetachedFromWindow(View view) {
                CountDownTimer countDownTimerRemove;
                ECHybridListItemVO itemData;
                Intrinsics.checkNotNullParameter(view, "view");
                RecyclerView.ViewHolder childViewHolder = recyclerView.getChildViewHolder(view);
                ECHybridRecyclerView eCHybridRecyclerView = recyclerView;
                if (childViewHolder instanceof BaseViewHolder) {
                    BaseViewHolder baseViewHolder = (BaseViewHolder) childViewHolder;
                    if (baseViewHolder.isShowing()) {
                        baseViewHolder.onHide();
                        baseViewHolder.setShowing(false);
                    }
                    if (Intrinsics.areEqual(eCHybridRecyclerView.s, Boolean.FALSE) && (itemData = baseViewHolder.getItemData()) != null) {
                        ((ArrayList) eCHybridRecyclerView.u).remove(itemData);
                    }
                    if (eCHybridRecyclerView.getTriggerChildShowStrictly()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("remove card from waitingTriggerShowChildren, cardIndex = ");
                        sb.append(baseViewHolder.getAdapterPosition());
                        StringBuilderCache.release(sb);
                        eCHybridRecyclerView.I.remove(baseViewHolder.itemView);
                    }
                    ECHybridListItemVO itemData2 = baseViewHolder.getItemData();
                    if (itemData2 != null && itemData2.k && (countDownTimerRemove = eCHybridRecyclerView.j.remove(childViewHolder)) != null) {
                        countDownTimerRemove.cancel();
                    }
                    if (eCHybridRecyclerView.B.contains(childViewHolder)) {
                        eCHybridRecyclerView.B.remove(childViewHolder);
                    }
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
            public final void onChildViewAttachedToWindow(View view) throws Throwable {
                Integer num;
                ECHybridListItemVO itemData;
                AbilityManager abilityManager;
                Intrinsics.checkNotNullParameter(view, "view");
                RecyclerView.ViewHolder childViewHolder = recyclerView.getChildViewHolder(view);
                ECHybridRecyclerView eCHybridRecyclerView = recyclerView;
                if (childViewHolder instanceof BaseViewHolder) {
                    BaseViewHolder baseViewHolder = (BaseViewHolder) childViewHolder;
                    ListEngineOptConfig listEngineOptConfig = eCHybridRecyclerView.d;
                    if (listEngineOptConfig != null) {
                        num = listEngineOptConfig.LIZLLL;
                    } else {
                        num = null;
                    }
                    if (num != null && (((listEngineOptConfig != null && Intrinsics.areEqual(listEngineOptConfig.LJII, Boolean.TRUE)) || !Intrinsics.areEqual(eCHybridRecyclerView.getAdapter().q, "cache")) && (abilityManager = eCHybridRecyclerView.e) != null && abilityManager.getAbility(AbstractC586850MtE.class) != null)) {
                        if (!eCHybridRecyclerView.k) {
                            eCHybridRecyclerView.L0 = new RunnableC590170Mya(eCHybridRecyclerView, baseViewHolder);
                        } else {
                            eCHybridRecyclerView.LJJJJJ(baseViewHolder);
                        }
                    }
                    if (Intrinsics.areEqual(eCHybridRecyclerView.s, Boolean.FALSE)) {
                        eCHybridRecyclerView.f5316t = true;
                        ECHybridListItemVO itemData2 = baseViewHolder.getItemData();
                        if (itemData2 != null) {
                            ((ArrayList) eCHybridRecyclerView.u).add(itemData2);
                        }
                    } else if (eCHybridRecyclerView.getTriggerChildShowStrictly()) {
                        CommonUtilKt.postFrameCallbackCompat(new ALambdaS539S0200000_14(eCHybridRecyclerView, childViewHolder, 10));
                    } else {
                        eCHybridRecyclerView.LJJJLIIL(baseViewHolder);
                    }
                    if (eCHybridRecyclerView.getAutoplayConfig().LJIIL(eCHybridRecyclerView.g) && (itemData = baseViewHolder.getItemData()) != null && itemData.k) {
                        eCHybridRecyclerView.setItemHeight(baseViewHolder.itemView.getMeasuredHeight());
                        eCHybridRecyclerView.B.add(baseViewHolder);
                        if (Intrinsics.areEqual(eCHybridRecyclerView.getAutoplayConfig().LJIIIIZZ(), Boolean.TRUE)) {
                            eCHybridRecyclerView.LJJIJL();
                        }
                    }
                }
            }
        });
        recyclerView.setRecycledViewPool(new C619610OBw(recyclerView.getRecycledViewPool()));
        Lazy lazy = TransitionAnimationHelper.LIZ;
        if (((Boolean) TransitionAnimationHelper.LIZ.getValue()).booleanValue()) {
            ECEventCenter eCEventCenter = ECEventCenter.LIZ;
            ECEventCenter.registerJsEventSubscriber$default("ec.event.mallCardClickAnimation", recyclerView.W, sceneId, 0L, null, 24, null);
        }
        lifecycleOwner.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0My3
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                    return;
                }
                if (event == Lifecycle.Event.ON_RESUME) {
                    onResume();
                    return;
                }
                if (event == Lifecycle.Event.ON_PAUSE) {
                    onPause();
                } else if (event == Lifecycle.Event.ON_START) {
                    onStart();
                } else if (event == Lifecycle.Event.ON_STOP) {
                    onStop();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
            public final void onPause() {
                ECHybridListEngine eCHybridListEngine = this.a;
                if (!eCHybridListEngine.LJIIZILJ) {
                    eCHybridListEngine.getRecyclerView().LJJJI();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
            public final void onResume() {
                ECHybridListEngine eCHybridListEngine = this.a;
                if (!eCHybridListEngine.LJIIZILJ) {
                    eCHybridListEngine.getRecyclerView().LJJJJL();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_START)
            public final void onStart() {
                ECHybridRecyclerView recyclerView2 = this.a.getRecyclerView();
                recyclerView2.getClass();
                recyclerView2.LJJJ((ECHybridRecyclerView$start$1) new Function1<BaseViewHolder, Unit>() { // from class: com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView$start$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(BaseViewHolder baseViewHolder) {
                        BaseViewHolder it = baseViewHolder;
                        Intrinsics.checkNotNullParameter(it, "it");
                        it.lifeCycleOnStart();
                        return Unit.INSTANCE;
                    }
                });
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
            public final void onStop() {
                ECHybridRecyclerView recyclerView2 = this.a.getRecyclerView();
                recyclerView2.getClass();
                recyclerView2.LJJJ((ECHybridRecyclerView$stop$1) new Function1<BaseViewHolder, Unit>() { // from class: com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView$stop$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(BaseViewHolder baseViewHolder) {
                        BaseViewHolder it = baseViewHolder;
                        Intrinsics.checkNotNullParameter(it, "it");
                        it.lifeCycleOnStop();
                        return Unit.INSTANCE;
                    }
                });
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                this.a.LIZLLL();
                ECHybridRecyclerView recyclerView2 = this.a.getRecyclerView();
                recyclerView2.LJJJJZ();
                Lazy lazy2 = TransitionAnimationHelper.LIZ;
                if (((Boolean) TransitionAnimationHelper.LIZ.getValue()).booleanValue()) {
                    ECEventCenter.unregisterJsEventSubscriber("ec.event.mallCardClickAnimation", recyclerView2.W);
                }
            }
        });
        register(IDataResolver.class, dataResolver);
        register(IListDataAbility.class, new ListDataPool());
        register(InterfaceC589880My7.class, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean updateSection$default(ECHybridListEngine eCHybridListEngine, ECHybridListSectionVO section, Boolean bool, Pair pair, int i, Object obj) {
        if ((i & 2) != 0) {
            bool = null;
        }
        if ((i & 4) != 0) {
            pair = null;
        }
        eCHybridListEngine.getClass();
        Intrinsics.checkNotNullParameter(section, "section");
        return eCHybridListEngine.LJFF.LJIIL(section, bool, pair);
    }

    public static void preLoadCard$default(ECHybridListEngine eCHybridListEngine, Map schemeCountMap, List list, Function2 function2, boolean z, int i, Object obj) {
        final ECPreloadConfigItemV3 eCPreloadConfigItemV3;
        Object next;
        if ((i & 2) != 0) {
            list = null;
        }
        if ((i & 4) != 0) {
            function2 = null;
        }
        if ((i & 8) != 0) {
            z = false;
        }
        eCHybridListEngine.getClass();
        Intrinsics.checkNotNullParameter(schemeCountMap, "schemeCountMap");
        final ECHybridListAdapter eCHybridListAdapter = eCHybridListEngine.LIZLLL;
        ECHybridRecyclerView recyclerView = eCHybridListEngine.LJ;
        eCHybridListAdapter.getClass();
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Iterator it = schemeCountMap.entrySet().iterator();
        while (true) {
            int i2 = 1;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            final String str = (String) entry.getKey();
            int iIntValue = ((Number) entry.getValue()).intValue();
            if (list != null) {
                Iterator it2 = list.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next = it2.next();
                        if (Intrinsics.areEqual(((ECPreloadConfigItemV3) next).getSchema(), str)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                eCPreloadConfigItemV3 = (ECPreloadConfigItemV3) next;
            } else {
                eCPreloadConfigItemV3 = null;
            }
            if (str != null) {
                final Stack<ECLynxCardHolder> stack = new Stack<>();
                int iMin = Math.min(iIntValue, 5);
                if (1 <= iMin) {
                    while (true) {
                        final C590350Mys c590350Mys = eCHybridListAdapter.j;
                        final AbstractRunnableC590370Myu abstractRunnableC590370Myu = new AbstractRunnableC590370Myu() { // from class: com.bytedance.android.ec.hybrid.list.ECHybridListAdapter$preLoadOneCard$2
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                ECHybridListAdapter eCHybridListAdapter2 = eCHybridListAdapter;
                                eCHybridListAdapter2.LLLLLL(new ALambdaS898S0100000_14((Stack) stack, (Stack<ECLynxCardHolder>) 14), str, eCHybridListAdapter2.LLLLLJIL(eCPreloadConfigItemV3));
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super("preload lynx_card");
                            }
                        };
                        c590350Mys.getClass();
                        if (!z) {
                            if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                                c590350Mys.LIZ(abstractRunnableC590370Myu);
                            } else {
                                c590350Mys.LIZ.post(new Runnable() { // from class: X.0My2
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        c590350Mys.LIZ(abstractRunnableC590370Myu);
                                    }
                                });
                            }
                        } else {
                            c590350Mys.LJ.add(abstractRunnableC590370Myu);
                        }
                        if (i2 == iMin) {
                            break;
                        } else {
                            i2++;
                        }
                    }
                }
                eCHybridListAdapter.h.put(ECHybridListAdapter.LLLLL(str), stack);
            }
        }
        if (z) {
            C590350Mys c590350Mys2 = eCHybridListAdapter.j;
            c590350Mys2.LJFF = function2;
            AbstractRunnableC590370Myu abstractRunnableC590370MyuPoll = c590350Mys2.LJ.poll();
            if (abstractRunnableC590370MyuPoll != null) {
                abstractRunnableC590370MyuPoll.run();
            }
            if (!c590350Mys2.LJ.isEmpty()) {
                c590350Mys2.LIZ.post(c590350Mys2.LIZJ);
            }
        }
    }
}
