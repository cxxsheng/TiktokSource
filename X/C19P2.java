package X;

import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.event.DislikeEventV2;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.VideoTagStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19P2, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19P2 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Aweme aweme, String eventType, String enterMethod) {
        long id;
        String strLIZ;
        String uid;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        DislikeEventV2 dislikeEventV2 = new DislikeEventV2();
        Music music = aweme.getMusic();
        long j = 0;
        if (music != null) {
            id = music.getId();
        } else {
            id = 0;
        }
        dislikeEventV2.LJLIIIL = Long.valueOf(id).toString();
        C1093350eRu.LIZ.getClass();
        VideoTagStruct videoTagStructLIZJ = C1093350eRu.LIZJ(aweme);
        if (videoTagStructLIZJ != null) {
            j = videoTagStructLIZJ.tagId;
        }
        dislikeEventV2.LJLIIL = Long.valueOf(j).toString();
        dislikeEventV2.LJJJJIZL(aweme);
        String aid = aweme.getAid();
        String str = "";
        if (aid == null) {
            aid = "";
        }
        dislikeEventV2.LJJIIJZLJL = aid;
        User author = aweme.getAuthor();
        if (author != null && (uid = author.getUid()) != null) {
            str = uid;
        }
        dislikeEventV2.LJJJJZ = str;
        User author2 = aweme.getAuthor();
        if (author2 != null) {
            strLIZ = C1035290cwG.LIZ(author2);
        } else {
            strLIZ = null;
        }
        dislikeEventV2.LJJLIL = strLIZ;
        dislikeEventV2.LIZJ = eventType;
        dislikeEventV2.LJJJJZI = enterMethod;
        dislikeEventV2.LJJJLIIL = aweme.getRequestId();
        dislikeEventV2.LJJLJ = CommonAdDataBaseUtils.LJIIIZ(aweme);
        dislikeEventV2.LIZ(new C03CW(aweme));
        dislikeEventV2.post();
    }
}
