package X;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.forward.comment.helper.Punishment;
import com.ss.android.ugc.aweme.forward.comment.helper.RelatedReviewContent;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LAT, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LAT {
    public static final Map<String, String> LIZIZ(Comment comment) {
        String str;
        List<Comment> replyComments;
        if (comment != null && (replyComments = comment.getReplyComments()) != null && replyComments.size() == 0) {
            str = "original";
        } else {
            str = "replay";
        }
        HashMap map = new HashMap();
        map.put("comment_category", str);
        return map;
    }

    public static final String LIZJ(Aweme aweme, Comment comment) {
        String uri;
        String nickname;
        String nickname2;
        User user;
        UrlModel avatarThumb;
        User user2;
        UrlModel avatarThumb2;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        String str = "";
        if (comment == null || (user2 = comment.getUser()) == null || (avatarThumb2 = user2.getAvatarThumb()) == null || (uri = avatarThumb2.getUri()) == null) {
            uri = "";
        }
        User author = aweme.getAuthor();
        if (author != null && (avatarThumb = author.getAvatarThumb()) != null) {
            avatarThumb.getUri();
        }
        if (comment == null || (user = comment.getUser()) == null || (nickname = user.getNickname()) == null) {
            nickname = "";
        }
        User author2 = aweme.getAuthor();
        if (author2 != null && (nickname2 = author2.getNickname()) != null) {
            str = nickname2;
        }
        return FormatExtensionKtKt.toJSONString(new Punishment(new RelatedReviewContent[]{new RelatedReviewContent("8", uri), new RelatedReviewContent("5", str), new RelatedReviewContent("6", nickname)}));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0054 A[EDGE_INSN: B:13:0x003b->B:14:0x0054 BREAK  A[LOOP:0: B:9:0x002b->B:39:0x00c8], PHI: r2
      0x0054: PHI (r2v4 java.lang.String) = (r2v3 java.lang.String), (r2v7 java.lang.String) binds: [B:42:0x00d1, B:13:0x003b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.Map<java.lang.String, java.lang.String> LIZ(android.content.Context r11, com.ss.android.ugc.aweme.feed.model.Aweme r12, com.ss.android.ugc.aweme.comment.model.Comment r13) {
        /*
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "aweme"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.util.LinkedHashMap r7 = new java.util.LinkedHashMap
            r7.<init>()
            com.ss.android.ugc.aweme.profile.model.User r0 = r12.getAuthor()
            r6 = 2131823151(0x7f110a2f, float:1.9279094E38)
            if (r0 == 0) goto L67
            java.lang.String r5 = r0.getNickname()
            r4 = 0
            r3 = 1
            if (r5 == 0) goto Ld4
            int r1 = r5.length()
            r0 = 10
            if (r1 < r0) goto Ld0
            r9 = 0
            r10 = 0
            r8 = 0
        L2b:
            int r0 = r5.length()
            if (r9 >= r0) goto Ld0
            char r2 = r5.charAt(r9)
            int r1 = r10 + 1
            r0 = 20
            if (r8 < r0) goto Lbd
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r1 = r5.substring(r4, r10)
            java.lang.String r0 = "substring(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r2.append(r1)
            java.lang.String r0 = "..."
            r2.append(r0)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r2)
        L54:
            int r0 = r5.length()
            if (r0 == 0) goto Ld4
            java.lang.Object[] r1 = new java.lang.Object[r3]
            r1[r4] = r2
            r0 = 2131822972(0x7f11097c, float:1.927873E38)
            java.lang.String r1 = r11.getString(r0, r1)
        L65:
            if (r1 != 0) goto L70
        L67:
            java.lang.String r1 = r11.getString(r6)
            java.lang.String r0 = "getString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
        L70:
            java.lang.String r0 = "jumpTitle"
            r7.put(r0, r1)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "aweme://aweme/detail/"
            r1.append(r0)
            java.lang.String r0 = r12.getAid()
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "jumpUrl"
            r7.put(r0, r1)
            java.lang.String r1 = r12.getAid()
            java.lang.String r2 = ""
            if (r1 != 0) goto L97
            r1 = r2
        L97:
            java.lang.String r0 = "origin_item_id"
            r7.put(r0, r1)
            if (r13 == 0) goto Laa
            com.ss.android.ugc.aweme.profile.model.User r0 = r13.getUser()
            if (r0 == 0) goto Laa
            java.lang.String r1 = r0.getUid()
            if (r1 != 0) goto Lab
        Laa:
            r1 = r2
        Lab:
            java.lang.String r0 = "comment_user_id"
            r7.put(r0, r1)
            java.lang.String r0 = r12.getAuthorUid()
            if (r0 == 0) goto Lb7
            r2 = r0
        Lb7:
            java.lang.String r0 = "origin_item_user_id"
            r7.put(r0, r2)
            return r7
        Lbd:
            r0 = 19968(0x4e00, float:2.7981E-41)
            if (r0 > r2) goto Lcd
            r0 = 40870(0x9fa6, float:5.7271E-41)
            if (r2 >= r0) goto Lcd
            int r8 = r8 + 2
        Lc8:
            int r9 = r9 + 1
            r10 = r1
            goto L2b
        Lcd:
            int r8 = r8 + 1
            goto Lc8
        Ld0:
            r2 = r5
            if (r5 == 0) goto Ld4
            goto L54
        Ld4:
            java.lang.String r1 = r11.getString(r6)
            goto L65
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0LAT.LIZ(android.content.Context, com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.comment.model.Comment):java.util.Map");
    }
}
