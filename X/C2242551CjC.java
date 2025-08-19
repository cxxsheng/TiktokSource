package X;

import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.RelationDynamicLabel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.socialnotice.bean.AtMe;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.CommentNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.DiggNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeActionBarStruct;
import com.ss.android.ugc.aweme.socialnotice.bean.VoteNotice;
import com.ss.android.ugc.aweme.socialnotice.view.transmit.LightInteractionType;
import com.ss.android.ugc.aweme.socialnotice.view.transmit.NoticeDelegateActionTransmitType;
import com.ss.android.ugc.aweme.utils.JsonParseUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.1CjC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2242551CjC {
    public static final Map<NoticeDelegateActionTransmitType, C2242541CjB> LIZ = MapsKt__MapsKt.mapOf(TuplesKt.to(NoticeDelegateActionTransmitType.LIKE, new C2242541CjB() { // from class: X.1Cj7
        @Override // X.C2242541CjB
        public final void LJ(C2242671CjO holder) {
            String schema;
            List<NoticeActionBarStruct> noticeActionBarStructs;
            NoticeActionBarStruct noticeActionBarStruct;
            Intrinsics.checkNotNullParameter(holder, "holder");
            DiggNotice diggNotice = holder.F;
            if (diggNotice != null && (noticeActionBarStructs = diggNotice.getNoticeActionBarStructs()) != null && (noticeActionBarStruct = (NoticeActionBarStruct) CollectionsKt___CollectionsKt.firstOrNull((List) noticeActionBarStructs)) != null) {
                schema = noticeActionBarStruct.getSchema();
            } else {
                schema = null;
            }
            if (!TextUtils.isEmpty(schema)) {
                SmartRouter.buildRoute(holder.k, schema).open();
            }
        }

        @Override // X.C2242541CjB
        public final void LIZJ(C2242671CjO holder) throws JSONException {
            User user;
            String userId;
            String userId2;
            RelationDynamicLabel relationLabel;
            RelationDynamicLabel relationLabel2;
            List<User> users;
            Intrinsics.checkNotNullParameter(holder, "holder");
            InterfaceC2242571CjE interfaceC2242571CjE = holder.f4658J;
            String secUid = null;
            if (interfaceC2242571CjE != null && (users = interfaceC2242571CjE.getUsers()) != null) {
                user = (User) CollectionsKt___CollectionsKt.firstOrNull((List) users);
            } else {
                user = null;
            }
            InterfaceC2242571CjE interfaceC2242571CjE2 = holder.f4658J;
            if (interfaceC2242571CjE2 != null && interfaceC2242571CjE2.getRelationLabel() != null) {
                InterfaceC2242571CjE interfaceC2242571CjE3 = holder.f4658J;
                if (interfaceC2242571CjE3 != null && (relationLabel2 = interfaceC2242571CjE3.getRelationLabel()) != null) {
                    userId = relationLabel2.getUserId();
                } else {
                    userId = null;
                }
                if (!TextUtils.isEmpty(userId)) {
                    FragmentActivity fragmentActivity = holder.k;
                    BaseNotice baseNotice = holder.Q;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("aweme://user/profile/");
                    InterfaceC2242571CjE interfaceC2242571CjE4 = holder.f4658J;
                    if (interfaceC2242571CjE4 != null && (relationLabel = interfaceC2242571CjE4.getRelationLabel()) != null) {
                        userId2 = relationLabel.getUserId();
                    } else {
                        userId2 = null;
                    }
                    sb.append(userId2);
                    C1B0H c1b0h = new C1B0H(StringBuilderCache.release(sb));
                    if (user != null) {
                        secUid = user.getSecUid();
                    }
                    c1b0h.LIZIZ("sec_user_id", secUid);
                    c1b0h.LIZIZ("enter_from", "like_banner");
                    C2242671CjO.P2(fragmentActivity, baseNotice, c1b0h.LIZJ());
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:147:0x02ae  */
        /* JADX WARN: Removed duplicated region for block: B:150:0x02bc  */
        /* JADX WARN: Removed duplicated region for block: B:153:0x02c4  */
        /* JADX WARN: Removed duplicated region for block: B:154:0x02c6  */
        /* JADX WARN: Removed duplicated region for block: B:155:0x02c8  */
        @Override // X.C2242541CjB
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void LIZ(android.view.View r26, X.C2242671CjO r27) throws org.json.JSONException {
            /*
                Method dump skipped, instructions count: 1366
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C2242501Cj7.LIZ(android.view.View, X.1CjO):void");
        }

        @Override // X.C2242541CjB
        public final void LIZLLL(C2242671CjO holder, LightInteractionType btnType, User user, String gdLabel, String content) {
            C2243081Ck3 c2243081Ck3LJFF;
            Intrinsics.checkNotNullParameter(holder, "holder");
            Intrinsics.checkNotNullParameter(btnType, "btnType");
            Intrinsics.checkNotNullParameter(gdLabel, "gdLabel");
            Intrinsics.checkNotNullParameter(content, "content");
            DiggNotice diggNotice = holder.F;
            if (user != null) {
                c2243081Ck3LJFF = C2242541CjB.LJFF(user, gdLabel, content);
            } else {
                c2243081Ck3LJFF = null;
            }
            C2242951Cjq c2242951Cjq = holder.C2;
            if (c2242951Cjq != null) {
                if (btnType == LightInteractionType.LIGHT) {
                    if (diggNotice.getDiggType() == 21 && c2243081Ck3LJFF != null) {
                        Map<String, String> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("a:is_moment_note", ProfileManager.VERSION));
                        Intrinsics.checkNotNullParameter(mapMapOf, "<set-?>");
                        c2243081Ck3LJFF.LJ = mapMapOf;
                    }
                    c2242951Cjq.LJIILL(0, c2243081Ck3LJFF, false);
                    return;
                }
                c2242951Cjq.LJI(0, c2243081Ck3LJFF, holder.U);
            }
        }
    }), TuplesKt.to(NoticeDelegateActionTransmitType.AT, new C2242541CjB() { // from class: X.1Cj8
        @Override // X.C2242541CjB
        public final void LIZJ(C2242671CjO holder) throws JSONException {
            String userId;
            String userId2;
            User user;
            RelationDynamicLabel relationLabel;
            RelationDynamicLabel relationLabel2;
            Intrinsics.checkNotNullParameter(holder, "holder");
            AtMe atMe = holder.D;
            String secUid = null;
            if (atMe != null && (relationLabel2 = atMe.getRelationLabel()) != null) {
                userId = relationLabel2.getUserId();
            } else {
                userId = null;
            }
            if (!TextUtils.isEmpty(userId)) {
                FragmentActivity fragmentActivity = holder.k;
                BaseNotice baseNotice = holder.Q;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("aweme://user/profile/");
                AtMe atMe2 = holder.D;
                if (atMe2 != null && (relationLabel = atMe2.getRelationLabel()) != null) {
                    userId2 = relationLabel.getUserId();
                } else {
                    userId2 = null;
                }
                sb.append(userId2);
                C1B0H c1b0h = new C1B0H(StringBuilderCache.release(sb));
                AtMe atMe3 = holder.D;
                if (atMe3 != null && (user = atMe3.getUser()) != null) {
                    secUid = user.getSecUid();
                }
                c1b0h.LIZIZ("sec_user_id", secUid);
                c1b0h.LIZIZ("enter_from", "like_banner");
                C2242671CjO.P2(fragmentActivity, baseNotice, c1b0h.LIZJ());
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:147:0x01f2  */
        /* JADX WARN: Removed duplicated region for block: B:150:0x0201  */
        @Override // X.C2242541CjB
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void LIZ(android.view.View r19, X.C2242671CjO r20) throws org.json.JSONException {
            /*
                Method dump skipped, instructions count: 858
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C2242511Cj8.LIZ(android.view.View, X.1CjO):void");
        }

        @Override // X.C2242541CjB
        public final void LIZLLL(C2242671CjO holder, LightInteractionType btnType, User user, String gdLabel, String content) {
            C2243081Ck3 c2243081Ck3LJFF;
            Intrinsics.checkNotNullParameter(holder, "holder");
            Intrinsics.checkNotNullParameter(btnType, "btnType");
            Intrinsics.checkNotNullParameter(gdLabel, "gdLabel");
            Intrinsics.checkNotNullParameter(content, "content");
            if (user != null) {
                c2243081Ck3LJFF = C2242541CjB.LJFF(user, gdLabel, content);
            } else {
                c2243081Ck3LJFF = null;
            }
            C2242951Cjq c2242951Cjq = holder.C2;
            if (c2242951Cjq != null) {
                if (btnType == LightInteractionType.LIGHT) {
                    c2242951Cjq.LJIILL(2, c2243081Ck3LJFF, false);
                } else {
                    c2242951Cjq.LJI(2, c2243081Ck3LJFF, holder.U);
                }
            }
        }
    }), TuplesKt.to(NoticeDelegateActionTransmitType.COMMENT, new C2242541CjB() { // from class: X.1Cj6
        @Override // X.C2242541CjB
        public final void LIZJ(C2242671CjO holder) throws JSONException {
            String userId;
            String userId2;
            Comment comment;
            User user;
            RelationDynamicLabel relationLabel;
            RelationDynamicLabel relationLabel2;
            Intrinsics.checkNotNullParameter(holder, "holder");
            CommentNotice commentNotice = holder.E;
            String secUid = null;
            if (commentNotice != null && commentNotice.getRelationLabel() != null) {
                CommentNotice commentNotice2 = holder.E;
                if (commentNotice2 != null && (relationLabel2 = commentNotice2.getRelationLabel()) != null) {
                    userId = relationLabel2.getUserId();
                } else {
                    userId = null;
                }
                if (!TextUtils.isEmpty(userId)) {
                    FragmentActivity fragmentActivity = holder.k;
                    BaseNotice baseNotice = holder.Q;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("aweme://user/profile/");
                    CommentNotice commentNotice3 = holder.E;
                    if (commentNotice3 != null && (relationLabel = commentNotice3.getRelationLabel()) != null) {
                        userId2 = relationLabel.getUserId();
                    } else {
                        userId2 = null;
                    }
                    sb.append(userId2);
                    C1B0H c1b0h = new C1B0H(StringBuilderCache.release(sb));
                    CommentNotice commentNotice4 = holder.E;
                    if (commentNotice4 != null && (comment = commentNotice4.getComment()) != null && (user = comment.getUser()) != null) {
                        secUid = user.getSecUid();
                    }
                    c1b0h.LIZIZ("sec_user_id", secUid);
                    c1b0h.LIZIZ("enter_from", "like_banner");
                    C2242671CjO.P2(fragmentActivity, baseNotice, c1b0h.LIZJ());
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:259:0x03bc  */
        /* JADX WARN: Removed duplicated region for block: B:266:0x03d2  */
        /* JADX WARN: Removed duplicated region for block: B:269:0x03da  */
        /* JADX WARN: Removed duplicated region for block: B:271:0x03e5  */
        /* JADX WARN: Removed duplicated region for block: B:272:0x03e8  */
        /* JADX WARN: Removed duplicated region for block: B:277:0x03f6  */
        /* JADX WARN: Removed duplicated region for block: B:294:0x042f  */
        /* JADX WARN: Removed duplicated region for block: B:296:0x0439  */
        /* JADX WARN: Removed duplicated region for block: B:308:0x0463  */
        @Override // X.C2242541CjB
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void LIZ(android.view.View r22, X.C2242671CjO r23) throws org.json.JSONException {
            /*
                Method dump skipped, instructions count: 1277
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C2242491Cj6.LIZ(android.view.View, X.1CjO):void");
        }

        @Override // X.C2242541CjB
        public final void LIZIZ(C2242671CjO holder, User user, String accountType, String enterMethod) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            Intrinsics.checkNotNullParameter(accountType, "accountType");
            Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
            if (user == null) {
                return;
            }
            boolean z = true;
            if (!user.isAdFake()) {
                z = false;
            }
            Comment comment = null;
            String string = null;
            if (z) {
                FragmentActivity fragmentActivity = holder.k;
                if (fragmentActivity != null) {
                    string = fragmentActivity.getString(R.string.__res_0x7f110287);
                }
                DmtToast.makeNeutralToast(fragmentActivity, string).show();
                return;
            }
            holder.m2(holder.k, user, C2242581CjF.LIZ(holder, user, enterMethod));
            String str = holder.T;
            String str2 = holder.U;
            CommentNotice commentNotice = holder.E;
            if (commentNotice != null) {
                comment = commentNotice.getComment();
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", str);
            eventMapBuilderNewBuilder.appendParam("previous_page", str2);
            eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
            eventMapBuilderNewBuilder.appendParam("to_user_id", user.getUid());
            eventMapBuilderNewBuilder.appendParam("relation_tag", user.getFollowStatus());
            eventMapBuilderNewBuilder.appendParam("account_type", accountType);
            eventMapBuilderNewBuilder.appendParam("fans_num_5000", C2241851Ci4.LIZ());
            eventMapBuilderNewBuilder.appendStagingFlag();
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            C21633819en.LIZ(eventMapBuilderNewBuilder, AppMonitor.INSTANCE.getCurrentActivity());
            if (comment != null) {
                eventMapBuilderNewBuilder.appendParam("comment_id", comment.getCid());
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_personal_detail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.socialnotice.utils.NotificationMobUtils", "com.ss.android.ugc.aweme.socialnotice.utils.NotificationMobUtils", "logEnterPersonalDetailWithCommentInfo$social_notice_impl_release", "(Lcom/ss/android/ugc/aweme/profile/model/User;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/comment/model/Comment;)V", "0");
        }
    }), TuplesKt.to(NoticeDelegateActionTransmitType.MERGECOMMENT, new C2242541CjB() { // from class: X.1Cj5
        @Override // X.C2242541CjB
        public final void LIZ(View view, C2242671CjO holder) {
            Aweme aweme;
            Comment level1Comment;
            int i;
            Integer numValueOf;
            CommentNotice commentNotice;
            Comment level1Comment2;
            Intrinsics.checkNotNullParameter(holder, "holder");
            Intrinsics.checkNotNullParameter(view, "view");
            CommentNotice commentNotice2 = holder.E;
            Boolean boolValueOf = null;
            if (commentNotice2 != null && (aweme = commentNotice2.getAweme()) != null && aweme.getAid() != null) {
                CommentNotice commentNotice3 = holder.E;
                if (commentNotice3 != null) {
                    level1Comment = commentNotice3.getLevel1Comment();
                } else {
                    level1Comment = null;
                }
                if (level1Comment != null && (commentNotice = holder.E) != null && (level1Comment2 = commentNotice.getLevel1Comment()) != null && level1Comment2.getStatus() == 0) {
                    i = 1;
                } else {
                    i = 0;
                }
                SmartRoute smartRouteLIZ = C2243141Ck9.LIZ("aweme://aweme/detail/", holder.k, holder.Q);
                smartRouteLIZ.withParam("id", aweme.getAid());
                smartRouteLIZ.withParam("profile_enterprise_type", aweme.getEnterpriseType());
                smartRouteLIZ.withParam("level1_comment_deleted", i);
                smartRouteLIZ.withParam("refer", "message");
                CommentNotice commentNotice4 = holder.E;
                if (commentNotice4 != null) {
                    numValueOf = Integer.valueOf(commentNotice4.getCommentUnvisible());
                } else {
                    numValueOf = null;
                }
                smartRouteLIZ.withParam("comment_unvisible", numValueOf);
                smartRouteLIZ.withParam("is_story", ProfileManager.VERSION);
                smartRouteLIZ.withParam("feed_param_log_extra", JsonParseUtils.LIZLLL(holder.f));
                CommentNotice commentNotice5 = holder.E;
                if (commentNotice5 != null) {
                    boolValueOf = Boolean.valueOf(commentNotice5.isMineComment());
                }
                smartRouteLIZ.withParam("comments_from_me", boolValueOf);
                smartRouteLIZ.withParam("fans_num_5000", !C205160159n.LIZIZ());
                smartRouteLIZ.withParam("origin_type_notice", "notice");
                smartRouteLIZ.withParam("previous_page", holder.T);
                smartRouteLIZ.withParam("show_panel_tab", 1);
                smartRouteLIZ.open();
            }
        }

        @Override // X.C2242541CjB
        public final void LIZIZ(C2242671CjO holder, User user, String accountType, String enterMethod) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            Intrinsics.checkNotNullParameter(accountType, "accountType");
            Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
            if (user != null) {
                boolean z = true;
                if (!user.isAdFake()) {
                    z = false;
                }
                String string = null;
                if (z) {
                    FragmentActivity fragmentActivity = holder.k;
                    if (fragmentActivity != null) {
                        string = fragmentActivity.getString(R.string.__res_0x7f110287);
                    }
                    DmtToast.makeNeutralToast(fragmentActivity, string).show();
                    return;
                }
                if (user != null) {
                    holder.m2(holder.k, user, null);
                }
            }
        }
    }), TuplesKt.to(NoticeDelegateActionTransmitType.VOTE, new C2242541CjB() { // from class: X.1Cj9
        @Override // X.C2242541CjB
        public final void LIZJ(C2242671CjO holder) throws JSONException {
            User user;
            String userId;
            String userId2;
            RelationDynamicLabel relationLabel;
            RelationDynamicLabel relationLabel2;
            List<User> listLJI;
            Intrinsics.checkNotNullParameter(holder, "holder");
            VoteNotice voteNotice = holder.C;
            String secUid = null;
            if (voteNotice != null && (listLJI = voteNotice.LJI()) != null) {
                user = (User) CollectionsKt___CollectionsKt.firstOrNull((List) listLJI);
            } else {
                user = null;
            }
            VoteNotice voteNotice2 = holder.C;
            if (voteNotice2 != null && voteNotice2.getRelationLabel() != null) {
                VoteNotice voteNotice3 = holder.C;
                if (voteNotice3 != null && (relationLabel2 = voteNotice3.getRelationLabel()) != null) {
                    userId = relationLabel2.getUserId();
                } else {
                    userId = null;
                }
                if (!TextUtils.isEmpty(userId)) {
                    FragmentActivity fragmentActivity = holder.k;
                    BaseNotice baseNotice = holder.Q;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("aweme://user/profile/");
                    VoteNotice voteNotice4 = holder.C;
                    if (voteNotice4 != null && (relationLabel = voteNotice4.getRelationLabel()) != null) {
                        userId2 = relationLabel.getUserId();
                    } else {
                        userId2 = null;
                    }
                    sb.append(userId2);
                    C1B0H c1b0h = new C1B0H(StringBuilderCache.release(sb));
                    if (user != null) {
                        secUid = user.getSecUid();
                    }
                    c1b0h.LIZIZ("sec_user_id", secUid);
                    c1b0h.LIZIZ("enter_from", "like_banner");
                    C2242671CjO.P2(fragmentActivity, baseNotice, c1b0h.LIZJ());
                }
            }
        }

        @Override // X.C2242541CjB
        public final void LIZ(View view, C2242671CjO holder) throws JSONException {
            User user;
            String strLJFF;
            long jLongValue;
            String strLJFF2;
            Long lLIZJ;
            List<User> listLJI;
            Intrinsics.checkNotNullParameter(holder, "holder");
            Intrinsics.checkNotNullParameter(view, "view");
            VoteNotice voteNotice = holder.C;
            String requestId = null;
            if (voteNotice != null && (listLJI = voteNotice.LJI()) != null) {
                user = (User) CollectionsKt___CollectionsKt.firstOrNull((List) listLJI);
            } else {
                user = null;
            }
            FragmentActivity fragmentActivity = holder.k;
            BaseNotice baseNotice = holder.Q;
            VoteNotice voteNotice2 = holder.C;
            if (voteNotice2 != null) {
                strLJFF = voteNotice2.LJFF();
            } else {
                strLJFF = null;
            }
            C1B0H c1b0h = new C1B0H(strLJFF);
            c1b0h.LIZIZ("refer", "message");
            c1b0h.LIZIZ("is_story", ProfileManager.VERSION);
            VoteNotice voteNotice3 = holder.C;
            if (voteNotice3 != null && (lLIZJ = voteNotice3.LIZJ()) != null) {
                jLongValue = lLIZJ.longValue();
            } else {
                jLongValue = -1;
            }
            c1b0h.LIZ.LIZJ("option_id", jLongValue);
            C2249061Cth.LIZLLL();
            C1B0I c1b0i = C2249061Cth.LJFF.LIZ;
            if (c1b0i.LIZIZ == null) {
                c1b0i.LIZIZ = new ArrayList<>();
            }
            c1b0i.LIZIZ.add("option_id");
            C2242671CjO.P2(fragmentActivity, baseNotice, c1b0h.LIZJ());
            VoteNotice voteNotice4 = holder.C;
            if (voteNotice4 != null) {
                strLJFF2 = voteNotice4.LJFF();
            } else {
                strLJFF2 = null;
            }
            String strW2 = ViewOnClickListenerC2242151CiY.w2(strLJFF2);
            if (!TextUtils.isEmpty(strW2)) {
                MobClick mobClick = new MobClick();
                mobClick.setEventName("video_play");
                mobClick.setLabelName("message");
                mobClick.setValue(strW2);
                C1289540jYL c1289540jYL = new C1289540jYL();
                if (user != null) {
                    requestId = user.getRequestId();
                }
                c1289540jYL.LIZIZ("request_id", requestId);
                mobClick.setJsonObject(c1289540jYL.LIZJ());
                MobClickHelper.onEvent(mobClick);
            }
        }
    }), TuplesKt.to(NoticeDelegateActionTransmitType.FORWARD, new C2242541CjB() { // from class: X.1CjA
        @Override // X.C2242541CjB
        public final void LIZJ(C2242671CjO holder) throws JSONException {
            String userId;
            String userId2;
            User user;
            RelationDynamicLabel relationLabel;
            RelationDynamicLabel relationLabel2;
            Intrinsics.checkNotNullParameter(holder, "holder");
            C2240871CgU c2240871CgU = holder.K;
            String secUid = null;
            if (c2240871CgU != null && c2240871CgU.getRelationLabel() != null) {
                C2240871CgU c2240871CgU2 = holder.K;
                if (c2240871CgU2 != null && (relationLabel2 = c2240871CgU2.getRelationLabel()) != null) {
                    userId = relationLabel2.getUserId();
                } else {
                    userId = null;
                }
                if (!TextUtils.isEmpty(userId)) {
                    FragmentActivity fragmentActivity = holder.k;
                    BaseNotice baseNotice = holder.Q;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("aweme://user/profile/");
                    C2240871CgU c2240871CgU3 = holder.K;
                    if (c2240871CgU3 != null && (relationLabel = c2240871CgU3.getRelationLabel()) != null) {
                        userId2 = relationLabel.getUserId();
                    } else {
                        userId2 = null;
                    }
                    sb.append(userId2);
                    C1B0H c1b0h = new C1B0H(StringBuilderCache.release(sb));
                    C2240871CgU c2240871CgU4 = holder.K;
                    if (c2240871CgU4 != null && (user = c2240871CgU4.getUser()) != null) {
                        secUid = user.getSecUid();
                    }
                    c1b0h.LIZIZ("sec_user_id", secUid);
                    c1b0h.LIZIZ("enter_from", "like_banner");
                    C2242671CjO.P2(fragmentActivity, baseNotice, c1b0h.LIZJ());
                }
            }
        }

        @Override // X.C2242541CjB
        public final void LIZ(View view, C2242671CjO holder) throws JSONException {
            Aweme aweme;
            String strLIZIZ;
            Intrinsics.checkNotNullParameter(holder, "holder");
            Intrinsics.checkNotNullParameter(view, "view");
            C2240871CgU c2240871CgU = holder.K;
            if (c2240871CgU != null && (aweme = c2240871CgU.getAweme()) != null) {
                if (holder.V) {
                    DmtToast.makeNeutralToast(holder.k, R.string.__res_0x7f1163f6).show();
                    return;
                }
                C2240871CgU c2240871CgU2 = holder.K;
                String labelTracking = null;
                if (c2240871CgU2 != null) {
                    strLIZIZ = c2240871CgU2.LIZIZ();
                } else {
                    strLIZIZ = null;
                }
                int enterpriseType = aweme.getEnterpriseType();
                C2240871CgU c2240871CgU3 = holder.K;
                if (c2240871CgU3 != null) {
                    labelTracking = c2240871CgU3.getLabelTracking();
                }
                holder.K2(enterpriseType, 0, strLIZIZ, "", labelTracking);
            }
        }

        @Override // X.C2242541CjB
        public final void LIZIZ(C2242671CjO holder, User user, String accountType, String enterMethod) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            Intrinsics.checkNotNullParameter(accountType, "accountType");
            Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
            if (user != null) {
                boolean z = true;
                if (!user.isAdFake()) {
                    z = false;
                }
                String string = null;
                if (z) {
                    FragmentActivity fragmentActivity = holder.k;
                    if (fragmentActivity != null) {
                        string = fragmentActivity.getString(R.string.__res_0x7f110287);
                    }
                    DmtToast.makeNeutralToast(fragmentActivity, string).show();
                    return;
                }
                if (user != null) {
                    holder.m2(holder.k, user, null);
                    String str = holder.U;
                    if (!TextUtils.isEmpty("message_forward") && TextUtils.equals("message_forward", "message")) {
                        holder.t2(user, "follow_card", "message_forward", str, enterMethod, null);
                    } else {
                        holder.t2(user, "", "message_forward", str, enterMethod, null);
                    }
                }
            }
        }
    }), TuplesKt.to(NoticeDelegateActionTransmitType.DEFAULT, new C2242541CjB()));

    public static C2242541CjB LIZ(NoticeDelegateActionTransmitType noticeDelegateActionTransmitType) {
        C2242541CjB c2242541CjB = LIZ.get(noticeDelegateActionTransmitType);
        if (c2242541CjB == null) {
            return new C2242541CjB();
        }
        return c2242541CjB;
    }
}
