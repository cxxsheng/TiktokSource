package X;

import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegmentImageSticker;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.draft.StandardizedStickerType;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.ugc.aweme.creative.CommentModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tcn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C755020Tcn {
    public final String LIZ;
    public final StickerItemModel LIZIZ;
    public final InteractStickerStruct LIZJ;
    public final CommentVideoModel LIZLLL;

    public final NLETrack LIZ() {
        CommentModel commentModel;
        List<String> arrayList;
        int height;
        List<String> arrayList2;
        UrlModel animateUrl;
        NLETrack nLETrackLJII = C754900Tcb.LJII(this.LIZIZ);
        NLETrackSlot nLETrackSlotLJFF = C754900Tcb.LJFF(this.LIZIZ);
        NLESegmentImageSticker nLESegmentImageSticker = new NLESegmentImageSticker();
        NLEResourceNode nLEResourceNode = new NLEResourceNode();
        nLEResourceNode.LJIJ(NLEResType.IMAGE_STICKER);
        String str = this.LIZ;
        String path = this.LIZIZ.path;
        Intrinsics.checkNotNullExpressionValue(path, "path");
        nLEResourceNode.LJIILJJIL(C0TXE.LIZLLL(str, path));
        nLESegmentImageSticker.LJIIJJI(nLEResourceNode);
        Gson gsonLIZIZ = C765970TuS.LIZIZ();
        StickerItemModel stickerItemModel = this.LIZIZ;
        int i = stickerItemModel.type;
        InteractStickerStruct interactStruct = this.LIZJ;
        String stickerId = stickerItemModel.stickerId;
        Intrinsics.checkNotNullExpressionValue(stickerId, "stickerId");
        CommentVideoModel commentVideoModel = this.LIZLLL;
        Intrinsics.checkNotNullParameter(interactStruct, "interactStruct");
        StandardizedStickerType standardizedStickerTypeLJ = C754900Tcb.LJ(i);
        if (commentVideoModel == null) {
            commentModel = null;
        } else {
            commentModel = new CommentModel(null, null, new ArrayList(), null, null, null, null, "", 0, null, new ArrayList(), 0, 0, -1.0f, -1.0f, 0.0f, 1.0f, 0, 0, 0, 0, 0, null, null, null, null, null);
            commentModel.setAwemeId(commentVideoModel.getAwemeId());
            commentModel.setChannelId(commentVideoModel.getChannelId());
            commentModel.setCommentId(commentVideoModel.getCommentId());
            commentModel.setCommentMsg(commentVideoModel.getCommentMsg());
            Emoji emoji = commentVideoModel.getEmoji();
            if (emoji == null || (animateUrl = emoji.getAnimateUrl()) == null || (arrayList = animateUrl.getUrlList()) == null) {
                arrayList = new ArrayList<>();
            }
            commentModel.setEmoji(arrayList);
            Emoji emoji2 = commentVideoModel.getEmoji();
            int width = 0;
            if (emoji2 != null) {
                height = emoji2.getHeight();
            } else {
                height = 0;
            }
            commentModel.setEmojiHeight(height);
            Emoji emoji3 = commentVideoModel.getEmoji();
            if (emoji3 != null) {
                width = emoji3.getWidth();
            }
            commentModel.setEmojiWidth(width);
            commentModel.setEnterMethod(commentVideoModel.getEnterMethod());
            commentModel.setReplyId(commentVideoModel.getReplyId());
            String replyToReplyId = commentVideoModel.getReplyToReplyId();
            if (replyToReplyId == null) {
                replyToReplyId = "";
            }
            commentModel.setReplyToReplyId(replyToReplyId);
            commentModel.setUserId(commentVideoModel.getUserId());
            commentModel.setUserName(commentVideoModel.getUserName());
            UrlModel userAvatar = commentVideoModel.getUserAvatar();
            if (userAvatar == null || (arrayList2 = userAvatar.getUrlList()) == null) {
                arrayList2 = new ArrayList<>();
            }
            commentModel.setUserAvatar(arrayList2);
            commentModel.setRelationTag(commentVideoModel.getCommentRelationTag());
            commentModel.setAuthor(commentVideoModel.getCommentSelf());
            commentModel.setDeleted(commentVideoModel.getRetainCommentSticker());
            commentModel.setFollowStatus(commentVideoModel.getFollowStatus());
            commentModel.setFollowerStatus(commentVideoModel.getFollowerStatus());
            commentModel.setType(Integer.valueOf(commentVideoModel.getType()));
            commentModel.setTitle(commentVideoModel.getTitle());
            commentModel.setCoverImage(commentVideoModel.getCoverImage());
            commentModel.setAwemeType(commentVideoModel.getAwemeType());
            commentModel.setPublishInCommentPanel(Boolean.FALSE);
        }
        String json = GsonProtectorUtils.toJson(gsonLIZIZ, new C755070Tcs(standardizedStickerTypeLJ, interactStruct, stickerId, commentModel));
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        C754990Tck.LJ(nLESegmentImageSticker, json);
        nLETrackSlotLJFF.LJLIIL(nLESegmentImageSticker);
        nLETrackLJII.LJJJJ(nLETrackSlotLJFF);
        return nLETrackLJII;
    }

    public C755020Tcn(String draftDir, StickerItemModel item, InteractStickerStruct struct, CommentVideoModel commentVideoModel) {
        Intrinsics.checkNotNullParameter(draftDir, "draftDir");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(struct, "struct");
        this.LIZ = draftDir;
        this.LIZIZ = item;
        this.LIZJ = struct;
        this.LIZLLL = commentVideoModel;
    }
}
