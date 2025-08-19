package X;

import android.text.TextUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YNo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C877450YNo {
    public static boolean LJII(Aweme aweme) {
        if (!C21629519e6.LJJJJLL(aweme) && PrivacyPermissionService.LIZIZ.LIZ(aweme)) {
            return true;
        }
        return false;
    }

    public static boolean LJIIIZ(User user) {
        if (user != null && user.isLive() && C939240aRL.LIZ() && !user.isBlock()) {
            return true;
        }
        return false;
    }

    public static String LIZIZ(Aweme aweme) {
        AwemeStatistics statistics = aweme.getStatistics();
        if (statistics != null && aweme.getAuthor() != null && statistics.getDiggCount() > 0) {
            return C1HGI.LIZIZ(statistics.getDiggCount());
        }
        return AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f112493);
    }

    public static String LIZJ(Aweme aweme) {
        AwemeStatistics statistics = aweme.getStatistics();
        if (statistics != null && aweme.getAuthor() != null && statistics.getForwardCount() > 0) {
            return C1HGI.LIZIZ(statistics.getForwardCount());
        }
        return AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f1132fd);
    }

    public static int LIZLLL(Aweme aweme) {
        if (aweme.getStatistics() == null || aweme.getAuthor() == null || LJI(aweme)) {
            return 1;
        }
        return ABManager.getInstance().getIntValue(true, "share_button_style", 31744, 0);
    }

    public static String LJ(Aweme aweme) {
        AwemeStatistics statistics = aweme.getStatistics();
        if (statistics != null && aweme.getAuthor() != null && statistics.getShareCount() > 0) {
            return C1HGI.LIZIZ(statistics.getShareCount());
        }
        return AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f117ff1);
    }

    public static boolean LJI(Aweme aweme) {
        User author = aweme.getAuthor();
        if (author != null) {
            String uid = author.getUid();
            User curUser = C877460YNp.LIZ;
            if (curUser == null) {
                curUser = AccountProxyService.userService().getCurUser();
                Intrinsics.checkNotNullExpressionValue(curUser, "getCurUser(...)");
            }
            if (TextUtils.equals(uid, curUser.getUid())) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LJIIIIZZ(Aweme aweme) {
        if (aweme.getAuthor() != null && aweme.getAuthor().isLive() && C939240aRL.LIZ() && !aweme.getAuthor().isBlock()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x001d, code lost:
    
        if (X.C01AU.LIZ != false) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r7) {
        /*
            com.ss.android.ugc.aweme.feed.model.AwemeStatistics r3 = r7.getStatistics()
            r4 = 2131826199(0x7f111617, float:1.9285276E38)
            if (r3 == 0) goto L52
            com.ss.android.ugc.aweme.profile.model.User r0 = r7.getAuthor()
            if (r0 == 0) goto L52
            long r1 = r3.getCommentCount()
            r5 = 0
            int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r0 > 0) goto L1f
            boolean r0 = X.C01AU.LIZ
            boolean r0 = X.C01AU.LIZ
            if (r0 == 0) goto L52
        L1f:
            com.ss.android.ugc.aweme.commercialize.model.CommentStruct r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.getAdCommentStruct(r7)
            if (r0 == 0) goto L45
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r7)
            if (r0 == 0) goto L45
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r7)
            boolean r0 = r0.isCommentAreaSwitch()
            if (r0 == 0) goto L45
            r0 = 1
        L36:
            long r2 = r3.getCommentCount()
            long r0 = (long) r0
            long r2 = r2 + r0
            int r0 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r0 <= 0) goto L47
            java.lang.String r0 = X.C1HGI.LIZIZ(r2)
            return r0
        L45:
            r0 = 0
            goto L36
        L47:
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r0 = r0.getApplicationContext()
            java.lang.String r0 = r0.getString(r4)
            return r0
        L52:
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r0 = r0.getApplicationContext()
            java.lang.String r0 = r0.getString(r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C877450YNo.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme):java.lang.String");
    }

    public static boolean LJFF(Aweme aweme) {
        if (aweme == null) {
            return false;
        }
        if (aweme.getAwemeType() != 13 && aweme.getAwemeType() != 0 && aweme.getAwemeType() != 2 && aweme.getAwemeType() != 51 && aweme.getAwemeType() != 52 && aweme.getAwemeType() != 54 && aweme.getAwemeType() != 53 && aweme.getAwemeType() != 61 && aweme.getAwemeType() != 109 && aweme.getAwemeType() != 55 && aweme.getAwemeType() != 56 && aweme.getAwemeType() != 62 && aweme.getAwemeType() != 66 && aweme.getAwemeType() != 67 && aweme.getAwemeType() != 110) {
            return false;
        }
        return true;
    }
}
