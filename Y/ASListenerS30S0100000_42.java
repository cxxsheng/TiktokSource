package Y;

import X.AnonymousClass1664;
import X.C0BNX;
import X.C1534150pus;
import X.C1534170puu;
import X.C15ZU;
import X.C164U;
import X.C20618115fM;
import X.C20625415gX;
import X.C20625815gb;
import X.C20795816Jd;
import X.C20796316Ji;
import X.C20796416Jj;
import X.C357840Dtj;
import X.InterfaceC20797816Jx;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.livesdk.livecommerce.broadcast.ui.flash.search.LiveFlashSearchDialogFragment;
import com.bytedance.android.shopping.anchorv3.comment.adapter.CommentAdapter;
import com.bytedance.android.shopping.anchorv3.comment.adapter.MeaninglessShrinkCommentAdapter;
import com.bytedance.android.shopping.anchorv3.comment.view.CommentFragment;
import com.bytedance.android.shopping.anchorv3.comment.view.MeaningLessCommentActivity;
import com.bytedance.android.shopping.anchorv3.commentv2.taglist.list.CommentListUI;
import com.bytedance.android.shopping.deepfeed.DeepFeedProductFragment;
import com.bytedance.android.shopping.deepfeed.ui.vh.DeepFeedProductVH;
import com.bytedance.android.shopping.deepfeed.weights.DeepFeedProductHeaderView;
import com.bytedance.android.shopping.infeed.InFeedProductFragment;
import com.bytedance.android.shopping.infeed.ui.InFeedProductAdapter;
import com.bytedance.android.shopping.infeed.ui.vh.InFeedProductVH;
import com.bytedance.android.shopping.infeed.weights.InFeedProductHeaderView;
import com.bytedance.photodraweeview.ExtensionsKt;
import com.bytedance.photodraweeview.PhotoViewerDialog;
import com.bytedance.photodraweeview.circular.LooperHorizontalLinearLayoutManager;
import com.bytedance.ug.sdk.poi.model.PoiOperationType;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.poi.dou.ui.PoiTradeDouListModalViewDialogFragment;
import com.ss.android.ugc.aweme.poi.photodraweeview.PoiMultiPreviewDialog;
import com.ss.android.ugc.aweme.poi.photodraweeview.PoiPreviewDialog;
import com.ss.android.ugc.aweme.poi.photodraweeview.indicator.LifeServiceMultiCommentLynxIndicatorView;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public class ASListenerS30S0100000_42 extends RecyclerView.OnScrollListener {
    public final int $t;
    public Object l0;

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
            case 3:
                onScrollStateChanged$3(this, recyclerView, i);
                break;
            case 4:
                onScrollStateChanged$4(this, recyclerView, i);
                break;
            case 5:
                onScrollStateChanged$5(this, recyclerView, i);
                break;
            case 6:
                onScrollStateChanged$6(this, recyclerView, i);
                break;
            case 7:
                onScrollStateChanged$7(this, recyclerView, i);
                break;
            case 8:
            case 10:
            case 11:
            case 12:
            case 15:
            case 16:
            case 18:
            default:
                super.onScrollStateChanged(recyclerView, i);
                break;
            case 9:
                onScrollStateChanged$8(this, recyclerView, i);
                break;
            case 13:
                onScrollStateChanged$9(this, recyclerView, i);
                break;
            case 14:
                onScrollStateChanged$10(this, recyclerView, i);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onScrollStateChanged$11(this, recyclerView, i);
                break;
            case 19:
                onScrollStateChanged$12(this, recyclerView, i);
                break;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        switch (this.$t) {
            case 1:
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                break;
            case 2:
            case 3:
            case 5:
            case 7:
            case 13:
            case 14:
            case 19:
            default:
                super.onScrolled(recyclerView, i, i2);
                break;
            case 4:
                onScrolled$1(this, recyclerView, i, i2);
                break;
            case 6:
                onScrolled$2(this, recyclerView, i, i2);
                break;
            case 8:
                onScrolled$3(this, recyclerView, i, i2);
                break;
            case 9:
                onScrolled$4(this, recyclerView, i, i2);
                break;
            case 10:
                onScrolled$5(this, recyclerView, i, i2);
                break;
            case 11:
                onScrolled$6(this, recyclerView, i, i2);
                break;
            case 12:
                onScrolled$7(this, recyclerView, i, i2);
                break;
            case 15:
                onScrolled$8(this, recyclerView, i, i2);
                break;
            case 16:
                onScrolled$9(this, recyclerView, i, i2);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onScrolled$10(this, recyclerView, i, i2);
                break;
            case 18:
                onScrolled$11(this, recyclerView, i, i2);
                break;
            case 20:
                onScrolled$12(this, recyclerView, i, i2);
                break;
        }
    }

    public ASListenerS30S0100000_42(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onScrollStateChanged$11(ASListenerS30S0100000_42 aSListenerS30S0100000_42, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        ((C20625415gX) aSListenerS30S0100000_42.l0).LJ = i;
    }

    public static final void onScrollStateChanged$8(ASListenerS30S0100000_42 aSListenerS30S0100000_42, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        ((C20625815gb) aSListenerS30S0100000_42.l0).LJ = i;
    }

    public static final void onScrollStateChanged$0(ASListenerS30S0100000_42 aSListenerS30S0100000_42, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 1) {
            ((LiveFlashSearchDialogFragment) aSListenerS30S0100000_42.l0).hideSoftInput(recyclerView);
        }
    }

    public static final void onScrollStateChanged$12(ASListenerS30S0100000_42 aSListenerS30S0100000_42, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (((C20795816Jd) aSListenerS30S0100000_42.l0).c.e.hasFocus()) {
            ((C20795816Jd) aSListenerS30S0100000_42.l0).hideIme();
        }
    }

    public static final void onScrollStateChanged$2(ASListenerS30S0100000_42 aSListenerS30S0100000_42, RecyclerView recyclerView, int i) {
        CommentAdapter commentAdapter;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0 && (commentAdapter = ((CommentFragment) aSListenerS30S0100000_42.l0).v) != null) {
            commentAdapter.LLLLLJIL();
        }
    }

    public static final void onScrollStateChanged$3(ASListenerS30S0100000_42 aSListenerS30S0100000_42, RecyclerView recyclerView, int i) {
        CommentAdapter commentAdapter;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0 && (commentAdapter = ((CommentListUI) aSListenerS30S0100000_42.l0).k) != null) {
            commentAdapter.LLLLLJIL();
        }
    }

    public static final void onScrollStateChanged$5(ASListenerS30S0100000_42 aSListenerS30S0100000_42, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 0) {
            int currentSelected = ((DeepFeedProductHeaderView) aSListenerS30S0100000_42.l0).getCurrentSelected();
            DeepFeedProductHeaderView deepFeedProductHeaderView = (DeepFeedProductHeaderView) aSListenerS30S0100000_42.l0;
            if (currentSelected != deepFeedProductHeaderView.k) {
                deepFeedProductHeaderView.LIZJ(currentSelected, true);
            }
        }
    }

    public static final void onScrollStateChanged$7(ASListenerS30S0100000_42 aSListenerS30S0100000_42, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 0) {
            int currentSelected = ((InFeedProductHeaderView) aSListenerS30S0100000_42.l0).getCurrentSelected();
            InFeedProductHeaderView inFeedProductHeaderView = (InFeedProductHeaderView) aSListenerS30S0100000_42.l0;
            if (currentSelected != inFeedProductHeaderView.l) {
                inFeedProductHeaderView.LIZJ(currentSelected);
            }
        }
    }

    public static final void onScrollStateChanged$1(ASListenerS30S0100000_42 aSListenerS30S0100000_42, RecyclerView recyclerView, int i) {
        final MeaninglessShrinkCommentAdapter meaninglessShrinkCommentAdapter;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0 && (meaninglessShrinkCommentAdapter = ((MeaningLessCommentActivity) aSListenerS30S0100000_42.l0).b) != null) {
            RecyclerView.LayoutManager layoutManager = meaninglessShrinkCommentAdapter.f7004t.getLayoutManager();
            Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            final LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            final int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
            final int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            TimonTransmit.android_view_View_post(meaninglessShrinkCommentAdapter.f7004t, new Runnable() { // from class: X.15T3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C15TZ c15tz;
                    int i2 = iFindFirstVisibleItemPosition;
                    if (i2 > iFindLastVisibleItemPosition) {
                        return;
                    }
                    while (true) {
                        View viewFindViewByPosition = linearLayoutManager.findViewByPosition(i2);
                        if ((viewFindViewByPosition instanceof C15TZ) && ((C15TZ) viewFindViewByPosition).LIZ()) {
                            MeaninglessShrinkCommentAdapter meaninglessShrinkCommentAdapter2 = meaninglessShrinkCommentAdapter;
                            int i3 = meaninglessShrinkCommentAdapter2.w;
                            if (i2 != i3) {
                                if (i3 >= 0) {
                                    RecyclerView.LayoutManager layoutManager2 = meaninglessShrinkCommentAdapter2.f7004t.getLayoutManager();
                                    Intrinsics.checkNotNull(layoutManager2, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                                    View viewFindViewByPosition2 = layoutManager2.findViewByPosition(meaninglessShrinkCommentAdapter2.w);
                                    if ((viewFindViewByPosition2 instanceof C15TZ) && (c15tz = (C15TZ) viewFindViewByPosition2) != null) {
                                        c15tz.LIZLLL();
                                    }
                                    meaninglessShrinkCommentAdapter2.w = -1;
                                }
                                meaninglessShrinkCommentAdapter.w = i2;
                                return;
                            }
                            return;
                        }
                        if (i2 == iFindLastVisibleItemPosition) {
                            return;
                        } else {
                            i2++;
                        }
                    }
                }
            });
        }
    }

    public static final void onScrollStateChanged$9(ASListenerS30S0100000_42 aSListenerS30S0100000_42, RecyclerView recyclerView, int i) {
        boolean z;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        int i2 = ((PoiMultiPreviewDialog) aSListenerS30S0100000_42.l0).getPoiTransitionAdapter().x;
        if (i == 0) {
            boolean z2 = false;
            if (i2 < ((PoiMultiPreviewDialog) aSListenerS30S0100000_42.l0).getPreloadThreshold()) {
                z = true;
            } else {
                z = false;
            }
            if ((((PoiMultiPreviewDialog) aSListenerS30S0100000_42.l0).getPoiTransitionAdapter().getItemCount() - 1) - i2 < ((PoiMultiPreviewDialog) aSListenerS30S0100000_42.l0).getPreloadThreshold()) {
                z2 = true;
            }
            if (!recyclerView.canScrollHorizontally(-1) || z) {
                ((PoiMultiPreviewDialog) aSListenerS30S0100000_42.l0).requestPreData();
            }
            if (!recyclerView.canScrollHorizontally(1) || z2) {
                ((PoiMultiPreviewDialog) aSListenerS30S0100000_42.l0).requestNextData();
            }
        }
    }

    public static final void onScrollStateChanged$10(ASListenerS30S0100000_42 aSListenerS30S0100000_42, RecyclerView recyclerView, int i) {
        LinearLayoutManager linearLayoutManager;
        LooperHorizontalLinearLayoutManager looperHorizontalLinearLayoutManager;
        int position;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (layoutManager instanceof LinearLayoutManager) {
                LinearLayoutManager linearLayoutManager2 = (LinearLayoutManager) layoutManager;
                if (linearLayoutManager2 != null) {
                    PoiPreviewDialog poiPreviewDialog = (PoiPreviewDialog) aSListenerS30S0100000_42.l0;
                    int iFindFirstVisibleItemPosition = linearLayoutManager2.findFirstVisibleItemPosition();
                    if (iFindFirstVisibleItemPosition >= 0 && iFindFirstVisibleItemPosition != poiPreviewDialog.currentIndexForMob) {
                        AnonymousClass1664 onPoiPageSelectedListener = poiPreviewDialog.getOnPoiPageSelectedListener();
                        if (onPoiPageSelectedListener != null) {
                            onPoiPageSelectedListener.LIZIZ(iFindFirstVisibleItemPosition);
                        }
                        poiPreviewDialog.currentIndexForMob = iFindFirstVisibleItemPosition;
                    }
                }
            } else if ((layoutManager instanceof LooperHorizontalLinearLayoutManager) && ((PoiPreviewDialog) aSListenerS30S0100000_42.l0).getEnableLooperPageSelected() && (looperHorizontalLinearLayoutManager = (LooperHorizontalLinearLayoutManager) layoutManager) != null) {
                PoiPreviewDialog poiPreviewDialog2 = (PoiPreviewDialog) aSListenerS30S0100000_42.l0;
                View viewFindOneVisibleChild = looperHorizontalLinearLayoutManager.findOneVisibleChild(0, looperHorizontalLinearLayoutManager.getChildCount(), false, true);
                if (viewFindOneVisibleChild != null && (position = looperHorizontalLinearLayoutManager.getPosition(viewFindOneVisibleChild)) >= 0 && position != poiPreviewDialog2.currentIndexForMob) {
                    AnonymousClass1664 onPoiPageSelectedListener2 = poiPreviewDialog2.getOnPoiPageSelectedListener();
                    if (onPoiPageSelectedListener2 != null) {
                        onPoiPageSelectedListener2.LIZIZ(position);
                    }
                    poiPreviewDialog2.currentIndexForMob = position;
                }
            }
        }
        if (((PoiPreviewDialog) aSListenerS30S0100000_42.l0).getEnableEnterAlbumPage() && i == 2) {
            RecyclerView.LayoutManager layoutManager2 = recyclerView.getLayoutManager();
            if ((layoutManager2 instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager2) != null) {
                PoiPreviewDialog poiPreviewDialog3 = (PoiPreviewDialog) aSListenerS30S0100000_42.l0;
                int iFindLastCompletelyVisibleItemPosition = linearLayoutManager.findLastCompletelyVisibleItemPosition();
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (iFindLastCompletelyVisibleItemPosition == linearLayoutManager.getItemCount() - 1 && jCurrentTimeMillis - poiPreviewDialog3.lastTimeEnterAlbumPage > 500) {
                    poiPreviewDialog3.lastTimeEnterAlbumPage = jCurrentTimeMillis;
                    String sessionId = poiPreviewDialog3.getSessionId();
                    Boolean bool = Boolean.FALSE;
                    EventBusWrapper.post(new C164U(0, sessionId, 1, null, false, null, bool, bool, UGCMonitor.TYPE_PHOTO, bool, bool, null, null, bool, bool, bool));
                }
            }
        }
    }

    public static final void onScrollStateChanged$4(ASListenerS30S0100000_42 aSListenerS30S0100000_42, RecyclerView recyclerView, int i) {
        LinearLayoutManager linearLayoutManager;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        DeepFeedProductVH deepFeedProductVH = null;
        if (layoutManager instanceof LinearLayoutManager) {
            linearLayoutManager = (LinearLayoutManager) layoutManager;
        } else {
            linearLayoutManager = null;
        }
        if (linearLayoutManager != null) {
            DeepFeedProductFragment deepFeedProductFragment = (DeepFeedProductFragment) aSListenerS30S0100000_42.l0;
            int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            int itemCount = linearLayoutManager.getItemCount();
            if (i == 0) {
                if (itemCount > 0 && (itemCount - 1) - iFindLastVisibleItemPosition <= 2) {
                    deepFeedProductFragment.xV().bl1(deepFeedProductFragment.wV());
                }
            } else {
                return;
            }
        } else if (i != 0) {
            return;
        }
        RecyclerView.LayoutManager layoutManager2 = recyclerView.getLayoutManager();
        if (layoutManager2 != null) {
            DeepFeedProductFragment deepFeedProductFragment2 = (DeepFeedProductFragment) aSListenerS30S0100000_42.l0;
            View viewFindSnapView = deepFeedProductFragment2.g.findSnapView(layoutManager2);
            if (viewFindSnapView != null) {
                int position = layoutManager2.getPosition(viewFindSnapView);
                deepFeedProductFragment2.w = position;
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(position);
                if ((viewHolderFindViewHolderForAdapterPosition instanceof DeepFeedProductVH) && viewHolderFindViewHolderForAdapterPosition != null && !Intrinsics.areEqual(viewHolderFindViewHolderForAdapterPosition, deepFeedProductFragment2.p)) {
                    deepFeedProductFragment2.p = (DeepFeedProductVH) viewHolderFindViewHolderForAdapterPosition;
                    deepFeedProductFragment2.k = true;
                    deepFeedProductFragment2.f7102m = 0;
                }
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition2 = recyclerView.findViewHolderForAdapterPosition(deepFeedProductFragment2.w + 1);
                if (viewHolderFindViewHolderForAdapterPosition2 instanceof DeepFeedProductVH) {
                    deepFeedProductVH = (DeepFeedProductVH) viewHolderFindViewHolderForAdapterPosition2;
                }
                deepFeedProductFragment2.q = deepFeedProductVH;
                C20618115fM c20618115fM = deepFeedProductFragment2.h;
                if (c20618115fM != null) {
                    c20618115fM.LLLLLLLLL(deepFeedProductFragment2.w, viewHolderFindViewHolderForAdapterPosition);
                }
                C20618115fM c20618115fM2 = deepFeedProductFragment2.h;
                if (c20618115fM2 != null) {
                    c20618115fM2.LLLLLLLLLL(viewHolderFindViewHolderForAdapterPosition2);
                }
            }
        }
    }

    public static final void onScrollStateChanged$6(ASListenerS30S0100000_42 aSListenerS30S0100000_42, RecyclerView recyclerView, int i) {
        LinearLayoutManager linearLayoutManager;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        InFeedProductVH inFeedProductVH = null;
        if (layoutManager instanceof LinearLayoutManager) {
            linearLayoutManager = (LinearLayoutManager) layoutManager;
        } else {
            linearLayoutManager = null;
        }
        if (linearLayoutManager != null) {
            InFeedProductFragment inFeedProductFragment = (InFeedProductFragment) aSListenerS30S0100000_42.l0;
            int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            int itemCount = linearLayoutManager.getItemCount();
            if (i == 0) {
                if (itemCount > 0 && (itemCount - 1) - iFindLastVisibleItemPosition <= 2) {
                    inFeedProductFragment.xV().bl1(inFeedProductFragment.wV());
                }
            } else {
                return;
            }
        } else if (i != 0) {
            return;
        }
        RecyclerView.LayoutManager layoutManager2 = recyclerView.getLayoutManager();
        if (layoutManager2 != null) {
            InFeedProductFragment inFeedProductFragment2 = (InFeedProductFragment) aSListenerS30S0100000_42.l0;
            View viewFindSnapView = inFeedProductFragment2.k.findSnapView(layoutManager2);
            if (viewFindSnapView != null) {
                int position = layoutManager2.getPosition(viewFindSnapView);
                inFeedProductFragment2.y = position;
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(position);
                if ((viewHolderFindViewHolderForAdapterPosition instanceof InFeedProductVH) && viewHolderFindViewHolderForAdapterPosition != null && !Intrinsics.areEqual(viewHolderFindViewHolderForAdapterPosition, inFeedProductFragment2.s)) {
                    inFeedProductFragment2.s = (InFeedProductVH) viewHolderFindViewHolderForAdapterPosition;
                    inFeedProductFragment2.n = true;
                    inFeedProductFragment2.p = 0;
                }
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition2 = recyclerView.findViewHolderForAdapterPosition(inFeedProductFragment2.y + 1);
                if (viewHolderFindViewHolderForAdapterPosition2 instanceof InFeedProductVH) {
                    inFeedProductVH = (InFeedProductVH) viewHolderFindViewHolderForAdapterPosition2;
                }
                inFeedProductFragment2.f7133t = inFeedProductVH;
                InFeedProductAdapter inFeedProductAdapter = inFeedProductFragment2.l;
                if (inFeedProductAdapter != null) {
                    inFeedProductAdapter.LLLLLLL(inFeedProductFragment2.y, viewHolderFindViewHolderForAdapterPosition);
                }
                InFeedProductAdapter inFeedProductAdapter2 = inFeedProductFragment2.l;
                if (inFeedProductAdapter2 != null) {
                    inFeedProductAdapter2.LLLLLLLLL(viewHolderFindViewHolderForAdapterPosition2);
                }
            }
        }
    }

    public static final void onScrolled$8(ASListenerS30S0100000_42 aSListenerS30S0100000_42, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        ((LifeServiceMultiCommentLynxIndicatorView) aSListenerS30S0100000_42.l0).u = i;
    }

    public static final void onScrolled$10(ASListenerS30S0100000_42 aSListenerS30S0100000_42, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        C20625415gX c20625415gX = (C20625415gX) aSListenerS30S0100000_42.l0;
        if (!c20625415gX.LJFF || i2 % 2 == 0 || c20625415gX.LJ == 2) {
            return;
        }
        c20625415gX.LIZ();
    }

    public static final void onScrolled$11(ASListenerS30S0100000_42 aSListenerS30S0100000_42, RecyclerView recyclerView, int i, int i2) {
        InterfaceC20797816Jx interfaceC20797816Jx;
        super.onScrolled(recyclerView, i, i2);
        if (i2 != 0 && (interfaceC20797816Jx = ((C20796316Ji) aSListenerS30S0100000_42.l0).p) != null) {
            interfaceC20797816Jx.LJIIIZ();
        }
    }

    public static final void onScrolled$12(ASListenerS30S0100000_42 aSListenerS30S0100000_42, RecyclerView recyclerView, int i, int i2) {
        InterfaceC20797816Jx interfaceC20797816Jx;
        super.onScrolled(recyclerView, i, i2);
        if (i2 != 0 && (interfaceC20797816Jx = ((C20796416Jj) aSListenerS30S0100000_42.l0).n) != null) {
            interfaceC20797816Jx.LJIIIZ();
        }
    }

    public static final void onScrolled$4(ASListenerS30S0100000_42 aSListenerS30S0100000_42, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        C20625815gb c20625815gb = (C20625815gb) aSListenerS30S0100000_42.l0;
        if (!c20625815gb.LJFF || i2 % 2 == 0 || c20625815gb.LJ == 2) {
            return;
        }
        c20625815gb.LIZ();
    }

    public static final void onScrolled$7(ASListenerS30S0100000_42 aSListenerS30S0100000_42, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if (i2 > 0 && !((PoiTradeDouListModalViewDialogFragment) aSListenerS30S0100000_42.l0).getScrolledFlag()) {
            ((PoiTradeDouListModalViewDialogFragment) aSListenerS30S0100000_42.l0).setScrolledFlag(true);
        }
    }

    public static final void onScrolled$5(ASListenerS30S0100000_42 aSListenerS30S0100000_42, RecyclerView recyclerView, int i, int i2) {
        RecyclerView.LayoutManager layoutManager;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        View viewFindCenterView$default = ExtensionsKt.findCenterView$default(((PhotoViewerDialog) aSListenerS30S0100000_42.l0).getPager(), ((PhotoViewerDialog) aSListenerS30S0100000_42.l0).orientationHelper, null, 2, null);
        if (viewFindCenterView$default != null && (layoutManager = recyclerView.getLayoutManager()) != null) {
            ((PhotoViewerDialog) aSListenerS30S0100000_42.l0).setCurrentPos(layoutManager.getPosition(viewFindCenterView$default), true);
        }
    }

    public static final void onScrolled$6(ASListenerS30S0100000_42 aSListenerS30S0100000_42, RecyclerView recyclerView, int i, int i2) {
        super.onScrolled(recyclerView, i, i2);
        if (!((C0BNX) aSListenerS30S0100000_42.l0).h && i > 0) {
            C1534150pus.LIZJ.getClass();
            C1534150pus c1534150pusLIZ = C1534170puu.LIZ();
            c1534150pusLIZ.getClass();
            c1534150pusLIZ.LIZ(PoiOperationType.SLIDE_RECOMMEND, "");
            ((C0BNX) aSListenerS30S0100000_42.l0).h = true;
        }
    }

    public static final void onScrolled$2(ASListenerS30S0100000_42 aSListenerS30S0100000_42, RecyclerView recyclerView, int i, int i2) {
        InFeedProductVH inFeedProductVH;
        InFeedProductVH inFeedProductVH2;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        InFeedProductFragment inFeedProductFragment = (InFeedProductFragment) aSListenerS30S0100000_42.l0;
        inFeedProductFragment.q = i2;
        if (inFeedProductFragment.n) {
            boolean z = false;
            inFeedProductFragment.n = false;
            if (i2 < 0) {
                z = true;
            }
            inFeedProductFragment.o = z;
            if (inFeedProductFragment.r != z) {
                inFeedProductFragment.r = z;
                i2 -= inFeedProductFragment.p;
            }
        }
        InFeedProductAdapter inFeedProductAdapter = inFeedProductFragment.l;
        if (inFeedProductAdapter != null) {
            if (inFeedProductFragment.o) {
                RecyclerView.ViewHolder viewHolder = inFeedProductAdapter.y;
                if ((viewHolder instanceof InFeedProductVH) && (inFeedProductVH2 = (InFeedProductVH) viewHolder) != null) {
                    inFeedProductVH2.h2(i2);
                    return;
                }
                return;
            }
            RecyclerView.ViewHolder viewHolder2 = inFeedProductAdapter.z;
            if (!(viewHolder2 instanceof InFeedProductVH) || (inFeedProductVH = (InFeedProductVH) viewHolder2) == null) {
                return;
            }
            inFeedProductVH.h2(i2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onScrolled$3(Y.ASListenerS30S0100000_42 r8, androidx.recyclerview.widget.RecyclerView r9, int r10, int r11) {
        /*
            java.lang.String r0 = "recyclerView"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            super.onScrolled(r9, r10, r11)
            java.lang.Object r0 = r8.l0
            com.bytedance.locallife.pdp.rv.NestedParentRecyclerView r0 = (com.bytedance.locallife.pdp.rv.NestedParentRecyclerView) r0
            r0.getClass()
            androidx.recyclerview.widget.RecyclerView$Adapter r0 = r9.getAdapter()
            if (r0 == 0) goto L22
            androidx.recyclerview.widget.RecyclerView$Adapter r0 = r9.getAdapter()
            r7 = 1
            if (r0 == 0) goto L23
            int r0 = r0.getItemCount()
            if (r0 != 0) goto L23
        L22:
            return
        L23:
            androidx.recyclerview.widget.RecyclerView$LayoutManager r0 = r9.getLayoutManager()
            if (r0 == 0) goto L22
            androidx.recyclerview.widget.RecyclerView$LayoutManager r6 = r9.getLayoutManager()
            if (r6 == 0) goto L22
            boolean r0 = r6 instanceof androidx.recyclerview.widget.LinearLayoutManager
            r5 = -1
            if (r0 == 0) goto L5b
            r0 = r6
            androidx.recyclerview.widget.LinearLayoutManager r0 = (androidx.recyclerview.widget.LinearLayoutManager) r0
            int r2 = r0.findLastVisibleItemPosition()
        L3b:
            if (r2 == r5) goto L22
        L3d:
            int r0 = r6.getItemCount()
            int r0 = r0 - r7
            if (r2 != r0) goto L22
            java.lang.Object r0 = r8.l0
            com.bytedance.locallife.pdp.rv.NestedParentRecyclerView r0 = (com.bytedance.locallife.pdp.rv.NestedParentRecyclerView) r0
            r0.LJJII()
            java.lang.Object r1 = r8.l0
            com.bytedance.locallife.pdp.rv.NestedParentRecyclerView r1 = (com.bytedance.locallife.pdp.rv.NestedParentRecyclerView) r1
            androidx.recyclerview.widget.RecyclerView r0 = r1.f
            if (r0 == 0) goto L22
            X.15gb r0 = r1.j
            if (r0 == 0) goto L22
            r0.LIZ()
            return
        L5b:
            boolean r0 = r6 instanceof androidx.recyclerview.widget.StaggeredGridLayoutManager
            if (r0 == 0) goto L22
            r1 = r6
            androidx.recyclerview.widget.StaggeredGridLayoutManager r1 = (androidx.recyclerview.widget.StaggeredGridLayoutManager) r1
            r0 = 0
            int[] r4 = r1.findLastVisibleItemPositions(r0)
            if (r4 == 0) goto L7b
            int r3 = r4.length
            r2 = 0
            r1 = 0
        L6c:
            if (r1 >= r3) goto L3b
            if (r1 != 0) goto L75
            r2 = r4[r1]
        L72:
            int r1 = r1 + 1
            goto L6c
        L75:
            r0 = r4[r1]
            if (r0 <= r2) goto L72
            r2 = r0
            goto L72
        L7b:
            r2 = 0
            goto L3d
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ASListenerS30S0100000_42.onScrolled$3(Y.ASListenerS30S0100000_42, androidx.recyclerview.widget.RecyclerView, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onScrolled$9(Y.ASListenerS30S0100000_42 r8, androidx.recyclerview.widget.RecyclerView r9, int r10, int r11) {
        /*
            java.lang.String r0 = "recyclerView"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            super.onScrolled(r9, r10, r11)
            java.lang.Object r0 = r8.l0
            com.ss.android.ugc.aweme.trade.goods.rv.NestedParentRecyclerView r0 = (com.ss.android.ugc.aweme.trade.goods.rv.NestedParentRecyclerView) r0
            r0.getClass()
            androidx.recyclerview.widget.RecyclerView$Adapter r0 = r9.getAdapter()
            r7 = 1
            if (r0 == 0) goto L22
            androidx.recyclerview.widget.RecyclerView$Adapter r0 = r9.getAdapter()
            if (r0 == 0) goto L23
            int r0 = r0.getItemCount()
            if (r0 != 0) goto L23
        L22:
            return
        L23:
            androidx.recyclerview.widget.RecyclerView$LayoutManager r0 = r9.getLayoutManager()
            if (r0 == 0) goto L22
            androidx.recyclerview.widget.RecyclerView$LayoutManager r6 = r9.getLayoutManager()
            if (r6 == 0) goto L22
            boolean r0 = r6 instanceof androidx.recyclerview.widget.LinearLayoutManager
            r5 = -1
            if (r0 == 0) goto L5b
            r0 = r6
            androidx.recyclerview.widget.LinearLayoutManager r0 = (androidx.recyclerview.widget.LinearLayoutManager) r0
            int r2 = r0.findLastVisibleItemPosition()
        L3b:
            if (r2 == r5) goto L22
        L3d:
            int r0 = r6.getItemCount()
            int r0 = r0 - r7
            if (r2 != r0) goto L22
            java.lang.Object r0 = r8.l0
            com.ss.android.ugc.aweme.trade.goods.rv.NestedParentRecyclerView r0 = (com.ss.android.ugc.aweme.trade.goods.rv.NestedParentRecyclerView) r0
            r0.LJJIFFI()
            java.lang.Object r1 = r8.l0
            com.ss.android.ugc.aweme.trade.goods.rv.NestedParentRecyclerView r1 = (com.ss.android.ugc.aweme.trade.goods.rv.NestedParentRecyclerView) r1
            androidx.recyclerview.widget.RecyclerView r0 = r1.e
            if (r0 == 0) goto L22
            X.15gX r0 = r1.i
            if (r0 == 0) goto L22
            r0.LIZ()
            return
        L5b:
            boolean r0 = r6 instanceof androidx.recyclerview.widget.StaggeredGridLayoutManager
            if (r0 == 0) goto L22
            r1 = r6
            androidx.recyclerview.widget.StaggeredGridLayoutManager r1 = (androidx.recyclerview.widget.StaggeredGridLayoutManager) r1
            r0 = 0
            int[] r4 = r1.findLastVisibleItemPositions(r0)
            if (r4 == 0) goto L7b
            int r3 = r4.length
            r2 = 0
            r1 = 0
        L6c:
            if (r1 >= r3) goto L3b
            if (r1 != 0) goto L75
            r2 = r4[r1]
        L72:
            int r1 = r1 + 1
            goto L6c
        L75:
            r0 = r4[r1]
            if (r0 <= r2) goto L72
            r2 = r0
            goto L72
        L7b:
            r2 = 0
            goto L3d
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ASListenerS30S0100000_42.onScrolled$9(Y.ASListenerS30S0100000_42, androidx.recyclerview.widget.RecyclerView, int, int):void");
    }

    public static final void onScrolled$1(ASListenerS30S0100000_42 aSListenerS30S0100000_42, RecyclerView recyclerView, int i, int i2) {
        C15ZU c15zu;
        DeepFeedProductVH deepFeedProductVH;
        DeepFeedProductVH deepFeedProductVH2;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        DeepFeedProductFragment deepFeedProductFragment = (DeepFeedProductFragment) aSListenerS30S0100000_42.l0;
        deepFeedProductFragment.n = i2;
        if (deepFeedProductFragment.k) {
            boolean z = false;
            deepFeedProductFragment.k = false;
            if (i2 < 0) {
                z = true;
            }
            deepFeedProductFragment.l = z;
            if (deepFeedProductFragment.o != z) {
                deepFeedProductFragment.o = z;
                i2 -= deepFeedProductFragment.f7102m;
            }
        }
        C20618115fM c20618115fM = deepFeedProductFragment.h;
        if (c20618115fM != null) {
            if (deepFeedProductFragment.l) {
                RecyclerView.ViewHolder viewHolder = c20618115fM.z;
                if ((viewHolder instanceof DeepFeedProductVH) && (deepFeedProductVH2 = (DeepFeedProductVH) viewHolder) != null) {
                    deepFeedProductVH2.h2(i2);
                }
            } else {
                RecyclerView.ViewHolder viewHolder2 = c20618115fM.A;
                if ((viewHolder2 instanceof DeepFeedProductVH) && (deepFeedProductVH = (DeepFeedProductVH) viewHolder2) != null) {
                    deepFeedProductVH.h2(i2);
                }
            }
        }
        View viewFindSnapView = ((DeepFeedProductFragment) aSListenerS30S0100000_42.l0).g.findSnapView(recyclerView.getLayoutManager());
        if ((viewFindSnapView instanceof C15ZU) && (c15zu = (C15ZU) viewFindSnapView) != null) {
            c15zu.getHeaderView().getShopContainer().setAlpha(1.0f - RangesKt___RangesKt.coerceIn(Math.abs(viewFindSnapView.getTop()) / C357840Dtj.LIZIZ(20), 0.0f, 1.0f));
        }
    }
}
