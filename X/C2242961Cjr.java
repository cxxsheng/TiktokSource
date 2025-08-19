package X;

import android.net.Uri;
import android.view.View;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.model.LightInteractiveReplyParams;
import com.ss.android.ugc.aweme.im.service.service.EntryLightInteractionConf;
import com.ss.android.ugc.aweme.im.service.service.ILightInteractionService;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.socialnotice.bean.AtMe;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.CommentNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.DiggNotice;
import com.ss.android.ugc.aweme.socialnotice.innerpush.SocialNotificationContent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cjr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2242961Cjr {
    public static final /* synthetic */ int LIZ = 0;

    public static Comment LIZ(BaseNotice baseNotice) {
        CommentNotice commentNoticeLJIIIZ;
        Comment comment;
        if (baseNotice != null) {
            AtMe atMe = baseNotice.getAtMe();
            if (atMe == null || (comment = atMe.getComment()) == null) {
                C2242301Cin c2242301Cin = baseNotice.interactiveGeneralNoticeStruct;
                if (c2242301Cin != null && (commentNoticeLJIIIZ = c2242301Cin.LJIIIZ()) != null) {
                    return commentNoticeLJIIIZ.getComment();
                }
                return null;
            }
            return comment;
        }
        return null;
    }

    public static Integer LIZIZ(BaseNotice baseNotice) {
        int iLJJIIZ;
        if (baseNotice != null) {
            AtMe atMe = baseNotice.getAtMe();
            if (atMe != null) {
                iLJJIIZ = atMe.getSubType();
            } else {
                C2242301Cin c2242301Cin = baseNotice.interactiveGeneralNoticeStruct;
                if (c2242301Cin != null) {
                    iLJJIIZ = c2242301Cin.LJJIIZ();
                } else {
                    return null;
                }
            }
            return Integer.valueOf(iLJJIIZ);
        }
        return null;
    }

    public static boolean LIZJ(SocialNotificationContent content) {
        Intrinsics.checkNotNullParameter(content, "content");
        String pushType = content.getPushType();
        if (pushType == null) {
            return false;
        }
        switch (pushType.hashCode()) {
            case -914629680:
                if (!pushType.equals("digg_mention")) {
                    return false;
                }
                return true;
            case -250286814:
                if (!pushType.equals("digg_recommend")) {
                    return false;
                }
                return true;
            case 3083301:
                if (!pushType.equals("digg")) {
                    return false;
                }
                return true;
            case 950345194:
                if (!pushType.equals("mention")) {
                    return false;
                }
                return true;
            case 950398559:
                if (!pushType.equals(UGCMonitor.EVENT_COMMENT)) {
                    return false;
                }
                return true;
            default:
                return false;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.feed.model.Aweme LIZLLL(com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice r2, java.lang.String r3) {
        /*
            r1 = 0
            if (r2 != 0) goto L4
            return r1
        L4:
            if (r3 == 0) goto Ld
            int r0 = r3.hashCode()
            switch(r0) {
                case -914629680: goto L52;
                case -250286814: goto L41;
                case 3083301: goto L38;
                case 950345194: goto L1b;
                case 950398559: goto Le;
                default: goto Ld;
            }
        Ld:
            return r1
        Le:
            java.lang.String r0 = "comment"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto Ld
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = X.C2242311Cio.LIZIZ(r2)
            return r1
        L1b:
            java.lang.String r0 = "mention"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto Ld
            com.ss.android.ugc.aweme.socialnotice.bean.AtMe r0 = r2.getAtMe()
            if (r0 == 0) goto L2f
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            if (r0 != 0) goto L70
        L2f:
            X.1Cin r0 = r2.interactiveGeneralNoticeStruct
            if (r0 == 0) goto Ld
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r0.getAweme()
            return r1
        L38:
            java.lang.String r0 = "digg"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L5b
            return r1
        L41:
            java.lang.String r0 = "digg_recommend"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto Ld
            X.1Cin r0 = r2.interactiveGeneralNoticeStruct
            if (r0 == 0) goto Ld
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r0.getAweme()
            return r1
        L52:
            java.lang.String r0 = "digg_mention"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L5b
            return r1
        L5b:
            com.ss.android.ugc.aweme.socialnotice.bean.DiggNotice r0 = r2.getDiggNotice()
            if (r0 == 0) goto L67
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            if (r0 != 0) goto L70
        L67:
            X.1Cin r0 = r2.interactiveGeneralNoticeStruct
            if (r0 == 0) goto Ld
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r0.getAweme()
            return r1
        L70:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2242961Cjr.LIZLLL(com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice, java.lang.String):com.ss.android.ugc.aweme.feed.model.Aweme");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008f A[PHI: r2
      0x008f: PHI (r2v6 com.ss.android.ugc.aweme.profile.model.User) = 
      (r2v3 com.ss.android.ugc.aweme.profile.model.User)
      (r2v5 com.ss.android.ugc.aweme.profile.model.User)
      (r2v7 com.ss.android.ugc.aweme.profile.model.User)
     binds: [B:40:0x0072, B:25:0x0043, B:49:0x008d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.profile.model.User LJ(com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice r4, java.lang.String r5) {
        /*
            r3 = 0
            if (r4 != 0) goto L4
            return r3
        L4:
            r1 = 0
            if (r5 == 0) goto Le
            int r0 = r5.hashCode()
            switch(r0) {
                case -914629680: goto L57;
                case -250286814: goto L7d;
                case 3083301: goto L4e;
                case 950345194: goto L31;
                case 950398559: goto Lf;
                default: goto Le;
            }
        Le:
            return r3
        Lf:
            java.lang.String r0 = "comment"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto Le
            com.ss.android.ugc.aweme.socialnotice.bean.CommentNotice r0 = X.C2242311Cio.LIZLLL(r4)
            if (r0 == 0) goto L22
            com.ss.android.ugc.aweme.profile.model.User r2 = r0.getUser()
            goto L8d
        L22:
            boolean r0 = X.C2242311Cio.LJIIIIZZ(r4)
            if (r0 == 0) goto Le
            X.1Cin r0 = r4.interactiveGeneralNoticeStruct
            if (r0 == 0) goto Le
            com.ss.android.ugc.aweme.profile.model.User r2 = r0.getUser()
            goto L8d
        L31:
            java.lang.String r0 = "mention"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto Le
            com.ss.android.ugc.aweme.socialnotice.bean.AtMe r0 = r4.getAtMe()
            if (r0 == 0) goto L45
            com.ss.android.ugc.aweme.profile.model.User r2 = r0.getUser()
            if (r2 != 0) goto L8f
        L45:
            X.1Cin r0 = r4.interactiveGeneralNoticeStruct
            if (r0 == 0) goto Le
            com.ss.android.ugc.aweme.profile.model.User r2 = r0.getUser()
            goto L8d
        L4e:
            java.lang.String r0 = "digg"
            boolean r0 = r5.equals(r0)
            if (r0 != 0) goto L60
            return r3
        L57:
            java.lang.String r0 = "digg_mention"
            boolean r0 = r5.equals(r0)
            if (r0 != 0) goto L60
            return r3
        L60:
            com.ss.android.ugc.aweme.socialnotice.bean.DiggNotice r0 = r4.getDiggNotice()
            if (r0 == 0) goto L74
            java.util.List r0 = r0.getUsers()
            if (r0 == 0) goto L74
            java.lang.Object r2 = r0.get(r1)
            com.ss.android.ugc.aweme.profile.model.User r2 = (com.ss.android.ugc.aweme.profile.model.User) r2
            if (r2 != 0) goto L8f
        L74:
            X.1Cin r0 = r4.interactiveGeneralNoticeStruct
            if (r0 == 0) goto Le
            com.ss.android.ugc.aweme.profile.model.User r2 = r0.getUser()
            goto L8d
        L7d:
            java.lang.String r0 = "digg_recommend"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto Le
            X.1Cin r0 = r4.interactiveGeneralNoticeStruct
            if (r0 == 0) goto Le
            com.ss.android.ugc.aweme.profile.model.User r2 = r0.getUser()
        L8d:
            if (r2 == 0) goto Le
        L8f:
            boolean r1 = X.C19315810an.LIZJ(r2)
            r0 = 1
            if (r1 != r0) goto Le
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2242961Cjr.LJ(com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice, java.lang.String):com.ss.android.ugc.aweme.profile.model.User");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static void LJFF(EntryLightInteractionConf entryLightInteractionConf, BaseNotice baseNotice, String str, View view, View view2) {
        Integer numLIZIZ;
        Integer numLIZIZ2;
        String cid;
        String strLJIIJ;
        String strLJIIIIZZ;
        String schemaUrl;
        DiggNotice diggNotice;
        C2242301Cin c2242301Cin;
        if (entryLightInteractionConf == null || baseNotice == null) {
            return;
        }
        LightInteractiveReplyParams lightInteractiveReplyParams = new LightInteractiveReplyParams();
        User userLJ = LJ(baseNotice, str);
        Aweme awemeLIZLLL = LIZLLL(baseNotice, str);
        if (userLJ != null && awemeLIZLLL != null) {
            String uid = userLJ.getUid();
            String str2 = "";
            if (uid == null) {
                uid = "";
            }
            lightInteractiveReplyParams.setUid(uid);
            lightInteractiveReplyParams.setAweme(awemeLIZLLL);
            if (str == null) {
                return;
            }
            switch (str.hashCode()) {
                case -914629680:
                    if (!str.equals("digg_mention")) {
                    }
                    lightInteractiveReplyParams.setShareType(0);
                    lightInteractiveReplyParams.setEnterMethod("like_notice_push");
                    diggNotice = baseNotice.getDiggNotice();
                    if ((diggNotice == null && diggNotice.getDiggType() == 3) || (baseNotice.getType() == 41 && (c2242301Cin = baseNotice.interactiveGeneralNoticeStruct) != null && c2242301Cin.LJJIIZ() == 3)) {
                        lightInteractiveReplyParams.setFromType(1);
                    } else {
                        lightInteractiveReplyParams.setFromType(0);
                    }
                    lightInteractiveReplyParams.setNoticeId(baseNotice.getNid());
                    lightInteractiveReplyParams.setEnterFrom("message");
                    ILightInteractionService interactionService = IMProxy.get().getInteractionService();
                    C1735060v8v c1735060v8v = new C1735060v8v();
                    c1735060v8v.LJFF(entryLightInteractionConf);
                    c1735060v8v.LJIILIIL(lightInteractiveReplyParams.getUid());
                    c1735060v8v.LJI(new C1734970v8m(lightInteractiveReplyParams.getEnterMethod(), lightInteractiveReplyParams.getEnterFrom(), lightInteractiveReplyParams));
                    c1735060v8v.LJII(new C1382170lxk(false, lightInteractiveReplyParams.getNoticeId()));
                    c1735060v8v.LIZIZ(new C1737590vD0(view, view2));
                    interactionService.LIZJ(c1735060v8v.LIZ());
                    break;
                case -250286814:
                    if (str.equals("digg_recommend")) {
                        lightInteractiveReplyParams.setShareType(0);
                        lightInteractiveReplyParams.setEnterMethod("like_notice_push");
                        lightInteractiveReplyParams.setFromType(0);
                        lightInteractiveReplyParams.setNoticeId(baseNotice.getNid());
                        lightInteractiveReplyParams.setEnterFrom("message");
                        ILightInteractionService interactionService2 = IMProxy.get().getInteractionService();
                        C1735060v8v c1735060v8v2 = new C1735060v8v();
                        c1735060v8v2.LJFF(entryLightInteractionConf);
                        c1735060v8v2.LJIILIIL(lightInteractiveReplyParams.getUid());
                        c1735060v8v2.LJI(new C1734970v8m(lightInteractiveReplyParams.getEnterMethod(), lightInteractiveReplyParams.getEnterFrom(), lightInteractiveReplyParams));
                        c1735060v8v2.LJII(new C1382170lxk(false, lightInteractiveReplyParams.getNoticeId()));
                        c1735060v8v2.LIZIZ(new C1737590vD0(view, view2));
                        interactionService2.LIZJ(c1735060v8v2.LIZ());
                        break;
                    }
                    break;
                case 3083301:
                    if (!str.equals("digg")) {
                    }
                    lightInteractiveReplyParams.setShareType(0);
                    lightInteractiveReplyParams.setEnterMethod("like_notice_push");
                    diggNotice = baseNotice.getDiggNotice();
                    if (diggNotice == null) {
                        lightInteractiveReplyParams.setFromType(0);
                        break;
                    } else {
                        lightInteractiveReplyParams.setFromType(0);
                    }
                    lightInteractiveReplyParams.setNoticeId(baseNotice.getNid());
                    lightInteractiveReplyParams.setEnterFrom("message");
                    ILightInteractionService interactionService22 = IMProxy.get().getInteractionService();
                    C1735060v8v c1735060v8v22 = new C1735060v8v();
                    c1735060v8v22.LJFF(entryLightInteractionConf);
                    c1735060v8v22.LJIILIIL(lightInteractiveReplyParams.getUid());
                    c1735060v8v22.LJI(new C1734970v8m(lightInteractiveReplyParams.getEnterMethod(), lightInteractiveReplyParams.getEnterFrom(), lightInteractiveReplyParams));
                    c1735060v8v22.LJII(new C1382170lxk(false, lightInteractiveReplyParams.getNoticeId()));
                    c1735060v8v22.LIZIZ(new C1737590vD0(view, view2));
                    interactionService22.LIZJ(c1735060v8v22.LIZ());
                    break;
                case 950345194:
                    if (str.equals("mention")) {
                        lightInteractiveReplyParams.setEnterMethod("mention_notice_push");
                        Integer numLIZIZ3 = LIZIZ(baseNotice);
                        if ((numLIZIZ3 != null && numLIZIZ3.intValue() == 1) || ((numLIZIZ = LIZIZ(baseNotice)) != null && numLIZIZ.intValue() == 6)) {
                            lightInteractiveReplyParams.setFromType(0);
                        } else {
                            Integer numLIZIZ4 = LIZIZ(baseNotice);
                            if ((numLIZIZ4 != null && numLIZIZ4.intValue() == 2) || ((numLIZIZ2 = LIZIZ(baseNotice)) != null && numLIZIZ2.intValue() == 5)) {
                                lightInteractiveReplyParams.setFromType(1);
                                Comment commentLIZ = LIZ(baseNotice);
                                if (commentLIZ != null) {
                                    cid = commentLIZ.getCid();
                                } else {
                                    cid = null;
                                }
                                if (IMExtensionsKt.isNonNullOrEmpty(cid)) {
                                    lightInteractiveReplyParams.setComment(LIZ(baseNotice));
                                } else {
                                    Comment comment = new Comment();
                                    AtMe atMe = baseNotice.getAtMe();
                                    if (atMe == null || (strLJIIJ = atMe.getContent()) == null) {
                                        C2242301Cin c2242301Cin2 = baseNotice.interactiveGeneralNoticeStruct;
                                        if (c2242301Cin2 != null) {
                                            strLJIIJ = c2242301Cin2.LJIIJ();
                                        } else {
                                            strLJIIJ = null;
                                        }
                                    }
                                    comment.setText(strLJIIJ);
                                    AtMe atMe2 = baseNotice.getAtMe();
                                    if (atMe2 != null && (schemaUrl = atMe2.getSchemaUrl()) != null) {
                                        str2 = schemaUrl;
                                    } else {
                                        C2242301Cin c2242301Cin3 = baseNotice.interactiveGeneralNoticeStruct;
                                        if (c2242301Cin3 != null && (strLJIIIIZZ = c2242301Cin3.LJIIIIZZ()) != null) {
                                            str2 = strLJIIIIZZ;
                                        }
                                    }
                                    comment.setCid(Uri.parse(str2).getQueryParameter("cid"));
                                    lightInteractiveReplyParams.setComment(comment);
                                }
                            }
                        }
                        lightInteractiveReplyParams.setShareType(2);
                        lightInteractiveReplyParams.setNoticeId(baseNotice.getNid());
                        lightInteractiveReplyParams.setEnterFrom("message");
                        ILightInteractionService interactionService222 = IMProxy.get().getInteractionService();
                        C1735060v8v c1735060v8v222 = new C1735060v8v();
                        c1735060v8v222.LJFF(entryLightInteractionConf);
                        c1735060v8v222.LJIILIIL(lightInteractiveReplyParams.getUid());
                        c1735060v8v222.LJI(new C1734970v8m(lightInteractiveReplyParams.getEnterMethod(), lightInteractiveReplyParams.getEnterFrom(), lightInteractiveReplyParams));
                        c1735060v8v222.LJII(new C1382170lxk(false, lightInteractiveReplyParams.getNoticeId()));
                        c1735060v8v222.LIZIZ(new C1737590vD0(view, view2));
                        interactionService222.LIZJ(c1735060v8v222.LIZ());
                        break;
                    }
                    break;
                case 950398559:
                    if (str.equals(UGCMonitor.EVENT_COMMENT)) {
                        lightInteractiveReplyParams.setShareType(1);
                        lightInteractiveReplyParams.setEnterMethod("comment_notice_push");
                        if (C2242311Cio.LJIIJ(baseNotice)) {
                            lightInteractiveReplyParams.setFromType(1);
                        } else {
                            lightInteractiveReplyParams.setFromType(0);
                        }
                        lightInteractiveReplyParams.setComment(C2242311Cio.LIZJ(baseNotice));
                        lightInteractiveReplyParams.setNoticeId(baseNotice.getNid());
                        lightInteractiveReplyParams.setEnterFrom("message");
                        ILightInteractionService interactionService2222 = IMProxy.get().getInteractionService();
                        C1735060v8v c1735060v8v2222 = new C1735060v8v();
                        c1735060v8v2222.LJFF(entryLightInteractionConf);
                        c1735060v8v2222.LJIILIIL(lightInteractiveReplyParams.getUid());
                        c1735060v8v2222.LJI(new C1734970v8m(lightInteractiveReplyParams.getEnterMethod(), lightInteractiveReplyParams.getEnterFrom(), lightInteractiveReplyParams));
                        c1735060v8v2222.LJII(new C1382170lxk(false, lightInteractiveReplyParams.getNoticeId()));
                        c1735060v8v2222.LIZIZ(new C1737590vD0(view, view2));
                        interactionService2222.LIZJ(c1735060v8v2222.LIZ());
                        break;
                    }
                    break;
            }
        }
    }
}
