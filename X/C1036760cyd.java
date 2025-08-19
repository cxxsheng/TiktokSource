package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.horizon.view.HandyViewPager;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.CommentListScene;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.commentfeed.uimodule.fragment.viewholder.CommentFeedImageVHPlayerPresenter;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.horizon.api.HorizonImageLoadListener;
import com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView;
import com.ss.android.ugc.aweme.horizon.model.HorizonImageLoadParams;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0cyd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1036760cyd implements HorizonImageLoadListener {
    public final /* synthetic */ CommentFeedImageVHPlayerPresenter a;

    @Override // com.ss.android.ugc.aweme.horizon.api.HorizonImageLoadListener
    public final void onStarted(int i) {
    }

    public C1036760cyd(CommentFeedImageVHPlayerPresenter commentFeedImageVHPlayerPresenter) {
        this.a = commentFeedImageVHPlayerPresenter;
    }

    @Override // com.ss.android.ugc.aweme.horizon.api.HorizonImageLoadListener
    public final void onBlurHashCompleted(C1664360tIt params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.ss.android.ugc.aweme.horizon.api.HorizonImageLoadListener
    public final void onFailed(HorizonImageLoadParams params) {
        String cid;
        Intrinsics.checkNotNullParameter(params, "params");
        Comment comment = this.a.g;
        if (comment != null) {
            cid = comment.getCid();
        } else {
            cid = null;
        }
        C1040620d4r.LIZJ(cid, "fail", null, params.getErrorMsg(), true, null, 36);
    }

    @Override // com.ss.android.ugc.aweme.horizon.api.HorizonImageLoadListener
    public final void onCompleted(HorizonImageLoadParams params) {
        String cid;
        String str;
        C1036530cyG c1036530cyGV;
        C1036780cyf c1036780cyf;
        VideoCommentPageParam videoCommentPageParam;
        C1036780cyf c1036780cyf2;
        HandyViewPager handyViewPager;
        Intrinsics.checkNotNullParameter(params, "params");
        ICommonHorizonView iCommonHorizonViewO0 = this.a.o0();
        if (iCommonHorizonViewO0 != null && (handyViewPager = iCommonHorizonViewO0.getHandyViewPager()) != null) {
            final CommentFeedImageVHPlayerPresenter commentFeedImageVHPlayerPresenter = this.a;
            TimonTransmit.android_view_View_post(handyViewPager, new Runnable() { // from class: X.0cxo
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    MutableLiveData<Boolean> mutableLiveData;
                    C1036530cyG c1036530cyGV2 = commentFeedImageVHPlayerPresenter.V();
                    if (c1036530cyGV2 != null && (mutableLiveData = c1036530cyGV2.s) != null) {
                        mutableLiveData.setValue(Boolean.TRUE);
                    }
                }
            });
        }
        Comment comment = this.a.g;
        CommentListScene commentListScene = null;
        if (comment != null) {
            cid = comment.getCid();
        } else {
            cid = null;
        }
        C1040620d4r.LIZJ(cid, "success", null, null, true, Integer.valueOf(params.LJIIIZ), 12);
        C1036530cyG c1036530cyGV2 = this.a.V();
        if (c1036530cyGV2 != null && (c1036780cyf2 = c1036530cyGV2.h) != null) {
            c1036780cyf2.LIZLLL = System.currentTimeMillis();
        }
        C1035830cx8 c1035830cx8 = this.a.d;
        if (c1035830cx8 != null) {
            str = c1035830cx8.LIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "INFLOW") && (c1036530cyGV = this.a.V()) != null && (c1036780cyf = c1036530cyGV.h) != null) {
            boolean zLJJIJIL = C1044620dBJ.LJJIJIL(this.a.g);
            C1035830cx8 c1035830cx82 = this.a.d;
            if (c1035830cx82 != null && (videoCommentPageParam = c1035830cx82.LJIIIIZZ) != null) {
                commentListScene = videoCommentPageParam.getCommentListScene();
            }
            if (c1036780cyf.LJ) {
                c1036780cyf.LJ = false;
                long j = c1036780cyf.LIZIZ;
                long j2 = c1036780cyf.LIZ;
                long j3 = c1036780cyf.LIZJ;
                long j4 = c1036780cyf.LIZLLL;
                C1036770cye c1036770cye = new C1036770cye(j - j2, j3 - j2, j4 - j3, j4 - j2, zLJJIJIL, commentListScene);
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, c1036770cye.LIZ);
                eventMapBuilderNewBuilder.appendParam("page_load", c1036770cye.LIZIZ);
                eventMapBuilderNewBuilder.appendParam("finish_show", c1036770cye.LIZJ);
                eventMapBuilderNewBuilder.appendParam("first_render_cost", c1036770cye.LIZLLL);
                eventMapBuilderNewBuilder.appendParam("first_rendr", c1036770cye.LJ);
                eventMapBuilderNewBuilder.appendParam("is_pic_live", Boolean.valueOf(c1036770cye.LJFF));
                eventMapBuilderNewBuilder.appendParam("comment_bravo_scene", c1036770cye.LJI);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("comment_feed_page_report", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsKt", "com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsKt", "mobPageReportCommentFeed", "(Lcom/ss/android/ugc/aweme/commentfeed/CommentFeedPageReportParam;)V", "0");
            }
        }
    }
}
