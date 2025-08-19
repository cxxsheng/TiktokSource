package X;

import Y.AOSubscribeS88S1100000_24;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.feed.AwemeStatsReportDiskCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.longvideo.VideoHighLightIds;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;

/* renamed from: X.1DgO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2266291DgO {
    public static C1087750eIs LIZ = null;
    public static String LIZIZ = null;
    public static String LIZJ = null;
    public static String LIZLLL = "";
    public static String LJ;
    public static String LJFF;
    public static Boolean LJI;
    public static String LJII;
    public static String LJIIIIZZ;
    public static String LJIIIZ;
    public static VideoHighLightIds LJIIJ;

    public static void LJ(C2266301DgP c2266301DgP) {
        c2266301DgP.LJJJLZIJ = AwemeStatsReportDiskCache.LIZ().getBoolean("AWE_LAST_VIDEO_PLAY_FINISH", false);
        long j = AwemeStatsReportDiskCache.LIZ().getLong("AWE_LAST_VIDEO_PRE_MAX_PROGRESS", -2L);
        if (j >= 0) {
            c2266301DgP.LJJJZ = Long.valueOf(j);
        }
    }

    public static void LIZLLL(Aweme aweme, String str) {
        if (aweme == null) {
            return;
        }
        if (!TextUtils.equals(str, "fast_window") && !TextUtils.equals(str, "unread_video")) {
            return;
        }
        Observable.create(new AOSubscribeS88S1100000_24(aweme, str, 1)).subscribeOn(Schedulers.io()).subscribe();
    }

    public static void LIZIZ(String str, int i, int i2, Aweme aweme) {
        LIZJ(str, aweme, "", i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01b0 A[PHI: r2
      0x01b0: PHI (r2v8 int) = (r2v4 int), (r2v22 int) binds: [B:87:0x01ae, B:85:0x01a6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01b4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(java.lang.String r12, com.ss.android.ugc.aweme.feed.model.Aweme r13, java.lang.String r14, int r15, int r16) {
        /*
            Method dump skipped, instructions count: 639
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2266291DgO.LIZJ(java.lang.String, com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:189:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x037f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(int r12, java.lang.String r13, int r14, com.ss.android.ugc.aweme.feed.model.Aweme r15, X.C20128913ie r16, com.ss.android.ugc.quota.IBDNetworkTagContextProvider r17) {
        /*
            Method dump skipped, instructions count: 1095
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2266291DgO.LIZ(int, java.lang.String, int, com.ss.android.ugc.aweme.feed.model.Aweme, X.13ie, com.ss.android.ugc.quota.IBDNetworkTagContextProvider):void");
    }
}
