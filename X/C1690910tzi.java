package X;

import Y.AConsumerS120S0100000_33;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.IRelatedVideoService;
import com.ss.android.ugc.aweme.RelatedVideoServiceImpl;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lvideo.theater.player.LVTPlayerViewModel;
import com.ss.android.ugc.aweme.ml.video.api.LongVideoApi;
import com.ss.android.ugc.aweme.playlet.service.PlayletTabService;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import com.ss.ugc.aweme.LVideoHighLight;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tzi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1690910tzi {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:11:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static long LIZ(androidx.fragment.app.Fragment r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, java.lang.String r9, com.ss.android.ugc.aweme.lvideo.theater.player.LVTPlayerViewModel r10) {
        /*
            java.lang.String r0 = "fragment"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "prefix"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "awemeId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "albumIdStr"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "episodeId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            r5 = 58
            if (r10 == 0) goto L4c
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L40
            r0.<init>()     // Catch: java.lang.Exception -> L40
            r0.append(r6)     // Catch: java.lang.Exception -> L40
            r0.append(r5)     // Catch: java.lang.Exception -> L40
            r0.append(r7)     // Catch: java.lang.Exception -> L40
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Exception -> L40
            java.lang.Long r0 = r10.Zk1(r0)     // Catch: java.lang.Exception -> L40
            if (r0 == 0) goto L4c
            long r0 = r0.longValue()     // Catch: java.lang.Exception -> L40
            r3 = 0
            int r2 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r2 > 0) goto L6b
            goto L4c
        L40:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.lv.th.new5.ut.pro53"
            java.lang.String r2 = "glonvipro2"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L4c:
            com.ss.android.ugc.aweme.IRelatedVideoService r0 = com.ss.android.ugc.aweme.RelatedVideoServiceImpl.LIZ()
            long r0 = r0.LIZJ(r7, r8, r9)
            if (r10 == 0) goto L6b
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r6)
            r2.append(r5)
            r2.append(r7)
            java.lang.String r2 = r2.toString()
            r10.bl1(r0, r2)
        L6b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1690910tzi.LIZ(androidx.fragment.app.Fragment, java.lang.String, java.lang.String, java.lang.String, java.lang.String, com.ss.android.ugc.aweme.lvideo.theater.player.LVTPlayerViewModel):long");
    }

    public static long LIZIZ(Context context, String str, String str2, String prefix, int i, LVTPlayerViewModel playerVM) {
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        Intrinsics.checkNotNullParameter(playerVM, "playerVM");
        Long lZk1 = playerVM.Zk1(prefix + ':' + str2);
        long jLJIILIIL = 0;
        if (lZk1 == null || lZk1.longValue() <= 0) {
            return 0L;
        }
        try {
            jLJIILIIL = PlayletTabService.LJJIJIIJI().LJIILIIL(context, str, str2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lv.th.new5.ut.pro53", "gser2vipro2", "java/lang/Exception", ProfileManager.VERSION);
        }
        return (long) (jLJIILIIL * 0.01d * i);
    }

    public static void LIZLLL(Context context, Aweme aweme, String aId, long j, long j2, String prefix, LVTPlayerViewModel lVTPlayerViewModel) {
        Intrinsics.checkNotNullParameter(aId, "aId");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        if (j <= j2 && j >= 0) {
            PlayletTabService.LJJIJIIJI().LJJIIZ((long) ((j / j2) * 100), aId);
            PlayletTabService.LJJIJIIJI().LJIL(context, aweme, prefix);
            if (lVTPlayerViewModel != null) {
                try {
                    lVTPlayerViewModel.bl1(j, prefix + ':' + aId);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lv.th.new5.ut.pro53", "user2vipro2", "java/lang/Exception", ProfileManager.VERSION);
                    e.getMessage();
                }
            }
        }
    }

    public static void LIZJ(String prefix, Aweme aweme, String aid, String albumId, String episodeId, long j, boolean z, boolean z2, LVTPlayerViewModel lVTPlayerViewModel) {
        EpisodeInfoStructNew episodeInfoStructNew;
        long j2;
        int iLJII;
        LVideoHighLight lVideoHighLight;
        String str;
        LVideoHighLight lVideoHighLight2;
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(albumId, "albumId");
        Intrinsics.checkNotNullParameter(episodeId, "episodeId");
        if (!TextUtils.isEmpty(aweme.getAid())) {
            IRelatedVideoService iRelatedVideoServiceLIZ = RelatedVideoServiceImpl.LIZ();
            String aid2 = aweme.getAid();
            Intrinsics.checkNotNull(aid2);
            iRelatedVideoServiceLIZ.LJJIZ(j, aweme, aid2);
        } else if (!TextUtils.isEmpty(albumId) && !TextUtils.isEmpty(episodeId)) {
            RelatedVideoServiceImpl.LIZ().LJJIJIIJIL(albumId, aweme, episodeId, j);
        }
        LVideoBriefStruct lVideoBriefStruct = aweme.lvideoBrief;
        if (lVideoBriefStruct != null && (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) != null) {
            int i = episodeInfoStructNew.seq;
            long j3 = episodeInfoStructNew.duration;
            if (lVTPlayerViewModel != null) {
                try {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(prefix);
                    sb.append(':');
                    sb.append(aid);
                    String strRelease = StringBuilderCache.release(sb);
                    if (!z) {
                        j2 = j;
                    } else {
                        j2 = -1;
                    }
                    lVTPlayerViewModel.bl1(j2, strRelease);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lv.th.new5.ut.pro53", "ulonvipro2", "java/lang/Exception", ProfileManager.VERSION);
                    e.getMessage();
                }
            }
            if (z2) {
                AwemeService.LJIJI().LLIIIZ(aweme);
            }
            if (z) {
                String str2 = "";
                if (C1695730u7U.LJJIII(aweme)) {
                    LVideoBriefStruct lVideoBriefStruct2 = aweme.lvideoBrief;
                    Long lValueOf = null;
                    if (lVideoBriefStruct2 != null && (lVideoHighLight2 = lVideoBriefStruct2.highLightInfo) != null) {
                        lValueOf = Long.valueOf(lVideoHighLight2.startTimeMsec);
                    }
                    iLJII = (int) C0G0D.LJII(lValueOf);
                    LVideoBriefStruct lVideoBriefStruct3 = aweme.lvideoBrief;
                    if (lVideoBriefStruct3 != null && (lVideoHighLight = lVideoBriefStruct3.highLightInfo) != null && (str = lVideoHighLight.highlightEpisodeId) != null) {
                        str2 = str;
                    }
                } else {
                    iLJII = 0;
                }
                LongVideoApi longVideoApi = LongVideoApi.LIZ;
                LongVideoApi.LIZ().submitHistory(albumId, episodeId, i, (int) j, ((int) j3) * 1000, iLJII, str2, "theater_banner").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS120S0100000_33((Function1) AFLambdaS391S0000000_33.get$arr$(167), 53), new AConsumerS120S0100000_33((Function1) AFLambdaS383S0000000_25.get$arr$(435), 53));
            }
        }
    }
}
