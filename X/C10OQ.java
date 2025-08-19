package X;

import android.graphics.Rect;
import android.view.View;
import androidx.activity.result.ActivityResultCaller;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.profile.api.CollectionType;
import com.ss.android.ugc.aweme.profile.subtab.ProfileSubTabScrollView;
import com.ss.android.ugc.aweme.profile.subtab.SubTabItemDataWrapper;
import com.ss.android.ugc.aweme.profile.ui.subtab.IProfileSubTabCreator;
import com.ss.android.ugc.aweme.profile.ui.tab.IProfileSubTabVisibleListener;
import com.ss.android.ugc.aweme.profile.util.TabStayDurationMobHelper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10OQ, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10OQ extends C10OP<C19269810Kf> {
    public boolean LJIIL;
    public ProfileSubTabScrollView LJIILIIL;
    public int LJIILJJIL;
    public final List<C10OR> LJIILL;
    public Function0<C783810Ui8> LJIILLIIL;
    public int LJIIZILJ;
    public final Rect LJIJ;

    public final void LJII() {
        ActivityResultCaller activityResultCaller = this.LJ;
        ProfileSubTabScrollView profileSubTabScrollView = this.LJIILIIL;
        if (profileSubTabScrollView != null) {
            profileSubTabScrollView.getGlobalVisibleRect(this.LJIJ);
        }
        if (this.LJIJ.top <= this.LJIILJJIL && (activityResultCaller instanceof C10OS)) {
            View viewLJJLIIIJJIZ = ((C10OS) activityResultCaller).LJJLIIIJJIZ();
            if (viewLJJLIIIJJIZ != null && viewLJJLIIIJJIZ.getVisibility() == 0) {
                ProfileSubTabScrollView profileSubTabScrollView2 = this.LJIILIIL;
                if (profileSubTabScrollView2 != null) {
                    profileSubTabScrollView2.setSubFragmentOnTopFlag(viewLJJLIIIJJIZ);
                    return;
                }
                return;
            }
            ProfileSubTabScrollView profileSubTabScrollView3 = this.LJIILIIL;
            if (profileSubTabScrollView3 == null) {
                return;
            }
            profileSubTabScrollView3.setOverTop(false);
        }
    }

    @Override // X.C10OP
    public final Set<IProfileSubTabCreator> LIZIZ() {
        int i = C10O2.LIZ;
        if (C10O2.LIZIZ && this.LJIIL) {
            ServiceManager.get();
            Set<IProfileSubTabCreator> setCom_ss_android_ugc_aweme_profile_ui_subtab_IProfileCollectSubTabCreator = MonsterSingleTon.com_ss_android_ugc_aweme_profile_ui_subtab_IProfileCollectSubTabCreator(true);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Intrinsics.checkNotNull(setCom_ss_android_ugc_aweme_profile_ui_subtab_IProfileCollectSubTabCreator);
            for (IProfileSubTabCreator iProfileSubTabCreator : setCom_ss_android_ugc_aweme_profile_ui_subtab_IProfileCollectSubTabCreator) {
                int i2 = iProfileSubTabCreator.getSubTabItemData().LIZ;
                Collection collection = this.LIZIZ;
                if (collection != null) {
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        if (((C19269810Kf) it.next()).LIZLLL().getClientType() == i2) {
                            Intrinsics.checkNotNull(iProfileSubTabCreator);
                            linkedHashSet.add(iProfileSubTabCreator);
                        }
                    }
                }
            }
            return linkedHashSet;
        }
        ServiceManager.get();
        Set<IProfileSubTabCreator> setCom_ss_android_ugc_aweme_profile_ui_subtab_IProfileCollectSubTabCreator2 = MonsterSingleTon.com_ss_android_ugc_aweme_profile_ui_subtab_IProfileCollectSubTabCreator(true);
        Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_profile_ui_subtab_IProfileCollectSubTabCreator2, "getServices(...)");
        return setCom_ss_android_ugc_aweme_profile_ui_subtab_IProfileCollectSubTabCreator2;
    }

    @Override // X.C10OP
    public final void LIZLLL(int i) {
        IProfileSubTabVisibleListener iProfileSubTabVisibleListener;
        if (this.LJIIJJI) {
            SubTabItemDataWrapper subTabItemDataWrapperLIZ = LIZ(i);
            C10OS c10os = null;
            if (subTabItemDataWrapperLIZ != null) {
                c10os = subTabItemDataWrapperLIZ.LIZIZ;
            }
            if ((c10os instanceof IProfileSubTabVisibleListener) && (iProfileSubTabVisibleListener = (IProfileSubTabVisibleListener) c10os) != null) {
                iProfileSubTabVisibleListener.Bf(false, IProfileSubTabVisibleListener.VisibleChangeType.TAB_SWITCH_CHANGE);
            }
        }
    }

    public final Integer LJI(CollectionType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        List<SubTabItemDataWrapper> value = this.LIZJ.getValue();
        if (value != null) {
            Iterator<SubTabItemDataWrapper> it = value.iterator();
            int i = 0;
            while (true) {
                if (it.hasNext()) {
                    if (it.next().LIZ().LIZ == type.getClientType()) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            return Integer.valueOf(i);
        }
        return null;
    }

    @Override // X.C10OP
    public final void LJ(int i) {
        MutableLiveData<Integer> mutableLiveData;
        C19290610Sf c19290610SfLIZJ;
        TabStayDurationMobHelper tabStayDurationMobHelper;
        IProfileSubTabVisibleListener iProfileSubTabVisibleListener;
        C10OS c10os = null;
        if (this.LJIIJJI) {
            if (this.LJIIZILJ == i) {
                return;
            }
            this.LJIIZILJ = i;
            SubTabItemDataWrapper subTabItemDataWrapperLIZ = LIZ(i);
            if (subTabItemDataWrapperLIZ != null) {
                c10os = subTabItemDataWrapperLIZ.LIZIZ;
            }
            if ((c10os instanceof IProfileSubTabVisibleListener) && (iProfileSubTabVisibleListener = (IProfileSubTabVisibleListener) c10os) != null) {
                iProfileSubTabVisibleListener.Bf(this.LJIIIZ, IProfileSubTabVisibleListener.VisibleChangeType.TAB_SWITCH_CHANGE);
            }
        } else {
            super.LJ(i);
        }
        if (C01AW.LIZ || this.LJIIJJI) {
            LJII();
        }
        if (this.LJIIL && (c19290610SfLIZJ = C19287610Rb.LIZJ(this.LJ)) != null && (tabStayDurationMobHelper = c19290610SfLIZJ.LJIJJLI) != null) {
            CollectionType.Companion.getClass();
            tabStayDurationMobHelper.LIZJ(C19269910Kg.LIZ(i));
        }
        C783810Ui8 c783810Ui8Invoke = this.LJIILLIIL.invoke();
        if (c783810Ui8Invoke != null && (mutableLiveData = c783810Ui8Invoke.a) != null) {
            mutableLiveData.setValue(1);
        }
        Iterator it = ((ArrayList) this.LJIILL).iterator();
        while (it.hasNext()) {
            C10OR c10or = (C10OR) it.next();
            CollectionType.Companion.getClass();
            C19269910Kg.LIZ(i);
            c10or.LIZIZ();
        }
    }

    public C10OQ(boolean z, List list) {
        super(z, list);
        this.LJIILL = new ArrayList();
        this.LJIILLIIL = AFLambdaS336S0000000_38.get$arr$(584);
        this.LJIIZILJ = -1;
        this.LJIJ = new Rect();
    }

    public final List<SubTabItemDataWrapper> LJIIIIZZ(List<C19269810Kf> list, Map<Integer, SubTabItemDataWrapper> tabMap) {
        SubTabItemDataWrapper subTabItemDataWrapper;
        Intrinsics.checkNotNullParameter(tabMap, "tabMap");
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            for (C19269810Kf c19269810Kf : list) {
                if (c19269810Kf.LIZLLL().getClientType() != -1 && (subTabItemDataWrapper = tabMap.get(Integer.valueOf(c19269810Kf.LIZLLL().getClientType()))) != null) {
                    subTabItemDataWrapper.LIZJ = c19269810Kf.LIZJ();
                    subTabItemDataWrapper.LIZLLL = c19269810Kf.LIZIZ();
                    subTabItemDataWrapper.LJ = c19269810Kf.LJ();
                    arrayList.add(subTabItemDataWrapper);
                }
            }
        }
        return arrayList;
    }
}
