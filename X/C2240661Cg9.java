package X;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.CommentNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.DiggNotice;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cg9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2240661Cg9 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LJIILJJIL() {
        if (AnonymousClass1164.LIZIZ.LJIILLIIL().LIZ() && !C112O.LIZJ.getDisableBrowserRecord() && C114G.LIZIZ.LJII()) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LJIILIIL(BaseNotice baseNotice) {
        if (baseNotice == null || baseNotice.getType() != 433) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJ(BaseNotice baseNotice) {
        if (!LIZ(29, baseNotice) && !LIZ(30, baseNotice) && !LIZ(33, baseNotice)) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJFF(BaseNotice baseNotice) {
        if (baseNotice != null) {
            if (baseNotice.getType() == 33 || baseNotice.getType() == 98) {
                return true;
            }
            return false;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LJI(BaseNotice baseNotice) {
        C2242301Cin interactiveGeneralNoticeStruct;
        if (baseNotice == null || baseNotice.getInteractiveGeneralNoticeStruct() == null || (interactiveGeneralNoticeStruct = baseNotice.getInteractiveGeneralNoticeStruct()) == null || interactiveGeneralNoticeStruct.LJIIZILJ() != 2) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJIIIIZZ(BaseNotice baseNotice) {
        CommentNotice commentNotice;
        if (baseNotice == null || baseNotice.getCommentNotice() == null || (commentNotice = baseNotice.getCommentNotice()) == null || !commentNotice.isMineComment()) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJIIL(BaseNotice baseNotice) {
        if (!LJI(baseNotice) && !LJIILIIL(baseNotice)) {
            if (LJIILL(baseNotice) && LJIILJJIL()) {
                return true;
            }
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJIILL(BaseNotice baseNotice) {
        if (baseNotice == null || baseNotice.getType() != 95 || baseNotice.getViewNotice() == null) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final String LIZJ(BaseNotice baseNotice) {
        C2242301Cin c2242301Cin;
        String strLJIIIIZZ;
        String strLJIIIIZZ2 = null;
        if (baseNotice != null) {
            c2242301Cin = baseNotice.interactiveGeneralNoticeStruct;
        } else {
            c2242301Cin = null;
        }
        String queryParameter = "";
        if (c2242301Cin != null) {
            C2242301Cin c2242301Cin2 = baseNotice.interactiveGeneralNoticeStruct;
            if (c2242301Cin2 != null) {
                strLJIIIIZZ = c2242301Cin2.LJIIIIZZ();
            } else {
                strLJIIIIZZ = null;
            }
            if (strLJIIIIZZ != null) {
                try {
                    C2242301Cin c2242301Cin3 = baseNotice.interactiveGeneralNoticeStruct;
                    if (c2242301Cin3 != null) {
                        strLJIIIIZZ2 = c2242301Cin3.LJIIIIZZ();
                    }
                    queryParameter = Uri.parse(strLJIIIIZZ2).getQueryParameter("id");
                    return queryParameter;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.soc.ut.not45", "gfol2idfbasnot", "java/lang/Exception", ProfileManager.VERSION);
                    CrashlyticsWrapper.log(e.toString());
                }
            }
        }
        return queryParameter;
    }

    @JvmStatic
    public static final boolean LJII(BaseNotice baseNotice) {
        String awemeId;
        String awemeId2 = null;
        if (baseNotice != null) {
            awemeId = baseNotice.getAwemeId();
        } else {
            awemeId = null;
        }
        if (!TextUtils.isEmpty(awemeId)) {
            if (baseNotice != null) {
                awemeId2 = baseNotice.getAwemeId();
            }
            if (!Intrinsics.areEqual(awemeId2, "0")) {
                return false;
            }
            return true;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJIIJJI(BaseNotice baseNotice) {
        C2242301Cin interactiveGeneralNoticeStruct;
        if (baseNotice == null || baseNotice.getType() != 516 || !LJII(baseNotice) || baseNotice.getInteractiveGeneralNoticeStruct() == null || (interactiveGeneralNoticeStruct = baseNotice.getInteractiveGeneralNoticeStruct()) == null || interactiveGeneralNoticeStruct.LJIIZILJ() != 1) {
            return false;
        }
        return true;
    }

    public static User LIZIZ(BaseNotice baseNotice) {
        CommentNotice commentNotice;
        if (baseNotice == null) {
            return null;
        }
        if (baseNotice.getType() != 31 && ((commentNotice = baseNotice.getCommentNotice()) == null || !commentNotice.isMineComment())) {
            return null;
        }
        CommentNotice commentNoticeLIZLLL = C2242311Cio.LIZLLL(baseNotice);
        if (commentNoticeLIZLLL != null) {
            if (C2242311Cio.LJII(baseNotice) == 24 && commentNoticeLIZLLL.getAweme() != null) {
                Aweme aweme = commentNoticeLIZLLL.getAweme();
                if (aweme == null) {
                    return null;
                }
                return aweme.getAuthor();
            }
            if (LJ(baseNotice)) {
                List<User> users = commentNoticeLIZLLL.getUsers();
                if (users == null) {
                    return null;
                }
                return (User) CollectionsKt___CollectionsKt.firstOrNull((List) users);
            }
            return commentNoticeLIZLLL.getUser();
        }
        C2242301Cin c2242301Cin = baseNotice.interactiveGeneralNoticeStruct;
        if (c2242301Cin == null) {
            return null;
        }
        return c2242301Cin.getUser();
    }

    @JvmStatic
    public static final boolean LJIIIZ(BaseNotice baseNotice) {
        DiggNotice diggNotice;
        Integer numValueOf;
        if (baseNotice == null || baseNotice.getDiggNotice() == null || baseNotice.getType() != 41 || (diggNotice = baseNotice.getDiggNotice()) == null || (numValueOf = Integer.valueOf(diggNotice.getDiggType())) == null) {
            return false;
        }
        if (numValueOf.intValue() != 1 && numValueOf.intValue() != 2 && numValueOf.intValue() != 3 && numValueOf.intValue() != 4 && numValueOf.intValue() != 5 && numValueOf.intValue() != 6 && numValueOf.intValue() != 7 && numValueOf.intValue() != 8 && numValueOf.intValue() != 9 && numValueOf.intValue() != 10 && numValueOf.intValue() != 15 && numValueOf.intValue() != 16) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJIIJ(BaseNotice baseNotice) {
        C2242301Cin interactiveGeneralNoticeStruct;
        if (baseNotice != null) {
            if (LJII(baseNotice) || baseNotice.getInteractiveGeneralNoticeStruct() == null || (interactiveGeneralNoticeStruct = baseNotice.getInteractiveGeneralNoticeStruct()) == null || interactiveGeneralNoticeStruct.LJIIZILJ() != 1) {
                if (!LJII(baseNotice) && baseNotice.getInteractiveGeneralNoticeStruct() == null && !LJIILIIL(baseNotice) && !LJIILL(baseNotice) && !LJIIIIZZ(baseNotice)) {
                    DiggNotice diggNotice = baseNotice.getDiggNotice();
                    if (diggNotice != null && diggNotice.getDiggType() == 18) {
                        return false;
                    }
                } else {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0069  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LIZLLL(com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice r5) {
        /*
            if (r5 == 0) goto L65
            com.ss.android.ugc.aweme.socialnotice.bean.AtMe r0 = r5.getAtMe()
            if (r0 == 0) goto L65
            java.util.List r0 = r0.getEffectIds()
        Lc:
            boolean r0 = X.C410370FwG.LIZ(r0)
            java.lang.String r4 = ""
            if (r0 != 0) goto L84
            r2 = 0
            if (r5 == 0) goto L84
            com.ss.android.ugc.aweme.socialnotice.bean.AtMe r0 = r5.getAtMe()
            if (r0 == 0) goto L69
            java.util.List r0 = r0.getEffectIds()
            if (r0 == 0) goto L69
            int r1 = r0.size()
            r0 = 1
            if (r1 <= r0) goto L67
            if (r5 == 0) goto L84
            com.ss.android.ugc.aweme.socialnotice.bean.AtMe r0 = r5.getAtMe()
            if (r0 == 0) goto L84
            java.util.List r0 = r0.getEffectIds()
            if (r0 == 0) goto L84
            java.util.Iterator r3 = r0.iterator()
        L3c:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L84
            java.lang.Object r2 = r3.next()
            int r0 = r4.length()
            if (r0 != 0) goto L51
            java.lang.String r4 = java.lang.String.valueOf(r2)
            goto L3c
        L51:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r4)
            r0 = 44
            r1.append(r0)
            r1.append(r2)
            java.lang.String r4 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            goto L3c
        L65:
            r0 = 0
            goto Lc
        L67:
            if (r5 == 0) goto L84
        L69:
            com.ss.android.ugc.aweme.socialnotice.bean.AtMe r0 = r5.getAtMe()
            if (r0 == 0) goto L84
            java.util.List r0 = r0.getEffectIds()
            if (r0 == 0) goto L84
            java.lang.Object r0 = r0.get(r2)
            java.lang.Long r0 = (java.lang.Long) r0
            if (r0 == 0) goto L84
            java.lang.String r0 = r0.toString()
            if (r0 == 0) goto L84
            return r0
        L84:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2240661Cg9.LIZLLL(com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice):java.lang.String");
    }

    public static boolean LIZ(int i, BaseNotice baseNotice) {
        C2242301Cin c2242301Cin;
        List<User> users;
        if (baseNotice == null) {
            return false;
        }
        CommentNotice commentNotice = baseNotice.getCommentNotice();
        if (commentNotice != null) {
            if (commentNotice.getCommentType() != i || (users = commentNotice.getUsers()) == null || !(!users.isEmpty())) {
                return false;
            }
            return true;
        }
        if (baseNotice.getType() != 31 || (c2242301Cin = baseNotice.interactiveGeneralNoticeStruct) == null || c2242301Cin.LJJIIZ() != i) {
            return false;
        }
        return true;
    }
}
