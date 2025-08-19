package Y;

import X.AbstractC210214177x;
import X.AbstractC210237178u;
import X.AnonymousClass1765;
import X.AnonymousClass1790;
import X.C0VRK;
import X.C1621630sBy;
import X.C176N;
import X.C178Y;
import X.C17K7;
import X.C210164175z;
import X.C210170176f;
import X.C210217178a;
import X.C210218178b;
import X.C210229178m;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.bgbroadcast.game.link.ui.ScreenLiveSearchPkFragment;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.revlink.impl.multianchor.dialog.linkopt.MultiAnchorLinkUserInviteDialog;
import com.bytedance.android.live.revlink.impl.multianchor.dialog.pk.MultiAnchorTeamPkUserInviteDialog;
import com.bytedance.android.live.revlink.impl.pk.dialog.fragment.InteractPkRecordView;
import com.bytedance.android.live.revlink.impl.pk.dialog.fragment.InteractPkReserveView;
import com.bytedance.android.live.revlink.impl.pk.dialog.vm.RevLinkAnchorSubViewModel;
import com.bytedance.android.live.revlink.impl.pk.ui.PkItemExposeRecyclerView;
import com.bytedance.android.live.revlink.impl.pk.ui.PkItemExposeRecyclerViewOpt;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public class ASListenerS31S0100000_43 extends RecyclerView.OnScrollListener {
    public final int $t;
    public Object l0;

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        switch (this.$t) {
            case 0:
                onScrollStateChanged$0(this, recyclerView, i);
                break;
            case 1:
            case 2:
            case 3:
            default:
                super.onScrollStateChanged(recyclerView, i);
                break;
            case 4:
                onScrollStateChanged$1(this, recyclerView, i);
                break;
            case 5:
                onScrollStateChanged$2(this, recyclerView, i);
                break;
            case 6:
                onScrollStateChanged$3(this, recyclerView, i);
                break;
            case 7:
                onScrollStateChanged$4(this, recyclerView, i);
                break;
            case 8:
                onScrollStateChanged$5(this, recyclerView, i);
                break;
            case 9:
                onScrollStateChanged$6(this, recyclerView, i);
                break;
            case 10:
                onScrollStateChanged$7(this, recyclerView, i);
                break;
            case 11:
                onScrollStateChanged$8(this, recyclerView, i);
                break;
            case 12:
                onScrollStateChanged$9(this, recyclerView, i);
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
            case 3:
                onScrolled$2(this, recyclerView, i, i2);
                break;
            case 8:
                onScrolled$3(this, recyclerView, i, i2);
                break;
            case 12:
                onScrolled$4(this, recyclerView, i, i2);
                break;
            default:
                super.onScrolled(recyclerView, i, i2);
                break;
        }
    }

    public ASListenerS31S0100000_43(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onScrollStateChanged$5(ASListenerS31S0100000_43 aSListenerS31S0100000_43, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
    }

    public static final void onScrollStateChanged$8(ASListenerS31S0100000_43 aSListenerS31S0100000_43, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i != 0 && i != 1 && i != 2) {
            return;
        }
        ((PkItemExposeRecyclerView) aSListenerS31S0100000_43.l0).LJJ();
    }

    public static final void onScrollStateChanged$9(ASListenerS31S0100000_43 aSListenerS31S0100000_43, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i != 0 && i != 1 && i != 2) {
            return;
        }
        ((PkItemExposeRecyclerViewOpt) aSListenerS31S0100000_43.l0).LJIJJLI();
    }

    public static final void onScrollStateChanged$0(ASListenerS31S0100000_43 aSListenerS31S0100000_43, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        ScreenLiveSearchPkFragment screenLiveSearchPkFragment = (ScreenLiveSearchPkFragment) aSListenerS31S0100000_43.l0;
        screenLiveSearchPkFragment.getClass();
        if (i == 0) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            if (((LinearLayoutManager) layoutManager).findLastVisibleItemPosition() >= r2.getItemCount() - 1) {
                T t2 = screenLiveSearchPkFragment.e;
                Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.bgbroadcast.game.link.presenter.ScreenLiveLinkSearchPresenter");
                C17K7 c17k7 = (C17K7) t2;
                c17k7.LJFF(c17k7.LJIILL, c17k7.LJIILLIIL, c17k7.LJIILIIL, c17k7.LJIILJJIL, false);
            }
        }
        super.onScrollStateChanged(recyclerView, i);
    }

    public static final void onScrollStateChanged$1(ASListenerS31S0100000_43 aSListenerS31S0100000_43, RecyclerView recyclerView, int i) {
        AbstractC210237178u abstractC210237178u;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        InteractPkRecordView interactPkRecordView = (InteractPkRecordView) aSListenerS31S0100000_43.l0;
        interactPkRecordView.getClass();
        if (i == 0) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            if (((LinearLayoutManager) layoutManager).findLastVisibleItemPosition() >= r2.getItemCount() - 1 && (abstractC210237178u = interactPkRecordView.f6106m) != null) {
                abstractC210237178u.LJ();
            }
        }
        super.onScrollStateChanged(recyclerView, i);
    }

    public static final void onScrollStateChanged$2(ASListenerS31S0100000_43 aSListenerS31S0100000_43, RecyclerView recyclerView, int i) {
        AnonymousClass1790 anonymousClass1790;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        C210218178b c210218178b = (C210218178b) aSListenerS31S0100000_43.l0;
        c210218178b.getClass();
        if (i == 0) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            if (((LinearLayoutManager) layoutManager).findLastVisibleItemPosition() >= r2.getItemCount() - 1 && (anonymousClass1790 = (AnonymousClass1790) c210218178b.e) != null) {
                anonymousClass1790.LJ();
            }
        }
        super.onScrollStateChanged(recyclerView, i);
    }

    public static final void onScrollStateChanged$3(ASListenerS31S0100000_43 aSListenerS31S0100000_43, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        InteractPkReserveView interactPkReserveView = (InteractPkReserveView) aSListenerS31S0100000_43.l0;
        interactPkReserveView.getClass();
        if (i == 0) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            if (((LinearLayoutManager) layoutManager).findLastVisibleItemPosition() >= r2.getItemCount() - 1 && !interactPkReserveView.i) {
                C210229178m c210229178m = interactPkReserveView.c;
                if (c210229178m == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("presenter");
                    c210229178m = null;
                }
                c210229178m.LIZ();
            }
        }
        super.onScrollStateChanged(recyclerView, i);
    }

    public static final void onScrollStateChanged$6(ASListenerS31S0100000_43 aSListenerS31S0100000_43, RecyclerView recyclerView, int i) {
        AbstractC210237178u abstractC210237178u;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        C210217178a c210217178a = (C210217178a) aSListenerS31S0100000_43.l0;
        c210217178a.getClass();
        if (i == 0) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            if (((LinearLayoutManager) layoutManager).findLastVisibleItemPosition() >= r2.getItemCount() - 1 && (abstractC210237178u = (AbstractC210237178u) c210217178a.e) != null) {
                abstractC210237178u.LJ();
            }
        }
        super.onScrollStateChanged(recyclerView, i);
    }

    public static final void onScrollStateChanged$7(ASListenerS31S0100000_43 aSListenerS31S0100000_43, RecyclerView recyclerView, int i) {
        AbstractC210214177x abstractC210214177x;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        C178Y c178y = (C178Y) aSListenerS31S0100000_43.l0;
        c178y.getClass();
        if (i == 0) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            if (((LinearLayoutManager) layoutManager).findLastVisibleItemPosition() >= r2.getItemCount() - 1 && (abstractC210214177x = (AbstractC210214177x) c178y.e) != null) {
                abstractC210214177x.LJ();
            }
        }
        super.onScrollStateChanged(recyclerView, i);
    }

    public static final void onScrollStateChanged$4(ASListenerS31S0100000_43 aSListenerS31S0100000_43, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        C210170176f c210170176f = (C210170176f) aSListenerS31S0100000_43.l0;
        c210170176f.getClass();
        if (i == 0) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            if (((LinearLayoutManager) layoutManager).findLastVisibleItemPosition() >= r2.getItemCount() - 1) {
                AnonymousClass1765 anonymousClass1765 = c210170176f.a;
                String activityName = c210170176f.b;
                anonymousClass1765.getClass();
                Intrinsics.checkNotNullParameter(activityName, "activityName");
                anonymousClass1765.LJIIIZ(anonymousClass1765.LJIJI, anonymousClass1765.LJIJJ, anonymousClass1765.LJIILIIL, anonymousClass1765.LJIJ, activityName, false);
            }
        }
        super.onScrollStateChanged(recyclerView, i);
    }

    public static final void onScrolled$0(ASListenerS31S0100000_43 aSListenerS31S0100000_43, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        ((C176N) aSListenerS31S0100000_43.l0).W.LIZLLL(i2);
    }

    public static final void onScrolled$1(ASListenerS31S0100000_43 aSListenerS31S0100000_43, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        ((MultiAnchorLinkUserInviteDialog) aSListenerS31S0100000_43.l0).metricUtil.LIZLLL(i2);
    }

    public static final void onScrolled$2(ASListenerS31S0100000_43 aSListenerS31S0100000_43, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        ((MultiAnchorTeamPkUserInviteDialog) aSListenerS31S0100000_43.l0).metricUtil.LIZLLL(i2);
    }

    public static final void onScrolled$3(ASListenerS31S0100000_43 aSListenerS31S0100000_43, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        C210164175z c210164175zGl1 = ((RevLinkAnchorSubViewModel) aSListenerS31S0100000_43.l0).gl1();
        if (c210164175zGl1 != null) {
            c210164175zGl1.LIZLLL(i2);
        }
    }

    public static final void onScrolled$4(ASListenerS31S0100000_43 aSListenerS31S0100000_43, RecyclerView recyclerView, int i, int i2) {
        RecyclerView.LayoutManager layoutManager;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        PkItemExposeRecyclerViewOpt pkItemExposeRecyclerViewOpt = (PkItemExposeRecyclerViewOpt) aSListenerS31S0100000_43.l0;
        pkItemExposeRecyclerViewOpt.l = true;
        if (pkItemExposeRecyclerViewOpt.getTabTitlePlace() != null) {
            View viewFindViewWithTag = recyclerView.findViewWithTag("RecyclerOptBar");
            if (viewFindViewWithTag != null && (layoutManager = ((PkItemExposeRecyclerViewOpt) aSListenerS31S0100000_43.l0).getLayoutManager()) != null && layoutManager.isViewPartiallyVisible(viewFindViewWithTag, true, false)) {
                PkItemExposeRecyclerViewOpt pkItemExposeRecyclerViewOpt2 = (PkItemExposeRecyclerViewOpt) aSListenerS31S0100000_43.l0;
                pkItemExposeRecyclerViewOpt2.n = (C0VRK) pkItemExposeRecyclerViewOpt2.getChildViewHolder(viewFindViewWithTag);
                FrameLayout frameLayout = pkItemExposeRecyclerViewOpt2.b;
                if (frameLayout != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
                }
                FrameLayout frameLayout2 = pkItemExposeRecyclerViewOpt2.b;
                if (frameLayout2 != null) {
                    frameLayout2.forceLayout();
                }
                C0VRK c0vrk = pkItemExposeRecyclerViewOpt2.n;
                if (c0vrk != null) {
                    UtilityKotlinExtentionsKt.removeFromParent(c0vrk.a);
                    View view = c0vrk.itemView;
                    Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
                    ((ViewGroup) view).addView(c0vrk.a);
                }
                FrameLayout frameLayout3 = pkItemExposeRecyclerViewOpt2.b;
                if (frameLayout3 != null) {
                    frameLayout3.setBackground(null);
                }
            } else {
                PkItemExposeRecyclerViewOpt pkItemExposeRecyclerViewOpt3 = (PkItemExposeRecyclerViewOpt) aSListenerS31S0100000_43.l0;
                FrameLayout frameLayout4 = pkItemExposeRecyclerViewOpt3.b;
                if (frameLayout4 != null) {
                    frameLayout4.setBackground(new ColorDrawable(C1621630sBy.LJ(R.color.__res_0x7f061e26)));
                    C0VRK c0vrk2 = pkItemExposeRecyclerViewOpt3.n;
                    if (c0vrk2 != null) {
                        if (frameLayout4.getChildCount() == 0) {
                            UtilityKotlinExtentionsKt.removeFromParent(c0vrk2.a);
                            frameLayout4.addView(c0vrk2.a);
                        } else if (frameLayout4.getChildCount() == 1 && !Intrinsics.areEqual(frameLayout4.getChildAt(0), c0vrk2.a)) {
                            UtilityKotlinExtentionsKt.removeFromParent(c0vrk2.a);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout4);
                            frameLayout4.addView(c0vrk2.a);
                        }
                    }
                }
                if (viewFindViewWithTag == null) {
                    return;
                }
            }
            ((PkItemExposeRecyclerViewOpt) aSListenerS31S0100000_43.l0).p = Integer.valueOf(recyclerView.getChildAdapterPosition(viewFindViewWithTag));
        }
    }
}
