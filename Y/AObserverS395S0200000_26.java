package Y;

import X.C0Z4H;
import X.C0ZHI;
import X.C1175810gau;
import X.C1175950gb8;
import X.C1176290gbg;
import X.C1176450gbw;
import X.C1202170hHQ;
import X.C893090Yu0;
import X.C893100Yu1;
import X.InterfaceC897950Z4k;
import android.animation.Animator;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.discover.absettings.SearchAmbientRefactorAB;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.TabSearchModuleFeedFragment;
import com.ss.android.ugc.aweme.discover.ui.visionsearch.SearchFilterViewHelper;
import com.ss.android.ugc.aweme.helper.ambient.ScrollHeadBgHelper;
import com.ss.android.ugc.aweme.helper.ambient.TabInfo;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAutoMultiColumnExperiment;
import com.ss.android.ugc.aweme.search.activity.SearchResultActivity;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.input.SearchAIInputEditBar;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.AiPageState;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.SearchAiViewModel;
import com.ss.android.ugc.aweme.search.component.ui.input.state.InputMode;
import com.ss.android.ugc.aweme.search.swipeback.SwipeBackLayout;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import com.ss.android.ugc.aweme.settings.SearchMultiColumnHideOptimizeSettings;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public class AObserverS395S0200000_26 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
        }
    }

    public AObserverS395S0200000_26(SearchAIInputEditBar searchAIInputEditBar, int i) {
        this.$t = i;
        this.l1 = searchAIInputEditBar;
    }

    public static final void onChanged$0(AObserverS395S0200000_26 aObserverS395S0200000_26, Object obj) {
        C1175810gau c1175810gau = (C1175810gau) aObserverS395S0200000_26.l0;
        int i = C1175810gau.P0;
        c1175810gau.getClass();
        SearchTools.LJJIIJ((SearchResultActivity) aObserverS395S0200000_26.l1, (List) obj, true);
        c1175810gau.f2984X = Boolean.FALSE;
    }

    public static final void onChanged$1(AObserverS395S0200000_26 aObserverS395S0200000_26, Object obj) {
        C1175810gau c1175810gau = (C1175810gau) aObserverS395S0200000_26.l0;
        SwipeBackLayout swipeBackLayout = (SwipeBackLayout) aObserverS395S0200000_26.l1;
        int i = C1175810gau.P0;
        c1175810gau.getClass();
        c1175810gau.dW(swipeBackLayout, ((TabInfo) obj).LIZ);
    }

    public static final void onChanged$2(AObserverS395S0200000_26 aObserverS395S0200000_26, Object obj) {
        C1175810gau c1175810gau = (C1175810gau) aObserverS395S0200000_26.l0;
        FragmentActivity fragmentActivity = (FragmentActivity) aObserverS395S0200000_26.l1;
        Integer num = (Integer) obj;
        if (c1175810gau.B != null) {
            if (!c1175810gau.wV()) {
                c1175810gau.B.setVisibility(8);
                return;
            }
            if (num.intValue() == 0) {
                c1175810gau.B.setVisibility(4);
                if (SearchAmbientRefactorAB.LIZ()) {
                    C893090Yu0.LIZ(fragmentActivity).el1();
                    return;
                } else {
                    int i = ScrollHeadBgHelper.N;
                    C893100Yu1.LIZ(fragmentActivity).el1();
                    return;
                }
            }
            if ((num.intValue() != 1 && num.intValue() != 2) || c1175810gau.B.getVisibility() != 4) {
                return;
            }
            c1175810gau.B.setVisibility(0);
        }
    }

    public static final void onChanged$4(AObserverS395S0200000_26 aObserverS395S0200000_26, Object obj) {
        NextLiveData<InputMode> nextLiveData;
        InputMode value;
        AiPageState aiPageState = (AiPageState) obj;
        AiPageState aiPageState2 = (AiPageState) aObserverS395S0200000_26.l0;
        if (aiPageState2 != null && aiPageState != null && aiPageState != aiPageState2) {
            SearchAiViewModel searchAiViewModelLJIIJ = ((SearchAIInputEditBar) aObserverS395S0200000_26.l1).LJIIJ();
            if (searchAiViewModelLJIIJ != null && (nextLiveData = searchAiViewModelLJIIJ.r) != null && (value = nextLiveData.getValue()) != null) {
                int i = C1202170hHQ.LIZ[value.ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        ((SearchAIInputEditBar) aObserverS395S0200000_26.l1).LJIILL();
                    }
                } else {
                    ((SearchAIInputEditBar) aObserverS395S0200000_26.l1).LJIILJJIL();
                }
            }
            aObserverS395S0200000_26.l0 = aiPageState;
        }
    }

    public static final void onChanged$3(AObserverS395S0200000_26 aObserverS395S0200000_26, Object obj) {
        C1175810gau c1175810gau = (C1175810gau) aObserverS395S0200000_26.l0;
        View view = (View) aObserverS395S0200000_26.l1;
        if (c1175810gau.P.dl1() && c1175810gau.z == null && c1175810gau.getActivity() != null) {
            c1175810gau.z = new C1176290gbg(c1175810gau.getActivity(), (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zps), c1175810gau.G, new AObjectS317S0100000_26(c1175810gau, 3), new AObjectS505S0100000_26(c1175810gau, 3), new AObjectS505S0100000_26(c1175810gau, 7), c1175810gau.f2986m, c1175810gau.B);
            c1175810gau.uW(false);
            SearchFilterViewHelper searchFilterViewHelper = c1175810gau.G;
            if (searchFilterViewHelper != null) {
                C1176290gbg c1176290gbg = c1175810gau.z;
                searchFilterViewHelper.LJIJ = c1176290gbg;
                c1176290gbg.getClass();
                C1176290gbg c1176290gbg2 = c1175810gau.z;
                SearchFilterViewHelper searchFilterViewHelper2 = c1175810gau.G;
                Objects.requireNonNull(searchFilterViewHelper2);
                Animator.AnimatorListener listener = (Animator.AnimatorListener) c1176290gbg2.LJJ.getValue();
                Intrinsics.checkNotNullParameter(listener, "listener");
                TimonTransmit.android_animation_Animator_addListener(searchFilterViewHelper2.LJI(), listener);
                C1176290gbg c1176290gbg3 = c1175810gau.z;
                MutableLiveData<Boolean> filterOutAfterBg = c1175810gau.G.LJJIJL;
                c1176290gbg3.getClass();
                Intrinsics.checkNotNullParameter(filterOutAfterBg, "filterOutAfterBg");
                c1176290gbg3.LJIJJLI = filterOutAfterBg;
                filterOutAfterBg.observe(c1176290gbg3.LIZ, new C1175950gb8(new ALambdaS910S0100000_26(c1176290gbg3, 73)));
                c1175810gau.G.LJIJ();
            }
            C1176450gbw c1176450gbw = c1175810gau.Q;
            if (c1176450gbw != null) {
                c1176450gbw.LIZ(c1175810gau.z.LJIL);
            }
            if (SearchMultiColumnHideOptimizeSettings.LIZ() && !SearchAutoMultiColumnExperiment.LIZ()) {
                Object obj2 = (InterfaceC897950Z4k) c1175810gau.g.g;
                if (obj2 instanceof TabSearchModuleFeedFragment) {
                    ((C0Z4H) ((C0ZHI) obj2).c.LIZ("network")).LJJIIZI(c1175810gau, new AObjectS164S0100000_26(c1175810gau, 47));
                }
            }
        }
    }

    public AObserverS395S0200000_26(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
