package X;

import com.bytedance.ies.ugc.aweme.photos.ab.PhotoFirstLaunchOptAB2;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.ss.android.ugc.aweme.experiment.BootInflateExperiment;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.common.FeedRootModuleConfig;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.poi.PoiMobServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VtB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C816140VtB {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZIZ(QModel qModel, FeedRootModuleConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (qModel == null) {
            PhotosService photosService = PhotosService.LIZIZ;
            if (photosService.LJJIIZ(config.LJIILL) && PhotoFirstLaunchOptAB2.LIZ().getQuickRootVisibility()) {
                return 0;
            }
            if (!config.LJIIZILJ || (!BootInflateExperiment.LIZ(4) && !photosService.LJJIIZ(config.LJIILL))) {
                return 8;
            }
            return 0;
        }
        if (qModel instanceof VideoItemParams) {
            VideoItemParams videoItemParams = (VideoItemParams) qModel;
            if (videoItemParams.getAweme() != null && videoItemParams.getAweme().getAwemeType() == 113) {
                PoiMobServiceImpl.LJJIJIL().LJJIJIIJI(videoItemParams.getEventType(), 1030, videoItemParams.getAweme(), "FeedRootModule.visibility");
                return 8;
            }
        }
        return 0;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0016 A[ORIG_RETURN, RETURN] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LIZ(com.ss.android.ugc.aweme.flux.register.FluxComponentId r2, com.ss.android.ugc.aweme.feed.quick.common.FeedRootModuleConfig r3) {
        /*
            java.lang.String r0 = "id"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "config"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            int[] r1 = X.C791330UuG.LIZ
            int r0 = r2.ordinal()
            r0 = r1[r0]
            r2 = 0
            switch(r0) {
                case 1: goto L74;
                case 2: goto L6d;
                case 3: goto L66;
                case 4: goto L5f;
                case 5: goto Lcc;
                case 6: goto L58;
                case 7: goto Lc9;
                case 8: goto Lc6;
                case 9: goto Lc3;
                case 10: goto Lc0;
                case 11: goto L47;
                case 12: goto L38;
                case 13: goto Lb3;
                case 14: goto L23;
                case 15: goto Lb0;
                case 16: goto La4;
                case 17: goto L9f;
                case 18: goto L98;
                case 19: goto L17;
                case 20: goto L17;
                case 21: goto L95;
                case 22: goto L18;
                case 23: goto L90;
                case 24: goto L8b;
                case 25: goto L88;
                case 26: goto L83;
                case 27: goto L80;
                case 28: goto L7b;
                default: goto L16;
            }
        L16:
            r2 = 1
        L17:
            return r2
        L18:
            boolean r0 = r3.LJJI
            if (r0 == 0) goto L17
            boolean r0 = r3.LIZIZ()
            if (r0 != 0) goto L17
            goto L16
        L23:
            java.lang.String r1 = r3.LIZIZ
            java.lang.String r0 = "playlet_center_page_stream"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L16
            java.lang.String r1 = r3.LIZIZ
            java.lang.String r0 = "homepage_playlet_stream"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L17
            goto L16
        L38:
            com.ss.android.ugc.aweme.flux.register.FluxComponentId r0 = com.ss.android.ugc.aweme.flux.register.FluxComponentId.C2_RECOMMEND_ENTRANCE
            boolean r0 = LIZ(r0, r3)
            if (r0 == 0) goto L17
            boolean r0 = com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendNewEntryLongPressDragExp.LIZJ()
            if (r0 == 0) goto L17
            goto L16
        L47:
            boolean r0 = com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendFeedNewEntryExp.LJFF()
            if (r0 == 0) goto L17
            java.lang.String r1 = r3.LIZIZ
            java.lang.String r0 = "homepage_hot"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L17
            goto L16
        L58:
            boolean r0 = r3.LJJIII
            if (r0 != 0) goto L17
            boolean r2 = r3.LJIJJ
            return r2
        L5f:
            boolean r0 = r3.LJJIII
            if (r0 != 0) goto L17
            boolean r2 = r3.LJIJJLI
            return r2
        L66:
            boolean r0 = r3.LJJIII
            if (r0 != 0) goto L17
            boolean r2 = r3.LJIJJ
            return r2
        L6d:
            boolean r0 = r3.LJJIII
            if (r0 != 0) goto L17
            boolean r2 = r3.LJIJI
            return r2
        L74:
            boolean r0 = r3.LJJIII
            if (r0 != 0) goto L17
            boolean r2 = r3.LJIJ
            return r2
        L7b:
            boolean r2 = r3.LJFF()
            return r2
        L80:
            boolean r2 = r3.LJJI
            return r2
        L83:
            boolean r2 = r3.LJI()
            return r2
        L88:
            boolean r2 = r3.LJJIIJ
            return r2
        L8b:
            boolean r2 = r3.LJ()
            return r2
        L90:
            boolean r2 = r3.LIZLLL()
            return r2
        L95:
            boolean r2 = r3.LJJIFFI
            return r2
        L98:
            com.ss.android.ugc.aweme.mute.api.MuteModeService r0 = com.ss.android.ugc.aweme.mute.api.MuteModeService.LIZIZ
            boolean r2 = r0.isMuteExperimentOpen()
            return r2
        L9f:
            boolean r2 = com.ss.android.ugc.aweme.listen.experiment.ListenAwemeABKt.LIZ()
            return r2
        La4:
            r3.getClass()
            X.0aWf r0 = com.ss.android.ugc.aweme.pad_api.experiment.PadLongPressSpeedExperiment.LIZ()
            boolean r2 = r0.LIZ()
            return r2
        Lb0:
            boolean r2 = r3.LJJ
            return r2
        Lb3:
            X.1IUN r0 = X.C1IUN.LIZJ
            com.ss.android.ugc.aweme.service.experiment.ISearchExperimentService r1 = r0.LLZILL()
            java.lang.String r0 = r3.LIZIZ
            boolean r2 = r1.showFeedAISearchEntrance(r0)
            return r2
        Lc0:
            boolean r2 = r3.LJJIII
            return r2
        Lc3:
            boolean r2 = r3.LJJIII
            return r2
        Lc6:
            boolean r2 = r3.LJJIII
            return r2
        Lc9:
            boolean r2 = r3.LJJIII
            return r2
        Lcc:
            boolean r2 = r3.LJIL
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C816140VtB.LIZ(com.ss.android.ugc.aweme.flux.register.FluxComponentId, com.ss.android.ugc.aweme.feed.quick.common.FeedRootModuleConfig):boolean");
    }
}
