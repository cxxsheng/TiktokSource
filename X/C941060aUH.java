package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;

/* renamed from: X.0aUH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C941060aUH {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Aweme aweme, String str) {
        String aid;
        String uid;
        String id;
        String title;
        String titleTag;
        AnchorInfo anchorInfo;
        AnchorInfo anchorInfo2;
        AnchorInfo anchorInfo3;
        AnchorInfo anchorInfo4;
        User author;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("bar_type", "ysz_structure_anchor");
        String id2 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            uid = author.getUid();
        } else {
            uid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", uid);
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        if (aweme != null && (anchorInfo4 = aweme.getAnchorInfo()) != null) {
            id = anchorInfo4.getId();
        } else {
            id = null;
        }
        eventMapBuilderNewBuilder.appendParam("anchor_id", id);
        eventMapBuilderNewBuilder.appendParam("anchor_type", "entertainment");
        if (aweme != null && (anchorInfo3 = aweme.getAnchorInfo()) != null) {
            title = anchorInfo3.getTitle();
        } else {
            title = null;
        }
        eventMapBuilderNewBuilder.appendParam("anchor_title", title);
        if (aweme != null && (anchorInfo2 = aweme.getAnchorInfo()) != null) {
            titleTag = anchorInfo2.getTitleTag();
        } else {
            titleTag = null;
        }
        eventMapBuilderNewBuilder.appendParam("anchor_title_tag", titleTag);
        if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null) {
            id2 = anchorInfo.getId();
        }
        eventMapBuilderNewBuilder.appendParam("ysz_cid", id2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("comment_board_topbar_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.PlayletCommentStatistics", "com.ss.android.ugc.aweme.comment.statistics.PlayletCommentStatistics", "mobPlayletCommentBoardTopBarShow", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
