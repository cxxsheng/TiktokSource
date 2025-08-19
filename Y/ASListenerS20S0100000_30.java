package Y;

import X.C1263304qC;
import X.C1263504qE;
import X.C1468990oDm;
import X.C1469220oE9;
import X.C1470070oFW;
import X.C1473780oLV;
import X.InterfaceC1469240oEB;
import X.InterfaceC1616790s4A;
import X.InterfaceC289780BHh;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.broadcast.bgbroadcast.game.window.LiveGamePromoteView;
import com.bytedance.android.live.broadcast.preview.ui.chooseuser.ChooseLimitUserListFragment;
import com.bytedance.android.live.broadcast.preview.viewmodel.StartLiveVisibilityContext;
import com.bytedance.android.live.broadcast.widget.livepreview.SinglePageShootModeWidget;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.effect.beauty.smallitem.LiveBeautySecLevelSlidingTab;
import com.bytedance.android.live.effect.beauty.smallitem.LiveBeautySecondLevelFragment;
import com.bytedance.android.live.openplatform.impl.base.perf.PerformanceScene;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.page.list.MiniAppChooseListFragment;
import com.bytedance.android.live.openplatform.impl.miniappaudience.shelf.view.AudienceShelfDisplayDialog;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public class ASListenerS20S0100000_30 extends RecyclerView.OnScrollListener {
    public final int $t;
    public Object l0;

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        switch (this.$t) {
            case 1:
                onScrollStateChanged$0(this, recyclerView, i);
                break;
            case 2:
                onScrollStateChanged$1(this, recyclerView, i);
                break;
            case 3:
                onScrollStateChanged$2(this, recyclerView, i);
                break;
            case 4:
                onScrollStateChanged$3(this, recyclerView, i);
                break;
            case 5:
                onScrollStateChanged$4(this, recyclerView, i);
                break;
            default:
                super.onScrollStateChanged(recyclerView, i);
                break;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        switch (this.$t) {
            case 0:
                onScrolled$0(this, recyclerView, i, i2);
                break;
            case 6:
                onScrolled$1(this, recyclerView, i, i2);
                break;
            case 7:
                onScrolled$2(this, recyclerView, i, i2);
                break;
            default:
                super.onScrolled(recyclerView, i, i2);
                break;
        }
    }

    public ASListenerS20S0100000_30(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onScrollStateChanged$0(ASListenerS20S0100000_30 aSListenerS20S0100000_30, RecyclerView recyclerView, int i) {
        InterfaceC1616790s4A interfaceC1616790s4A;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        StartLiveVisibilityContext startLiveVisibilityContext = ((ChooseLimitUserListFragment) aSListenerS20S0100000_30.l0).visibilityContext;
        if (startLiveVisibilityContext != null && (interfaceC1616790s4A = (InterfaceC1616790s4A) startLiveVisibilityContext.f5635O.LIZ(startLiveVisibilityContext, StartLiveVisibilityContext.T[20])) != null) {
            interfaceC1616790s4A.LIZ(Unit.INSTANCE);
        }
    }

    public static final void onScrollStateChanged$3(ASListenerS20S0100000_30 aSListenerS20S0100000_30, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i != 0) {
            ((MiniAppChooseListFragment) aSListenerS20S0100000_30.l0).uV(false);
            MainThreadPostUtils.LIZLLL(((MiniAppChooseListFragment) aSListenerS20S0100000_30.l0).o);
        } else {
            MainThreadPostUtils.LIZJ(((MiniAppChooseListFragment) aSListenerS20S0100000_30.l0).o, 1500L);
        }
    }

    public static final void onScrollStateChanged$4(ASListenerS20S0100000_30 aSListenerS20S0100000_30, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i != 0) {
            if (i == 1) {
                C1469220oE9.LIZ(PerformanceScene.CHOOSE_PAGE_LIST).LIZ();
                return;
            }
            return;
        }
        C1469220oE9.LIZ(PerformanceScene.CHOOSE_PAGE_LIST).LIZIZ((InterfaceC1469240oEB) C1468990oDm.LIZIZ(((MiniAppChooseListFragment) aSListenerS20S0100000_30.l0).f, C1470070oFW.class));
    }

    public static final void onScrollStateChanged$1(ASListenerS20S0100000_30 aSListenerS20S0100000_30, RecyclerView recyclerView, int i) {
        int position;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    recyclerView.fling(0, 0);
                    return;
                }
                return;
            }
            C1263304qC c1263304qC = ((SinglePageShootModeWidget) aSListenerS20S0100000_30.l0).r;
            if (c1263304qC == null) {
                return;
            }
            int i2 = 0;
            for (Object obj : c1263304qC.a) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C1263504qE c1263504qE = (C1263504qE) obj;
                if (c1263504qE.LIZJ && i2 != c1263304qC.d) {
                    c1263504qE.LIZJ = false;
                    c1263304qC.notifyItemChanged(i2);
                }
                i2 = i3;
            }
            return;
        }
        SinglePageShootModeWidget singlePageShootModeWidget = (SinglePageShootModeWidget) aSListenerS20S0100000_30.l0;
        View viewFindSnapView = singlePageShootModeWidget.f5708t.findSnapView(singlePageShootModeWidget.s);
        if (viewFindSnapView == null) {
            return;
        }
        SinglePageShootModeWidget singlePageShootModeWidget2 = (SinglePageShootModeWidget) aSListenerS20S0100000_30.l0;
        SinglePageShootModeWidget.AnonymousClass1 anonymousClass1 = singlePageShootModeWidget2.s;
        if (anonymousClass1 != null) {
            position = anonymousClass1.getPosition(viewFindSnapView);
            if (position == -1) {
                return;
            }
        } else {
            position = 0;
        }
        C1263304qC c1263304qC2 = singlePageShootModeWidget2.r;
        if (c1263304qC2 == null || position == c1263304qC2.d) {
            return;
        }
        c1263304qC2.LLLLIL(position);
    }

    public static final void onScrollStateChanged$2(ASListenerS20S0100000_30 aSListenerS20S0100000_30, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        int iXV = ((LiveBeautySecondLevelFragment) aSListenerS20S0100000_30.l0).xV(((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition());
        if (iXV >= 0 && iXV != ((LiveBeautySecLevelSlidingTab) ((LiveBeautySecondLevelFragment) aSListenerS20S0100000_30.l0)._$_findCachedViewById(R.id.cao)).getCurrentPosition()) {
            ((LiveBeautySecLevelSlidingTab) ((LiveBeautySecondLevelFragment) aSListenerS20S0100000_30.l0)._$_findCachedViewById(R.id.cao)).LIZIZ(iXV);
            ((LiveBeautySecondLevelFragment) aSListenerS20S0100000_30.l0).CV(iXV);
        }
    }

    public static final void onScrolled$0(ASListenerS20S0100000_30 aSListenerS20S0100000_30, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        InterfaceC289780BHh interfaceC289780BHh = ((LiveGamePromoteView) aSListenerS20S0100000_30.l0).v;
        if (interfaceC289780BHh != null) {
            interfaceC289780BHh.LIZ(0);
        }
    }

    public static final void onScrolled$1(ASListenerS20S0100000_30 aSListenerS20S0100000_30, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if (i2 != 0) {
            ((AudienceShelfDisplayDialog) aSListenerS20S0100000_30.l0).onRecyclerViewScrolled(i2);
        }
    }

    public static final void onScrolled$2(ASListenerS20S0100000_30 aSListenerS20S0100000_30, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        C1473780oLV c1473780oLV = (C1473780oLV) aSListenerS20S0100000_30.l0;
        if (c1473780oLV.LIZIZ == 0) {
            if (i != 0) {
                c1473780oLV.LIZJ(i);
            }
        } else {
            if (i2 == 0) {
                return;
            }
            c1473780oLV.LIZJ(i2);
        }
    }
}
