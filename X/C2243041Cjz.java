package X;

import android.net.Uri;
import android.os.Bundle;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.service.model.LightInteractiveReplyParams;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.socialnotice.bean.AtMe;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.CommentNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.DiggNotice;
import com.ss.ttm.player.MediaPlayer;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cjz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2243041Cjz {
    public static final Map<Integer, InterfaceC2243071Ck2> LIZ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(1, new AbstractC2243001Cjv() { // from class: X.1Ck6
        public final String LIZ = "like";
        public final String LIZIZ = "click_like_notice";
        public final int LIZJ = 0;
        public final int LIZLLL = 7;
        public final boolean LJ = true;

        @Override // X.InterfaceC2243071Ck2
        public final int LIZ() {
            return this.LIZJ;
        }

        @Override // X.InterfaceC2243071Ck2
        public final String LIZIZ() {
            return this.LIZ;
        }

        @Override // X.AbstractC2243001Cjv
        public final boolean LJIIIIZZ() {
            return this.LJ;
        }

        @Override // X.InterfaceC2243071Ck2
        public final String getEnterMethod() {
            return this.LIZIZ;
        }

        @Override // X.InterfaceC2243071Ck2
        public final int getSceneType() {
            return this.LIZLLL;
        }
    }), TuplesKt.to(2, new AbstractC2243051Ck0() { // from class: X.1Ck8
    }), TuplesKt.to(3, new AbstractC2243001Cjv() { // from class: X.1Cjx
        @Override // X.InterfaceC2243071Ck2
        public final int LIZ() {
            return 2;
        }

        @Override // X.InterfaceC2243071Ck2
        public final String LIZIZ() {
            return "at";
        }

        @Override // X.AbstractC2243001Cjv
        public final boolean LJIIIIZZ() {
            return true;
        }

        @Override // X.InterfaceC2243071Ck2
        public final String getEnterMethod() {
            return "click_mention_notice";
        }

        @Override // X.InterfaceC2243071Ck2
        public final int getSceneType() {
            return 9;
        }

        @Override // X.AbstractC2243001Cjv, X.InterfaceC2243071Ck2
        public final boolean LIZJ(BaseNotice notice, LightInteractiveReplyParams params) {
            Integer numValueOf;
            String strLJIIIIZZ;
            CommentNotice commentNoticeLJIIIZ;
            Comment comment;
            CommentNotice commentNoticeLJIIIZ2;
            Intrinsics.checkNotNullParameter(notice, "notice");
            Intrinsics.checkNotNullParameter(params, "params");
            super.LIZJ(notice, params);
            C2242301Cin c2242301Cin = notice.interactiveGeneralNoticeStruct;
            String strLJIIJ = null;
            comment = null;
            Comment comment2 = null;
            if (c2242301Cin != null) {
                numValueOf = Integer.valueOf(c2242301Cin.LJJIIZ());
            } else {
                numValueOf = null;
            }
            if (numValueOf != null) {
                if (numValueOf.intValue() != 1 && numValueOf.intValue() != 6 && numValueOf.intValue() != 11 && numValueOf.intValue() != 27) {
                    if (numValueOf.intValue() == 2 || numValueOf.intValue() == 5) {
                        params.setFromType(1);
                        C2242301Cin c2242301Cin2 = notice.interactiveGeneralNoticeStruct;
                        if (c2242301Cin2 != null && (commentNoticeLJIIIZ = c2242301Cin2.LJIIIZ()) != null && (comment = commentNoticeLJIIIZ.getComment()) != null && comment.getCid() != null) {
                            C2242301Cin c2242301Cin3 = notice.interactiveGeneralNoticeStruct;
                            if (c2242301Cin3 != null && (commentNoticeLJIIIZ2 = c2242301Cin3.LJIIIZ()) != null) {
                                comment2 = commentNoticeLJIIIZ2.getComment();
                            }
                            params.setComment(comment2);
                            return true;
                        }
                        Comment comment3 = new Comment();
                        C2242301Cin c2242301Cin4 = notice.interactiveGeneralNoticeStruct;
                        if (c2242301Cin4 == null || (strLJIIIIZZ = c2242301Cin4.LJIIIIZZ()) == null) {
                            strLJIIIIZZ = "";
                        }
                        comment3.setCid(Uri.parse(strLJIIIIZZ).getQueryParameter("cid"));
                        C2242301Cin c2242301Cin5 = notice.interactiveGeneralNoticeStruct;
                        if (c2242301Cin5 != null) {
                            strLJIIJ = c2242301Cin5.LJIIJ();
                        }
                        comment3.setText(strLJIIJ);
                        params.setComment(comment3);
                        return true;
                    }
                } else {
                    params.setFromType(0);
                    return true;
                }
            }
            return true;
        }

        @Override // X.AbstractC2243001Cjv, X.InterfaceC2243071Ck2
        public final void LJI(BaseNotice notice, Aweme aweme, Bundle bundle) {
            Integer numValueOf;
            String strLJIIIIZZ;
            CommentNotice commentNoticeLJIIIZ;
            Comment comment;
            CommentNotice commentNoticeLJIIIZ2;
            Intrinsics.checkNotNullParameter(notice, "notice");
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            C2242981Cjt.LIZJ(notice, aweme, bundle);
            C2242301Cin c2242301Cin = notice.interactiveGeneralNoticeStruct;
            String strLJIIJ = null;
            if (c2242301Cin != null && (numValueOf = Integer.valueOf(c2242301Cin.LJJIIZ())) != null) {
                if (numValueOf.intValue() == 2 || numValueOf.intValue() == 5) {
                    Comment comment2 = new Comment();
                    C2242301Cin c2242301Cin2 = notice.interactiveGeneralNoticeStruct;
                    if (c2242301Cin2 != null && (commentNoticeLJIIIZ = c2242301Cin2.LJIIIZ()) != null && (comment = commentNoticeLJIIIZ.getComment()) != null && comment.getCid() != null) {
                        C2242301Cin c2242301Cin3 = notice.interactiveGeneralNoticeStruct;
                        if (c2242301Cin3 == null || (commentNoticeLJIIIZ2 = c2242301Cin3.LJIIIZ()) == null || (comment2 = commentNoticeLJIIIZ2.getComment()) == null) {
                            comment2 = new Comment();
                        }
                    } else {
                        C2242301Cin c2242301Cin4 = notice.interactiveGeneralNoticeStruct;
                        if (c2242301Cin4 != null) {
                            strLJIIJ = c2242301Cin4.LJIIJ();
                        }
                        comment2.setText(strLJIIJ);
                        C2242301Cin c2242301Cin5 = notice.interactiveGeneralNoticeStruct;
                        if (c2242301Cin5 == null || (strLJIIIIZZ = c2242301Cin5.LJIIIIZZ()) == null) {
                            strLJIIIIZZ = "";
                        }
                        comment2.setCid(Uri.parse(strLJIIIIZZ).getQueryParameter("cid"));
                    }
                    bundle.putSerializable("comment_data", comment2);
                }
            }
        }
    }));
    public static final Map<Integer, InterfaceC2243071Ck2> LIZIZ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(531, new AbstractC2243051Ck0() { // from class: X.1Ck7
    }), TuplesKt.to(541, new AbstractC2243001Cjv() { // from class: X.1Ck4
        public final String LIZ = "like";
        public final String LIZIZ = "click_like_notice";
        public final int LIZJ = 0;
        public final int LIZLLL = 7;
        public final boolean LJ = true;

        @Override // X.InterfaceC2243071Ck2
        public final int LIZ() {
            return this.LIZJ;
        }

        @Override // X.InterfaceC2243071Ck2
        public final String LIZIZ() {
            return this.LIZ;
        }

        @Override // X.AbstractC2243001Cjv
        public final boolean LJIIIIZZ() {
            return this.LJ;
        }

        @Override // X.InterfaceC2243071Ck2
        public final String getEnterMethod() {
            return this.LIZIZ;
        }

        @Override // X.InterfaceC2243071Ck2
        public final int getSceneType() {
            return this.LIZLLL;
        }
    }), TuplesKt.to(Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE), new AbstractC2243001Cjv() { // from class: X.1Ck5
        public final String LIZ = "like";
        public final String LIZIZ = "click_like_notice";
        public final int LIZJ = 3;
        public final int LIZLLL = 14;
        public final boolean LJ = true;

        @Override // X.InterfaceC2243071Ck2
        public final int LIZ() {
            return this.LIZJ;
        }

        @Override // X.InterfaceC2243071Ck2
        public final String LIZIZ() {
            return this.LIZ;
        }

        @Override // X.AbstractC2243001Cjv
        public final boolean LJIIIIZZ() {
            return this.LJ;
        }

        @Override // X.InterfaceC2243071Ck2
        public final String getEnterMethod() {
            return this.LIZIZ;
        }

        @Override // X.InterfaceC2243071Ck2
        public final int getSceneType() {
            return this.LIZLLL;
        }
    }));
    public static final Map<Integer, InterfaceC2243071Ck2> LIZJ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(0, new InterfaceC2243071Ck2() { // from class: X.1Cjy
        public final String LIZ = "like";
        public final String LIZIZ = "click_like_notice";
        public final int LIZJ = 0;

        @Override // X.InterfaceC2243071Ck2
        public final String getConfigName() {
            return "notice_box";
        }

        @Override // X.InterfaceC2243071Ck2
        public final int LIZ() {
            return this.LIZJ;
        }

        @Override // X.InterfaceC2243071Ck2
        public final String LIZIZ() {
            return this.LIZ;
        }

        @Override // X.InterfaceC2243071Ck2
        public final String getEnterMethod() {
            return this.LIZIZ;
        }

        @Override // X.InterfaceC2243071Ck2
        public final boolean LJ(BaseNotice notice, C2243081Ck3 c2243081Ck3) {
            Aweme aweme;
            Intrinsics.checkNotNullParameter(notice, "notice");
            DiggNotice diggNotice = notice.getDiggNotice();
            if (diggNotice != null) {
                aweme = diggNotice.getAweme();
            } else {
                aweme = null;
            }
            return C2242981Cjt.LIZ(aweme, false);
        }

        @Override // X.InterfaceC2243071Ck2
        public final C2243061Ck1 LIZLLL(BaseNotice notice, C2243081Ck3 c2243081Ck3) {
            Aweme aweme;
            Intrinsics.checkNotNullParameter(notice, "notice");
            DiggNotice diggNotice = notice.getDiggNotice();
            User user = null;
            if (diggNotice != null) {
                aweme = diggNotice.getAweme();
                List<User> users = diggNotice.getUsers();
                if (users != null) {
                    user = (User) CollectionsKt___CollectionsKt.firstOrNull((List) users);
                }
            } else {
                aweme = null;
            }
            return new C2243061Ck1(aweme, user, 7, new Bundle());
        }

        @Override // X.InterfaceC2243071Ck2
        public final boolean LJFF(BaseNotice notice, C2243081Ck3 c2243081Ck3) {
            User user;
            List<User> users;
            Intrinsics.checkNotNullParameter(notice, "notice");
            DiggNotice diggNotice = notice.getDiggNotice();
            if (diggNotice != null && (users = diggNotice.getUsers()) != null) {
                user = (User) CollectionsKt___CollectionsKt.firstOrNull((List) users);
            } else {
                user = null;
            }
            if (!C2242981Cjt.LIZIZ(user)) {
                DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f110b7a);
                return false;
            }
            return true;
        }

        @Override // X.InterfaceC2243071Ck2
        public final boolean LIZJ(BaseNotice notice, LightInteractiveReplyParams params) {
            List<User> users;
            User user;
            Intrinsics.checkNotNullParameter(notice, "notice");
            Intrinsics.checkNotNullParameter(params, "params");
            DiggNotice diggNotice = notice.getDiggNotice();
            int i = 0;
            if (diggNotice == null || (users = diggNotice.getUsers()) == null || (user = (User) CollectionsKt___CollectionsKt.firstOrNull((List) users)) == null) {
                return false;
            }
            params.setUid(String.valueOf(user.getUid()));
            params.setAweme(diggNotice.getAweme());
            if (diggNotice.getDiggType() == 3) {
                i = 1;
            }
            params.setFromType(i);
            params.setEnterMethod(this.LIZIZ);
            params.setShareType(this.LIZJ);
            return true;
        }

        @Override // X.InterfaceC2243071Ck2
        public final void LJI(BaseNotice baseNotice, Aweme aweme, Bundle bundle) {
            C2242981Cjt.LIZJ(baseNotice, aweme, bundle);
        }
    }), TuplesKt.to(1, new InterfaceC2243071Ck2() { // from class: X.1Cju
        public final String LIZ = UGCMonitor.EVENT_COMMENT;
        public final String LIZIZ = "click_comment_notice";
        public final int LIZJ = 1;

        @Override // X.InterfaceC2243071Ck2
        public final String getConfigName() {
            return "notice_box";
        }

        @Override // X.InterfaceC2243071Ck2
        public final int LIZ() {
            return this.LIZJ;
        }

        @Override // X.InterfaceC2243071Ck2
        public final String LIZIZ() {
            return this.LIZ;
        }

        @Override // X.InterfaceC2243071Ck2
        public final String getEnterMethod() {
            return this.LIZIZ;
        }

        public final boolean LJII(Aweme aweme, boolean z) {
            return C2242981Cjt.LIZ(aweme, z);
        }

        @Override // X.InterfaceC2243071Ck2
        public final boolean LJ(BaseNotice notice, C2243081Ck3 c2243081Ck3) {
            Aweme aweme;
            Intrinsics.checkNotNullParameter(notice, "notice");
            CommentNotice commentNotice = notice.getCommentNotice();
            if (commentNotice != null) {
                aweme = commentNotice.getAweme();
            } else {
                aweme = null;
            }
            return LJII(aweme, true);
        }

        @Override // X.InterfaceC2243071Ck2
        public final C2243061Ck1 LIZLLL(BaseNotice notice, C2243081Ck3 c2243081Ck3) {
            Aweme aweme;
            Intrinsics.checkNotNullParameter(notice, "notice");
            CommentNotice commentNotice = notice.getCommentNotice();
            User user = null;
            if (commentNotice != null) {
                aweme = commentNotice.getAweme();
                user = commentNotice.getUser();
            } else {
                aweme = null;
            }
            return new C2243061Ck1(aweme, user, 8, new Bundle());
        }

        @Override // X.InterfaceC2243071Ck2
        public final boolean LJFF(BaseNotice notice, C2243081Ck3 c2243081Ck3) {
            User user;
            Intrinsics.checkNotNullParameter(notice, "notice");
            CommentNotice commentNotice = notice.getCommentNotice();
            if (commentNotice != null) {
                user = commentNotice.getUser();
            } else {
                user = null;
            }
            if (!C2242981Cjt.LIZIZ(user)) {
                DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f110b7a);
                return false;
            }
            return true;
        }

        @Override // X.InterfaceC2243071Ck2
        public final boolean LIZJ(BaseNotice notice, LightInteractiveReplyParams params) {
            User user;
            Intrinsics.checkNotNullParameter(notice, "notice");
            Intrinsics.checkNotNullParameter(params, "params");
            CommentNotice commentNotice = notice.getCommentNotice();
            int i = 0;
            if (commentNotice == null || (user = commentNotice.getUser()) == null) {
                return false;
            }
            params.setUid(String.valueOf(user.getUid()));
            params.setAweme(commentNotice.getAweme());
            if (commentNotice.getReplyComment() != null) {
                i = 1;
            }
            params.setFromType(i);
            params.setEnterMethod(this.LIZIZ);
            params.setShareType(this.LIZJ);
            params.setComment(commentNotice.getComment());
            return true;
        }

        @Override // X.InterfaceC2243071Ck2
        public final void LJI(BaseNotice notice, Aweme aweme, Bundle bundle) {
            Comment comment;
            Intrinsics.checkNotNullParameter(notice, "notice");
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            C2242981Cjt.LIZJ(notice, aweme, bundle);
            CommentNotice commentNotice = notice.getCommentNotice();
            if (commentNotice != null) {
                comment = commentNotice.getComment();
            } else {
                comment = null;
            }
            bundle.putSerializable("comment_data", comment);
        }
    }), TuplesKt.to(2, new InterfaceC2243071Ck2() { // from class: X.1Cjs
        public final String LIZ = "at";
        public final String LIZIZ = "click_mention_notice";
        public final int LIZJ = 2;

        @Override // X.InterfaceC2243071Ck2
        public final String getConfigName() {
            return "notice_box";
        }

        @Override // X.InterfaceC2243071Ck2
        public final int LIZ() {
            return this.LIZJ;
        }

        @Override // X.InterfaceC2243071Ck2
        public final String LIZIZ() {
            return this.LIZ;
        }

        @Override // X.InterfaceC2243071Ck2
        public final String getEnterMethod() {
            return this.LIZIZ;
        }

        @Override // X.InterfaceC2243071Ck2
        public final boolean LJ(BaseNotice notice, C2243081Ck3 c2243081Ck3) {
            Aweme aweme;
            Intrinsics.checkNotNullParameter(notice, "notice");
            AtMe atMe = notice.getAtMe();
            if (atMe != null) {
                aweme = atMe.getAweme();
            } else {
                aweme = null;
            }
            return C2242981Cjt.LIZ(aweme, false);
        }

        @Override // X.InterfaceC2243071Ck2
        public final boolean LJFF(BaseNotice notice, C2243081Ck3 c2243081Ck3) {
            User user;
            Intrinsics.checkNotNullParameter(notice, "notice");
            AtMe atMe = notice.getAtMe();
            if (atMe != null) {
                user = atMe.getUser();
            } else {
                user = null;
            }
            if (!C2242981Cjt.LIZIZ(user)) {
                DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f110b7a);
                return false;
            }
            return true;
        }

        @Override // X.InterfaceC2243071Ck2
        public final boolean LIZJ(BaseNotice notice, LightInteractiveReplyParams params) {
            User user;
            Intrinsics.checkNotNullParameter(notice, "notice");
            Intrinsics.checkNotNullParameter(params, "params");
            AtMe atMe = notice.getAtMe();
            if (atMe == null || (user = atMe.getUser()) == null) {
                return false;
            }
            params.setUid(String.valueOf(user.getUid()));
            params.setAweme(atMe.getAweme());
            params.setEnterMethod(this.LIZIZ);
            params.setShareType(this.LIZJ);
            int subType = atMe.getSubType();
            if (subType != 1) {
                if (subType != 2 && subType != 5) {
                    if (subType != 6 && subType != 11 && subType != 27) {
                        return true;
                    }
                } else {
                    params.setFromType(1);
                    Comment comment = atMe.getComment();
                    if (comment != null && comment.getCid() != null) {
                        params.setComment(atMe.getComment());
                        return true;
                    }
                    Comment comment2 = new Comment();
                    String schemaUrl = atMe.getSchemaUrl();
                    if (schemaUrl == null) {
                        schemaUrl = "";
                    }
                    comment2.setCid(Uri.parse(schemaUrl).getQueryParameter("cid"));
                    comment2.setText(atMe.getContent());
                    params.setComment(comment2);
                    return true;
                }
            }
            params.setFromType(0);
            return true;
        }

        @Override // X.InterfaceC2243071Ck2
        public final C2243061Ck1 LIZLLL(BaseNotice notice, C2243081Ck3 c2243081Ck3) {
            Integer numValueOf;
            Aweme aweme;
            Aweme aweme2;
            Intrinsics.checkNotNullParameter(notice, "notice");
            AtMe atMe = notice.getAtMe();
            User user = null;
            if (atMe != null) {
                numValueOf = Integer.valueOf(atMe.getSubType());
            } else {
                numValueOf = null;
            }
            if (numValueOf != null && (numValueOf.intValue() == 1 || numValueOf.intValue() == 6 || numValueOf.intValue() == 11 || numValueOf.intValue() == 27 || numValueOf.intValue() == 2 || numValueOf.intValue() == 5)) {
                AtMe atMe2 = notice.getAtMe();
                if (atMe2 != null) {
                    aweme2 = atMe2.getAweme();
                } else {
                    aweme2 = null;
                }
                AtMe atMe3 = notice.getAtMe();
                if (atMe3 != null) {
                    user = atMe3.getUser();
                }
                return new C2243061Ck1(aweme2, user, 9, new Bundle());
            }
            AtMe atMe4 = notice.getAtMe();
            if (atMe4 != null) {
                aweme = atMe4.getAweme();
            } else {
                aweme = null;
            }
            AtMe atMe5 = notice.getAtMe();
            if (atMe5 != null) {
                user = atMe5.getUser();
            }
            return new C2243061Ck1(aweme, user, 9, new Bundle());
        }

        @Override // X.InterfaceC2243071Ck2
        public final void LJI(BaseNotice notice, Aweme aweme, Bundle bundle) {
            Integer numValueOf;
            String schemaUrl;
            Comment comment;
            Intrinsics.checkNotNullParameter(notice, "notice");
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            C2242981Cjt.LIZJ(notice, aweme, bundle);
            AtMe atMe = notice.getAtMe();
            String content = null;
            if (atMe != null && (numValueOf = Integer.valueOf(atMe.getSubType())) != null) {
                if (numValueOf.intValue() == 2 || numValueOf.intValue() == 5) {
                    Comment comment2 = new Comment();
                    AtMe atMe2 = notice.getAtMe();
                    if (atMe2 != null && (comment = atMe2.getComment()) != null && comment.getCid() != null) {
                        AtMe atMe3 = notice.getAtMe();
                        if (atMe3 == null || (comment2 = atMe3.getComment()) == null) {
                            comment2 = new Comment();
                        }
                    } else {
                        AtMe atMe4 = notice.getAtMe();
                        if (atMe4 != null) {
                            content = atMe4.getContent();
                        }
                        comment2.setText(content);
                        AtMe atMe5 = notice.getAtMe();
                        if (atMe5 == null || (schemaUrl = atMe5.getSchemaUrl()) == null) {
                            schemaUrl = "";
                        }
                        comment2.setCid(Uri.parse(schemaUrl).getQueryParameter("cid"));
                    }
                    bundle.putSerializable("comment_data", comment2);
                }
            }
        }
    }));

    @JvmStatic
    public static final InterfaceC2243071Ck2 LIZ(int i, BaseNotice baseNotice) {
        Integer numLIZIZ;
        C2242301Cin c2242301Cin;
        C2241311ChC c2241311ChCLJJ;
        Integer numValueOf = null;
        if (baseNotice != null && (c2242301Cin = baseNotice.interactiveGeneralNoticeStruct) != null && (c2241311ChCLJJ = c2242301Cin.LJJ()) != null) {
            numLIZIZ = c2241311ChCLJJ.LIZIZ();
        } else {
            numLIZIZ = null;
        }
        if (numLIZIZ != null) {
            InterfaceC2243071Ck2 interfaceC2243071Ck2 = LIZ.get(numLIZIZ);
            if (interfaceC2243071Ck2 == null) {
                return new C2243011Cjw(0);
            }
            return interfaceC2243071Ck2;
        }
        if (i == 5) {
            Map<Integer, InterfaceC2243071Ck2> map = LIZIZ;
            if (baseNotice != null) {
                numValueOf = Integer.valueOf(baseNotice.getType());
            }
            InterfaceC2243071Ck2 interfaceC2243071Ck22 = map.get(numValueOf);
            if (interfaceC2243071Ck22 == null) {
                return new C2243011Cjw(0);
            }
            return interfaceC2243071Ck22;
        }
        InterfaceC2243071Ck2 interfaceC2243071Ck23 = LIZJ.get(Integer.valueOf(i));
        if (interfaceC2243071Ck23 == null) {
            return new C2243011Cjw(0);
        }
        return interfaceC2243071Ck23;
    }
}
