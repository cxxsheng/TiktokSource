package com.bytedance.android.live.effect.sticker.ui.stickerdialogv2;

import X.AbstractC1432490nGu;
import X.C0XNL;
import X.C1427530n8u;
import X.C1432290nGa;
import X.C1432560nH1;
import X.InterfaceC1436080nMh;
import Y.ACListenerS40S0100000_2;
import Y.AObserverS260S0100000_30;
import android.content.Context;
import android.content.res.Resources;
import android.view.MotionEvent;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.api.LiveEffectScene;
import com.bytedance.android.live.effect.base.EffectDataFetchCacheType;
import com.bytedance.android.live.effect.base.LiveEffectPagerSlidingTabStrip;
import com.bytedance.android.live.effect.sticker.ui.stickerdialogv2.StickerLoadingStatus;
import com.bytedance.android.live.effect.sticker.viewmodel.StickerDataViewModel;
import com.bytedance.android.live.effect.sticker.viewmodel.StickerDialogUIViewModel;
import com.bytedance.android.live.uikit.recyclerview.LoadingStatusView;
import com.bytedance.android.live.uikit.rtl.RtlViewPager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.effectmanager.effect.model.CategoryInfoModelList;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class StickerMultiCategoryTabView extends AbstractC1432490nGu {
    public final WeakReference<LifecycleOwner> d;
    public final String e;
    public final List<Integer> f;
    public final String g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final C1432290nGa l;

    private final TextView getEmptyTextView() {
        return (TextView) this.k.getValue();
    }

    private final LiveEffectPagerSlidingTabStrip getSlideTab() {
        return (LiveEffectPagerSlidingTabStrip) this.i.getValue();
    }

    private final RtlViewPager getStickerPager() {
        return (RtlViewPager) this.j.getValue();
    }

    public final LoadingStatusView getLoading() {
        return (LoadingStatusView) this.h.getValue();
    }

    @Override // X.AbstractC1432490nGu
    public final void E1() throws Resources.NotFoundException {
        D1(getLoading(), new ACListenerS40S0100000_2(this, 337));
        LiveEffectPagerSlidingTabStrip slideTab = getSlideTab();
        if (slideTab != null) {
            slideTab.setOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.0nG4
                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrollStateChanged(int i) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrolled(int i, float f, int i2) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageSelected(int i) {
                    EffectCategoryModel effectCategoryModelDl1;
                    String key;
                    String name;
                    String name2;
                    StickerDialogUIViewModel uiViewModel = this.a.getUiViewModel();
                    if (uiViewModel != null) {
                        uiViewModel.q.setValue(Integer.valueOf(i));
                        StickerDataViewModel stickerDataViewModelBl1 = uiViewModel.bl1();
                        EffectCategoryModel effectCategoryModelEl1 = null;
                        if (stickerDataViewModelBl1 != null) {
                            effectCategoryModelDl1 = stickerDataViewModelBl1.dl1();
                        } else {
                            effectCategoryModelDl1 = null;
                        }
                        StickerDataViewModel stickerDataViewModelBl12 = uiViewModel.bl1();
                        if (stickerDataViewModelBl12 != null) {
                            effectCategoryModelEl1 = stickerDataViewModelBl12.el1(i);
                        }
                        String str = "";
                        if (effectCategoryModelEl1 == null || (key = effectCategoryModelEl1.getKey()) == null) {
                            key = "";
                        }
                        if (effectCategoryModelDl1 == null || (name = effectCategoryModelDl1.getName()) == null) {
                            name = "";
                        }
                        if (effectCategoryModelEl1 != null && (name2 = effectCategoryModelEl1.getName()) != null) {
                            str = name2;
                        }
                        uiViewModel.fl1(key, name, str);
                    }
                }
            });
        }
        RtlViewPager stickerPager = getStickerPager();
        if (stickerPager != null) {
            stickerPager.setOffscreenPageLimit(1);
            stickerPager.setAdapter(this.l);
            LiveEffectPagerSlidingTabStrip slideTab2 = getSlideTab();
            if (slideTab2 != null) {
                slideTab2.setViewPager(stickerPager);
            }
        }
        P1();
    }

    @Override // X.AbstractC1432490nGu
    public final void I1() {
        C1432560nH1<String, StickerLoadingStatus> c1432560nH1;
        C1432560nH1<String, CategoryInfoModelList> c1432560nH12;
        super.I1();
        LifecycleOwner lifecycleOwner = this.d.get();
        if (lifecycleOwner != null) {
            StickerDataViewModel stickerDataViewModel = getStickerDataViewModel();
            if (stickerDataViewModel != null && (c1432560nH12 = stickerDataViewModel.p) != null) {
                c1432560nH12.LIZIZ(this.e, lifecycleOwner, new AObserverS260S0100000_30(this, 4));
            }
            StickerDataViewModel stickerDataViewModel2 = getStickerDataViewModel();
            if (stickerDataViewModel2 != null && (c1432560nH1 = stickerDataViewModel2.r) != null) {
                c1432560nH1.LIZIZ(this.e, lifecycleOwner, new AObserverS260S0100000_30(this, 5));
            }
        }
    }

    public final void P1() {
        final StickerDataViewModel stickerDataViewModel = getStickerDataViewModel();
        if (stickerDataViewModel != null) {
            final String tabKey = this.e;
            List<Integer> childrenCategoryIDs = this.f;
            Intrinsics.checkNotNullParameter(tabKey, "tabKey");
            Intrinsics.checkNotNullParameter(childrenCategoryIDs, "childrenCategoryIDs");
            stickerDataViewModel.r.LIZJ(tabKey, StickerLoadingStatus.Loading);
            stickerDataViewModel.fl1().LJIJJLI(stickerDataViewModel.e, tabKey, childrenCategoryIDs, false, new InterfaceC1436080nMh() { // from class: X.0nGg
                @Override // X.InterfaceC1436080nMh
                public final void LIZ() {
                    stickerDataViewModel.r.LIZJ(tabKey, StickerLoadingStatus.Error);
                }

                @Override // X.InterfaceC1436080nMh
                public final void LIZIZ(CategoryInfoModelList panelInfo, EffectDataFetchCacheType cacheType) {
                    Intrinsics.checkNotNullParameter(panelInfo, "panelInfo");
                    Intrinsics.checkNotNullParameter(cacheType, "cacheType");
                    CategoryInfoModelList categoryInfoModelList = new CategoryInfoModelList();
                    String str = tabKey;
                    ArrayList arrayList = new ArrayList();
                    EffectCategoryModel effectCategoryModel = new EffectCategoryModel("", "", "", null, null, new ArrayList(), new ArrayList(), null, false, null, 0, new ArrayList());
                    effectCategoryModel.setName("全部");
                    effectCategoryModel.setKey(str);
                    arrayList.add(effectCategoryModel);
                    List<EffectCategoryModel> categoryList = panelInfo.getCategoryList();
                    if (categoryList != null) {
                        arrayList.addAll(categoryList);
                    }
                    categoryInfoModelList.setCategoryList(arrayList);
                    stickerDataViewModel.p.LIZJ(tabKey, categoryInfoModelList);
                    stickerDataViewModel.r.LIZJ(tabKey, StickerLoadingStatus.Normal);
                }
            });
        }
    }

    @Override // X.AbstractC1432490nGu, androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.ef.st.ui.stickerdialogv2.StickerMultiCategoryTabView", "com_bytedance_android_live_effect_sticker_ui_stickerdialogv2_StickerMultiCategoryTabView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void L1(CategoryInfoModelList categoryInfoModelList) {
        String str;
        String tabKey;
        List<EffectCategoryModel> listEmptyList;
        C1427530n8u c1427530n8u;
        List<EffectCategoryModel> categoryList = categoryInfoModelList.getCategoryList();
        if (categoryList == null) {
            categoryList = CollectionsKt__CollectionsKt.emptyList();
        }
        int iIl1 = 0;
        if (categoryList.isEmpty()) {
            TextView emptyTextView = getEmptyTextView();
            if (emptyTextView != null) {
                emptyTextView.setText(this.g);
            }
            TextView emptyTextView2 = getEmptyTextView();
            if (emptyTextView2 != null) {
                emptyTextView2.setVisibility(0);
                return;
            }
            return;
        }
        TextView emptyTextView3 = getEmptyTextView();
        if (emptyTextView3 != null) {
            emptyTextView3.setVisibility(4);
        }
        C1432290nGa c1432290nGa = this.l;
        c1432290nGa.getClass();
        ((ArrayList) c1432290nGa.j).clear();
        ((ArrayList) c1432290nGa.j).addAll(categoryList);
        c1432290nGa.notifyDataSetChanged();
        LiveEffectPagerSlidingTabStrip slideTab = getSlideTab();
        if (slideTab != null) {
            slideTab.LIZIZ();
        }
        StickerDataViewModel stickerDataViewModel = getStickerDataViewModel();
        C1427530n8u c1427530n8u2 = null;
        if (stickerDataViewModel != null && (c1427530n8u = stickerDataViewModel.i) != null) {
            str = c1427530n8u.LIZ;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, this.e)) {
            return;
        }
        StickerDataViewModel stickerDataViewModel2 = getStickerDataViewModel();
        if (stickerDataViewModel2 != null) {
            c1427530n8u2 = stickerDataViewModel2.i;
        }
        RtlViewPager stickerPager = getStickerPager();
        if (stickerPager == null) {
            return;
        }
        StickerDataViewModel stickerDataViewModel3 = getStickerDataViewModel();
        if (stickerDataViewModel3 != null) {
            if (c1427530n8u2 == null || (tabKey = c1427530n8u2.LIZIZ) == null) {
                tabKey = this.e;
            }
            String parentTabKey = this.e;
            Intrinsics.checkNotNullParameter(tabKey, "tabKey");
            Intrinsics.checkNotNullParameter(parentTabKey, "parentTabKey");
            CategoryInfoModelList categoryInfoModelListLIZ = stickerDataViewModel3.p.LIZ(parentTabKey);
            if (categoryInfoModelListLIZ == null || (listEmptyList = categoryInfoModelListLIZ.getCategoryList()) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            iIl1 = StickerDataViewModel.il1(tabKey, listEmptyList, true);
        }
        stickerPager.setCurrentItem(iIl1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StickerMultiCategoryTabView(Context mContext, LiveEffectContextFactoryDelegate$Type mType, LiveEffectScene mScene, WeakReference<LifecycleOwner> lifecycleOwner, String tabKey, List<Integer> childrenCategoryIDs, String emptyText) {
        super(mContext, R.layout.__res_0x7f0d3b32, mType, mScene);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(mType, "mType");
        Intrinsics.checkNotNullParameter(mScene, "mScene");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(tabKey, "tabKey");
        Intrinsics.checkNotNullParameter(childrenCategoryIDs, "childrenCategoryIDs");
        Intrinsics.checkNotNullParameter(emptyText, "emptyText");
        this.d = lifecycleOwner;
        this.e = tabKey;
        this.f = childrenCategoryIDs;
        this.g = emptyText;
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 535));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 536));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 537));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 534));
        this.l = new C1432290nGa(mContext, lifecycleOwner, mType, mScene, false, true, tabKey);
    }
}
