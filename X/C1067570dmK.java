package X;

import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.CommentListScene;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.root.hotspot.HotFlowDetail;
import com.ss.android.ugc.aweme.comment.root.hotspot.HotSpotCardGroupData;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.hotspot.hotsearch.comment.data.HotSearchCommentDataSource;
import com.ss.android.ugc.aweme.hotspot.hotsearch.comment.holders.ContentComponent;
import com.ss.android.ugc.aweme.hotspot.hotsearch.comment.holders.UserInfoComponent;
import com.ss.android.ugc.aweme.hotspot.hotsearch.comment.intent.HotSearchCommentParam;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dmK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1067570dmK extends RecyclerView.ViewHolder {
    public C1053320dPL a;
    public ContentComponent b;
    public C2164408Tf c;
    public C1042290d7Y d;
    public UserInfoComponent e;
    public TextView f;
    public TextView g;
    public TextView h;
    public final Map<String, Object> i;
    public final HashMap<String, String> j;
    public C859310Xgc k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1067570dmK(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.i = new LinkedHashMap();
        this.j = new HashMap<>();
    }

    public final void h2(Comment comment) {
        String sentenceId;
        String sentence;
        String title;
        String string;
        String strIsGray;
        String string2;
        String sentence2;
        HashMap<String, String> logData;
        HotSearchCommentDataSource dataSource;
        FragmentActivity fragmentActivityTryAsFragmentActivity = ObjectExtKt.tryAsFragmentActivity(UGFileUtilsKt.getContext());
        if (fragmentActivityTryAsFragmentActivity == null) {
            return;
        }
        VideoCommentPageParam videoCommentPageParam = new VideoCommentPageParam(comment.getGroupIdStr(), "hotspot_discussion", 0, CommentListScene.HOT_SPOT);
        videoCommentPageParam.setLongPanelStrategy("hotspot");
        videoCommentPageParam.setLongPressSupportShareIm(false);
        C1440650nU4 c1440650nU4 = new C1440650nU4("aweme://hotspot/comment");
        C859310Xgc c859310Xgc = this.k;
        String sentenceId2 = null;
        if (c859310Xgc == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c859310Xgc = null;
        }
        HotSearchCommentParam hotSearchCommentParam = c859310Xgc.h;
        if (hotSearchCommentParam != null) {
            sentenceId = hotSearchCommentParam.getSentenceId();
        } else {
            sentenceId = null;
        }
        c1440650nU4.LIZLLL("sentence_id", sentenceId);
        C859310Xgc c859310Xgc2 = this.k;
        if (c859310Xgc2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c859310Xgc2 = null;
        }
        HotSearchCommentParam hotSearchCommentParam2 = c859310Xgc2.h;
        if (hotSearchCommentParam2 != null) {
            sentence = hotSearchCommentParam2.getSentence();
        } else {
            sentence = null;
        }
        c1440650nU4.LIZLLL("sentence", sentence);
        C859310Xgc c859310Xgc3 = this.k;
        if (c859310Xgc3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c859310Xgc3 = null;
        }
        HotSearchCommentParam hotSearchCommentParam3 = c859310Xgc3.h;
        if (hotSearchCommentParam3 != null) {
            title = hotSearchCommentParam3.getTitle();
        } else {
            title = null;
        }
        c1440650nU4.LIZLLL(MiPushMessage.KEY_TITLE, title);
        C859310Xgc c859310Xgc4 = this.k;
        if (c859310Xgc4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c859310Xgc4 = null;
        }
        HotSearchCommentParam hotSearchCommentParam4 = c859310Xgc4.h;
        if (hotSearchCommentParam4 != null && (dataSource = hotSearchCommentParam4.getDataSource()) != null) {
            string = dataSource.toString();
        } else {
            string = null;
        }
        c1440650nU4.LIZLLL("data_source", string);
        C859310Xgc c859310Xgc5 = this.k;
        if (c859310Xgc5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c859310Xgc5 = null;
        }
        HotSearchCommentParam hotSearchCommentParam5 = c859310Xgc5.h;
        if (hotSearchCommentParam5 != null) {
            strIsGray = hotSearchCommentParam5.isGray();
        } else {
            strIsGray = null;
        }
        c1440650nU4.LIZLLL("is_gray", strIsGray);
        C859310Xgc c859310Xgc6 = this.k;
        if (c859310Xgc6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c859310Xgc6 = null;
        }
        HotSearchCommentParam hotSearchCommentParam6 = c859310Xgc6.h;
        if (hotSearchCommentParam6 != null && (logData = hotSearchCommentParam6.getLogData()) != null) {
            string2 = logData.toString();
        } else {
            string2 = null;
        }
        c1440650nU4.LIZLLL("log_extra", string2);
        c1440650nU4.LIZLLL("insert_cid", comment.getCid());
        String strLJ = c1440650nU4.LJ();
        Intrinsics.checkNotNullExpressionValue(strLJ, "toString(...)");
        videoCommentPageParam.setShareImSchema(strLJ);
        HotFlowDetail hotFlowDetail = new HotFlowDetail();
        C859310Xgc c859310Xgc7 = this.k;
        if (c859310Xgc7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c859310Xgc7 = null;
        }
        HotSearchCommentParam hotSearchCommentParam7 = c859310Xgc7.h;
        if (hotSearchCommentParam7 != null) {
            sentence2 = hotSearchCommentParam7.getSentence();
        } else {
            sentence2 = null;
        }
        hotFlowDetail.setSentence(sentence2);
        C859310Xgc c859310Xgc8 = this.k;
        if (c859310Xgc8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c859310Xgc8 = null;
        }
        HotSearchCommentParam hotSearchCommentParam8 = c859310Xgc8.h;
        if (hotSearchCommentParam8 != null) {
            sentenceId2 = hotSearchCommentParam8.getSentenceId();
        }
        hotFlowDetail.setSentenceId(sentenceId2);
        String awemeId = comment.getAwemeId();
        if (awemeId == null) {
            awemeId = "";
        }
        HotSpotCardGroupData hotSpotCardGroupData = new HotSpotCardGroupData(comment, hotFlowDetail, awemeId);
        if (hotSpotCardGroupData.getGroupId().length() == 0) {
            return;
        }
        CommentRoot<?> commentRoot = new CommentRoot<>(hotSpotCardGroupData.getGroupId(), String.valueOf(comment.getServiceId()));
        commentRoot.setGroupData(hotSpotCardGroupData);
        commentRoot.setGroupDataAccessor(hotSpotCardGroupData.createGroupDataAccessor());
        CommentService.LIZ.getClass();
        CommentServiceImpl.LLLL().LLFFF(fragmentActivityTryAsFragmentActivity, null, comment, commentRoot, videoCommentPageParam, 0);
    }

    public final void i2(String str, HashMap<String, String> map) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        C859310Xgc c859310Xgc = this.k;
        if (c859310Xgc == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c859310Xgc = null;
        }
        eventMapBuilderNewBuilder.appendParam(c859310Xgc.g);
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) this.j);
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) map);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hotspot.hotsearch.comment.holders.HotSpotSearchCommentReplyListAdapter", "com.ss.android.ugc.aweme.hotspot.hotsearch.comment.holders.HotSpotSearchCommentReplyListAdapter$HotSearchCommentReplyViewHolder", "sendMobEvent", "(Ljava/lang/String;Ljava/util/HashMap;)V", "0");
    }
}
