package X;

import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoCommentConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.CommentListConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dU1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1056220dU1 {
    public static final C1048080dGt LIZ(BravoCommentConfig bravoCommentConfig, Aweme aweme, BravoConfig<?> bravoConfig, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(bravoCommentConfig, "<this>");
        Intrinsics.checkNotNullParameter(bravoConfig, "bravoConfig");
        String str2 = bravoCommentConfig.getCompatConfig().LIZIZ;
        if (str2 != null && str2.length() != 0) {
            str = bravoCommentConfig.getCompatConfig().LIZIZ;
        } else {
            int i = bravoCommentConfig.getCompatConfig().LIZ;
            if (i != 1000) {
                if (i != 1001) {
                    if (i != 2000) {
                        if (i != 2001) {
                            str = bravoConfig.LIZJ;
                        } else {
                            str = "others_collection";
                        }
                    } else {
                        str = "others_homepage";
                    }
                } else {
                    str = "personal_collection";
                }
            } else {
                str = "personal_homepage";
            }
        }
        String str3 = bravoConfig.LIZIZ;
        String str4 = bravoConfig.LIZJ;
        List<String> list = bravoCommentConfig.LIZLLL.LIZ;
        String strJoinToString$default = null;
        if (!list.isEmpty()) {
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        }
        CommentListConfig commentListConfig = bravoCommentConfig.LIZLLL;
        return new C1048080dGt(aweme, str3, str, str4, z, strJoinToString$default, commentListConfig.LJIJI, commentListConfig.LJJ, commentListConfig.LJ, bravoCommentConfig.getCompatConfig().LJIIZILJ, 0, false, bravoCommentConfig.LIZLLL.LJJI, 3072);
    }
}
