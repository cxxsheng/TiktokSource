package X;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.base.proto.INetworkModule;
import com.ss.android.ugc.aweme.search.visualsearch.container.fragment.VisualSearchModuleFragment;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.VSearchDrawCircleEnable;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.VSearchEntranceDrawCircleWhiteList;
import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualResultState;
import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchResultViewModel;
import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchViewModel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0h5d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public class C1194860h5d extends VisualSearchModuleFragment {
    @Override // com.ss.android.ugc.aweme.search.visualsearch.container.fragment.VisualSearchModuleFragment, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.container.ModuleFragment, X.C0ZHK, X.C900270ZDi, com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/search/visualsearch/container/fragment/VisualSearchMixModuleFragment";
    }

    @Override // com.ss.android.ugc.aweme.search.visualsearch.container.fragment.VisualSearchModuleFragment, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.container.ModuleFragment, X.C0ZHK, X.C900270ZDi, com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "VisualSearchMixModuleFragment";
    }

    @Override // X.C0ZHK, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.search.visualsearch.container.fragment.VisualSearchModuleFragment
    public final void UV(Integer num) {
        YV(num, false);
    }

    @Override // com.ss.android.ugc.aweme.search.visualsearch.container.fragment.VisualSearchModuleFragment, X.C0ZHK, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (z) {
            EventBusWrapper.register(this);
        } else {
            EventBusWrapper.unregister(this);
        }
    }

    @Subscribe
    public final void onOCRSearchDegradeEvent(C1195390h6U event) {
        Intrinsics.checkNotNullParameter(event, "event");
        VisualSearchResultViewModel visualSearchResultViewModel = this.G;
        if (visualSearchResultViewModel != null) {
            visualSearchResultViewModel.fl1("vision_general").LJIIIIZZ.setValue(Boolean.TRUE);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe
    public final void onRepeatSearchCurrentIndex(C1195400h6V event) {
        Integer num;
        MutableLiveData mutableLiveDataDl1;
        Intrinsics.checkNotNullParameter(event, "event");
        VisualSearchResultViewModel visualSearchResultViewModel = this.G;
        if (visualSearchResultViewModel != null && (mutableLiveDataDl1 = visualSearchResultViewModel.dl1(TV())) != null) {
            num = (Integer) mutableLiveDataDl1.getValue();
        } else {
            num = null;
        }
        YV(num, true);
    }

    public static boolean WV(C1194840h5b c1194840h5b) {
        String str;
        String strLJJJI = null;
        if (c1194840h5b != null) {
            strLJJJI = c1194840h5b.LJJJI();
        }
        if (strLJJJI == null && c1194840h5b != null) {
            if (c1194840h5b.LJJJJI() == null) {
                if (c1194840h5b != null && (str = (String) c1194840h5b.LJ.getValue(c1194840h5b, C1194840h5b.LJJIZ[1])) != null && str.length() != 0) {
                    return true;
                }
            } else {
                return true;
            }
        }
        return false;
    }

    public boolean VV(C1194840h5b c1194840h5b, C1194840h5b newRequest) {
        Integer numLJJJIL;
        Intrinsics.checkNotNullParameter(newRequest, "newRequest");
        if (c1194840h5b != null) {
            numLJJJIL = c1194840h5b.LJJJIL();
        } else {
            numLJJJIL = null;
        }
        return Intrinsics.areEqual(numLJJJIL, newRequest.LJJJIL());
    }

    @Override // com.ss.android.ugc.aweme.search.visualsearch.container.fragment.VisualSearchModuleFragment, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.container.ModuleFragment, X.C0ZHK, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String str;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (Intrinsics.areEqual(TV(), "vision_general") && VSearchDrawCircleEnable.LIZ()) {
            String[] strArr = VSearchEntranceDrawCircleWhiteList.LIZ;
            VisualSearchResultViewModel visualSearchResultViewModel = this.G;
            if (visualSearchResultViewModel != null) {
                str = visualSearchResultViewModel.j;
            } else {
                str = null;
            }
            if (VSearchEntranceDrawCircleWhiteList.LIZ(str)) {
                EventBusWrapper.postSticky(new C1195090h60());
            }
        }
    }

    public void XV(boolean z, C1194840h5b newRequest) {
        VisualResultState value;
        NextLiveData<VisualResultState> nextLiveDataZk1;
        VisualSearchResultViewModel visualSearchResultViewModel;
        Intrinsics.checkNotNullParameter(newRequest, "newRequest");
        if (!Intrinsics.areEqual(newRequest.LJIIJ(), "douyin_general_question_search") && (visualSearchResultViewModel = this.G) != null) {
            visualSearchResultViewModel.k = false;
        }
        if (!z) {
            VisualSearchViewModel visualSearchViewModel = this.H;
            if (visualSearchViewModel != null && (nextLiveDataZk1 = visualSearchViewModel.Zk1()) != null) {
                value = nextLiveDataZk1.getValue();
            } else {
                value = null;
            }
            if (value == VisualResultState.TEXT_SEARCH) {
                VisualSearchViewModel visualSearchViewModel2 = this.H;
                if (visualSearchViewModel2 != null) {
                    visualSearchViewModel2.dl1(newRequest);
                }
                VisualSearchResultViewModel visualSearchResultViewModel2 = this.G;
                if (visualSearchResultViewModel2 != null) {
                    visualSearchResultViewModel2.r = null;
                }
            }
        }
        INetworkModule<C1194880h5f> iNetworkModuleMV = MV();
        if (iNetworkModuleMV != null) {
            iNetworkModuleMV.Rx(newRequest);
        }
        InterfaceC901380ZHp<? super C1194880h5f> interfaceC901380ZHpKV = KV();
        if (interfaceC901380ZHpKV != null) {
            interfaceC901380ZHpKV.clearData();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01e6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0136  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void YV(java.lang.Integer r11, boolean r12) {
        /*
            Method dump skipped, instructions count: 492
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1194860h5d.YV(java.lang.Integer, boolean):void");
    }
}
