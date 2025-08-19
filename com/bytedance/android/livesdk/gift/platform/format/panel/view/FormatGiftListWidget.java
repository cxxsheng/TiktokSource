package com.bytedance.android.livesdk.gift.platform.format.panel.view;

import X.AbstractC1652650t00;
import X.C1324150kSA;
import X.C1621630sBy;
import X.C1643820sll;
import X.C1644670sn8;
import X.C1647940ssP;
import X.C1647950ssQ;
import X.C1648180ssn;
import X.C1648220ssr;
import X.C1648380st7;
import X.C1648520stL;
import X.C1648570stQ;
import X.C1648600stT;
import X.C1648610stU;
import X.C1648840str;
import X.C1649130suK;
import X.C180P;
import X.C180S;
import X.C2398091InU;
import X.C2398101InV;
import X.C2398111InW;
import X.C2459209db;
import X.InterfaceC1648120ssh;
import Y.AConsumerS116S0100000_29;
import Y.AObjectS180S0100000_43;
import Y.AUListenerS213S0100000_29;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.rxutils.ObservableCompat;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IGiftPage;
import com.bytedance.android.livesdk.gift.model.IProp;
import com.bytedance.android.livesdk.gift.platform.business.config.GiftConfigKey;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.AbsGiftStateMachineViewModel;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt;
import com.bytedance.android.livesdk.gift.platform.format.FormatGiftPanelScope;
import com.bytedance.android.livesdk.gift.platform.format.panel.adapter.FormatGiftDialogViewPagerAdapter;
import com.bytedance.android.livesdk.gift.platform.format.panel.statemachine.FormatGiftListViewModel;
import com.bytedance.android.livesdk.gift.platform.format.panel.statemachine.FormatGiftTabViewModel;
import com.bytedance.android.livesdk.gift.platform.format.panel.view.FormatGiftListWidget;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgression;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes39.dex */
public final class FormatGiftListWidget extends LiveRecyclableWidget {
    public final C1647940ssP a;
    public final C1324150kSA b;
    public final CompositeDisposable c;
    public ViewPager d;
    public final FormatGiftDialogViewPagerAdapter e;
    public AbsPanel<?> f;
    public int g;
    public ImageView h;
    public int i;
    public Disposable j;
    public final C180P k;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onPause() {
        this.e.LJJI(Kg());
        super.onPause();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        super.onResume();
        this.e.LJJIFFI(Kg());
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        C1644670sn8.LJ(this);
        this.c.clear();
        Disposable disposable = this.j;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public final RecyclerView Kg() {
        ViewPager viewPager = this.d;
        if (viewPager != null) {
            return (RecyclerView) viewPager.findViewWithTag(Integer.valueOf(C1648520stL.LIZJ()));
        }
        return null;
    }

    public final C180S Lg() {
        return (C180S) ((LinkedHashMap) this.e.e).get(Integer.valueOf(C1648520stL.LIZJ()));
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        if (!PadConfigUtils.LIZJ() && !C1648180ssn.LIZ()) {
            return R.layout.__res_0x7f0d4357;
        }
        return R.layout.__res_0x7f0d435a;
    }

    public final int Jg() {
        if (!PadConfigUtils.LIZJ() && !C1648180ssn.LIZ()) {
            return C1621630sBy.LJIJI().getDimensionPixelSize(R.dimen.__res_0x7f070e25);
        }
        return C1621630sBy.LJIJI().getDimensionPixelSize(R.dimen.__res_0x7f070e27);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        this.d = (ViewPager) findViewById(R.id.znt);
        this.h = (ImageView) findViewById(R.id.r_v);
    }

    public final void uh(int i) throws Resources.NotFoundException {
        ViewPager viewPager = this.d;
        if (viewPager != null) {
            Iterator it = ((ArrayList) this.e.c).iterator();
            int i2 = 0;
            while (true) {
                if (it.hasNext()) {
                    if (((IGiftPage) it.next()).getPageType() == i) {
                        break;
                    } else {
                        i2++;
                    }
                } else {
                    i2 = -1;
                    break;
                }
            }
            viewPager.setCurrentItem(i2);
        }
    }

    public final HashMap<Long, Long> Ig(int i) {
        RecyclerView.LayoutManager layoutManager;
        int first;
        int last;
        T t2;
        T t3;
        T t4;
        RecyclerView recyclerView;
        ViewPager viewPager = this.d;
        if (viewPager != null && (recyclerView = (RecyclerView) viewPager.findViewWithTag(Integer.valueOf(i))) != null) {
            layoutManager = recyclerView.getLayoutManager();
        } else {
            layoutManager = null;
        }
        List<AbsPanel<?>> listLJIIJJI = C1648520stL.LJIIJJI(i);
        HashMap<Long, Long> map = new HashMap<>();
        if (layoutManager instanceof LinearLayoutManager) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            int iFindFirstCompletelyVisibleItemPosition = linearLayoutManager.findFirstCompletelyVisibleItemPosition();
            int iFindLastCompletelyVisibleItemPosition = linearLayoutManager.findLastCompletelyVisibleItemPosition();
            if (iFindFirstCompletelyVisibleItemPosition <= iFindLastCompletelyVisibleItemPosition) {
                while (true) {
                    if (iFindFirstCompletelyVisibleItemPosition >= 0 && iFindFirstCompletelyVisibleItemPosition < listLJIIJJI.size()) {
                        AbsPanel<?> absPanel = listLJIIJJI.get(iFindFirstCompletelyVisibleItemPosition);
                        if ((absPanel instanceof C1648840str) && (t4 = absPanel.LJII) != 0) {
                            Intrinsics.checkNotNull(t4, "null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.IGift");
                            map.put(Long.valueOf(((IGift) t4).getId()), Long.valueOf(iFindFirstCompletelyVisibleItemPosition));
                        } else if ((absPanel instanceof C1648220ssr) && (t3 = absPanel.LJII) != 0) {
                            Intrinsics.checkNotNull(t3, "null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.IProp");
                            map.put(Long.valueOf(((IProp) t3).getId()), Long.valueOf(iFindFirstCompletelyVisibleItemPosition));
                        }
                    }
                    if (iFindFirstCompletelyVisibleItemPosition == iFindLastCompletelyVisibleItemPosition) {
                        break;
                    }
                    iFindFirstCompletelyVisibleItemPosition++;
                }
            }
            if (map.isEmpty()) {
                IntProgression intProgression = (IntProgression) ((LinkedHashMap) this.e.i).get(Integer.valueOf(i));
                if (intProgression != null && (first = intProgression.getFirst()) <= (last = intProgression.getLast())) {
                    while (true) {
                        if (first >= 0 && first < listLJIIJJI.size()) {
                            AbsPanel<?> absPanel2 = listLJIIJJI.get(first);
                            if ((absPanel2 instanceof C1648840str) && (t2 = absPanel2.LJII) != 0) {
                                Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.IGift");
                                map.put(Long.valueOf(((IGift) t2).getId()), Long.valueOf(first));
                            }
                        }
                        if (first == last) {
                            break;
                        }
                        first++;
                    }
                }
            }
        }
        return map;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) throws JSONException, Resources.NotFoundException {
        Object objLJFF;
        Object objLJFF2;
        InterfaceC1648120ssh interfaceC1648120sshLIZIZ;
        InterfaceC1648120ssh interfaceC1648120sshLIZIZ2;
        InterfaceC1648120ssh interfaceC1648120sshLIZIZ3;
        MutableLiveData<C2459209db> mutableLiveData;
        ViewPager viewPager = this.d;
        if (viewPager != null) {
            viewPager.setAdapter(this.e);
        }
        ViewPager viewPager2 = this.d;
        if (viewPager2 != null) {
            viewPager2.addOnPageChangeListener(this.k);
        }
        int iIntValue = ((Number) C1644670sn8.LIZ().LIZJ(GiftConfigKey.KEY_GIFT_LIST_EMPTY_ICON, Integer.valueOf(R.drawable.__res_0x7f086780))).intValue();
        ImageView imageView = this.h;
        if (imageView != null) {
            imageView.setImageResource(iIntValue);
        }
        C1324150kSA c1324150kSA = this.b;
        if (c1324150kSA != null && (mutableLiveData = c1324150kSA.b) != null) {
            mutableLiveData.observe(this, new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 20));
        }
        AObjectS180S0100000_43 aObjectS180S0100000_43 = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 21);
        FormatGiftPanelScope formatGiftPanelScope = C1649130suK.LIZ;
        Object objLJFF3 = null;
        if (formatGiftPanelScope != null) {
            ScopeManager.LIZ.getClass();
            objLJFF = ScopeManager.LJFF(formatGiftPanelScope, FormatGiftListViewModel.class);
        } else {
            objLJFF = null;
        }
        AbsGiftStateMachineViewModel absGiftStateMachineViewModel = (AbsGiftStateMachineViewModel) objLJFF;
        if (absGiftStateMachineViewModel != null && (interfaceC1648120sshLIZIZ3 = absGiftStateMachineViewModel.LIZIZ(this, aObjectS180S0100000_43)) != null) {
            aObjectS180S0100000_43.onChanged(interfaceC1648120sshLIZIZ3);
        }
        AObjectS180S0100000_43 aObjectS180S0100000_432 = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 22);
        FormatGiftPanelScope formatGiftPanelScope2 = C1649130suK.LIZ;
        if (formatGiftPanelScope2 != null) {
            ScopeManager.LIZ.getClass();
            objLJFF2 = ScopeManager.LJFF(formatGiftPanelScope2, FormatGiftTabViewModel.class);
        } else {
            objLJFF2 = null;
        }
        AbsGiftStateMachineViewModel absGiftStateMachineViewModel2 = (AbsGiftStateMachineViewModel) objLJFF2;
        if (absGiftStateMachineViewModel2 != null && (interfaceC1648120sshLIZIZ2 = absGiftStateMachineViewModel2.LIZIZ(this, aObjectS180S0100000_432)) != null) {
            aObjectS180S0100000_432.onChanged(interfaceC1648120sshLIZIZ2);
        }
        AObjectS180S0100000_43 aObjectS180S0100000_433 = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 23);
        FormatGiftPanelScope formatGiftPanelScope3 = C1649130suK.LIZ;
        if (formatGiftPanelScope3 != null) {
            ScopeManager.LIZ.getClass();
            objLJFF3 = ScopeManager.LJFF(formatGiftPanelScope3, C1648380st7.class);
        }
        AbsGiftStateMachineViewModel absGiftStateMachineViewModel3 = (AbsGiftStateMachineViewModel) objLJFF3;
        if (absGiftStateMachineViewModel3 != null && (interfaceC1648120sshLIZIZ = absGiftStateMachineViewModel3.LIZIZ(this, aObjectS180S0100000_433)) != null) {
            aObjectS180S0100000_433.onChanged(interfaceC1648120sshLIZIZ);
        }
        View viewFindViewById = findViewById(R.id.mask_view);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
        }
        View viewFindViewById2 = findViewById(R.id.qj__res_0x7f0a6df4);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(8);
        }
        int iLIZJ = C1621630sBy.LIZJ(5.0f);
        View view = this.contentView;
        view.setPadding(view.getPaddingLeft(), iLIZJ, this.contentView.getPaddingRight(), this.contentView.getPaddingBottom());
    }

    public final void th(InterfaceC1648120ssh interfaceC1648120ssh) {
        AbsPanel.GiftPanelSelectType giftPanelSelectType;
        Long lValueOf;
        ArrayList arrayList;
        C1648600stT c1648600stT;
        C1647950ssQ c1647950ssQ;
        Disposable disposable;
        ArrayList arrayList2;
        if (interfaceC1648120ssh == null) {
            return;
        }
        boolean z = false;
        Long lValueOf2 = null;
        if ((interfaceC1648120ssh instanceof C1648600stT) && ((c1647950ssQ = (c1648600stT = (C1648600stT) interfaceC1648120ssh).LIZ) == null || !c1647950ssQ.LJFF)) {
            if (c1648600stT.LIZIZ) {
                List<IGiftPage> listLIZ = c1648600stT.LIZ();
                if (listLIZ != null) {
                    arrayList2 = new ArrayList();
                    for (Object obj : listLIZ) {
                        if (((IGiftPage) obj).getDisplay()) {
                            arrayList2.add(obj);
                        }
                    }
                } else {
                    arrayList2 = null;
                }
                xh(arrayList2);
            }
            ViewPager viewPager = this.d;
            if (viewPager != null) {
                Integer numValueOf = Integer.valueOf(viewPager.getCurrentItem());
                if (numValueOf.intValue() == -1) {
                    numValueOf.intValue();
                    uh(C1648520stL.LIZJ());
                }
            }
            if (Kg() != null) {
                wh(C1648520stL.LIZJ(), false);
            }
            if (Kg() == null && ((disposable = this.j) == null || disposable.isDisposed())) {
                ObservableCompat observableCompat = ObservableCompat.LIZ;
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                observableCompat.getClass();
                this.j = ObservableCompat.LIZJ(200L, timeUnit).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS927S0100000_43(this, 365), 7));
            }
        }
        if (interfaceC1648120ssh instanceof C1648610stU) {
            C1648610stU c1648610stU = (C1648610stU) interfaceC1648120ssh;
            if (!c1648610stU.LIZIZ) {
                List<IGiftPage> listLIZ2 = c1648610stU.LIZ();
                if (listLIZ2 != null) {
                    arrayList = new ArrayList();
                    for (Object obj2 : listLIZ2) {
                        if (((IGiftPage) obj2).getDisplay()) {
                            arrayList.add(obj2);
                        }
                    }
                } else {
                    arrayList = null;
                }
                xh(arrayList);
                C1643820sll.LIZJ();
            }
        }
        if (interfaceC1648120ssh instanceof C1648570stQ) {
            uh(((C1648570stQ) interfaceC1648120ssh).LIZ);
        }
        if (interfaceC1648120ssh instanceof C2398111InW) {
            vh(AbsPanel.GiftPanelSelectType.IDLE, false);
        }
        if ((interfaceC1648120ssh instanceof C2398101InV) || (interfaceC1648120ssh instanceof C2398091InU)) {
            AbstractC1652650t00 abstractC1652650t00 = (AbstractC1652650t00) interfaceC1648120ssh;
            AbsPanel<?> absPanelLIZ = abstractC1652650t00.LIZ();
            if (abstractC1652650t00 instanceof C2398101InV) {
                z = ((C2398101InV) abstractC1652650t00).LIZIZ;
            }
            if (this.f != null) {
                if (absPanelLIZ != null) {
                    lValueOf = Long.valueOf(absPanelLIZ.LIZJ());
                } else {
                    lValueOf = null;
                }
                AbsPanel<?> absPanel = this.f;
                if (absPanel != null) {
                    lValueOf2 = Long.valueOf(absPanel.LIZJ());
                }
                if (!Intrinsics.areEqual(lValueOf, lValueOf2)) {
                    vh(AbsPanel.GiftPanelSelectType.IDLE, z);
                }
            }
            this.f = absPanelLIZ;
            if (absPanelLIZ != null && (giftPanelSelectType = absPanelLIZ.LIZLLL) != null) {
                vh(giftPanelSelectType, z);
            }
        }
    }

    public final void xh(List<? extends IGiftPage> list) {
        ImageView imageView;
        if (list != null) {
            FormatGiftDialogViewPagerAdapter formatGiftDialogViewPagerAdapter = this.e;
            Context context = this.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            formatGiftDialogViewPagerAdapter.getClass();
            ArrayList arrayList = new ArrayList();
            for (IGiftPage iGiftPage : list) {
                IGiftPage iGiftPage2 = iGiftPage;
                if (iGiftPage2.getDisplay() && iGiftPage2.getPageType() == 1) {
                    arrayList.add(iGiftPage);
                }
            }
            ((ArrayList) formatGiftDialogViewPagerAdapter.c).clear();
            ((ArrayList) formatGiftDialogViewPagerAdapter.c).addAll(arrayList);
            Iterator it = ((LinkedHashMap) formatGiftDialogViewPagerAdapter.e).entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                List<IGiftPage> list2 = formatGiftDialogViewPagerAdapter.c;
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                Iterator it2 = ((ArrayList) list2).iterator();
                while (it2.hasNext()) {
                    arrayList2.add(Integer.valueOf(((IGiftPage) it2.next()).getPageType()));
                }
                if (!arrayList2.contains(entry.getKey())) {
                    it.remove();
                }
            }
            formatGiftDialogViewPagerAdapter.notifyDataSetChanged();
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                IGiftPage iGiftPage3 = (IGiftPage) it3.next();
                if (!formatGiftDialogViewPagerAdapter.e.containsKey(Integer.valueOf(iGiftPage3.getPageType()))) {
                    formatGiftDialogViewPagerAdapter.e.put(Integer.valueOf(iGiftPage3.getPageType()), new C180S(context, formatGiftDialogViewPagerAdapter.a));
                }
                C180S c180s = (C180S) ((LinkedHashMap) formatGiftDialogViewPagerAdapter.e).get(Integer.valueOf(iGiftPage3.getPageType()));
                if (c180s != null) {
                    c180s.LLLLIL(C1648520stL.LJIIJJI(iGiftPage3.getPageType()));
                }
            }
            formatGiftDialogViewPagerAdapter.notifyDataSetChanged();
            FormatGiftDialogViewPagerAdapter formatGiftDialogViewPagerAdapter2 = this.e;
            Context context2 = this.context;
            Intrinsics.checkNotNullExpressionValue(context2, "context");
            formatGiftDialogViewPagerAdapter2.LJJ(C1648520stL.LIZJ(), context2);
        }
        if ((!C1648520stL.LJIIJJI(C1648520stL.LIZJ()).isEmpty()) && (imageView = this.h) != null) {
            imageView.setVisibility(8);
        }
    }

    public final void wh(int i, boolean z) {
        RecyclerView recyclerView;
        ViewPager viewPager = this.d;
        if (viewPager != null && (recyclerView = (RecyclerView) viewPager.findViewWithTag(Integer.valueOf(i))) != null) {
            this.e.LJJIIZ(recyclerView, i, z, false);
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.180P] */
    public FormatGiftListWidget(C1647940ssP mViewModel, C1324150kSA c1324150kSA) {
        Intrinsics.checkNotNullParameter(mViewModel, "mViewModel");
        this.a = mViewModel;
        this.b = c1324150kSA;
        this.c = new CompositeDisposable();
        this.e = new FormatGiftDialogViewPagerAdapter(mViewModel, c1324150kSA);
        this.k = new ViewPager.OnPageChangeListener() { // from class: X.180P
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                int i2;
                RecyclerView recyclerView;
                IGiftPage iGiftPage = (IGiftPage) CollectionsKt___CollectionsKt.getOrNull(C1648520stL.LJI(), i);
                if (iGiftPage == null) {
                    return;
                }
                FormatGiftListWidget formatGiftListWidget = this.a;
                FormatGiftDialogViewPagerAdapter formatGiftDialogViewPagerAdapter = formatGiftListWidget.e;
                Context context = formatGiftListWidget.context;
                Intrinsics.checkNotNullExpressionValue(context, "context");
                formatGiftDialogViewPagerAdapter.LJJ(iGiftPage.getPageType(), context);
                int i3 = 0;
                if (iGiftPage.getPageType() != C1648520stL.LIZJ()) {
                    C1644670sn8.LJFF(new C1648510stK(false, iGiftPage.getPageType(), 30));
                }
                IGiftPage iGiftPage2 = (IGiftPage) CollectionsKt___CollectionsKt.getOrNull(C1648520stL.LJI(), this.a.g);
                FormatGiftListWidget formatGiftListWidget2 = this.a;
                if (i != formatGiftListWidget2.g && iGiftPage2 != null) {
                    FormatGiftDialogViewPagerAdapter formatGiftDialogViewPagerAdapter2 = formatGiftListWidget2.e;
                    ViewPager viewPager = formatGiftListWidget2.d;
                    if (viewPager != null) {
                        recyclerView = (RecyclerView) viewPager.findViewWithTag(Integer.valueOf(iGiftPage2.getPageType()));
                    } else {
                        recyclerView = null;
                    }
                    formatGiftDialogViewPagerAdapter2.LJJI(recyclerView);
                }
                if (C1648520stL.LJIIJJI(iGiftPage.getPageType()).isEmpty()) {
                    final FormatGiftListWidget formatGiftListWidget3 = this.a;
                    formatGiftListWidget3.getClass();
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    valueAnimatorOfFloat.setDuration(400L);
                    valueAnimatorOfFloat.addUpdateListener(new AUListenerS213S0100000_29(formatGiftListWidget3, 17));
                    TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0lIR
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            ImageView imageView = formatGiftListWidget3.h;
                            if (imageView != null) {
                                imageView.setVisibility(0);
                            }
                        }
                    });
                    valueAnimatorOfFloat.start();
                } else {
                    ImageView imageView = this.a.h;
                    if (imageView != null) {
                        imageView.setVisibility(8);
                    }
                }
                this.a.wh(iGiftPage.getPageType(), true);
                IRoom iRoomLJIIIIZZ = GiftUtilsKt.LJIIIIZZ();
                int i4 = i + 1;
                FormatGiftListWidget formatGiftListWidget4 = this.a;
                int i5 = formatGiftListWidget4.g;
                String strLJJJJLL = C1645650soi.LJJJJLL(formatGiftListWidget4.Ig(iGiftPage.getPageType()));
                int pageType = iGiftPage.getPageType();
                FormatGiftListWidget formatGiftListWidget5 = this.a;
                int i6 = formatGiftListWidget5.i;
                int size = formatGiftListWidget5.Ig(iGiftPage.getPageType()).size();
                if (size == 0) {
                    i2 = 0;
                } else if (size % 4 != 0) {
                    i2 = (size / 4) + 1;
                } else {
                    i2 = size / 4;
                }
                FormatGiftListWidget formatGiftListWidget6 = this.a;
                int size2 = formatGiftListWidget6.Ig(formatGiftListWidget6.i).size();
                if (size2 != 0) {
                    if (size2 % 4 != 0) {
                        i3 = (size2 / 4) + 1;
                    } else {
                        i3 = size2 / 4;
                    }
                }
                int size3 = this.a.Ig(iGiftPage.getPageType()).size();
                FormatGiftListWidget formatGiftListWidget7 = this.a;
                C1645650soi.LJJIJLIJ(iRoomLJIIIIZZ, i4, i5, strLJJJJLL, pageType, i6, i2 + i3, size3 + formatGiftListWidget7.Ig(formatGiftListWidget7.i).size());
                FormatGiftListWidget formatGiftListWidget8 = this.a;
                formatGiftListWidget8.g = i;
                formatGiftListWidget8.i = iGiftPage.getPageType();
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x0174  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void vh(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel.GiftPanelSelectType r9, boolean r10) {
        /*
            Method dump skipped, instructions count: 447
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.format.panel.view.FormatGiftListWidget.vh(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel$GiftPanelSelectType, boolean):void");
    }
}
