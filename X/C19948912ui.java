package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BitRate;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.utils.FeedUnreadIndexHolder;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12ui, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19948912ui {
    public static long LIZ;
    public static String LIZIZ = "";
    public static String LIZJ = "";
    public static String LIZLLL = "";
    public static String LJ = "";
    public static String LJFF = "";
    public static IRequestIdService LJI;
    public static boolean LJII;

    public static String LJFF() {
        return LIZJ;
    }

    public static String LJI() {
        return LIZIZ;
    }

    public static String LJII() {
        return LIZLLL;
    }

    public static long LJIIIIZZ() {
        return LIZ;
    }

    public static String LJIIIZ() {
        return LJFF;
    }

    public static String LJIIJ() {
        return LJ;
    }

    public static Aweme LJ() {
        MLCommonService.Companion.getClass();
        InterfaceC19890612lJ awemeAdapter = C03W1.LIZ.getAwemeAdapter();
        if (awemeAdapter != null) {
            return ((C19895012m1) awemeAdapter).LIZLLL();
        }
        return null;
    }

    public static int LIZJ() {
        String aid;
        MLCommonService.Companion.getClass();
        InterfaceC19890612lJ awemeAdapter = C03W1.LIZ.getAwemeAdapter();
        if (awemeAdapter != null) {
            C19895012m1 c19895012m1 = (C19895012m1) awemeAdapter;
            int iLIZJ = c19895012m1.LIZJ();
            if (C20011013Bh.LIZ) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getAwemeFeedsIndex aid:");
                Aweme awemeLIZIZ = c19895012m1.LIZIZ(c19895012m1.LIZJ());
                if (awemeLIZIZ != null) {
                    aid = awemeLIZIZ.getAid();
                } else {
                    aid = null;
                }
                sb.append(aid);
                sb.append(" feedIndex:");
                sb.append(iLIZJ);
                sb.append(" it.getItemCount:");
                sb.append(c19895012m1.LJ());
                sb.append(' ');
                StringBuilderCache.release(sb);
            }
            return iLIZJ;
        }
        return 0;
    }

    public static int LIZLLL() {
        String aid;
        MLCommonService.Companion.getClass();
        InterfaceC19890612lJ awemeAdapter = C03W1.LIZ.getAwemeAdapter();
        if (awemeAdapter != null) {
            C19895012m1 c19895012m1 = (C19895012m1) awemeAdapter;
            int iLJ = c19895012m1.LJ() - c19895012m1.LIZJ();
            if (C20011013Bh.LIZ) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getAwemeFeedsRemain aid:");
                Aweme awemeLIZIZ = c19895012m1.LIZIZ(c19895012m1.LIZJ());
                if (awemeLIZIZ != null) {
                    aid = awemeLIZIZ.getAid();
                } else {
                    aid = null;
                }
                sb.append(aid);
                sb.append(" feedRemain:");
                sb.append(iLJ);
                sb.append(" it.getItemCount:");
                sb.append(c19895012m1.LJ());
                sb.append(" it.getCurIndex:");
                sb.append(c19895012m1.LIZJ());
                StringBuilderCache.release(sb);
            }
            return iLJ;
        }
        return 0;
    }

    public static void LJIILJJIL(String str) {
        LIZJ = str;
    }

    public static void LJIILL(String str) {
        LIZIZ = str;
    }

    public static void LJIILLIIL(String str) {
        LIZLLL = str;
    }

    public static void LJIIZILJ(long j) {
        LIZ = j;
    }

    public static void LJIJ(String str) {
        LJFF = str;
    }

    public static void LJIJI(String str) {
        LJ = str;
    }

    public static Aweme LIZ(String str) {
        if (!TextUtils.isEmpty(str)) {
            MLCommonService.Companion.getClass();
            InterfaceC19890612lJ awemeAdapter = C03W1.LIZ.getAwemeAdapter();
            if (awemeAdapter != null) {
                return ((C19895012m1) awemeAdapter).LIZ(str);
            }
            return null;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static long LJIILIIL(org.json.JSONObject r5) {
        /*
            long r3 = com.ss.android.ugc.aweme.ml.common.MLConstants.LJIIL
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L46
            if (r5 == 0) goto L29
            java.lang.String r0 = "group_id"
            java.lang.Object r0 = r5.opt(r0)     // Catch: java.lang.Exception -> L1d
            if (r0 == 0) goto L29
            java.lang.String r1 = r0.toString()     // Catch: java.lang.Exception -> L1d
            int r0 = r1.length()     // Catch: java.lang.Exception -> L1d
            if (r0 <= 0) goto L29
            goto L30
        L1d:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.ml.ut.mla"
            java.lang.String r0 = "gawid"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L29:
            long r2 = java.lang.System.currentTimeMillis()
            long r0 = com.ss.android.ugc.aweme.ml.common.MLConstants.LJIIL
            goto L44
        L30:
            java.lang.String r0 = com.ss.android.ugc.aweme.ml.common.MLConstants.LJIILIIL
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L29
            X.12tC r0 = X.C19939612tD.LJ(r1)
            if (r0 == 0) goto L29
            long r2 = java.lang.System.currentTimeMillis()
            long r0 = r0.LJI
        L44:
            long r2 = r2 - r0
            return r2
        L46:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19948912ui.LJIILIIL(org.json.JSONObject):long");
    }

    public static Pair LIZIZ(Aweme aweme) {
        Video video;
        List<BitRate> bitRate;
        String nickname;
        if (aweme != null && (video = aweme.getVideo()) != null && (bitRate = video.getBitRate()) != null) {
            try {
                ArrayList arrayList = new ArrayList(bitRate);
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    String urlKey = ((BitRate) arrayList.get(i)).getUrlKey();
                    if (urlKey != null) {
                        long jLJJIJIIJI = C13U1.LIZ().LJJIJIIJI(urlKey);
                        if (jLJJIJIIJI > 0) {
                            long jLJJIZ = C13U1.LIZ().LJJIZ(urlKey);
                            if (C20011013Bh.LIZ) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("getAwemeCacheSize size=");
                                sb.append(jLJJIJIIJI);
                                sb.append(" aid:");
                                sb.append(aweme.getAid());
                                sb.append('-');
                                User author = aweme.getAuthor();
                                if (author != null) {
                                    nickname = author.getNickname();
                                } else {
                                    nickname = null;
                                }
                                sb.append(nickname);
                                sb.append(" urlKey:");
                                sb.append(urlKey);
                                sb.append(" videoSize:");
                                sb.append(jLJJIZ);
                                StringBuilderCache.release(sb);
                            }
                            return new Pair(Long.valueOf(jLJJIJIIJI), Long.valueOf(jLJJIZ));
                        }
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.ut.mlf", "gawcasi", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return new Pair(0L, 0L);
    }

    public static int LJIIL(List list, List list2) {
        if (list2 != null && list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (list2.contains(it.next())) {
                    return 1;
                }
            }
            return 0;
        }
        return 0;
    }

    public static List LJIIJJI(String enterType, boolean z) {
        boolean z2;
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(enterType, "enterType");
        FeedUnreadIndexHolder.LIZ.getClass();
        int iLIZLLL = FeedUnreadIndexHolder.LIZLLL(enterType);
        List listLIZIZ = FeedUnreadIndexHolder.LIZIZ(enterType);
        if (listLIZIZ != null && !listLIZIZ.isEmpty()) {
            z2 = false;
        } else {
            z2 = true;
        }
        Object obj = null;
        if (z2 || iLIZLLL >= listLIZIZ.size()) {
            return null;
        }
        try {
            if (!z) {
                objCreateFailure = listLIZIZ.subList(iLIZLLL, listLIZIZ.size());
            } else {
                objCreateFailure = listLIZIZ.subList(Math.max(iLIZLLL - 1, 0), listLIZIZ.size());
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.ut.mlf", "getUnreadFeedList", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (List) obj;
    }
}
