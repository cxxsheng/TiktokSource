package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.back_ground_play.api.IKeepBgConnectionService;
import com.ss.android.ugc.aweme.back_ground_play.impl.KeepBgConnectionServiceImpl;
import com.ss.android.ugc.aweme.back_ground_play.impl.KeepBgPlayServiceImpl;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgAudioPlayPhotoConfig;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgAudioPlaybackModeConfig;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgPIPPlayOptConfig;
import com.ss.android.ugc.aweme.back_ground_play.settings.BgPlayWithHaveCopyrightConfig;
import com.ss.android.ugc.aweme.back_ground_play.settings.PinchBgPlaySwitchExp;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.discover.absettings.SearchLongPressPanelExp;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.experiment.FollowUpPlaybackSequenceSwitchExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.experiment.AutoPlayExperiment;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.pip.service.PadPIPServiceImpl;
import com.ss.android.ugc.aweme.feedliveshare.impl.FeedLiveShareServiceImpl;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.ugc.aweme.CircleTipStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tU4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1671290tU4 {
    public static boolean LIZ;

    public static boolean LJFF() {
        return KeepBgPlayServiceImpl.LJFF().LIZJ();
    }

    public static boolean LJIIJ() {
        return PadPIPServiceImpl.LIZIZ().LJIIL();
    }

    public static boolean LJIILJJIL() {
        return PadPIPServiceImpl.LIZIZ().LIZ();
    }

    public static boolean LIZ() {
        if (LJFF() && !LJIILJJIL() && BgAudioPlaybackModeConfig.LIZLLL()) {
            return true;
        }
        return false;
    }

    public static boolean LJI() {
        if (LJIIJJI()) {
            return true;
        }
        if (!LJFF()) {
            return false;
        }
        if (!LJIILJJIL() || C1678910tgM.LIZ()) {
            return true;
        }
        return false;
    }

    public static boolean LJII() {
        if (LJIIJJI() || !LJFF()) {
            return false;
        }
        if (LJIILJJIL() && !C1678910tgM.LIZ()) {
            return false;
        }
        return true;
    }

    public static boolean LJIIJJI() {
        IKeepBgConnectionService iKeepBgConnectionServiceLJ;
        if (LJIILJJIL() || LJFF()) {
            return false;
        }
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IKeepBgConnectionService.class, false);
        if (serviceFromMap != null) {
            iKeepBgConnectionServiceLJ = (IKeepBgConnectionService) serviceFromMap;
        } else {
            iKeepBgConnectionServiceLJ = KeepBgConnectionServiceImpl.LJ();
        }
        if (!iKeepBgConnectionServiceLJ.LIZIZ()) {
            return false;
        }
        return true;
    }

    public static boolean LJIIIIZZ(Aweme aweme) {
        AwemeStatus status;
        if (aweme == null) {
            return false;
        }
        if (BgPlayWithHaveCopyrightConfig.LIZ() && (status = aweme.getStatus()) != null && status.listenVideoStatus == 1) {
            return false;
        }
        return true;
    }

    public static boolean LJIIIZ(Fragment fragment) {
        boolean zLLLIIL = C14BS.LIZIZ.LJII().LLLIIL(fragment);
        boolean zLJ = FeedLiveShareServiceImpl.LJIIL().LIZLLL().LJ();
        if (!zLLLIIL && !zLJ) {
            return false;
        }
        return true;
    }

    public static boolean LJIIL(Aweme aweme) {
        if (aweme == null) {
            return false;
        }
        boolean zLJIILIIL = LJIILIIL(aweme);
        if (aweme.isWithPromotionalMusic() || !LJIIIIZZ(aweme)) {
            return false;
        }
        return zLJIILIIL;
    }

    public static boolean LJIIZILJ(Aweme aweme) {
        if (aweme == null || aweme.isWithPromotionalMusic() || !LJIIIIZZ(aweme)) {
            return false;
        }
        return LIZIZ(aweme);
    }

    public static boolean LIZLLL(Aweme aweme) {
        if (aweme == null) {
            return false;
        }
        if ((!KeepBgPlayServiceImpl.LJFF().LIZIZ() || !LJIIZILJ(aweme)) && (!PadPIPServiceImpl.LIZIZ().LJIJJ() || PadPIPServiceImpl.LIZIZ().LJIJ() || !LJIIL(aweme))) {
            return false;
        }
        return true;
    }

    public static boolean LJ(Aweme aweme) {
        if (aweme == null) {
            return false;
        }
        if (!LIZIZ(aweme) && (!PadPIPServiceImpl.LIZIZ().LJIJJ() || PadPIPServiceImpl.LIZIZ().LJIJ() || !LJIILIIL(aweme))) {
            return false;
        }
        return true;
    }

    public static boolean LJIILIIL(Aweme aweme) {
        if (aweme == null) {
            return false;
        }
        boolean zLIZIZ = LIZIZ(aweme);
        if (PhotosService.LIZIZ.LJJJ().isSlides(aweme) || (C21629519e6.LJJLIIIJLJLI(aweme) | aweme.isStory())) {
            return false;
        }
        if (C21629519e6.LJJJIL(aweme)) {
            return true;
        }
        return zLIZIZ;
    }

    public static boolean LJIILL(FragmentActivity fragmentActivity) {
        if (!((Boolean) PinchBgPlaySwitchExp.LIZ.getValue()).booleanValue() || LJFF() || LJIILJJIL() || FeedPinchService.INSTANCE.getPIPService().isEnteringPIPMode(fragmentActivity)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0030 A[PHI: r1
      0x0030: PHI (r1v1 int) = (r1v0 int), (r1v7 int) binds: [B:25:0x002d, B:9:0x0011] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LIZJ(com.ss.android.ugc.aweme.feed.model.Aweme r3) {
        /*
            boolean r0 = X.C21629519e6.LJJJIL(r3)
            r2 = 0
            if (r0 == 0) goto L32
            if (r3 == 0) goto L4b
            com.ss.ugc.aweme.ImageAlbumMusicInfo r0 = r3.imageAlbumMusicInfo
            if (r0 == 0) goto L2c
            int r1 = r0.endTime
        Lf:
            com.ss.ugc.aweme.ImageAlbumMusicInfo r0 = r3.imageAlbumMusicInfo
            if (r0 == 0) goto L30
            int r0 = r0.beginTime
        L15:
            if (r1 <= r0) goto L3f
            if (r3 == 0) goto L28
            com.ss.ugc.aweme.ImageAlbumMusicInfo r0 = r3.imageAlbumMusicInfo
            if (r0 == 0) goto L28
            int r1 = r0.endTime
        L1f:
            com.ss.ugc.aweme.ImageAlbumMusicInfo r0 = r3.imageAlbumMusicInfo
            if (r0 == 0) goto L25
            int r2 = r0.beginTime
        L25:
            int r2 = r1 - r2
        L27:
            return r2
        L28:
            r1 = 0
            if (r3 == 0) goto L25
            goto L1f
        L2c:
            r1 = 0
            if (r3 == 0) goto L30
            goto Lf
        L30:
            r0 = 0
            goto L15
        L32:
            if (r3 == 0) goto L27
            com.ss.android.ugc.aweme.feed.model.Video r0 = r3.getVideo()
            if (r0 == 0) goto L27
            int r2 = r0.getDuration()
            return r2
        L3f:
            if (r3 == 0) goto L4b
            com.ss.android.ugc.aweme.music.model.Music r0 = r3.getMusic()
            if (r0 == 0) goto L4b
            int r2 = r0.getDuration()
        L4b:
            int r2 = r2 * 1000
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1671290tU4.LIZJ(com.ss.android.ugc.aweme.feed.model.Aweme):int");
    }

    public static boolean LIZIZ(Aweme aweme) {
        if (aweme == null || aweme.isLive()) {
            return false;
        }
        CircleTipStruct circleTipStruct = aweme.circleInfo;
        if ((circleTipStruct != null && circleTipStruct.contentType == 1 && aweme.getLiveRoom() != null) || aweme.getAwemeType() == 12) {
            return false;
        }
        if (!BgAudioPlayPhotoConfig.LIZ()) {
            if (C21629519e6.LJJJIL(aweme)) {
                return false;
            }
        } else if (LIZJ(aweme) <= 0) {
            return false;
        }
        if ((aweme.isAd() && !CommonAdDataBaseUtils.LJJJJL(aweme)) || aweme.getAwemeType() == 108 || aweme.getAwemeType() == 147 || aweme.getAwemeType() == -1 || aweme.isMeteor()) {
            return false;
        }
        if (aweme.isPaidSeries() && aweme.isLimitedFreeSeries()) {
            return false;
        }
        if ((C1693080u3D.LIZLLL(aweme) && !C1693090u3E.LJIIJ(aweme) && C1693080u3D.LIZLLL(aweme) && !C1693080u3D.LJIIIZ(aweme)) || aweme.adChargeConfig != null || C1693080u3D.LJIIJ(aweme) || C1694520u5X.LIZIZ.LJIIJJI(aweme) || RelationService.INSTANCE.isRecUserBigCard(aweme) || aweme.getVideo() == null) {
            return false;
        }
        if (BgPIPPlayOptConfig.LIZ()) {
            if (C21629519e6.LJJLIIIJLJLI(aweme) | aweme.isStory()) {
                return false;
            }
            if (aweme.getAwemeType() == 100 || aweme.getAwemeType() == 107) {
                return true;
            }
        } else if (C21629519e6.LJJLIIIJLJLI(aweme) | aweme.isStory()) {
            return true;
        }
        if ((!BgAudioPlayPhotoConfig.LIZ() || (!C21629519e6.LJJJIL(aweme) && aweme.getAwemeType() != 4)) && aweme.getAwemeType() != 0 && !C1693080u3D.LJIIJJI(aweme)) {
            return false;
        }
        return true;
    }

    public static boolean LJIILLIIL(FragmentActivity fragmentActivity, String str) {
        IPinchViewModel pinchViewModel = FeedPinchService.INSTANCE.getPinchViewModel(fragmentActivity, str);
        if (pinchViewModel != null) {
            if (pinchViewModel.XA0() || pinchViewModel.Eg1()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LJIJ(String str, String str2) {
        if (Intrinsics.areEqual(str, "homepage_mediumvideo") && C1092630eQk.LIZ) {
            return true;
        }
        if (SearchLongPressPanelExp.LIZ() && (Intrinsics.areEqual(str, "general_search") || Intrinsics.areEqual(str, "search_result") || Intrinsics.areEqual(str, "search_experience"))) {
            return true;
        }
        if (FollowUpPlaybackSequenceSwitchExperiment.LIZ() && FollowUpPlaybackSequenceSwitchExperiment.LIZJ(str, str2)) {
            return true;
        }
        if (Intrinsics.areEqual("homepage_hot", str)) {
            AutoPlayExperiment.LIZ.getClass();
            if (!AutoPlayExperiment.LIZJ()) {
                return true;
            }
            return false;
        }
        return false;
    }
}
