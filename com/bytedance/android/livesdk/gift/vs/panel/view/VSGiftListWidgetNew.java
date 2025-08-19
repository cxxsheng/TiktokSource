package com.bytedance.android.livesdk.gift.vs.panel.view;

import X.AbstractC1652650t00;
import X.C1621630sBy;
import X.C1643820sll;
import X.C1644670sn8;
import X.C1647940ssP;
import X.C1647950ssQ;
import X.C1648180ssn;
import X.C1648220ssr;
import X.C1648290ssy;
import X.C1648570stQ;
import X.C1648600stT;
import X.C1648610stU;
import X.C1648840str;
import X.C1649910sva;
import X.C180Q;
import X.C180R;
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
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt;
import com.bytedance.android.livesdk.gift.vs.panel.adapter.VSGiftDialogViewPagerAdapter;
import com.bytedance.android.livesdk.gift.vs.panel.view.VSGiftListWidgetNew;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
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
import t.TimonTransmit;

/* loaded from: classes39.dex */
public final class VSGiftListWidgetNew extends LiveRecyclableWidget {
    public final C1647940ssP a;
    public final C1649910sva b;
    public final CompositeDisposable c;
    public ViewPager d;
    public final VSGiftDialogViewPagerAdapter e;
    public AbsPanel<?> f;
    public int g;
    public ImageView h;
    public int i;
    public Disposable j;
    public boolean k;
    public final C180Q l;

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
            return (RecyclerView) viewPager.findViewWithTag(Integer.valueOf(C1648290ssy.LJFF()));
        }
        return null;
    }

    public final C180R Lg() {
        return (C180R) ((LinkedHashMap) this.e.f).get(Integer.valueOf(C1648290ssy.LJFF()));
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
            Iterator it = ((ArrayList) this.e.d).iterator();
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
        List<AbsPanel<?>> listLJIILLIIL = C1648290ssy.LJIILLIIL(i);
        HashMap<Long, Long> map = new HashMap<>();
        if (layoutManager instanceof LinearLayoutManager) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            int iFindFirstCompletelyVisibleItemPosition = linearLayoutManager.findFirstCompletelyVisibleItemPosition();
            int iFindLastCompletelyVisibleItemPosition = linearLayoutManager.findLastCompletelyVisibleItemPosition();
            if (iFindFirstCompletelyVisibleItemPosition <= iFindLastCompletelyVisibleItemPosition) {
                while (true) {
                    if (iFindFirstCompletelyVisibleItemPosition >= 0 && iFindFirstCompletelyVisibleItemPosition < listLJIILLIIL.size()) {
                        AbsPanel<?> absPanel = listLJIILLIIL.get(iFindFirstCompletelyVisibleItemPosition);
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
                IntProgression intProgression = (IntProgression) ((LinkedHashMap) this.e.j).get(Integer.valueOf(i));
                if (intProgression != null && (first = intProgression.getFirst()) <= (last = intProgression.getLast())) {
                    while (true) {
                        if (first >= 0 && first < listLJIILLIIL.size()) {
                            AbsPanel<?> absPanel2 = listLJIILLIIL.get(first);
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
    public final void onLoad(Object[] objArr) throws Resources.NotFoundException {
        int iLIZJ;
        MutableLiveData<C2459209db> mutableLiveData;
        ViewPager viewPager = this.d;
        if (viewPager != null) {
            viewPager.setAdapter(this.e);
        }
        ViewPager viewPager2 = this.d;
        if (viewPager2 != null) {
            viewPager2.addOnPageChangeListener(this.l);
        }
        int iIntValue = ((Number) C1644670sn8.LIZ().LIZJ(GiftConfigKey.KEY_GIFT_LIST_EMPTY_ICON, Integer.valueOf(R.drawable.__res_0x7f086780))).intValue();
        ImageView imageView = this.h;
        if (imageView != null) {
            imageView.setImageResource(iIntValue);
        }
        C1649910sva c1649910sva = this.b;
        if (c1649910sva != null && (mutableLiveData = c1649910sva.b) != null) {
            mutableLiveData.observe(this, new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 24));
        }
        C1644670sn8.LIZLLL("GiftListViewModel", this, new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 25), true);
        C1644670sn8.LIZLLL("GiftTabViewModel", this, new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 26), true);
        C1644670sn8.LIZLLL("GiftDialogViewModel", this, new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 27), true);
        if (this.k) {
            View viewFindViewById = findViewById(R.id.mask_view);
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(8);
            }
            View viewFindViewById2 = findViewById(R.id.qj__res_0x7f0a6df4);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setVisibility(8);
            }
            if (!PadConfigUtils.LIZJ() && !C1648180ssn.LIZ()) {
                iLIZJ = C1621630sBy.LIZJ(5.0f);
            } else {
                iLIZJ = C1621630sBy.LIZJ(15.0f);
            }
            View view = this.contentView;
            view.setPadding(view.getPaddingLeft(), iLIZJ, this.contentView.getPaddingRight(), this.contentView.getPaddingBottom());
        }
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
                    uh(C1648290ssy.LJFF());
                }
            }
            if (Kg() != null) {
                wh(C1648290ssy.LJFF(), false);
            }
            if (Kg() == null && ((disposable = this.j) == null || disposable.isDisposed())) {
                ObservableCompat observableCompat = ObservableCompat.LIZ;
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                observableCompat.getClass();
                this.j = ObservableCompat.LIZJ(200L, timeUnit).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS927S0100000_43(this, 366), 8));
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
            VSGiftDialogViewPagerAdapter vSGiftDialogViewPagerAdapter = this.e;
            Context context = this.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            vSGiftDialogViewPagerAdapter.getClass();
            ArrayList arrayList = new ArrayList();
            for (IGiftPage iGiftPage : list) {
                if (iGiftPage.getDisplay()) {
                    arrayList.add(iGiftPage);
                }
            }
            ((ArrayList) vSGiftDialogViewPagerAdapter.d).clear();
            ((ArrayList) vSGiftDialogViewPagerAdapter.d).addAll(arrayList);
            Iterator it = ((LinkedHashMap) vSGiftDialogViewPagerAdapter.f).entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                List<IGiftPage> list2 = vSGiftDialogViewPagerAdapter.d;
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                Iterator it2 = ((ArrayList) list2).iterator();
                while (it2.hasNext()) {
                    arrayList2.add(Integer.valueOf(((IGiftPage) it2.next()).getPageType()));
                }
                if (!arrayList2.contains(entry.getKey())) {
                    it.remove();
                }
            }
            vSGiftDialogViewPagerAdapter.notifyDataSetChanged();
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                IGiftPage iGiftPage2 = (IGiftPage) it3.next();
                if (!vSGiftDialogViewPagerAdapter.f.containsKey(Integer.valueOf(iGiftPage2.getPageType()))) {
                    vSGiftDialogViewPagerAdapter.f.put(Integer.valueOf(iGiftPage2.getPageType()), new C180R(context, vSGiftDialogViewPagerAdapter.a, vSGiftDialogViewPagerAdapter.b));
                }
                C180R c180r = (C180R) ((LinkedHashMap) vSGiftDialogViewPagerAdapter.f).get(Integer.valueOf(iGiftPage2.getPageType()));
                if (c180r != null) {
                    c180r.LLLLIL(C1648290ssy.LJIILLIIL(iGiftPage2.getPageType()));
                }
            }
            vSGiftDialogViewPagerAdapter.notifyDataSetChanged();
            VSGiftDialogViewPagerAdapter vSGiftDialogViewPagerAdapter2 = this.e;
            Context context2 = this.context;
            Intrinsics.checkNotNullExpressionValue(context2, "context");
            vSGiftDialogViewPagerAdapter2.LJJ(C1648290ssy.LJFF(), context2);
        }
        if ((!C1648290ssy.LJIILLIIL(C1648290ssy.LJFF()).isEmpty()) && (imageView = this.h) != null) {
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

    /* JADX WARN: Type inference failed for: r0v3, types: [X.180Q] */
    public VSGiftListWidgetNew(C1647940ssP mViewModel, C1649910sva c1649910sva) {
        Intrinsics.checkNotNullParameter(mViewModel, "mViewModel");
        this.a = mViewModel;
        this.b = c1649910sva;
        this.c = new CompositeDisposable();
        this.e = new VSGiftDialogViewPagerAdapter(mViewModel, c1649910sva);
        this.l = new ViewPager.OnPageChangeListener() { // from class: X.180Q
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
                IGiftPage iGiftPage = (IGiftPage) CollectionsKt___CollectionsKt.getOrNull(C1648290ssy.LJIIJ(), i);
                if (iGiftPage == null) {
                    return;
                }
                VSGiftListWidgetNew vSGiftListWidgetNew = this.a;
                VSGiftDialogViewPagerAdapter vSGiftDialogViewPagerAdapter = vSGiftListWidgetNew.e;
                Context context = vSGiftListWidgetNew.context;
                Intrinsics.checkNotNullExpressionValue(context, "context");
                vSGiftDialogViewPagerAdapter.LJJ(iGiftPage.getPageType(), context);
                int i3 = 0;
                if (iGiftPage.getPageType() != C1648290ssy.LJFF()) {
                    C1644670sn8.LJFF(new C1648510stK(false, iGiftPage.getPageType(), 30));
                }
                IGiftPage iGiftPage2 = (IGiftPage) CollectionsKt___CollectionsKt.getOrNull(C1648290ssy.LJIIJ(), this.a.g);
                VSGiftListWidgetNew vSGiftListWidgetNew2 = this.a;
                if (i != vSGiftListWidgetNew2.g && iGiftPage2 != null) {
                    VSGiftDialogViewPagerAdapter vSGiftDialogViewPagerAdapter2 = vSGiftListWidgetNew2.e;
                    ViewPager viewPager = vSGiftListWidgetNew2.d;
                    if (viewPager != null) {
                        recyclerView = (RecyclerView) viewPager.findViewWithTag(Integer.valueOf(iGiftPage2.getPageType()));
                    } else {
                        recyclerView = null;
                    }
                    vSGiftDialogViewPagerAdapter2.LJJI(recyclerView);
                }
                if (C1648290ssy.LJIILLIIL(iGiftPage.getPageType()).isEmpty()) {
                    final VSGiftListWidgetNew vSGiftListWidgetNew3 = this.a;
                    vSGiftListWidgetNew3.getClass();
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    valueAnimatorOfFloat.setDuration(400L);
                    valueAnimatorOfFloat.addUpdateListener(new AUListenerS213S0100000_29(vSGiftListWidgetNew3, 18));
                    TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0lIS
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            ImageView imageView = vSGiftListWidgetNew3.h;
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
                VSGiftListWidgetNew vSGiftListWidgetNew4 = this.a;
                int i5 = vSGiftListWidgetNew4.g;
                String strLJJJJLL = C1645650soi.LJJJJLL(vSGiftListWidgetNew4.Ig(iGiftPage.getPageType()));
                int pageType = iGiftPage.getPageType();
                VSGiftListWidgetNew vSGiftListWidgetNew5 = this.a;
                int i6 = vSGiftListWidgetNew5.i;
                int size = vSGiftListWidgetNew5.Ig(iGiftPage.getPageType()).size();
                if (size == 0) {
                    i2 = 0;
                } else if (size % 4 != 0) {
                    i2 = (size / 4) + 1;
                } else {
                    i2 = size / 4;
                }
                VSGiftListWidgetNew vSGiftListWidgetNew6 = this.a;
                int size2 = vSGiftListWidgetNew6.Ig(vSGiftListWidgetNew6.i).size();
                if (size2 != 0) {
                    if (size2 % 4 != 0) {
                        i3 = (size2 / 4) + 1;
                    } else {
                        i3 = size2 / 4;
                    }
                }
                int size3 = this.a.Ig(iGiftPage.getPageType()).size();
                VSGiftListWidgetNew vSGiftListWidgetNew7 = this.a;
                C1645650soi.LJJIJLIJ(iRoomLJIIIIZZ, i4, i5, strLJJJJLL, pageType, i6, i2 + i3, size3 + vSGiftListWidgetNew7.Ig(vSGiftListWidgetNew7.i).size());
                VSGiftListWidgetNew vSGiftListWidgetNew8 = this.a;
                vSGiftListWidgetNew8.g = i;
                vSGiftListWidgetNew8.i = iGiftPage.getPageType();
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
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.vs.panel.view.VSGiftListWidgetNew.vh(com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel$GiftPanelSelectType, boolean):void");
    }
}
