package Y;

import X.C0XMU;
import X.C1067020dlR;
import X.C1306220jzF;
import X.C1AHP;
import X.C849310XDi;
import X.C858860Xft;
import android.widget.ImageView;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.business.imagechoose.ImageChooseDialog;
import com.bytedance.ies.ezlist.adapter.EzListAdapter;
import com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.list.LessonListViewInitPresenter;
import com.bytedance.ies.ugc.aweme.classroom.ui.adapter.ClassroomListAdapter;
import com.bytedance.ies.ugc.aweme.classroom.ui.view.ItemChangeHelper;
import com.bytedance.ies.ugc.aweme.classroom.utils.ItemImpressionHelper;
import com.bytedance.ies.ugc.aweme.learning.presenter.LearningContainerPresenter;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dislike.demension.FeedDislikePanelView;
import com.ss.android.ugc.aweme.hotspot.hotsearch.comment.tabs.HotSearchCommentListFragment;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.floatbutton.BasicFloatButtonUI;
import com.ss.android.ugc.aweme.teen.albumfeed.ui.view.AlbumPortraitPanel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public class ASListenerS11S0100000_20 extends RecyclerView.OnScrollListener {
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
            case 5:
            case 6:
            default:
                super.onScrollStateChanged(recyclerView, i);
                break;
            case 7:
                onScrollStateChanged$3(this, recyclerView, i);
                break;
            case 8:
                onScrollStateChanged$4(this, recyclerView, i);
                break;
            case 9:
                onScrollStateChanged$5(this, recyclerView, i);
                break;
            case 10:
                onScrollStateChanged$6(this, recyclerView, i);
                break;
            case 11:
                onScrollStateChanged$7(this, recyclerView, i);
                break;
            case 12:
                onScrollStateChanged$8(this, recyclerView, i);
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
            case 2:
            case 7:
            case 8:
            case 11:
            default:
                super.onScrolled(recyclerView, i, i2);
                break;
            case 3:
                onScrolled$1(this, recyclerView, i, i2);
                break;
            case 4:
                onScrolled$2(this, recyclerView, i, i2);
                break;
            case 5:
                onScrolled$3(this, recyclerView, i, i2);
                break;
            case 6:
                onScrolled$4(this, recyclerView, i, i2);
                break;
            case 9:
                onScrolled$5(this, recyclerView, i, i2);
                break;
            case 10:
                onScrolled$6(this, recyclerView, i, i2);
                break;
            case 12:
                onScrolled$7(this, recyclerView, i, i2);
                break;
        }
    }

    public ASListenerS11S0100000_20(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onScrollStateChanged$8(ASListenerS11S0100000_20 aSListenerS11S0100000_20, RecyclerView recyclerView, int i) {
        ((C0XMU) aSListenerS11S0100000_20.l0).LLLLJI(recyclerView, i);
    }

    public static final void onScrollStateChanged$5(ASListenerS11S0100000_20 aSListenerS11S0100000_20, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        ((C849310XDi) aSListenerS11S0100000_20.l0).a0();
    }

    public static final void onScrollStateChanged$0(ASListenerS11S0100000_20 aSListenerS11S0100000_20, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 1) {
            recyclerView.removeOnScrollListener(aSListenerS11S0100000_20);
            LessonListViewInitPresenter lessonListViewInitPresenter = (LessonListViewInitPresenter) aSListenerS11S0100000_20.l0;
            lessonListViewInitPresenter.B = false;
            lessonListViewInitPresenter.B0(null);
        }
    }

    public static final void onScrollStateChanged$2(ASListenerS11S0100000_20 aSListenerS11S0100000_20, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 0) {
            ((ItemChangeHelper) aSListenerS11S0100000_20.l0).LIZ.invoke();
        }
    }

    public static final void onScrollStateChanged$3(ASListenerS11S0100000_20 aSListenerS11S0100000_20, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i != 0) {
            ((HotSearchCommentListFragment) aSListenerS11S0100000_20.l0).k = true;
        } else {
            ((HotSearchCommentListFragment) aSListenerS11S0100000_20.l0).uV();
        }
    }

    public static final void onScrollStateChanged$4(ASListenerS11S0100000_20 aSListenerS11S0100000_20, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i != 0) {
            if (i == 1) {
                ((BasicFloatButtonUI) aSListenerS11S0100000_20.l0).hideGoToChatButtonWithAnima();
                return;
            }
            return;
        }
        ((BasicFloatButtonUI) aSListenerS11S0100000_20.l0).postGoToChatPageShow();
    }

    public static final void onScrollStateChanged$1(ASListenerS11S0100000_20 aSListenerS11S0100000_20, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0) {
            recyclerView.removeOnScrollListener(aSListenerS11S0100000_20);
            ClassroomListAdapter classroomListAdapter = (ClassroomListAdapter) aSListenerS11S0100000_20.l0;
            classroomListAdapter.o.add(Integer.valueOf(classroomListAdapter.LLLLJI().getData().size()));
            EzListAdapter.LLLLL((ClassroomListAdapter) aSListenerS11S0100000_20.l0);
        }
    }

    public static final void onScrollStateChanged$6(ASListenerS11S0100000_20 aSListenerS11S0100000_20, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 1) {
            ((C858860Xft) aSListenerS11S0100000_20.l0).LIZJ = true;
        } else if (i == 2) {
            ((C858860Xft) aSListenerS11S0100000_20.l0).LIZJ = false;
        } else {
            if (i != 0) {
                return;
            }
            ((C858860Xft) aSListenerS11S0100000_20.l0).LIZ();
        }
    }

    public static final void onScrollStateChanged$7(ASListenerS11S0100000_20 aSListenerS11S0100000_20, RecyclerView recyclerView, int i) {
        boolean zBooleanValue;
        MutableLiveData<Boolean> mutableLiveData;
        Boolean value;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        C1306220jzF albumFeedViewModel = ((AlbumPortraitPanel) aSListenerS11S0100000_20.l0).getAlbumFeedViewModel();
        if (albumFeedViewModel != null && (mutableLiveData = albumFeedViewModel.g) != null && (value = mutableLiveData.getValue()) != null) {
            zBooleanValue = value.booleanValue();
        } else {
            zBooleanValue = false;
        }
        final BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(((AlbumPortraitPanel) aSListenerS11S0100000_20.l0).findViewById(R.id.ehu));
        Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "from(...)");
        if (zBooleanValue) {
            TimonTransmit.android_view_View_post(((AlbumPortraitPanel) aSListenerS11S0100000_20.l0).findViewById(R.id.ahc), new Runnable() { // from class: X.0WPT
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    bottomSheetBehaviorFrom.setHideable(false);
                }
            });
        } else {
            TimonTransmit.android_view_View_post(((AlbumPortraitPanel) aSListenerS11S0100000_20.l0).findViewById(R.id.ahc), new Runnable() { // from class: X.0WPU
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    bottomSheetBehaviorFrom.setHideable(true);
                }
            });
        }
    }

    public static final void onScrolled$7(ASListenerS11S0100000_20 aSListenerS11S0100000_20, RecyclerView recyclerView, int i, int i2) {
        ((C0XMU) aSListenerS11S0100000_20.l0).getClass();
    }

    public static final void onScrolled$2(ASListenerS11S0100000_20 aSListenerS11S0100000_20, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        ((ItemImpressionHelper) aSListenerS11S0100000_20.l0).LJ(false);
    }

    public static final void onScrolled$5(ASListenerS11S0100000_20 aSListenerS11S0100000_20, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i2 != 0) {
            ((C849310XDi) aSListenerS11S0100000_20.l0).a0();
        }
    }

    public static final void onScrolled$1(ASListenerS11S0100000_20 aSListenerS11S0100000_20, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        ((ItemChangeHelper) aSListenerS11S0100000_20.l0).LIZ.invoke();
    }

    public static final void onScrolled$6(ASListenerS11S0100000_20 aSListenerS11S0100000_20, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        C858860Xft c858860Xft = (C858860Xft) aSListenerS11S0100000_20.l0;
        if (c858860Xft.LIZJ) {
            c858860Xft.LIZ();
        }
    }

    public static final void onScrolled$0(ASListenerS11S0100000_20 aSListenerS11S0100000_20, RecyclerView recyclerView, int i, int i2) {
        int iFindLastVisibleItemPosition;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
        if (linearLayoutManager != null) {
            iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        } else {
            iFindLastVisibleItemPosition = 0;
        }
        if (!((ImageChooseDialog) aSListenerS11S0100000_20.l0).mMediaModels.isEmpty()) {
            int size = iFindLastVisibleItemPosition - ((ImageChooseDialog) aSListenerS11S0100000_20.l0).mMediaModels.size();
            ImageChooseDialog imageChooseDialog = (ImageChooseDialog) aSListenerS11S0100000_20.l0;
            if (size + r0 > imageChooseDialog.mPageSize * 0.5d && !imageChooseDialog.mNoMore && !((ImageChooseDialog) aSListenerS11S0100000_20.l0).mIsLoading) {
                ImageChooseDialog imageChooseDialog2 = (ImageChooseDialog) aSListenerS11S0100000_20.l0;
                int i3 = imageChooseDialog2.mPageCount + 1;
                imageChooseDialog2.mPageCount = i3;
                imageChooseDialog2.loadMore(i3);
            }
        }
    }

    public static final void onScrolled$3(ASListenerS11S0100000_20 aSListenerS11S0100000_20, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        LearningContainerPresenter learningContainerPresenter = (LearningContainerPresenter) aSListenerS11S0100000_20.l0;
        int i3 = learningContainerPresenter.h + i2;
        learningContainerPresenter.h = i3;
        ((C1AHP) learningContainerPresenter.e.getValue()).l.setValue(Boolean.TRUE);
        if (Math.abs(i3) > ScreenUtils.getScreenHeight() / 4 && !learningContainerPresenter.f) {
            learningContainerPresenter.f = true;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_learn");
            C1067020dlR.LIZ(eventMapBuilderNewBuilder);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("learn_slide", eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.learning.utils.mob.LearningMob", "com.bytedance.ies.ugc.aweme.learning.utils.mob.LearningMob", "mobLearnSlide", "()V", "0");
        }
    }

    public static final void onScrolled$4(ASListenerS11S0100000_20 aSListenerS11S0100000_20, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if (i2 > 0) {
            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((FeedDislikePanelView) aSListenerS11S0100000_20.l0, R.id.f88)).setVisibility(0);
            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((FeedDislikePanelView) aSListenerS11S0100000_20.l0, R.id.f87)).setVisibility(8);
        } else {
            if (i2 >= 0) {
                return;
            }
            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((FeedDislikePanelView) aSListenerS11S0100000_20.l0, R.id.f87)).setVisibility(0);
            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((FeedDislikePanelView) aSListenerS11S0100000_20.l0, R.id.f88)).setVisibility(8);
        }
    }
}
