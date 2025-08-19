package X;

import android.graphics.PointF;
import android.graphics.RectF;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.reply.helper.NativeSticker;
import com.ss.ugc.aweme.ReplyToAwemeStruct;
import com.ss.ugc.aweme.ReplyToCommentStruct;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0St8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C739670St8 {
    public static final int LIZ(CommentVideoModel videoModel) {
        Intrinsics.checkNotNullParameter(videoModel, "videoModel");
        if (videoModel.isVideoReply()) {
            return 2016;
        }
        return 2004;
    }

    public static final StickerItemModel LIZJ(C737070Sow c737070Sow, int i, String stickerCompilePath) {
        Intrinsics.checkNotNullParameter(c737070Sow, "<this>");
        Intrinsics.checkNotNullParameter(stickerCompilePath, "stickerCompilePath");
        if (c737070Sow.L == 2004 && !C2268221DjV.LIZ().LIZLLL().enableCommentStickerNative()) {
            StickerItemModel stickerItemModel = new StickerItemModel(UGCMonitor.EVENT_COMMENT, stickerCompilePath, "", i, false, c737070Sow.U, c737070Sow.LJJIIZI(), C737390SpS.LIZ(c737070Sow.L));
            stickerItemModel.isImageStickerLayer = true;
            stickerItemModel.stickerMobParams = c737070Sow.i;
            RectF rectFLIZ = C726540SVd.LIZ(c737070Sow.LJJJJJ());
            float fLIZ = C901003Xh.LIZ(2.0f);
            rectFLIZ.inset(fLIZ, fLIZ);
            stickerItemModel.setDrawRect(rectFLIZ);
            return stickerItemModel;
        }
        return null;
    }

    public static final InteractStickerStruct LIZIZ(C737070Sow c737070Sow, Function2<? super PointF, ? super C734710Sl8, ? extends PointF> sizeConfig, Function2<? super PointF, ? super C734710Sl8, ? extends PointF> coordinateConfig, IEditPageEventsDelegate iEditPageEventsDelegate) {
        Intrinsics.checkNotNullParameter(c737070Sow, "<this>");
        Intrinsics.checkNotNullParameter(sizeConfig, "sizeConfig");
        Intrinsics.checkNotNullParameter(coordinateConfig, "coordinateConfig");
        InteractStickerStruct interactStickerStructLIZ = C739250SsS.LIZ(c737070Sow.L, c737070Sow.LJJJJLI(), c737070Sow.LJJJJZI(), coordinateConfig.invoke(new PointF(c737070Sow.LJIL(), c737070Sow.LJJ()), c737070Sow.g), sizeConfig.invoke(new PointF(c737070Sow.LJJLIIIJJI(), c737070Sow.LJJIL()), c737070Sow.g), c737070Sow.U, c737070Sow.LJJIIZI(), MapsKt__MapsJVMKt.mapOf(new Pair("comment_sticker_id", "0")), c737070Sow.LJJJIL(), iEditPageEventsDelegate, c737070Sow.LJJI(), null);
        CommentVideoModel commentVideoModel = c737070Sow.M.LIZIZ.LIZ;
        int iLIZ = LIZ(commentVideoModel);
        ArrayList<Integer> arrayList = C737390SpS.LIZ;
        interactStickerStructLIZ.setType(iLIZ % Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
        int i = 1;
        interactStickerStructLIZ.clipScope = 1;
        if (commentVideoModel.isVideoReply()) {
            interactStickerStructLIZ.setIndex(5);
            ReplyToAwemeStruct replyToAwemeStruct = new ReplyToAwemeStruct();
            replyToAwemeStruct.awemeId = commentVideoModel.getReplyAwemeId();
            replyToAwemeStruct.desc = commentVideoModel.getTitle();
            replyToAwemeStruct.authorNickname = commentVideoModel.getUserName();
            replyToAwemeStruct.cover = commentVideoModel.getCoverImage();
            replyToAwemeStruct.secUserId = commentVideoModel.getSecUserId();
            int awemeType = commentVideoModel.getAwemeType();
            if (awemeType == null) {
                awemeType = 0;
            }
            replyToAwemeStruct.awemeType = awemeType;
            replyToAwemeStruct.playingAwemeId = commentVideoModel.getAwemeId();
            replyToAwemeStruct.replyId = commentVideoModel.getReplyId();
            replyToAwemeStruct.replyToReplyId = commentVideoModel.getReplyToReplyId();
            replyToAwemeStruct.userId = commentVideoModel.getUserId();
            replyToAwemeStruct.authorAvatar = commentVideoModel.getUserAvatar();
            if (commentVideoModel.getType() != 4) {
                i = 0;
            }
            replyToAwemeStruct.type = i;
            interactStickerStructLIZ.replyToAweme = replyToAwemeStruct;
            return interactStickerStructLIZ;
        }
        if (commentVideoModel.isCommentVideoNewType() || (commentVideoModel.isCommentType() && C2268221DjV.LIZ().LIZLLL().enableCommentStickerNative())) {
            interactStickerStructLIZ.setIndex(3);
            Integer numValueOf = Integer.valueOf(commentVideoModel.getType());
            String commentMsg = commentVideoModel.getCommentMsg();
            Emoji emoji = commentVideoModel.getEmoji();
            UrlModel staticUrl = null;
            if (emoji != null && emoji.getAnimateUrl() != null) {
                Emoji emoji2 = commentVideoModel.getEmoji();
                if (emoji2 != null) {
                    staticUrl = emoji2.getAnimateUrl();
                }
            } else {
                Emoji emoji3 = commentVideoModel.getEmoji();
                if (emoji3 != null) {
                    staticUrl = emoji3.getStaticUrl();
                }
            }
            interactStickerStructLIZ.replyToComment = new ReplyToCommentStruct(numValueOf, commentMsg, staticUrl, commentVideoModel.getUserName(), commentVideoModel.getUserAvatar(), commentVideoModel.getCoverImage(), commentVideoModel.getTitle(), Boolean.FALSE, 1, new ArrayList(), 0L);
            interactStickerStructLIZ.stickerConfig = GsonProtectorUtils.toJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), new NativeSticker());
            return interactStickerStructLIZ;
        }
        interactStickerStructLIZ.setIndex(2);
        return interactStickerStructLIZ;
    }
}
