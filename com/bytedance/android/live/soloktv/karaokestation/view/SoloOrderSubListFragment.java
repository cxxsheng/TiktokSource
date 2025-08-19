package com.bytedance.android.live.soloktv.karaokestation.view;

import X.C270860Acj;
import X.C655520Pgh;
import X.C655580Pgn;
import X.InterfaceC270890Acm;
import X.InterfaceC271390Ada;
import X.InterfaceC655140Pg5;
import android.content.res.Resources;
import android.view.View;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.live.ktv.common.karaokestation.model.SecondLevelTabViewSelectedType;
import com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.BaseSecondLevelTabFragment;
import com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.BaseSecondTabSubListFragment;
import com.bytedance.android.live.ktv.common.ordersong.view.SongTextSwitcher;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.live.soloktv.karaokestation.SoloKtvOrderSongDataContext;
import com.bytedance.android.live.soloktv.util.SoloKtvSettingHelper;
import com.bytedance.android.livesdk.config.SoloUiKtvConfig;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.message.model.PersonalSongInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class SoloOrderSubListFragment extends BaseSecondTabSubListFragment {
    public static final C655580Pgn Companion = new Object() { // from class: X.0Pgn
    };

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.BaseSecondTabSubListFragment, com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.BaseSecondLevelTabFragment, com.bytedance.android.live.ktv.common.karaokestation.view.BaseTabFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/live/soloktv/karaokestation/view/SoloOrderSubListFragment";
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.BaseSecondTabSubListFragment, com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.BaseSecondLevelTabFragment, com.bytedance.android.live.ktv.common.karaokestation.view.BaseTabFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "SoloOrderSubListFragment";
    }

    public SoloOrderSubListFragment() {
        this(new C270860Acj(0, 0, 65535), null);
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.BaseSecondTabSubListFragment, com.bytedance.android.live.ktv.common.karaokestation.view.BaseTabFragment
    public void initView(View view) throws Resources.NotFoundException {
        super.initView(view);
        getMViewPager().addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.0Pgc
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                String str;
                C270860Acj c270860Acj;
                BaseSecondLevelTabFragment baseSecondLevelTabFragment;
                C270860Acj secondTabData;
                this.a.checkSwitcherVisible(i);
                ArrayList<BaseSecondLevelTabFragment> subTabs = this.a.getSubTabs();
                if (subTabs != null && (baseSecondLevelTabFragment = (BaseSecondLevelTabFragment) KtvUtilsKt.LJJIJLIJ(i, subTabs)) != null && (secondTabData = baseSecondLevelTabFragment.getSecondTabData()) != null) {
                    this.a.onSecondLevelTabSelectStateChange(true, SecondLevelTabViewSelectedType.CLICK, secondTabData);
                }
                ArrayList<C270860Acj> arrayList = this.a.getSecondLevelTabData().LJIILIIL;
                if (arrayList == null || (c270860Acj = arrayList.get(i)) == null || (str = c270860Acj.LIZIZ) == null) {
                    str = "推荐";
                }
                C653580PdZ.G.getClass();
                String str2 = C652510Pbq.LIZ().g;
                if (str2 == null) {
                    str2 = "";
                }
                C652710PcA.LJJJIL(str, str2, ((SoloUiKtvConfig) SoloKtvSettingHelper.LIZ.getValue()).getFirstTabName());
            }
        });
        checkSwitcherVisible(getMViewPager().getCurrentItem());
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.BaseSecondTabSubListFragment
    public void onSortTypeSelected(String sortType) {
        C270860Acj c270860Acj;
        Intrinsics.checkNotNullParameter(sortType, "sortType");
        int currentItem = getMViewPager().getCurrentItem();
        ArrayList<C270860Acj> arrayList = getSecondLevelTabData().LJIILIIL;
        if (arrayList != null && (c270860Acj = arrayList.get(currentItem)) != null && Intrinsics.areEqual(c270860Acj.LIZ, "recently")) {
            SoloKtvOrderSongDataContext.e.getClass();
            InterfaceC270890Acm interfaceC270890AcmLIZ = SoloKtvOrderSongDataContext.Companion.LIZ();
            if (interfaceC270890AcmLIZ != null) {
                interfaceC270890AcmLIZ.Dk(sortType, c270860Acj);
            }
        }
    }

    public final void checkSwitcherVisible(int i) {
        BaseSecondLevelTabFragment baseSecondLevelTabFragment;
        C270860Acj secondTabData;
        List<MusicPanel> list;
        String strEv;
        BaseSecondLevelTabFragment baseSecondLevelTabFragment2;
        ArrayList<BaseSecondLevelTabFragment> subTabs = getSubTabs();
        String secondLevelTabName = null;
        if (subTabs != null && (baseSecondLevelTabFragment = (BaseSecondLevelTabFragment) KtvUtilsKt.LJJIJLIJ(i, subTabs)) != null && (secondTabData = baseSecondLevelTabFragment.getSecondTabData()) != null && (list = secondTabData.LJFF) != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                PersonalSongInfo personalSongInfoLJJII = ((MusicPanel) next).getMusic().LJJII();
                if (personalSongInfoLJJII != null && ((int) personalSongInfoLJJII.getMidiScore()) > 0) {
                    if (next != null) {
                        ArrayList<BaseSecondLevelTabFragment> subTabs2 = getSubTabs();
                        if (subTabs2 != null && (baseSecondLevelTabFragment2 = (BaseSecondLevelTabFragment) KtvUtilsKt.LJJIJLIJ(i, subTabs2)) != null) {
                            secondLevelTabName = baseSecondLevelTabFragment2.getSecondLevelTabName();
                        }
                        if (Intrinsics.areEqual(secondLevelTabName, "recently")) {
                            SoloKtvOrderSongDataContext.e.getClass();
                            InterfaceC270890Acm interfaceC270890AcmLIZ = SoloKtvOrderSongDataContext.Companion.LIZ();
                            if (interfaceC270890AcmLIZ == null || (strEv = interfaceC270890AcmLIZ.ev()) == null) {
                                strEv = C655520Pgh.LIZIZ;
                            }
                            onSortTypeSelected(strEv);
                            SongTextSwitcher sortSwitcher = getSortSwitcher();
                            if (sortSwitcher != null) {
                                sortSwitcher.setVisibility(0);
                                return;
                            }
                            return;
                        }
                    }
                }
            }
        }
        SongTextSwitcher sortSwitcher2 = getSortSwitcher();
        if (sortSwitcher2 == null) {
            return;
        }
        sortSwitcher2.setVisibility(8);
    }

    @JvmStatic
    public static final InterfaceC655140Pg5 newInstance(C270860Acj secondLevelTabData, InterfaceC271390Ada interfaceC271390Ada) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(secondLevelTabData, "secondLevelTabData");
        return new SoloOrderSubListFragment(secondLevelTabData, interfaceC271390Ada);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SoloOrderSubListFragment(C270860Acj secondLevelTabData, InterfaceC271390Ada interfaceC271390Ada) {
        super(secondLevelTabData, interfaceC271390Ada);
        Intrinsics.checkNotNullParameter(secondLevelTabData, "secondLevelTabData");
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.BaseSecondTabSubListFragment
    public BaseSecondLevelTabFragment createSubTabFragment(C270860Acj secondLevelTabData, InterfaceC271390Ada interfaceC271390Ada) {
        Intrinsics.checkNotNullParameter(secondLevelTabData, "secondLevelTabData");
        SoloKtvSecondLevelTabFragment.Companion.getClass();
        SoloKtvSecondLevelTabFragment soloKtvSecondLevelTabFragment = new SoloKtvSecondLevelTabFragment(secondLevelTabData, interfaceC271390Ada);
        Intrinsics.checkNotNull(soloKtvSecondLevelTabFragment, "null cannot be cast to non-null type com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.BaseSecondLevelTabFragment");
        return soloKtvSecondLevelTabFragment;
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.BaseSecondTabSubListFragment, com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.BaseSecondLevelTabFragment, X.InterfaceC655140Pg5
    public void setDataAndNotify(C270860Acj subTabData, Function3<? super List<MusicPanel>, ? super List<Object>, ? super C270860Acj, Unit> fillAdapterDataAction) {
        Intrinsics.checkNotNullParameter(subTabData, "subTabData");
        Intrinsics.checkNotNullParameter(fillAdapterDataAction, "fillAdapterDataAction");
        super.setDataAndNotify(subTabData, fillAdapterDataAction);
        checkSwitcherVisible(getMViewPager().getCurrentItem());
    }
}
