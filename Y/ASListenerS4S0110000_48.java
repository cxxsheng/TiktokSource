package Y;

import X.C19290610Sf;
import X.C19292310Sw;
import X.C2261671DXm;
import X.C2263011Db6;
import X.C2263291DbY;
import X.InterfaceC2262671DaY;
import X.InterfaceC2262731Dae;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.profile.tab2.collect_tab.CollectTabMonitorProxy;
import com.ss.android.ugc.aweme.profile.tab3.core.FireFoxAwemeListFragment;
import com.ss.android.ugc.aweme.profile.tab3.core.FireFoxListRvComponent;
import com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment;
import com.ss.android.ugc.aweme.utils.FpsMonitor;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.aweme.utils.RealFpsMonitor;
import com.ss.android.ugc.aweme.views.WrapGridLayoutManager;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes44.dex */
public class ASListenerS4S0110000_48 extends RecyclerView.OnScrollListener {
    public final int $t;
    public Object l0;
    public boolean z1 = true;

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        switch (this.$t) {
            case 0:
                onScrollStateChanged$0(this, recyclerView, i);
                break;
            case 1:
                onScrollStateChanged$1(this, recyclerView, i);
                break;
            case 2:
                onScrollStateChanged$2(this, recyclerView, i);
                break;
            default:
                super.onScrollStateChanged(recyclerView, i);
                break;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        switch (this.$t) {
            case 1:
                onScrolled$0(this, recyclerView, i, i2);
                break;
            case 2:
                onScrolled$1(this, recyclerView, i, i2);
                break;
            default:
                super.onScrolled(recyclerView, i, i2);
                break;
        }
    }

    public ASListenerS4S0110000_48(FireFoxAwemeListFragment fireFoxAwemeListFragment, int i) {
        this.$t = i;
        this.l0 = fireFoxAwemeListFragment;
    }

    public ASListenerS4S0110000_48(FireFoxListRvComponent fireFoxListRvComponent, int i) {
        this.$t = i;
        this.l0 = fireFoxListRvComponent;
    }

    public ASListenerS4S0110000_48(CollectTabMonitorProxy collectTabMonitorProxy, int i) {
        this.$t = i;
        this.l0 = collectTabMonitorProxy;
    }

    public static final void onScrollStateChanged$0(ASListenerS4S0110000_48 aSListenerS4S0110000_48, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 0) {
            aSListenerS4S0110000_48.z1 = true;
            return;
        }
        if (!aSListenerS4S0110000_48.z1) {
            return;
        }
        FpsMonitorFactory.Companion companion = FpsMonitorFactory.Companion;
        String str = (String) ((CollectTabMonitorProxy) aSListenerS4S0110000_48.l0).c.getValue();
        companion.getClass();
        FpsMonitor fpsMonitorLIZ = FpsMonitorFactory.Companion.LIZ(str);
        if (fpsMonitorLIZ != null) {
            fpsMonitorLIZ.LIZ("collect", "profile_tab_name");
        }
        aSListenerS4S0110000_48.z1 = false;
    }

    public static final void onScrollStateChanged$1(ASListenerS4S0110000_48 aSListenerS4S0110000_48, RecyclerView recyclerView, int i) {
        InterfaceC2262731Dae interfaceC2262731DaeLJJJJ;
        RealFpsMonitor realFpsMonitorLIZ;
        RecyclerView.LayoutManager layoutManager;
        int spanCount;
        String simpleName;
        BasePandaFragment basePandaFragment;
        C19290610Sf c19290610Sf;
        String str;
        FireFoxAwemeListFragment fragment;
        FragmentActivity activity;
        GridLayoutManager gridLayoutManager;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 0) {
            aSListenerS4S0110000_48.z1 = true;
            return;
        }
        if (!aSListenerS4S0110000_48.z1) {
            return;
        }
        InterfaceC2262671DaY interfaceC2262671DaY = ((FireFoxListRvComponent) aSListenerS4S0110000_48.l0).d;
        Fragment fragmentLIZLLL = null;
        if (interfaceC2262671DaY != null) {
            interfaceC2262731DaeLJJJJ = interfaceC2262671DaY.LJJJJ();
        } else {
            interfaceC2262731DaeLJJJJ = null;
        }
        FpsMonitorFactory.Companion companion = FpsMonitorFactory.Companion;
        String str2 = (String) ((FireFoxListRvComponent) aSListenerS4S0110000_48.l0).k.getValue();
        companion.getClass();
        FpsMonitor fpsMonitorLIZ = FpsMonitorFactory.Companion.LIZ(str2);
        if (fpsMonitorLIZ != null && (realFpsMonitorLIZ = fpsMonitorLIZ.LIZ(C19292310Sw.LIZIZ(((FireFoxListRvComponent) aSListenerS4S0110000_48.l0).LJJJ()), "profile_tab_name")) != null) {
            RecyclerView recyclerView2 = ((FireFoxListRvComponent) aSListenerS4S0110000_48.l0).e;
            if (recyclerView2 != null) {
                layoutManager = recyclerView2.getLayoutManager();
            } else {
                layoutManager = null;
            }
            if ((layoutManager instanceof WrapGridLayoutManager) && (gridLayoutManager = (GridLayoutManager) layoutManager) != null) {
                spanCount = gridLayoutManager.getSpanCount();
            } else {
                spanCount = 3;
            }
            realFpsMonitorLIZ.LIZ(Integer.valueOf(spanCount), "column");
            String str3 = "";
            if (interfaceC2262731DaeLJJJJ == null || (fragment = interfaceC2262731DaeLJJJJ.getFragment()) == null || (activity = fragment.getActivity()) == null) {
                simpleName = "";
            } else {
                simpleName = activity.getClass().getSimpleName();
            }
            realFpsMonitorLIZ.LIZ(simpleName, "current_page");
            if (interfaceC2262731DaeLJJJJ != null) {
                fragmentLIZLLL = interfaceC2262731DaeLJJJJ.LIZLLL(((FireFoxListRvComponent) aSListenerS4S0110000_48.l0).b);
            }
            if ((fragmentLIZLLL instanceof BasePandaFragment) && (basePandaFragment = (BasePandaFragment) fragmentLIZLLL) != null && (c19290610Sf = basePandaFragment.n) != null && (str = c19290610Sf.LJIIIZ) != null) {
                str3 = str;
            }
            realFpsMonitorLIZ.LIZ(str3, "enter_from");
        }
        aSListenerS4S0110000_48.z1 = false;
    }

    public static final void onScrollStateChanged$2(ASListenerS4S0110000_48 aSListenerS4S0110000_48, RecyclerView recyclerView, int i) {
        InterfaceC2262731Dae interfaceC2262731DaeLJJJJ;
        RealFpsMonitor realFpsMonitorLIZ;
        RecyclerView.LayoutManager layoutManager;
        int spanCount;
        String simpleName;
        BasePandaFragment basePandaFragment;
        C19290610Sf c19290610Sf;
        String str;
        FireFoxAwemeListFragment fragment;
        FragmentActivity activity;
        GridLayoutManager gridLayoutManager;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 0) {
            aSListenerS4S0110000_48.z1 = true;
            return;
        }
        if (!aSListenerS4S0110000_48.z1) {
            return;
        }
        InterfaceC2262671DaY interfaceC2262671DaY = ((FireFoxAwemeListFragment) aSListenerS4S0110000_48.l0).x;
        Fragment fragmentLIZLLL = null;
        if (interfaceC2262671DaY != null) {
            interfaceC2262731DaeLJJJJ = interfaceC2262671DaY.LJJJJ();
        } else {
            interfaceC2262731DaeLJJJJ = null;
        }
        FpsMonitorFactory.Companion companion = FpsMonitorFactory.Companion;
        String str2 = (String) ((FireFoxAwemeListFragment) aSListenerS4S0110000_48.l0).G.getValue();
        companion.getClass();
        FpsMonitor fpsMonitorLIZ = FpsMonitorFactory.Companion.LIZ(str2);
        if (fpsMonitorLIZ != null && (realFpsMonitorLIZ = fpsMonitorLIZ.LIZ(C19292310Sw.LIZIZ(((FireFoxAwemeListFragment) aSListenerS4S0110000_48.l0).LJJJ()), "profile_tab_name")) != null) {
            RecyclerView recyclerView2 = ((FireFoxAwemeListFragment) aSListenerS4S0110000_48.l0).o;
            if (recyclerView2 != null) {
                layoutManager = recyclerView2.getLayoutManager();
            } else {
                layoutManager = null;
            }
            if ((layoutManager instanceof WrapGridLayoutManager) && (gridLayoutManager = (GridLayoutManager) layoutManager) != null) {
                spanCount = gridLayoutManager.getSpanCount();
            } else {
                spanCount = 3;
            }
            realFpsMonitorLIZ.LIZ(Integer.valueOf(spanCount), "column");
            String str3 = "";
            if (interfaceC2262731DaeLJJJJ == null || (fragment = interfaceC2262731DaeLJJJJ.getFragment()) == null || (activity = fragment.getActivity()) == null) {
                simpleName = "";
            } else {
                simpleName = activity.getClass().getSimpleName();
            }
            realFpsMonitorLIZ.LIZ(simpleName, "current_page");
            if (interfaceC2262731DaeLJJJJ != null) {
                fragmentLIZLLL = interfaceC2262731DaeLJJJJ.LIZLLL((FireFoxAwemeListFragment) aSListenerS4S0110000_48.l0);
            }
            if ((fragmentLIZLLL instanceof BasePandaFragment) && (basePandaFragment = (BasePandaFragment) fragmentLIZLLL) != null && (c19290610Sf = basePandaFragment.n) != null && (str = c19290610Sf.LJIIIZ) != null) {
                str3 = str;
            }
            realFpsMonitorLIZ.LIZ(str3, "enter_from");
        }
        aSListenerS4S0110000_48.z1 = false;
    }

    public static final void onScrolled$0(ASListenerS4S0110000_48 aSListenerS4S0110000_48, RecyclerView recyclerView, int i, int i2) {
        C2263011Db6 c2263011Db6Xj;
        C2263291DbY c2263291DbY;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        FireFoxListRvComponent fireFoxListRvComponent = (FireFoxListRvComponent) aSListenerS4S0110000_48.l0;
        if (fireFoxListRvComponent.f == null) {
            return;
        }
        Fragment fragment = fireFoxListRvComponent.b;
        int iLLLZLL = 0;
        if (fragment != null && fragment.getUserVisibleHint()) {
            RecyclerView recyclerView2 = ((FireFoxListRvComponent) aSListenerS4S0110000_48.l0).e;
            RecyclerView.LayoutManager layoutManager = null;
            if (recyclerView2 != null && recyclerView2.getLayoutManager() != null) {
                RecyclerView recyclerView3 = ((FireFoxListRvComponent) aSListenerS4S0110000_48.l0).e;
                if (recyclerView3 != null) {
                    layoutManager = recyclerView3.getLayoutManager();
                }
                Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type com.ss.android.ugc.aweme.views.WrapGridLayoutManager");
                int iFindLastVisibleItemPosition = ((LinearLayoutManager) layoutManager).findLastVisibleItemPosition();
                if (iFindLastVisibleItemPosition > 0 && (c2263011Db6Xj = ((FireFoxListRvComponent) aSListenerS4S0110000_48.l0).xj()) != null && (c2263291DbY = c2263011Db6Xj.LJII) != null) {
                    C2261671DXm c2261671DXm = ((FireFoxListRvComponent) aSListenerS4S0110000_48.l0).f;
                    if (c2261671DXm != null) {
                        iLLLZLL = c2261671DXm.LLLZLL();
                    }
                    int i3 = (iFindLastVisibleItemPosition - iLLLZLL) + 1;
                    c2263291DbY.LIZ = i3;
                    c2263291DbY.LIZ = RangesKt___RangesKt.coerceAtMost(i3, c2263291DbY.LIZIZ);
                }
            }
        }
    }

    public static final void onScrolled$1(ASListenerS4S0110000_48 aSListenerS4S0110000_48, RecyclerView recyclerView, int i, int i2) {
        int iLLLZLL;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        FireFoxAwemeListFragment fireFoxAwemeListFragment = (FireFoxAwemeListFragment) aSListenerS4S0110000_48.l0;
        if (fireFoxAwemeListFragment.f11881t != null && fireFoxAwemeListFragment.getUserVisibleHint()) {
            RecyclerView recyclerView2 = ((FireFoxAwemeListFragment) aSListenerS4S0110000_48.l0).o;
            RecyclerView.LayoutManager layoutManager = null;
            if (recyclerView2 != null && recyclerView2.getLayoutManager() != null) {
                RecyclerView recyclerView3 = ((FireFoxAwemeListFragment) aSListenerS4S0110000_48.l0).o;
                if (recyclerView3 != null) {
                    layoutManager = recyclerView3.getLayoutManager();
                }
                Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type com.ss.android.ugc.aweme.views.WrapGridLayoutManager");
                int iFindLastVisibleItemPosition = ((LinearLayoutManager) layoutManager).findLastVisibleItemPosition();
                if (iFindLastVisibleItemPosition > 0) {
                    FireFoxAwemeListFragment fireFoxAwemeListFragment2 = (FireFoxAwemeListFragment) aSListenerS4S0110000_48.l0;
                    C2261671DXm c2261671DXm = fireFoxAwemeListFragment2.f11881t;
                    if (c2261671DXm != null) {
                        iLLLZLL = c2261671DXm.LLLZLL();
                    } else {
                        iLLLZLL = 0;
                    }
                    fireFoxAwemeListFragment2.u = (iFindLastVisibleItemPosition - iLLLZLL) + 1;
                    FireFoxAwemeListFragment fireFoxAwemeListFragment3 = (FireFoxAwemeListFragment) aSListenerS4S0110000_48.l0;
                    fireFoxAwemeListFragment3.u = RangesKt___RangesKt.coerceAtMost(fireFoxAwemeListFragment3.u, fireFoxAwemeListFragment3.v);
                }
            }
        }
    }
}
