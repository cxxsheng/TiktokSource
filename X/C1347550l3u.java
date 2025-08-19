package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.dux.toast.DuxToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commerce.AwemeCommerceStruct;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.experiment.FeedMusicUnavailableMobOptExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.service.MusicAbilityServiceImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.util.MusicCoverUnavailableReason;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0l3u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1347550l3u {
    public static final C1347550l3u LIZ = new C1347550l3u();

    public static boolean LJFF(MusicCoverUnavailableReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (reason == MusicCoverUnavailableReason.ENABLE) {
            return true;
        }
        return false;
    }

    public static boolean LJI(MusicCoverUnavailableReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (reason != MusicCoverUnavailableReason.SERVER && reason != MusicCoverUnavailableReason.SERVER_MUSIC_OFFLINE && reason != MusicCoverUnavailableReason.SERVER_ACCOUNT_BAN && reason != MusicCoverUnavailableReason.SERVER_POLITICAL_REVIEW_OFFLINE) {
            return false;
        }
        return true;
    }

    public static boolean LJII(Aweme aweme) {
        Boolean boolValueOf;
        boolean zLJJJLIIL = CommonAdDataBaseUtils.LJJJLIIL(aweme);
        if (aweme != null) {
            boolValueOf = Boolean.valueOf(aweme.isAd());
        } else {
            boolValueOf = null;
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.FALSE) && zLJJJLIIL) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0007  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r3) {
        /*
            r2 = 1
            if (r3 == 0) goto L30
            int r0 = r3.flashMobTrends
            if (r0 != r2) goto L30
        L7:
            com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct r0 = com.ss.android.ugc.aweme.sticker.data.InteractStickerStructExtKt.getFlashMobSticker(r3)
            if (r0 == 0) goto L37
            com.ss.ugc.aweme.FlashMobInfoStruct r0 = r0.flashMobInfo
            if (r0 == 0) goto L37
            java.lang.String r0 = r0.id
        L13:
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r0)
            if (r0 != 0) goto L2f
            if (r3 == 0) goto L39
            java.util.List<com.ss.ugc.aweme.TrendsInfo> r0 = r3.trendsInfos
            if (r0 == 0) goto L39
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            com.ss.ugc.aweme.TrendsInfo r0 = (com.ss.ugc.aweme.TrendsInfo) r0
            if (r0 == 0) goto L39
            long r0 = r0.id
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            if (r0 == 0) goto L39
        L2f:
            return r2
        L30:
            boolean r0 = X.C331201Ad.LIZ
            if (r0 == 0) goto L39
            if (r3 == 0) goto L37
            goto L7
        L37:
            r0 = 0
            goto L13
        L39:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1347550l3u.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme):boolean");
    }

    public static boolean LJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Music music = aweme.getMusic();
        User author = aweme.getAuthor();
        if (aweme.isLawCriticalCountry() && music != null && author != null && !TextUtils.isEmpty(music.getOwnerId()) && TextUtils.equals(music.getOwnerId(), author.getUid())) {
            return true;
        }
        return false;
    }

    public static MusicCoverUnavailableReason LIZJ(VideoItemParams videoItemParams) {
        Aweme aweme;
        Context contextP;
        C21615119bm c21615119bmLJ;
        UrlModel playUrl;
        String uri;
        UrlModel playUrl2;
        List<String> urlList;
        AwemeCommerceStruct commerceVideoAuthInfo;
        Aweme aweme2;
        Context contextP2;
        Aweme aweme3;
        C21615119bm c21615119bmLJ2 = null;
        if (FeedMusicUnavailableMobOptExperiment.LIZ()) {
            if (videoItemParams != null) {
                aweme2 = videoItemParams.getAweme();
                InterfaceC1659530tB6 interfaceC1659530tB6 = videoItemParams.mFeedContext;
                if (interfaceC1659530tB6 != null) {
                    contextP2 = interfaceC1659530tB6.getContextP();
                }
                aweme3 = videoItemParams.getAweme();
                c21615119bmLJ2 = videoItemParams.LJ();
                return LIZLLL(contextP2, aweme2, LJIIIIZZ(c21615119bmLJ2, aweme3));
            }
            aweme2 = null;
            contextP2 = null;
            if (videoItemParams != null) {
                aweme3 = videoItemParams.getAweme();
                c21615119bmLJ2 = videoItemParams.LJ();
            } else {
                aweme3 = null;
            }
            return LIZLLL(contextP2, aweme2, LJIIIIZZ(c21615119bmLJ2, aweme3));
        }
        if (!PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
            return MusicCoverUnavailableReason.NOT_AGREE;
        }
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
            InterfaceC1659530tB6 interfaceC1659530tB62 = videoItemParams.mFeedContext;
            if (interfaceC1659530tB62 != null && (contextP = interfaceC1659530tB62.getContextP()) != null) {
                if (LIZ(aweme)) {
                    return MusicCoverUnavailableReason.ENABLE;
                }
                if (aweme.isLiveReplay()) {
                    return MusicCoverUnavailableReason.LIVE_PLAYBACK;
                }
                Music music = aweme.getMusic();
                if (music == null) {
                    if (aweme.getAwemeType() != 68 && aweme.getAwemeType() != 122) {
                        return MusicCoverUnavailableReason.PUMPING_FAILED_NO_MUSIC;
                    }
                    return MusicCoverUnavailableReason.OTHERS_NO_SOUND;
                }
                Integer num = aweme.noSelectedMusic;
                if (num != null && num.intValue() == 1) {
                    return MusicCoverUnavailableReason.NO_SOUND;
                }
                if (C10W6.LJIIIZ()) {
                    return MusicCoverUnavailableReason.OTHERS;
                }
                if (music.getId() == 0) {
                    return MusicCoverUnavailableReason.PUMPING_FAILED;
                }
                if (!aweme.isAllowMusic()) {
                    return MusicCoverUnavailableReason.OTHERS_NOT_ALLOW_MUSIC;
                }
                if (aweme.isWithPromotionalMusic()) {
                    if (aweme.isAd()) {
                        return MusicCoverUnavailableReason.ADVER_VIDEO;
                    }
                    return MusicCoverUnavailableReason.AUTHORITY_REASON_NO_COPYRIGHT;
                }
                if (C1975207hj.LIZ(aweme) && (commerceVideoAuthInfo = aweme.getCommerceVideoAuthInfo()) != null && commerceVideoAuthInfo.getAdSource() == 1) {
                    return MusicCoverUnavailableReason.ADVER_COMPETITION;
                }
                if (LJII(aweme)) {
                    return MusicCoverUnavailableReason.ADVER_FAKE_ACCOUNT_SPECIAL_AD;
                }
                C1975607hn.LIZ.getClass();
                if (C1975607hn.LIZIZ(aweme)) {
                    return MusicCoverUnavailableReason.AUTHORITY_REASON_FRIEND_VISIBLE;
                }
                if (!aweme.isCanPlay() && LJ(aweme)) {
                    return MusicCoverUnavailableReason.OTHERS_VIDEO_CANNOT_PLAY;
                }
                C21615119bm c21615119bmLJ3 = videoItemParams.LJ();
                if (c21615119bmLJ3 != null && c21615119bmLJ3.isRealAuthor()) {
                    if (MusicAbilityServiceImpl.LJ().LIZIZ(music.convertToMusicModel(), contextP, false, LJIIIIZZ(videoItemParams.LJ(), aweme))) {
                        return MusicCoverUnavailableReason.ENABLE;
                    }
                    if (C1975207hj.LIZ(aweme)) {
                        return MusicCoverUnavailableReason.ADVER;
                    }
                    if (music.getMusicStatus() == 0) {
                        return MusicCoverUnavailableReason.MUSIC_OFFLINE;
                    }
                    if (music.getPlayUrl() == null || (playUrl = music.getPlayUrl()) == null || (uri = playUrl.getUri()) == null || uri.length() == 0 || ((playUrl2 = music.getPlayUrl()) != null && (urlList = playUrl2.getUrlList()) != null && urlList.isEmpty())) {
                        return MusicCoverUnavailableReason.NO_MUSIC_URL;
                    }
                    return MusicCoverUnavailableReason.OTHERS;
                }
                if (!aweme.isAd() || ((c21615119bmLJ = videoItemParams.LJ()) != null && c21615119bmLJ.isRealAuthor())) {
                    return MusicCoverUnavailableReason.ENABLE;
                }
                return MusicCoverUnavailableReason.ADVER_FAKE_ACCOUNT;
            }
            return MusicCoverUnavailableReason.OTHERS;
        }
        return MusicCoverUnavailableReason.OTHERS;
    }

    public static boolean LJIIIIZZ(C21615119bm c21615119bm, Aweme aweme) {
        if (!C1975207hj.LIZ(aweme) || c21615119bm == null || !c21615119bm.isRealAuthor()) {
            return false;
        }
        if (!CommonAdDataBaseUtils.LJJLI(aweme) && !CommonAdDataBaseUtils.LJJJLL(aweme)) {
            return false;
        }
        return true;
    }

    public static void LJIIIZ(Context context, String str) {
        if (str == null || str.length() == 0) {
            str = ResUtilKt.getString(R.string.__res_0x7f11602a);
        }
        DuxToast.showText(context, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.util.MusicCoverUnavailableReason LIZLLL(android.content.Context r5, com.ss.android.ugc.aweme.feed.model.Aweme r6, boolean r7) {
        /*
            Method dump skipped, instructions count: 247
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1347550l3u.LIZLLL(android.content.Context, com.ss.android.ugc.aweme.feed.model.Aweme, boolean):com.ss.android.ugc.aweme.util.MusicCoverUnavailableReason");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003b, code lost:
    
        if (com.ss.android.ugc.aweme.feed.cache.offlinemode.feedinsert.OfflineModeFeedInsertManager.LIZ(r6, r0) != false) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.util.MusicCoverUnavailableReason LIZIZ(com.ss.android.ugc.aweme.feed.model.VideoItemParams r9, android.view.View r10, java.lang.Integer r11) {
        /*
            Method dump skipped, instructions count: 488
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1347550l3u.LIZIZ(com.ss.android.ugc.aweme.feed.model.VideoItemParams, android.view.View, java.lang.Integer):com.ss.android.ugc.aweme.util.MusicCoverUnavailableReason");
    }
}
