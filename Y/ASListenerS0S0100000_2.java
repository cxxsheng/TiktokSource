package Y;

import X.C05VE;
import X.C0BYT;
import X.C0BYW;
import X.C1335620kkf;
import X.C1374005Jf;
import X.C1374105Jg;
import X.C1379605Lj;
import X.C1441410nVI;
import X.C1848800y6N;
import X.C1866710yZG;
import X.C849740XEz;
import X.InterfaceC1094210eTI;
import X.InterfaceC1374405Jj;
import X.InterfaceC1427605bb;
import android.os.Handler;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.tablayout.MallCategoryTabLayout;
import com.ss.android.ugc.aweme.favorites.ui.CollectFolderListPermissionSettingFragment;
import com.ss.android.ugc.aweme.im.business.shareprofiledialog.IMShareProfileSearchView;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.FansGroupOperationBannerConf;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.FansGroupOperationBannerInfo;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.adapter.OperationBannerAdapter;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.view.FansGroupBannerRecyclerView;
import com.ss.android.ugc.aweme.ml.video.panel.segment.PanelSegmentPresenter;
import com.ss.android.ugc.aweme.poi.photopage.view.PoiAlbumHorizontalTag;
import com.ss.android.ugc.aweme.school.select.ui.SelectSchoolFragment;
import com.ss.android.ugc.aweme.sharer.ui.bar.ShareChannelBar;
import com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.editor.SubtitleRecyclerView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public class ASListenerS0S0100000_2 extends RecyclerView.OnScrollListener {
    public final int $t;
    public Object l0;

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        switch (this.$t) {
            case 0:
                onScrollStateChanged$0(this, recyclerView, i);
                break;
            case 1:
            case 3:
            case 7:
            case 8:
            case 10:
            default:
                super.onScrollStateChanged(recyclerView, i);
                break;
            case 2:
                onScrollStateChanged$1(this, recyclerView, i);
                break;
            case 4:
                onScrollStateChanged$2(this, recyclerView, i);
                break;
            case 5:
                onScrollStateChanged$3(this, recyclerView, i);
                break;
            case 6:
                onScrollStateChanged$4(this, recyclerView, i);
                break;
            case 9:
                onScrollStateChanged$5(this, recyclerView, i);
                break;
            case 11:
                onScrollStateChanged$6(this, recyclerView, i);
                break;
            case 12:
                onScrollStateChanged$7(this, recyclerView, i);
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
            case 4:
            case 5:
            case 6:
            case 9:
            default:
                super.onScrolled(recyclerView, i, i2);
                break;
            case 7:
                onScrolled$3(this, recyclerView, i, i2);
                break;
            case 8:
                onScrolled$4(this, recyclerView, i, i2);
                break;
            case 10:
                onScrolled$5(this, recyclerView, i, i2);
                break;
        }
    }

    public ASListenerS0S0100000_2(int i) {
        this.$t = i;
        this.l0 = new LinkedHashSet();
    }

    public ASListenerS0S0100000_2(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onScrollStateChanged$1(ASListenerS0S0100000_2 aSListenerS0S0100000_2, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i != 0 && i != 1) {
            return;
        }
        ((CollectFolderListPermissionSettingFragment) aSListenerS0S0100000_2.l0).WV();
    }

    public static final void onScrollStateChanged$5(ASListenerS0S0100000_2 aSListenerS0S0100000_2, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 1) {
            KeyboardUtils.dismissKeyboard(((SelectSchoolFragment) aSListenerS0S0100000_2.l0).c);
        }
    }

    public static final void onScrollStateChanged$6(ASListenerS0S0100000_2 aSListenerS0S0100000_2, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i != 0) {
            if (i == 1) {
                ((SubtitleRecyclerView) aSListenerS0S0100000_2.l0).setUserScrolling(true);
                return;
            }
            return;
        }
        ((SubtitleRecyclerView) aSListenerS0S0100000_2.l0).setUserScrolling(false);
    }

    public static final void onScrollStateChanged$2(ASListenerS0S0100000_2 aSListenerS0S0100000_2, RecyclerView recyclerView, int i) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 1) {
            View view = (View) aSListenerS0S0100000_2.l0;
            if (view != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.w98);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            IMShareProfileSearchView iMShareProfileSearchView = (IMShareProfileSearchView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            if (iMShareProfileSearchView != null) {
                iMShareProfileSearchView.LIZ();
            }
        }
    }

    public static final void onScrollStateChanged$3(ASListenerS0S0100000_2 aSListenerS0S0100000_2, RecyclerView recyclerView, int i) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 1) {
            View view = (View) aSListenerS0S0100000_2.l0;
            if (view != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.w98);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            IMShareProfileSearchView iMShareProfileSearchView = (IMShareProfileSearchView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            if (iMShareProfileSearchView != null) {
                iMShareProfileSearchView.LIZ();
            }
        }
    }

    public static final void onScrollStateChanged$7(ASListenerS0S0100000_2 aSListenerS0S0100000_2, RecyclerView recyclerView, int i) {
        C0BYW c0byw;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        C0BYT c0byt = (C0BYT) aSListenerS0S0100000_2.l0;
        c0byt.getClass();
        if (i == 0) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            if (((LinearLayoutManager) layoutManager).findLastVisibleItemPosition() >= r2.getItemCount() - 1 && (c0byw = (C0BYW) c0byt.e) != null) {
                c0byw.LJ(20, c0byt.r, false);
            }
        }
        super.onScrollStateChanged(recyclerView, i);
    }

    public static final void onScrollStateChanged$0(ASListenerS0S0100000_2 aSListenerS0S0100000_2, RecyclerView recyclerView, int i) {
        int itemCount;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        C1441410nVI c1441410nVI = (C1441410nVI) aSListenerS0S0100000_2.l0;
        if (!c1441410nVI.c && i == 0 && c1441410nVI.d) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            int iFindLastCompletelyVisibleItemPosition = ((LinearLayoutManager) layoutManager).findLastCompletelyVisibleItemPosition();
            C849740XEz c849740XEz = ((C1441410nVI) aSListenerS0S0100000_2.l0).g;
            if (c849740XEz != null) {
                itemCount = c849740XEz.getItemCount();
            } else {
                itemCount = 0;
            }
            if (iFindLastCompletelyVisibleItemPosition == itemCount - 1) {
                ((C1441410nVI) aSListenerS0S0100000_2.l0).c = true;
                Handler handlerLIZIZ = GlobalHandler.LIZIZ();
                final C1441410nVI c1441410nVI2 = (C1441410nVI) aSListenerS0S0100000_2.l0;
                handlerLIZIZ.post(new Runnable() { // from class: X.04rY
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1441290nV6 c1441290nV6 = c1441410nVI2.h;
                        if (c1441290nV6 != null) {
                            c1441290nV6.LIZJ();
                        }
                    }
                });
            }
        }
    }

    public static final void onScrollStateChanged$4(ASListenerS0S0100000_2 aSListenerS0S0100000_2, RecyclerView recyclerView, int i) {
        int size;
        String strLIZIZ;
        FansGroupOperationBannerConf fansGroupOperationBannerConf;
        List<FansGroupOperationBannerInfo> listLIZ;
        FansGroupOperationBannerInfo fansGroupOperationBannerInfo;
        FansGroupOperationBannerConf fansGroupOperationBannerConf2;
        List<FansGroupOperationBannerInfo> listLIZ2;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0) {
            try {
                int currentPosition = ((FansGroupBannerRecyclerView) aSListenerS0S0100000_2.l0).getCurrentPosition();
                OperationBannerAdapter mAdapter = ((FansGroupBannerRecyclerView) aSListenerS0S0100000_2.l0).getMAdapter();
                if (mAdapter != null && (fansGroupOperationBannerConf2 = mAdapter.b) != null && (listLIZ2 = fansGroupOperationBannerConf2.LIZ()) != null) {
                    size = listLIZ2.size();
                } else {
                    size = 0;
                }
                int i2 = currentPosition % size;
                OperationBannerAdapter mAdapter2 = ((FansGroupBannerRecyclerView) aSListenerS0S0100000_2.l0).getMAdapter();
                if (mAdapter2 == null || (fansGroupOperationBannerConf = mAdapter2.b) == null || (listLIZ = fansGroupOperationBannerConf.LIZ()) == null || (fansGroupOperationBannerInfo = listLIZ.get(i2)) == null || (strLIZIZ = fansGroupOperationBannerInfo.LIZIZ()) == null) {
                    strLIZIZ = "";
                }
                String str = C1848800y6N.LIZ;
                String enterFrom = ((FansGroupBannerRecyclerView) aSListenerS0S0100000_2.l0).getEnterFrom();
                Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                HashMap map = new HashMap();
                map.put("enter_from", enterFrom);
                map.put("schema", strLIZIZ);
                C1866710yZG.LJFF("show_author_operation_banner", map);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.gr.fan.v.FansGroupBannerRecyclerView$3", "oscr1sta1cha1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public static final void onScrolled$4(ASListenerS0S0100000_2 aSListenerS0S0100000_2, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        ((PoiAlbumHorizontalTag) aSListenerS0S0100000_2.l0).LIZ();
    }

    public static final void onScrolled$1(ASListenerS0S0100000_2 aSListenerS0S0100000_2, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if (i2 != 0) {
            ((CollectFolderListPermissionSettingFragment) aSListenerS0S0100000_2.l0).WV();
        }
    }

    public static final void onScrolled$2(ASListenerS0S0100000_2 aSListenerS0S0100000_2, RecyclerView recyclerView, int i, int i2) {
        C1335620kkf c1335620kkf;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i2 > 0) {
            RecyclerView.Adapter adapter = ((C05VE) aSListenerS0S0100000_2.l0).getAdapter();
            if ((adapter instanceof C1335620kkf) && (c1335620kkf = (C1335620kkf) adapter) != null) {
                c1335620kkf.o = true;
                C1379605Lj c1379605Lj = c1335620kkf.f3227m;
                if (c1379605Lj != null && c1335620kkf.l) {
                    c1335620kkf.LLLLJI(c1379605Lj, false);
                }
            }
        }
    }

    public static final void onScrolled$0(ASListenerS0S0100000_2 aSListenerS0S0100000_2, RecyclerView recyclerView, int i, int i2) {
        LinearLayoutManager linearLayoutManager;
        MallCategoryTabLayout.ViewHolder viewHolder;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
            int iFindLastCompletelyVisibleItemPosition = linearLayoutManager.findLastCompletelyVisibleItemPosition();
            if (((Set) aSListenerS0S0100000_2.l0).contains(Integer.valueOf(iFindLastCompletelyVisibleItemPosition))) {
                return;
            }
            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(iFindLastCompletelyVisibleItemPosition);
            if ((viewHolderFindViewHolderForAdapterPosition instanceof MallCategoryTabLayout.ViewHolder) && (viewHolder = (MallCategoryTabLayout.ViewHolder) viewHolderFindViewHolderForAdapterPosition) != null) {
                viewHolder.j2();
                ((Set) aSListenerS0S0100000_2.l0).add(Integer.valueOf(iFindLastCompletelyVisibleItemPosition));
            }
        }
    }

    public static final void onScrolled$3(ASListenerS0S0100000_2 aSListenerS0S0100000_2, RecyclerView recyclerView, int i, int i2) {
        LinearLayoutManager linearLayoutManager;
        int iFindLastVisibleItemPosition;
        int i3;
        int i4;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        PanelSegmentPresenter panelSegmentPresenter = (PanelSegmentPresenter) aSListenerS0S0100000_2.l0;
        panelSegmentPresenter.getClass();
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null && (iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition()) >= 0) {
            Object objFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(iFindLastVisibleItemPosition);
            if (objFindViewHolderForAdapterPosition instanceof InterfaceC1374405Jj) {
                int iLLLLLLL = ((InterfaceC1374405Jj) objFindViewHolderForAdapterPosition).LLLLLLL();
                C1374005Jf c1374005Jf = panelSegmentPresenter.f;
                if (c1374005Jf != null) {
                    Iterator it = ((ArrayList) panelSegmentPresenter.e).iterator();
                    while (it.hasNext()) {
                        C1374105Jg c1374105Jg = (C1374105Jg) it.next();
                        long j = c1374105Jg.LIZIZ;
                        long j2 = c1374105Jg.LIZJ;
                        long j3 = iLLLLLLL;
                        if (j <= j3 && j3 < j2 && (i3 = c1374005Jf.c) != (i4 = c1374105Jg.LIZ)) {
                            c1374005Jf.c = i4;
                            RecyclerView recyclerView2 = panelSegmentPresenter.d;
                            if (recyclerView2 != null) {
                                recyclerView2.smoothScrollToPosition(i4);
                            }
                            c1374005Jf.notifyItemChanged(i3);
                            c1374005Jf.notifyItemChanged(c1374105Jg.LIZ);
                        }
                    }
                }
            }
        }
    }

    public static final void onScrolled$5(ASListenerS0S0100000_2 aSListenerS0S0100000_2, RecyclerView recyclerView, int i, int i2) {
        LinearLayoutManager linearLayoutManager;
        InterfaceC1427605bb interfaceC1427605bb;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
            int iFindFirstCompletelyVisibleItemPosition = linearLayoutManager.findFirstCompletelyVisibleItemPosition();
            int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            if (iFindFirstCompletelyVisibleItemPosition != -1) {
                ShareChannelBar shareChannelBar = (ShareChannelBar) aSListenerS0S0100000_2.l0;
                if (iFindFirstCompletelyVisibleItemPosition > iFindLastVisibleItemPosition) {
                    shareChannelBar.getClass();
                    return;
                }
                while (true) {
                    InterfaceC1094210eTI interfaceC1094210eTI = shareChannelBar.a.get(iFindFirstCompletelyVisibleItemPosition);
                    if (shareChannelBar.d.add(interfaceC1094210eTI) && (interfaceC1427605bb = shareChannelBar.b) != null) {
                        interfaceC1427605bb.LIZ(interfaceC1094210eTI);
                    }
                    if (iFindFirstCompletelyVisibleItemPosition == iFindLastVisibleItemPosition) {
                        return;
                    } else {
                        iFindFirstCompletelyVisibleItemPosition++;
                    }
                }
            }
        }
    }
}
