package X;

import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.feed.model.RelationLabelUser;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.CommonCommentStruct;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dvD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1073080dvD {
    public static final Comment LIZ(CommonCommentStruct commonCommentStruct) {
        List<Comment> mutableList;
        Intrinsics.checkNotNullParameter(commonCommentStruct, "<this>");
        Comment comment = new Comment();
        comment.setCid(commonCommentStruct.cid);
        comment.setCreateTime(commonCommentStruct.createTime);
        List<CommonCommentStruct> list = commonCommentStruct.replyComment;
        User user = null;
        if (list != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (CommonCommentStruct commonCommentStruct2 : list) {
                Intrinsics.checkNotNull(commonCommentStruct2);
                arrayList.add(LIZ(commonCommentStruct2));
            }
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        } else {
            mutableList = null;
        }
        comment.setReplyComments(mutableList);
        comment.setDiggCount(commonCommentStruct.diggCount);
        comment.setContentType(Integer.valueOf(commonCommentStruct.contentType));
        comment.setForwardId(commonCommentStruct.forwardId);
        comment.setAuthorDigged(commonCommentStruct.isAuthorDigged);
        comment.setLabelText(commonCommentStruct.text);
        comment.setCanShare(commonCommentStruct.canShare);
        RelationLabelUser relationLabelUser = commonCommentStruct.user;
        if (relationLabelUser != null) {
            user = new User();
            user.setUid(String.valueOf(relationLabelUser.getUid()));
            user.setAvatarLarger(relationLabelUser.getAvatarLarger());
            user.setAvatarThumb(relationLabelUser.getAvatarThumb());
            user.setFollowStatus(relationLabelUser.getFollowStatus());
            user.setNickname(relationLabelUser.getNickName());
            user.setRemarkName(relationLabelUser.getRemarkName());
            user.setSecUid(relationLabelUser.getSecUid());
        }
        comment.setUser(user);
        comment.setReplyCommentTotal(commonCommentStruct.replyCommentTotal);
        comment.setReplyId(commonCommentStruct.replyId);
        comment.setReplyToReplyId(commonCommentStruct.replyToReplyId);
        comment.setReplyToUserId(commonCommentStruct.replyToUserId);
        comment.setReplyToUserName(commonCommentStruct.replyToUserName);
        comment.setStatus(commonCommentStruct.status);
        comment.setText(commonCommentStruct.text);
        comment.setTextExtra(commonCommentStruct.textExtra);
        comment.setUserBuried(commonCommentStruct.userBuried);
        comment.setUserDigged(commonCommentStruct.userDigged);
        return comment;
    }
}
