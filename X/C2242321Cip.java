package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentImageStruct;
import com.ss.android.ugc.aweme.comment.model.CommentVideoStruct;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.socialnotice.bean.AtMe;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.utils.emoji.NoticeEmojiImageController;
import java.util.List;
import kotlin.Pair;

/* renamed from: X.1Cip, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2242321Cip {
    public static final boolean LIZJ(AtMe atMe) {
        CommentVideoStruct commentVideoStruct;
        CommentVideoStruct commentVideoStruct2;
        Aweme aliasAweme;
        if (atMe != null) {
            List<CommentVideoStruct> videoList = atMe.getVideoList();
            if (videoList != null && (commentVideoStruct2 = videoList.get(0)) != null && (aliasAweme = commentVideoStruct2.getAliasAweme()) != null && aliasAweme.getAwemeType() == 136) {
                return true;
            }
            List<CommentVideoStruct> videoList2 = atMe.getVideoList();
            if (videoList2 != null && (commentVideoStruct = videoList2.get(0)) != null && commentVideoStruct.getVideoType() == 4) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final String LIZ(AtMe atMe) {
        if (atMe == null) {
            return null;
        }
        C1066820dl7 c1066820dl7 = NoticeEmojiImageController.LJIIJ;
        atMe.getUser();
        Emoji emoji = atMe.getEmoji();
        List<CommentImageStruct> imageList = atMe.getImageList();
        c1066820dl7.getClass();
        Pair pairLIZIZ = C1066820dl7.LIZIZ(emoji, imageList);
        Object first = pairLIZIZ.getFirst();
        List list = (List) pairLIZIZ.getSecond();
        if (first != null) {
            return C1044620dBJ.LJJJJZ(R.string.__res_0x7f110b3b);
        }
        if (list != null && !list.isEmpty()) {
            int size = list.size();
            if (size > 1) {
                return AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f110b59, Integer.valueOf(size));
            }
            return C1044620dBJ.LJJJJZ(R.string.__res_0x7f110b58);
        }
        if (LIZJ(atMe)) {
            return C1044620dBJ.LJJJJZ(R.string.__res_0x7f110bc4);
        }
        if (atMe.getCommentAudioStruct() == null) {
            return null;
        }
        return C1044620dBJ.LJJJJZ(R.string.__res_0x7f110af7);
    }

    public static final String LIZIZ(BaseNotice baseNotice, Comment comment) {
        int size;
        if (comment == null) {
            return null;
        }
        Object emoji = comment.getEmoji();
        List<CommentImageStruct> imageList = comment.getImageList();
        if (baseNotice != null) {
            User userLIZIZ = C2240661Cg9.LIZIZ(baseNotice);
            C1066820dl7 c1066820dl7 = NoticeEmojiImageController.LJIIJ;
            if (userLIZIZ == null) {
                comment.getUser();
            }
            Emoji emoji2 = comment.getEmoji();
            List<CommentImageStruct> imageList2 = comment.getImageList();
            c1066820dl7.getClass();
            Pair pairLIZIZ = C1066820dl7.LIZIZ(emoji2, imageList2);
            emoji = pairLIZIZ.getFirst();
            imageList = (List) pairLIZIZ.getSecond();
        }
        if (emoji != null) {
            return C1044620dBJ.LJJJJZ(R.string.__res_0x7f110b3b);
        }
        if (imageList != null && !imageList.isEmpty()) {
            List<CommentImageStruct> imageList3 = comment.getImageList();
            if (imageList3 != null && (size = imageList3.size()) > 1) {
                return AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f110b59, Integer.valueOf(size));
            }
            return C1044620dBJ.LJJJJZ(R.string.__res_0x7f110b58);
        }
        if (C1044620dBJ.LJJJJIZL(comment)) {
            return C1044620dBJ.LJJJJZ(R.string.__res_0x7f110bc4);
        }
        if (!C1044620dBJ.LJJI(comment)) {
            return null;
        }
        return C1044620dBJ.LJJJJZ(R.string.__res_0x7f110af7);
    }
}
