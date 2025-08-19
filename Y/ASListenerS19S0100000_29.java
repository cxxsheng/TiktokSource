package Y;

import X.AbstractC1363220lTB;
import X.C1359350lMw;
import X.C1359360lMx;
import X.C1360130lOC;
import X.C1362770lSS;
import X.C1365890lXU;
import X.C1366010lXg;
import X.C1366810lYy;
import X.C1366840lZ1;
import X.C1366950lZC;
import X.C1367150lZW;
import X.C1367170lZY;
import X.C1372070lhS;
import X.C1374850llw;
import X.C1375450lmu;
import X.C1379050lsi;
import X.C1379210lsy;
import X.C1380820lvZ;
import X.C1385020m2L;
import X.C1386960m5T;
import X.C1395580mJN;
import X.InterfaceC1380590lvC;
import X.InterfaceC1386040m3z;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.jedi.arch.Tuple3;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.filter.view.internal.main.FilterView;
import com.ss.android.ugc.aweme.friends.model.SummonFriendList;
import com.ss.android.ugc.aweme.memories.cloudalbum.mediachoose.ui.EcAlbumChoosePanel;
import com.ss.android.ugc.aweme.memories.component.thumbnail.MemoriesThumbnailScene;
import com.ss.android.ugc.aweme.memories.ui.list.MemoriesListScene;
import com.ss.android.ugc.aweme.shortvideo.sticker.widget.tablayout.TabLayout;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransDoingScene;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.StickerPanelScene;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.listview.IMStickerListView;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.listview.InfoStickerListView;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.listview.MyStickerListView;
import com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleScene;
import com.ss.android.ugc.aweme.tools.infini.thumb.ThumbnailChangeCountDownTimerManager;
import com.ss.android.ugc.aweme.tools.infini.thumb.widget.ui.InfiniThumbnailContainer;
import com.ss.android.ugc.aweme.tools.live.panel.LiveFavoriteFragment;
import com.ss.android.ugc.aweme.widgetcompat.WrapGridLayoutManager;
import com.ss.android.ugc.gamora.editor.sticker.panel.ui.IMStickerRecyclerViewContainer;
import com.ss.android.ugc.gamora.editor.sticker.panel.ui.MyStickerRecyclerViewContainer;
import com.ss.android.ugc.gamora.editor.sticker.panel.utils.EditStickerPanelMobHelperKt;
import com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListView;
import java.util.ArrayList;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes24.dex */
public class ASListenerS19S0100000_29 extends RecyclerView.OnScrollListener {
    public final int $t;
    public Object l0;

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        switch (this.$t) {
            case 2:
                onScrollStateChanged$0(this, recyclerView, i);
                break;
            case 3:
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
            case 7:
                super.onScrollStateChanged(recyclerView, i);
                break;
            case 8:
                onScrollStateChanged$6(this, recyclerView, i);
                break;
            case 9:
                onScrollStateChanged$7(this, recyclerView, i);
                break;
            case 10:
                onScrollStateChanged$8(this, recyclerView, i);
                break;
            case 11:
                onScrollStateChanged$9(this, recyclerView, i);
                break;
            case 12:
                onScrollStateChanged$10(this, recyclerView, i);
                break;
            case 13:
                onScrollStateChanged$11(this, recyclerView, i);
                break;
            case 14:
                onScrollStateChanged$12(this, recyclerView, i);
                break;
            case 15:
                onScrollStateChanged$13(this, recyclerView, i);
                break;
            case 16:
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
            case 18:
            case 19:
            case 20:
            case 21:
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
            case MotionEventCompat.AXIS_TILT /* 25 */:
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
            case 28:
            default:
                super.onScrollStateChanged(recyclerView, i);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                onScrollStateChanged$14(this, recyclerView, i);
                break;
            case 24:
                onScrollStateChanged$15(this, recyclerView, i);
                break;
            case 26:
                onScrollStateChanged$16(this, recyclerView, i);
                break;
            case 29:
                onScrollStateChanged$17(this, recyclerView, i);
                break;
            case 30:
                onScrollStateChanged$18(this, recyclerView, i);
                break;
            case 31:
                onScrollStateChanged$19(this, recyclerView, i);
                break;
            case 32:
                onScrollStateChanged$20(this, recyclerView, i);
                break;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        switch (this.$t) {
            case 0:
                onScrolled$0(this, recyclerView, i, i2);
                break;
            case 1:
                onScrolled$1(this, recyclerView, i, i2);
                break;
            case 2:
                onScrolled$2(this, recyclerView, i, i2);
                break;
            case 3:
                onScrolled$3(this, recyclerView, i, i2);
                break;
            case 4:
            case 6:
            case 9:
            case 12:
            case 14:
            case 15:
            case MotionEventCompat.AXIS_GAS /* 22 */:
            case 24:
            default:
                super.onScrolled(recyclerView, i, i2);
                break;
            case 5:
                onScrolled$4(this, recyclerView, i, i2);
                break;
            case 7:
                onScrolled$5(this, recyclerView, i, i2);
                break;
            case 8:
                onScrolled$6(this, recyclerView, i, i2);
                break;
            case 10:
                onScrolled$7(this, recyclerView, i, i2);
                break;
            case 11:
                onScrolled$8(this, recyclerView, i, i2);
                break;
            case 13:
                onScrolled$9(this, recyclerView, i, i2);
                break;
            case 16:
                onScrolled$10(this, recyclerView, i, i2);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onScrolled$11(this, recyclerView, i, i2);
                break;
            case 18:
                onScrolled$12(this, recyclerView, i, i2);
                break;
            case 19:
                onScrolled$13(this, recyclerView, i, i2);
                break;
            case 20:
                onScrolled$14(this, recyclerView, i, i2);
                break;
            case 21:
                onScrolled$15(this, recyclerView, i, i2);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                onScrolled$16(this, recyclerView, i, i2);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                onScrolled$17(this, recyclerView, i, i2);
                break;
            case 26:
                onScrolled$18(this, recyclerView, i, i2);
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                onScrolled$19(this, recyclerView, i, i2);
                break;
            case 28:
                onScrolled$20(this, recyclerView, i, i2);
                break;
            case 29:
                onScrolled$21(this, recyclerView, i, i2);
                break;
            case 30:
                onScrolled$22(this, recyclerView, i, i2);
                break;
            case 31:
                onScrolled$23(this, recyclerView, i, i2);
                break;
            case 32:
                super.onScrolled(recyclerView, i, i2);
                break;
        }
    }

    public ASListenerS19S0100000_29(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onScrollStateChanged$10(ASListenerS19S0100000_29 aSListenerS19S0100000_29, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        ((MemoriesListScene) aSListenerS19S0100000_29.l0).LLLIIL();
    }

    public static final void onScrollStateChanged$16(ASListenerS19S0100000_29 aSListenerS19S0100000_29, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        ((C1380820lvZ) aSListenerS19S0100000_29.l0).LIZLLL = i;
    }

    public static final void onScrollStateChanged$4(ASListenerS19S0100000_29 aSListenerS19S0100000_29, RecyclerView recyclerView, int i) {
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0) {
            ((C1366840lZ1) aSListenerS19S0100000_29.l0).uV();
        }
    }

    public static final void onScrollStateChanged$0(ASListenerS19S0100000_29 aSListenerS19S0100000_29, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 0) {
            ((AbstractC1363220lTB) aSListenerS19S0100000_29.l0).LJI();
            ((AbstractC1363220lTB) aSListenerS19S0100000_29.l0).LJIIJJI();
            ((AbstractC1363220lTB) aSListenerS19S0100000_29.l0).LIZJ();
        }
    }

    public static final void onScrollStateChanged$1(ASListenerS19S0100000_29 aSListenerS19S0100000_29, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0) {
            ((C1365890lXU) aSListenerS19S0100000_29.l0).LLLLIL(recyclerView);
        }
    }

    public static final void onScrollStateChanged$11(ASListenerS19S0100000_29 aSListenerS19S0100000_29, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0) {
            ((C1366010lXg) aSListenerS19S0100000_29.l0).LLLLIL(recyclerView);
        }
    }

    public static final void onScrollStateChanged$13(ASListenerS19S0100000_29 aSListenerS19S0100000_29, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 1) {
            ((DraftTransDoingScene) aSListenerS19S0100000_29.l0).i = true;
        }
        super.onScrollStateChanged(recyclerView, i);
    }

    public static final void onScrollStateChanged$14(ASListenerS19S0100000_29 aSListenerS19S0100000_29, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (((InfiniThumbnailContainer) aSListenerS19S0100000_29.l0).getTouchByUser() && i == 0) {
            ((InfiniThumbnailContainer) aSListenerS19S0100000_29.l0).setTouchByUser(false);
            ThumbnailChangeCountDownTimerManager.LIZ();
        }
    }

    public static final void onScrollStateChanged$18(ASListenerS19S0100000_29 aSListenerS19S0100000_29, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        C1359360lMx c1359360lMx = (C1359360lMx) aSListenerS19S0100000_29.l0;
        if (c1359360lMx.LJJIZ != i) {
            c1359360lMx.LJJIZ = i;
            c1359360lMx.LJJIJ(i);
        }
    }

    public static final void onScrollStateChanged$19(ASListenerS19S0100000_29 aSListenerS19S0100000_29, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        C1359350lMw c1359350lMw = (C1359350lMw) aSListenerS19S0100000_29.l0;
        if (c1359350lMw.LJJJ != i) {
            c1359350lMw.LJJJ = i;
            c1359350lMw.LJJIJ(i);
        }
    }

    public static final void onScrollStateChanged$2(ASListenerS19S0100000_29 aSListenerS19S0100000_29, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        ((FilterView) aSListenerS19S0100000_29.l0).LJIJJLI.onNext(Integer.valueOf(i));
    }

    public static final void onScrollStateChanged$3(ASListenerS19S0100000_29 aSListenerS19S0100000_29, RecyclerView recyclerView, int i) {
        boolean z;
        super.onScrollStateChanged(recyclerView, i);
        ((C1366950lZC) aSListenerS19S0100000_29.l0).getClass();
        C1366950lZC c1366950lZC = (C1366950lZC) aSListenerS19S0100000_29.l0;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        c1366950lZC.h = z;
        c1366950lZC.uV(z);
    }

    public static final void onScrollStateChanged$6(ASListenerS19S0100000_29 aSListenerS19S0100000_29, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0) {
            ((C1362770lSS) aSListenerS19S0100000_29.l0).LLLLIL(recyclerView);
        }
    }

    public static final void onScrollStateChanged$8(ASListenerS19S0100000_29 aSListenerS19S0100000_29, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        ((MemoriesThumbnailScene) aSListenerS19S0100000_29.l0).LLJJIJIL(2);
        ((MemoriesThumbnailScene) aSListenerS19S0100000_29.l0).f11225m = i;
    }

    public static final void onScrollStateChanged$9(ASListenerS19S0100000_29 aSListenerS19S0100000_29, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        ((C1386960m5T) aSListenerS19S0100000_29.l0).LIZJ(2);
        ((C1386960m5T) aSListenerS19S0100000_29.l0).u = i;
    }

    public static final void onScrollStateChanged$20(ASListenerS19S0100000_29 aSListenerS19S0100000_29, RecyclerView recyclerView, int i) {
        C1374850llw tabAt;
        super.onScrollStateChanged(recyclerView, i);
        C1367150lZW c1367150lZW = (C1367150lZW) aSListenerS19S0100000_29.l0;
        if (c1367150lZW.q) {
            return;
        }
        int iLIZ = C1367170lZY.LIZ(c1367150lZW.g, c1367150lZW.f.findFirstVisibleItemPosition());
        TabLayout tabLayout = ((C1367150lZW) aSListenerS19S0100000_29.l0).c;
        if (tabLayout != null && (tabAt = tabLayout.getTabAt(iLIZ)) != null) {
            tabAt.LIZIZ();
        }
    }

    public static final void onScrollStateChanged$15(ASListenerS19S0100000_29 aSListenerS19S0100000_29, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    Fresco.getImagePipeline().pause();
                }
            } else if (((LiveFavoriteFragment) aSListenerS19S0100000_29.l0).p == 2) {
                Fresco.getImagePipeline().pause();
            } else if (Fresco.getImagePipeline().isPaused()) {
                Fresco.getImagePipeline().resume();
            }
        } else if (Fresco.getImagePipeline().isPaused()) {
            Fresco.getImagePipeline().resume();
        }
        ((LiveFavoriteFragment) aSListenerS19S0100000_29.l0).p = i;
    }

    public static final void onScrollStateChanged$7(ASListenerS19S0100000_29 aSListenerS19S0100000_29, RecyclerView recyclerView, int i) {
        int size;
        List<T> list;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 1 && ((EcAlbumChoosePanel) aSListenerS19S0100000_29.l0).hasMore && (recyclerView.getLayoutManager() instanceof WrapGridLayoutManager)) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
            Intrinsics.checkNotNull(linearLayoutManager);
            int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            C1395580mJN c1395580mJN = ((EcAlbumChoosePanel) aSListenerS19S0100000_29.l0).adapter;
            if (c1395580mJN != null && (list = c1395580mJN.f3277m) != 0) {
                size = list.size();
            } else {
                size = 0;
            }
            EcAlbumChoosePanel ecAlbumChoosePanel = (EcAlbumChoosePanel) aSListenerS19S0100000_29.l0;
            if (ecAlbumChoosePanel.hasMore && size - iFindLastVisibleItemPosition < 5) {
                ecAlbumChoosePanel.loadMore();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onScrollStateChanged$12(ASListenerS19S0100000_29 aSListenerS19S0100000_29, RecyclerView recyclerView, int i) {
        T t2;
        SummonFriendList summonFriendList;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        int iFindLastVisibleItemPosition = ((C1385020m2L) aSListenerS19S0100000_29.l0).f.findLastVisibleItemPosition();
        int itemCount = ((C1385020m2L) aSListenerS19S0100000_29.l0).f.getItemCount();
        if (iFindLastVisibleItemPosition >= ((C1385020m2L) aSListenerS19S0100000_29.l0).j && itemCount - iFindLastVisibleItemPosition < 8) {
            if (Intrinsics.areEqual(recyclerView.getAdapter(), ((C1385020m2L) aSListenerS19S0100000_29.l0).h)) {
                C1385020m2L c1385020m2L = (C1385020m2L) aSListenerS19S0100000_29.l0;
                if (c1385020m2L.c.LIZJ.LIZIZ) {
                    c1385020m2L.LIZ(0, false);
                    return;
                }
            }
            if (!Intrinsics.areEqual(recyclerView.getAdapter(), ((C1385020m2L) aSListenerS19S0100000_29.l0).i) || (t2 = ((C1385020m2L) aSListenerS19S0100000_29.l0).getMSummonFriendSearchPresenter().LIZ) == 0 || (summonFriendList = (SummonFriendList) t2.c) == null || !summonFriendList.isHasMore()) {
                return;
            }
            C1385020m2L c1385020m2L2 = (C1385020m2L) aSListenerS19S0100000_29.l0;
            if (c1385020m2L2.k) {
                return;
            }
            c1385020m2L2.k = true;
            c1385020m2L2.getMSummonFriendSearchPresenter().LIZ(Boolean.FALSE, c1385020m2L2.c.LIZIZ, c1385020m2L2.i.b);
        }
    }

    public static final void onScrollStateChanged$17(ASListenerS19S0100000_29 aSListenerS19S0100000_29, RecyclerView recyclerView, int i) {
        LinearLayoutManager linearLayoutManager;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        ((BaseInfoStickerListView) aSListenerS19S0100000_29.l0).LJIJJ.onNext(Integer.valueOf(i));
        if (i == 0) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                BaseInfoStickerListView baseInfoStickerListView = (BaseInfoStickerListView) aSListenerS19S0100000_29.l0;
                int iLJIILL = baseInfoStickerListView.LJIILL(iFindFirstVisibleItemPosition);
                Tuple3 tuple3 = (Tuple3) CollectionsKt___CollectionsKt.getOrNull(baseInfoStickerListView.LJIIIIZZ().getData(), iLJIILL);
                if (tuple3 != null) {
                    baseInfoStickerListView.LJIJJLI.onNext(TuplesKt.to(tuple3.LIZ, Integer.valueOf(iLJIILL)));
                }
            }
            ((BaseInfoStickerListView) aSListenerS19S0100000_29.l0).LJJ();
        }
        BaseInfoStickerListView baseInfoStickerListView2 = (BaseInfoStickerListView) aSListenerS19S0100000_29.l0;
        if (baseInfoStickerListView2.LJIIJ.LIZ) {
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        Fresco.getImagePipeline().pause();
                    }
                } else if (baseInfoStickerListView2.LJJIII == 2) {
                    Fresco.getImagePipeline().pause();
                } else if (Fresco.getImagePipeline().isPaused()) {
                    Fresco.getImagePipeline().resume();
                }
            } else if (Fresco.getImagePipeline().isPaused()) {
                Fresco.getImagePipeline().resume();
            }
            baseInfoStickerListView2.LJJIII = i;
        }
    }

    public static final void onScrolled$14(ASListenerS19S0100000_29 aSListenerS19S0100000_29, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        ((NewInfiniSubtitleScene) aSListenerS19S0100000_29.l0).LLLILZ();
    }

    public static final void onScrolled$2(ASListenerS19S0100000_29 aSListenerS19S0100000_29, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        ((AbstractC1363220lTB) aSListenerS19S0100000_29.l0).LIZ();
    }

    public static final void onScrolled$22(ASListenerS19S0100000_29 aSListenerS19S0100000_29, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        C1359360lMx c1359360lMx = (C1359360lMx) aSListenerS19S0100000_29.l0;
        c1359360lMx.LJJIJ(c1359360lMx.LJJIZ);
    }

    public static final void onScrolled$23(ASListenerS19S0100000_29 aSListenerS19S0100000_29, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        C1359350lMw c1359350lMw = (C1359350lMw) aSListenerS19S0100000_29.l0;
        c1359350lMw.LJJIJ(c1359350lMw.LJJJ);
    }

    public static final void onScrolled$3(ASListenerS19S0100000_29 aSListenerS19S0100000_29, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        ((C1365890lXU) aSListenerS19S0100000_29.l0).LLLLIL(recyclerView);
    }

    public static final void onScrolled$4(ASListenerS19S0100000_29 aSListenerS19S0100000_29, RecyclerView recyclerView, int i, int i2) {
        super.onScrolled(recyclerView, i, i2);
        C1366950lZC c1366950lZC = (C1366950lZC) aSListenerS19S0100000_29.l0;
        c1366950lZC.uV(c1366950lZC.h);
    }

    public static final void onScrolled$6(ASListenerS19S0100000_29 aSListenerS19S0100000_29, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        ((C1362770lSS) aSListenerS19S0100000_29.l0).LLLLIL(recyclerView);
    }

    public static final void onScrolled$7(ASListenerS19S0100000_29 aSListenerS19S0100000_29, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
    }

    public static final void onScrolled$9(ASListenerS19S0100000_29 aSListenerS19S0100000_29, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        ((C1366010lXg) aSListenerS19S0100000_29.l0).LLLLIL(recyclerView);
    }

    public static final void onScrolled$10(ASListenerS19S0100000_29 aSListenerS19S0100000_29, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if (i2 < 10) {
            return;
        }
        ((IMStickerListView) aSListenerS19S0100000_29.l0).b.LIZJ.invoke();
    }

    public static final void onScrolled$12(ASListenerS19S0100000_29 aSListenerS19S0100000_29, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if (i2 < 10) {
            return;
        }
        ((MyStickerListView) aSListenerS19S0100000_29.l0).getUiAction().LIZ.invoke();
    }

    public static final void onScrolled$13(ASListenerS19S0100000_29 aSListenerS19S0100000_29, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if (i2 > 0) {
            ((StickerPanelScene) aSListenerS19S0100000_29.l0).hideKeyboard();
        }
    }

    public static final void onScrolled$16(ASListenerS19S0100000_29 aSListenerS19S0100000_29, RecyclerView recyclerView, int i, int i2) {
        InterfaceC1386040m3z interfaceC1386040m3z;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        InfiniThumbnailContainer infiniThumbnailContainer = (InfiniThumbnailContainer) aSListenerS19S0100000_29.l0;
        if (infiniThumbnailContainer.i && (interfaceC1386040m3z = infiniThumbnailContainer.f13548t) != null && interfaceC1386040m3z.isShowing()) {
            interfaceC1386040m3z.dismiss();
        }
    }

    public static final void onScrolled$21(ASListenerS19S0100000_29 aSListenerS19S0100000_29, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        ((BaseInfoStickerListView) aSListenerS19S0100000_29.l0).LJIL.onNext(Integer.valueOf(i2));
    }

    public static final void onScrolled$8(ASListenerS19S0100000_29 aSListenerS19S0100000_29, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if (i != 0) {
            ((C1386960m5T) aSListenerS19S0100000_29.l0).getClass();
        }
    }

    public static final void onScrolled$0(ASListenerS19S0100000_29 aSListenerS19S0100000_29, RecyclerView recyclerView, int i, int i2) {
        LinearLayoutManager linearLayoutManager;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if (recyclerView.getVisibility() == 0 && recyclerView.getGlobalVisibleRect(new Rect()) && (linearLayoutManager = (LinearLayoutManager) recyclerView.getLayoutManager()) != null) {
            int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
            int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            if (iFindFirstVisibleItemPosition != -1 && iFindLastVisibleItemPosition - iFindFirstVisibleItemPosition >= 0) {
                ((C1360130lOC) aSListenerS19S0100000_29.l0).LIZ(iFindFirstVisibleItemPosition, iFindLastVisibleItemPosition);
            }
        }
    }

    public static final void onScrolled$11(ASListenerS19S0100000_29 aSListenerS19S0100000_29, RecyclerView recyclerView, int i, int i2) {
        String str;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if (i2 < 10) {
            return;
        }
        Function2<String, Integer, Unit> function2 = ((InfoStickerListView) aSListenerS19S0100000_29.l0).getUiAction().LIZ;
        C1379050lsi category = ((InfoStickerListView) aSListenerS19S0100000_29.l0).getCategory();
        if (category == null || (str = category.LIZIZ) == null) {
            str = "表情";
        }
        function2.invoke(str, Integer.valueOf(((InfoStickerListView) aSListenerS19S0100000_29.l0).getPosition()));
    }

    public static final void onScrolled$17(ASListenerS19S0100000_29 aSListenerS19S0100000_29, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if (i2 < 10) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - ((MyStickerRecyclerViewContainer) aSListenerS19S0100000_29.l0).getLastScrollMobTimeStamp() > 300) {
            EditStickerPanelMobHelperKt.LJI(0, ((MyStickerRecyclerViewContainer) aSListenerS19S0100000_29.l0).c.getEditReportModel().getShootWay(), "我的");
            ((MyStickerRecyclerViewContainer) aSListenerS19S0100000_29.l0).setLastScrollMobTimeStamp(jCurrentTimeMillis);
        }
    }

    public static final void onScrolled$19(ASListenerS19S0100000_29 aSListenerS19S0100000_29, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if (i2 < 10) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - ((IMStickerRecyclerViewContainer) aSListenerS19S0100000_29.l0).getLastScrollMobTimeStamp() > 300) {
            EditStickerPanelMobHelperKt.LJI(0, ((IMStickerRecyclerViewContainer) aSListenerS19S0100000_29.l0).d.getEditReportModel().getShootWay(), "我的");
            ((IMStickerRecyclerViewContainer) aSListenerS19S0100000_29.l0).setLastScrollMobTimeStamp(jCurrentTimeMillis);
        }
    }

    public static final void onScrolled$18(ASListenerS19S0100000_29 aSListenerS19S0100000_29, RecyclerView recyclerView, int i, int i2) {
        int childCount;
        int childAdapterPosition;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        C1380820lvZ c1380820lvZ = (C1380820lvZ) aSListenerS19S0100000_29.l0;
        if (c1380820lvZ.LJ && i2 % 2 != 0 && c1380820lvZ.LIZLLL != 2 && (childCount = c1380820lvZ.LIZ.getChildCount()) != 0) {
            for (int i3 = 0; i3 < childCount; i3++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(c1380820lvZ.LIZ, i3);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLocalVisibleRect(c1380820lvZ.LJFF);
                    if (c1380820lvZ.LJFF.height() > 10 && c1380820lvZ.LJFF.top < c1380820lvZ.LIZ.getBottom() && (childAdapterPosition = c1380820lvZ.LIZ.getChildAdapterPosition(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt)) >= 0) {
                        if (!((ArrayList) c1380820lvZ.LIZJ).contains(Integer.valueOf(childAdapterPosition))) {
                            ((ArrayList) c1380820lvZ.LIZJ).add(Integer.valueOf(childAdapterPosition));
                            InterfaceC1380590lvC interfaceC1380590lvC = c1380820lvZ.LIZIZ;
                            if (interfaceC1380590lvC != null) {
                                interfaceC1380590lvC.LIZ(childAdapterPosition);
                            }
                        }
                    }
                }
            }
        }
    }

    public static final void onScrolled$20(ASListenerS19S0100000_29 aSListenerS19S0100000_29, RecyclerView recyclerView, int i, int i2) {
        String str;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if (i2 < 10) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - ((C1379210lsy) aSListenerS19S0100000_29.l0).getLastScrollMobTimeStamp() > 300) {
            String shootWay = ((C1379210lsy) aSListenerS19S0100000_29.l0).c.getEditReportModel().getShootWay();
            C1379050lsi category = ((C1379210lsy) aSListenerS19S0100000_29.l0).getCategory();
            if (category == null || (str = category.LIZIZ) == null) {
                str = "表情";
            }
            EditStickerPanelMobHelperKt.LJI(((C1379210lsy) aSListenerS19S0100000_29.l0).getPosition(), shootWay, str);
            ((C1379210lsy) aSListenerS19S0100000_29.l0).setLastScrollMobTimeStamp(jCurrentTimeMillis);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onScrolled$1(Y.ASListenerS19S0100000_29 r7, androidx.recyclerview.widget.RecyclerView r8, int r9, int r10) {
        /*
            java.lang.String r0 = "recyclerView"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            super.onScrolled(r8, r9, r10)
            java.lang.Object r0 = r7.l0
            com.ss.android.ugc.aweme.closefriends.moment.MomentListFragment r0 = (com.ss.android.ugc.aweme.closefriends.moment.MomentListFragment) r0
            X.0mWh r0 = r0.k
            r5 = 0
            r3 = 1
            if (r0 == 0) goto L27
            androidx.lifecycle.MutableLiveData r0 = r0.LJIIZILJ()
            if (r0 == 0) goto L27
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L27
            int r0 = r0.intValue()
            if (r0 != 0) goto L27
            return
        L27:
            androidx.recyclerview.widget.RecyclerView$LayoutManager r2 = r8.getLayoutManager()
            boolean r1 = r2 instanceof androidx.recyclerview.widget.LinearLayoutManager
            r0 = 0
            if (r1 == 0) goto Lcf
            androidx.recyclerview.widget.LinearLayoutManager r2 = (androidx.recyclerview.widget.LinearLayoutManager) r2
            if (r2 == 0) goto Lcf
            int r6 = r2.findLastVisibleItemPosition()
        L38:
            java.lang.Object r1 = r7.l0
            com.ss.android.ugc.aweme.closefriends.moment.MomentListFragment r1 = (com.ss.android.ugc.aweme.closefriends.moment.MomentListFragment) r1
            com.ss.android.ugc.aweme.closefriends.moment.adapter.MomentListAdapter r1 = r1.uV()
            int r2 = r1.getItemCount()
            int r1 = r1.f
            int r2 = r2 - r1
            int r2 = r2 - r3
            if (r6 <= 0) goto Lcd
            java.lang.Object r4 = r7.l0
            com.ss.android.ugc.aweme.closefriends.moment.MomentListFragment r4 = (com.ss.android.ugc.aweme.closefriends.moment.MomentListFragment) r4
            int r1 = r4.u
            int r1 = r2 - r1
            if (r6 < r1) goto Lcd
            X.0mWh r1 = r4.k
            if (r1 == 0) goto Lcd
            boolean r1 = r1.getHasMore()
            if (r1 != r3) goto Lcd
            if (r10 <= 0) goto Lcd
            r4 = 1
        L61:
            r1 = -1
            boolean r1 = r8.canScrollVertically(r1)
            if (r1 != 0) goto Lcb
            boolean r1 = r8.canScrollVertically(r3)
            if (r1 != 0) goto Lcb
            if (r6 == r2) goto L73
            int r6 = r6 - r3
            if (r6 != r2) goto Lcb
        L73:
            java.lang.Object r1 = r7.l0
            com.ss.android.ugc.aweme.closefriends.moment.MomentListFragment r1 = (com.ss.android.ugc.aweme.closefriends.moment.MomentListFragment) r1
            com.ss.android.ugc.aweme.closefriends.moment.adapter.MomentListAdapter r1 = r1.uV()
            int r1 = r1.e
            if (r1 == r3) goto Lcb
            java.lang.Object r1 = r7.l0
            com.ss.android.ugc.aweme.closefriends.moment.MomentListFragment r1 = (com.ss.android.ugc.aweme.closefriends.moment.MomentListFragment) r1
            com.ss.android.ugc.aweme.closefriends.moment.adapter.MomentListAdapter r1 = r1.uV()
            int r2 = r1.e
            r1 = 2
            if (r2 == r1) goto Lcb
        L8c:
            if (r4 != 0) goto L90
            if (r3 == 0) goto Lc8
        L90:
            java.lang.Object r1 = r7.l0
            com.ss.android.ugc.aweme.closefriends.moment.MomentListFragment r1 = (com.ss.android.ugc.aweme.closefriends.moment.MomentListFragment) r1
            X.0mWh r4 = r1.k
            if (r4 == 0) goto Lc8
            X.0WG9 r3 = new X.0WG9
            java.lang.Integer r1 = r4.LJIILL()
            if (r1 == 0) goto La4
            int r5 = r1.intValue()
        La4:
            r3.<init>(r5)
            java.lang.Object r1 = r7.l0
            com.ss.android.ugc.aweme.closefriends.moment.MomentListFragment r1 = (com.ss.android.ugc.aweme.closefriends.moment.MomentListFragment) r1
            X.0mWh r1 = r1.k
            kotlin.Pair r2 = X.C1404260mXN.LIZ(r1)
            if (r2 == 0) goto Lc9
            java.lang.Object r1 = r2.getFirst()
            java.lang.String r1 = (java.lang.String) r1
        Lb9:
            r3.LJ = r1
            if (r2 == 0) goto Lc3
            java.lang.Object r0 = r2.getSecond()
            java.lang.String r0 = (java.lang.String) r0
        Lc3:
            r3.LIZLLL = r0
            r4.LJIIJ(r3)
        Lc8:
            return
        Lc9:
            r1 = r0
            goto Lb9
        Lcb:
            r3 = 0
            goto L8c
        Lcd:
            r4 = 0
            goto L61
        Lcf:
            r6 = 0
            goto L38
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ASListenerS19S0100000_29.onScrolled$1(Y.ASListenerS19S0100000_29, androidx.recyclerview.widget.RecyclerView, int, int):void");
    }

    public static final void onScrolled$15(ASListenerS19S0100000_29 aSListenerS19S0100000_29, RecyclerView recyclerView, int i, int i2) {
        LinearLayoutManager linearLayoutManager;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        C1372070lhS c1372070lhS = null;
        if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
            NewInfiniSubtitleScene newInfiniSubtitleScene = (NewInfiniSubtitleScene) aSListenerS19S0100000_29.l0;
            int iComputeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
            int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
            int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 50, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            if (iFindFirstVisibleItemPosition > iFindLastVisibleItemPosition) {
                return;
            }
            while (true) {
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(iFindFirstVisibleItemPosition);
                if (viewHolderFindViewHolderForAdapterPosition != null) {
                    if (iComputeVerticalScrollOffset < MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
                        C1372070lhS c1372070lhS2 = newInfiniSubtitleScene.q;
                        if (c1372070lhS2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("subtitleContentAdapter");
                        } else {
                            c1372070lhS = c1372070lhS2;
                        }
                        c1372070lhS.LLLLIL(1);
                        return;
                    }
                    int top = viewHolderFindViewHolderForAdapterPosition.itemView.getTop();
                    int bottom = viewHolderFindViewHolderForAdapterPosition.itemView.getBottom();
                    if (top + 1 <= iRoundToInt && iRoundToInt < bottom) {
                        C1372070lhS c1372070lhS3 = newInfiniSubtitleScene.q;
                        if (c1372070lhS3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("subtitleContentAdapter");
                        } else {
                            c1372070lhS = c1372070lhS3;
                        }
                        c1372070lhS.LLLLIL(iFindFirstVisibleItemPosition);
                        return;
                    }
                }
                if (iFindFirstVisibleItemPosition != iFindLastVisibleItemPosition) {
                    iFindFirstVisibleItemPosition++;
                } else {
                    return;
                }
            }
        }
    }

    public static final void onScrolled$5(ASListenerS19S0100000_29 aSListenerS19S0100000_29, RecyclerView recyclerView, int i, int i2) {
        int i3;
        C1374850llw tabAt;
        super.onScrolled(recyclerView, i, i2);
        View viewFindViewByPosition = ((C1366840lZ1) aSListenerS19S0100000_29.l0).h.findViewByPosition(((C1366840lZ1) aSListenerS19S0100000_29.l0).h.findFirstVisibleItemPosition());
        if (viewFindViewByPosition == null) {
            ((LiveData) C1375450lmu.LIZIZ(((C1366840lZ1) aSListenerS19S0100000_29.l0).getActivity()).c.getValue()).setValue(Boolean.FALSE);
            return;
        }
        ((LiveData) C1375450lmu.LIZIZ(((C1366840lZ1) aSListenerS19S0100000_29.l0).getActivity()).c.getValue()).setValue(Boolean.TRUE);
        Object tag = viewFindViewByPosition.getTag();
        if (!(tag instanceof Bundle)) {
            return;
        }
        Bundle bundle = (Bundle) tag;
        ((C1366840lZ1) aSListenerS19S0100000_29.l0).f3273m.LJ.setText(bundle.getString("bundle_subtitle"));
        if (bundle.getInt("bundle_view_type") == 4) {
            if (viewFindViewByPosition.getTop() > (-((C1366840lZ1) aSListenerS19S0100000_29.l0).f3273m.LIZJ.getMeasuredHeight())) {
                C1366810lYy c1366810lYy = ((C1366840lZ1) aSListenerS19S0100000_29.l0).f3273m;
                c1366810lYy.LJFF.setText(bundle.getString("bundle_pre_subtitle"));
                c1366810lYy.LIZLLL.setTranslationY(viewFindViewByPosition.getTop());
                c1366810lYy.LIZJ.setTranslationY(viewFindViewByPosition.getTop());
                c1366810lYy.LIZJ.setVisibility(0);
                viewFindViewByPosition.setVisibility(8);
            } else {
                ((C1366840lZ1) aSListenerS19S0100000_29.l0).f3273m.LIZIZ(viewFindViewByPosition, bundle);
            }
            ((C1366840lZ1) aSListenerS19S0100000_29.l0).f3273m.LJII = viewFindViewByPosition;
            return;
        }
        if (((C1366840lZ1) aSListenerS19S0100000_29.l0).getActivity() != null && (tabAt = ((C1366840lZ1) aSListenerS19S0100000_29.l0).f3273m.LIZIZ.getTabAt((i3 = bundle.getInt("bundle_subtitle_position")))) != null) {
            C1366810lYy c1366810lYy2 = ((C1366840lZ1) aSListenerS19S0100000_29.l0).f3273m;
            if (c1366810lYy2.LJIIIIZZ) {
                c1366810lYy2.LIZIZ.smoothSelectTab(tabAt, true);
                ((C1366840lZ1) aSListenerS19S0100000_29.l0).f3273m.LIZ(tabAt, i3);
                C1366810lYy c1366810lYy3 = ((C1366840lZ1) aSListenerS19S0100000_29.l0).f3273m;
                if (c1366810lYy3.LJI != i3) {
                    c1366810lYy3.LJI = i3;
                }
            }
        }
        ((C1366840lZ1) aSListenerS19S0100000_29.l0).f3273m.LIZIZ(viewFindViewByPosition, bundle);
        View view = ((C1366840lZ1) aSListenerS19S0100000_29.l0).f3273m.LJII;
        if (view == null) {
            return;
        }
        view.setVisibility(0);
        ((C1366840lZ1) aSListenerS19S0100000_29.l0).f3273m.LJII = null;
    }
}
