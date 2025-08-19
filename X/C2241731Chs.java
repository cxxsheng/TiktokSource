package X;

import androidx.core.view.MotionEventCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.socialnotice.bean.AtMe;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.CommentNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.DiggNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.VoteNotice;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.lang.reflect.Type;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Chs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2241731Chs {
    public static final /* synthetic */ int LIZ = 0;

    public static String LJFF(int i) {
        return i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 5 ? i != 8 ? i != 64 ? "" : "interaction" : "recommend" : "zanshang" : UGCMonitor.EVENT_COMMENT : "at" : "like" : "fans";
    }

    public static String LIZLLL(Aweme aweme) {
        if (aweme != null && aweme.isStory()) {
            if (aweme.getAwemeType() == 0) {
                return "fast_video";
            }
            return "fast_photo";
        }
        return UGCMonitor.TYPE_VIDEO;
    }

    public static Map LIZJ(BaseNotice baseNotice) {
        C2242301Cin interactiveGeneralNoticeStruct;
        Map<String, ? extends Map<String, String>> map = null;
        if (baseNotice != null && (interactiveGeneralNoticeStruct = baseNotice.getInteractiveGeneralNoticeStruct()) != null) {
            try {
                map = (Map) GsonUtil.getGson().fromJson(interactiveGeneralNoticeStruct.LJJIFFI(), (Type) Map.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.soc.ut.not9", "des2normp", "java/lang/Exception", ProfileManager.VERSION);
            }
            interactiveGeneralNoticeStruct.f4651t = map;
        }
        return map;
    }

    public static String LJII(BaseNotice baseNotice) {
        Aweme aweme;
        int i;
        C14GB c14gbLIZ = C2240821CgP.LIZ(baseNotice);
        if (c14gbLIZ == null || (aweme = c14gbLIZ.getAweme()) == null) {
            return null;
        }
        if (!C21629519e6.LJJJJ(aweme)) {
            i = 0;
        } else {
            i = aweme.specialImageInfo.imageType;
        }
        Integer numValueOf = Integer.valueOf(i);
        if (numValueOf.intValue() <= 0) {
            return null;
        }
        return numValueOf.toString();
    }

    @JvmStatic
    public static final String LJI(BaseNotice baseNotice) {
        Comment comment;
        Aweme aliasAweme;
        Comment comment2;
        Aweme aliasAweme2;
        CommentNotice commentNotice;
        if (baseNotice != null && (commentNotice = baseNotice.getCommentNotice()) != null && commentNotice.isMineComment()) {
            return "comments_from_me";
        }
        switch (C2242311Cio.LJII(baseNotice)) {
            case MotionEventCompat.AXIS_GAS /* 22 */:
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
            case 26:
                return "video_reply_comment";
            case 24:
                return "top_comment";
            case MotionEventCompat.AXIS_TILT /* 25 */:
                if (baseNotice == null) {
                    return "video_reply_comment";
                }
                CommentNotice commentNotice2 = baseNotice.getCommentNotice();
                if (commentNotice2 != null && (comment2 = commentNotice2.getComment()) != null && (aliasAweme2 = comment2.getAliasAweme()) != null && aliasAweme2.getAwemeType() == 133) {
                    return "video_comment";
                }
                CommentNotice commentNotice3 = baseNotice.getCommentNotice();
                if (commentNotice3 == null || (comment = commentNotice3.getComment()) == null || (aliasAweme = comment.getAliasAweme()) == null || aliasAweme.getAwemeType() != 134) {
                    return "video_reply_comment";
                }
                return "video_comment";
            default:
                return UGCMonitor.EVENT_COMMENT;
        }
    }

    public static int LJIIIIZZ(BaseNotice notice) {
        Intrinsics.checkNotNullParameter(notice, "notice");
        if (notice.getCommentNotice() != null) {
            CommentNotice commentNotice = notice.getCommentNotice();
            if (commentNotice != null) {
                return commentNotice.getCommentType();
            }
            return -1;
        }
        if (notice.getAtMe() != null) {
            AtMe atMe = notice.getAtMe();
            if (atMe != null) {
                return atMe.getSubType();
            }
            return -1;
        }
        if (notice.getVoteNotice() != null) {
            VoteNotice voteNotice = notice.getVoteNotice();
            if (voteNotice != null) {
                return voteNotice.LJ();
            }
            return -1;
        }
        if (notice.getDiggNotice() != null) {
            DiggNotice diggNotice = notice.getDiggNotice();
            if (diggNotice != null) {
                return diggNotice.getDiggType();
            }
            return -1;
        }
        C2242301Cin c2242301Cin = notice.interactiveGeneralNoticeStruct;
        if (c2242301Cin != null) {
            return c2242301Cin.LJJIIZ();
        }
        return -1;
    }

    @JvmStatic
    public static final String LJ(BaseNotice baseNotice) {
        Integer numValueOf;
        if (baseNotice == null) {
            return "";
        }
        if (baseNotice.getCommentNotice() == null && baseNotice.getForwardNotice() == null) {
            if (baseNotice.getAtMe() != null) {
                return "at";
            }
            if (baseNotice.getVoteNotice() != null) {
                return "pollsticker";
            }
            if (baseNotice.getDiggNotice() != null) {
                DiggNotice diggNotice = baseNotice.getDiggNotice();
                if (diggNotice != null && (numValueOf = Integer.valueOf(diggNotice.getDiggType())) != null) {
                    if (numValueOf.intValue() == 11) {
                        return "like_avatar";
                    }
                    if (numValueOf.intValue() != 13 && numValueOf.intValue() != 14) {
                        if (numValueOf.intValue() == 15) {
                            return "mention_feedback";
                        }
                        return "like";
                    }
                    return "color_emotion_like";
                }
                return "like";
            }
            if (baseNotice.getRecommendNoticeStruct() != null) {
                return "follow_card";
            }
            if (baseNotice.getVisitorNoticeStruct() != null) {
                return "profile_visitor";
            }
            if (baseNotice.getViewNotice() != null) {
                return "view_history";
            }
            if (baseNotice.interactiveGeneralNoticeStruct != null) {
                if (baseNotice.getType() == 516) {
                    return "follow_favourite_folder";
                }
                String strLIZIZ = C1069970dqC.LIZIZ(baseNotice, "notification_message_inner_message", "account_type");
                if (strLIZIZ == null) {
                    return "";
                }
                return strLIZIZ;
            }
            int type = baseNotice.getType();
            if (type != 460) {
                if (type != 485) {
                    if (type != 519) {
                        return "";
                    }
                    return "sf_redpacket";
                }
                return "zanshang";
            }
            return "close_friends_mark";
        }
        return LJI(baseNotice);
    }

    @JvmStatic
    public static final void LIZIZ(BaseNotice baseNotice, C2241741Cht c2241741Cht) {
        Long lValueOf;
        String aid;
        User user;
        Aweme aweme;
        String nid;
        String uid = null;
        if (baseNotice != null && (nid = baseNotice.getNid()) != null) {
            lValueOf = Long.valueOf(Long.parseLong(nid));
        } else {
            lValueOf = null;
        }
        c2241741Cht.LJJ = lValueOf;
        C14GB c14gbLIZ = C2240821CgP.LIZ(baseNotice);
        if (c14gbLIZ != null && (aweme = c14gbLIZ.getAweme()) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        c2241741Cht.LJIIJ = aid;
        C14GB c14gbLIZ2 = C2240821CgP.LIZ(baseNotice);
        if (c14gbLIZ2 != null && (user = c14gbLIZ2.getUser()) != null) {
            uid = user.getUid();
        }
        c2241741Cht.LJIIIIZZ = uid;
    }

    @JvmStatic
    public static final void LJIIIZ(String clickType, String str, String str2) {
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("click_type", clickType);
        eventMapBuilderNewBuilder.appendParam("enter_from", "message");
        eventMapBuilderNewBuilder.appendParam("account_type", str2);
        eventMapBuilderNewBuilder.appendParam("to_user_id", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("message_label_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.socialnotice.utils.NotificationMobUtils", "com.ss.android.ugc.aweme.socialnotice.utils.NotificationMobUtils", "sendNoticeLabelClickEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0427  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0430  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZ(com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice r15, X.C2241741Cht r16, java.lang.String r17) {
        /*
            Method dump skipped, instructions count: 1494
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2241731Chs.LIZ(com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice, X.1Cht, java.lang.String):void");
    }
}
