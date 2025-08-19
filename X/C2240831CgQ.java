package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.socialnotice.bean.AtMe;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.CommentNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.DiggNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.ViewNoticeStruct;
import com.ss.android.ugc.aweme.socialnotice.bean.VoteNotice;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CgQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2240831CgQ {
    public static boolean LIZIZ(BaseNotice baseNotice) {
        List<User> listLJI;
        Comment comment;
        CommentNotice commentNotice = baseNotice.getCommentNotice();
        User user = null;
        if (commentNotice != null && (comment = commentNotice.getComment()) != null) {
            user = comment.getUser();
        }
        if (user != null) {
            return true;
        }
        VoteNotice voteNotice = baseNotice.getVoteNotice();
        if ((voteNotice != null && (listLJI = voteNotice.LJI()) != null && !listLJI.isEmpty()) || baseNotice.getForwardNotice() != null || baseNotice.getInteractiveGeneralNoticeStruct() != null) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ(BaseNotice baseNotice) {
        ViewNoticeStruct viewNotice;
        List<User> users;
        DiggNotice diggNotice = baseNotice.getDiggNotice();
        List<User> users2 = null;
        if (diggNotice != null) {
            users2 = diggNotice.getUsers();
        }
        if ((users2 == null || users2.isEmpty()) && (((viewNotice = baseNotice.getViewNotice()) == null || (users = viewNotice.getUsers()) == null || users.isEmpty()) && baseNotice.getVisitorNoticeStruct() == null && baseNotice.getInteractiveGeneralNoticeStruct() == null)) {
            return false;
        }
        return true;
    }

    public static List LIZ(int i, List list) {
        AtMe atMe;
        C2240851CgS recommendNoticeStruct;
        C2240851CgS recommendNoticeStruct2;
        C2240851CgS recommendNoticeStruct3;
        Intrinsics.checkNotNullParameter(list, "list");
        ArrayList arrayList = new ArrayList();
        for (InterfaceC2240841CgR interfaceC2240841CgR : new C194727110g().LIZ) {
            interfaceC2240841CgR.LIZIZ();
            list = interfaceC2240841CgR.LIZ(i, list);
        }
        if (list == null) {
            return new ArrayList();
        }
        for (BaseNotice baseNotice : list) {
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 5) {
                                if (i != 6) {
                                    if (i != 10 && i != 22) {
                                        if (i != 14) {
                                            if (i != 15) {
                                                if (i != 63) {
                                                    if (i != 64) {
                                                        if (baseNotice.getGeneralNoticeStruct() != null) {
                                                            arrayList.add(baseNotice);
                                                        }
                                                    }
                                                }
                                            } else if (baseNotice.interactiveGeneralNoticeStruct != null) {
                                                arrayList.add(baseNotice);
                                            }
                                        }
                                        if (LIZJ(baseNotice) || LIZIZ(baseNotice) || (((atMe = baseNotice.getAtMe()) != null && atMe.getUser() != null) || baseNotice.getInteractiveGeneralNoticeStruct() != null || ((recommendNoticeStruct = baseNotice.getRecommendNoticeStruct()) != null && recommendNoticeStruct.getUser() != null && (recommendNoticeStruct2 = baseNotice.getRecommendNoticeStruct()) != null && recommendNoticeStruct2.LIZIZ() != null && (recommendNoticeStruct3 = baseNotice.getRecommendNoticeStruct()) != null && recommendNoticeStruct3.LIZ() != null))) {
                                            arrayList.add(baseNotice);
                                        }
                                    }
                                } else if (baseNotice.getGeneralNoticeStruct() != null || baseNotice.interactiveGeneralNoticeStruct != null) {
                                    arrayList.add(baseNotice);
                                }
                            } else if (baseNotice.getInteractiveGeneralNoticeStruct() != null) {
                                arrayList.add(baseNotice);
                            }
                        } else if (LIZIZ(baseNotice)) {
                            arrayList.add(baseNotice);
                        }
                    } else {
                        AtMe atMe2 = baseNotice.getAtMe();
                        if ((atMe2 != null && atMe2.getUser() != null) || baseNotice.getInteractiveGeneralNoticeStruct() != null) {
                            arrayList.add(baseNotice);
                        }
                    }
                } else if (LIZJ(baseNotice)) {
                    arrayList.add(baseNotice);
                }
            }
            C1300550jq6.LIZ("filter_outdated_data", String.valueOf(i), null);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reach filter outdated data: detailType: ");
            sb.append(i);
            C20277214Fr.LIZJ(StringBuilderCache.release(sb));
        }
        return arrayList;
    }
}
