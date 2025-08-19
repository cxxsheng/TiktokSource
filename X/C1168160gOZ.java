package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.ss.android.ugc.aweme.discover.absettings.SwitchTabSearchSecondPredictEnableExperiment;
import com.ss.android.ugc.aweme.discover.presenter.prefetch.SearchFeedPrefetcher;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.TabSearchModuleFeedFragment;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import t.TimonTransmit;

/* renamed from: X.0gOZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1168160gOZ implements InterfaceC1168180gOb {
    public String LIZ;
    public final /* synthetic */ C1175810gau LIZIZ;

    public C1168160gOZ(C1175810gau c1175810gau) {
        this.LIZIZ = c1175810gau;
    }

    @Override // X.InterfaceC1168180gOb
    public void onDispatchTouchEvent(MotionEvent motionEvent, DmtTabLayout.Tab tab) {
        View customView;
        Context context;
        final TabFeedModel tabFeedModelAl1;
        String str;
        SearchResultParam searchResultParamCopy;
        InterfaceC897950Z4k interfaceC897950Z4k;
        TabSearchModuleFeedFragment tabSearchModuleFeedFragment;
        TabFeedModel tabFeedModel;
        if (motionEvent == null || tab == null || (customView = tab.getCustomView()) == null || (context = customView.getContext()) == null) {
            return;
        }
        FragmentActivity activity = this.LIZIZ.getActivity();
        C0ZHL c0zhl = null;
        if (activity != null && (tabFeedModelAl1 = C1163990gHq.LIZ(activity).al1(tab.getPosition())) != null) {
            int action = motionEvent.getAction();
            int i = 0;
            if (action == 0) {
                String strLIZJ = C21579419Qn.LIZJ();
                this.LIZ = strLIZJ;
                C1175810gau c1175810gau = this.LIZIZ;
                c1175810gau.getClass();
                if (strLIZJ == null) {
                    searchResultParamCopy = null;
                } else {
                    searchResultParamCopy = c1175810gau.LJJ().copy();
                    searchResultParamCopy.setUniquePredictId(strLIZJ);
                    searchResultParamCopy.setPrefetchType("press");
                    searchResultParamCopy.targetTab = tabFeedModelAl1.getTabType();
                    searchResultParamCopy.setSearchFrom("switch_tab");
                    searchResultParamCopy.setEnterMethod(null);
                    searchResultParamCopy.setPreviousTabForPressPredict(C1165780gKj.LJ(c1175810gau.f.getCurrentItem()));
                }
                HashMap<String, Boolean> map = this.LIZIZ.L0;
                String str2 = tabFeedModelAl1.tabType;
                if (str2 == null) {
                    str2 = "default";
                }
                map.put(str2, Boolean.FALSE);
                if (((Boolean) SwitchTabSearchSecondPredictEnableExperiment.LIZ.getValue()).booleanValue()) {
                    C1175810gau c1175810gau2 = this.LIZIZ;
                    String tabType = tabFeedModelAl1.getTabType();
                    if (tabType == null) {
                        c1175810gau2.getClass();
                    } else {
                        DmtTabLayout dmtTabLayout = c1175810gau2.f2986m;
                        if (dmtTabLayout != null) {
                            int tabCount = dmtTabLayout.getTabCount();
                            while (true) {
                                if (i < tabCount) {
                                    C1170460gSH c1170460gSH = c1175810gau2.g;
                                    if (c1170460gSH != null) {
                                        interfaceC897950Z4k = (InterfaceC897950Z4k) c1170460gSH.LJJII(i);
                                    } else {
                                        interfaceC897950Z4k = null;
                                    }
                                    if ((interfaceC897950Z4k instanceof TabSearchModuleFeedFragment) && (tabSearchModuleFeedFragment = (TabSearchModuleFeedFragment) interfaceC897950Z4k) != null && (tabFeedModel = tabSearchModuleFeedFragment.x) != null && tabFeedModel.getTabType() != null && tabSearchModuleFeedFragment.x.getTabType().equals(tabType)) {
                                        c0zhl = tabSearchModuleFeedFragment.e;
                                        break;
                                    }
                                    i++;
                                } else {
                                    break;
                                }
                            }
                        }
                    }
                }
                SearchFeedPrefetcher.LIZ.LIZLLL(searchResultParamCopy, c0zhl);
                return;
            }
            if (action == 1) {
                Integer numValueOf = Integer.valueOf(ViewConfiguration.get(context).getScaledTouchSlop());
                C1175810gau c1175810gau3 = this.LIZIZ;
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                float fFloatValue = numValueOf.floatValue();
                c1175810gau3.getClass();
                float f = -fFloatValue;
                if (x >= f && y >= f && x < (customView.getRight() - customView.getLeft()) + fFloatValue && y < (customView.getBottom() - customView.getTop()) + fFloatValue) {
                    return;
                }
                TimonTransmit.android_view_View_post(customView, new Runnable() { // from class: X.0gOa
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String str3;
                        Boolean bool = Boolean.TRUE;
                        HashMap<String, Boolean> map2 = this.b.LIZIZ.L0;
                        TabFeedModel tabFeedModel2 = tabFeedModelAl1;
                        String str4 = "default";
                        if (tabFeedModel2 != null && (str3 = tabFeedModel2.tabType) != null) {
                            str4 = str3;
                        }
                        boolean zEquals = bool.equals(map2.get(str4));
                        String str5 = this.b.LIZ;
                        if (str5 != null && !zEquals) {
                            SearchFeedPrefetcher searchFeedPrefetcher = SearchFeedPrefetcher.LIZ;
                            SearchFeedPrefetcher.LIZJ(str5, "slide");
                            this.b.LIZ = null;
                        }
                    }
                });
                return;
            }
            if (action == 3 && (str = this.LIZ) != null) {
                SearchFeedPrefetcher searchFeedPrefetcher = SearchFeedPrefetcher.LIZ;
                SearchFeedPrefetcher.LIZJ(str, "slide");
                this.LIZ = null;
            }
        }
    }
}
