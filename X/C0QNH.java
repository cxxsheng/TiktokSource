package X;

import com.ss.android.ugc.aweme.album.api.DefaultAlbumFlavorService;
import com.ss.android.ugc.aweme.album.model.AlbumComposerFlow;
import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.experiment.CommentEvaluationKeyboardExperiment;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.flow.FlowAlbum;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfig;
import com.ss.android.ugc.aweme.services.composer.flow.FlowControl;
import com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.model.AlbumSearchTagModel;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS161S0101000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QNH, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QNH {
    public static final List<String> LIZ;
    public static final String[] LIZIZ;
    public static final String[] LIZJ;

    public static boolean LIZIZ(int i) {
        return i == 0 || i == 19 || i == 25;
    }

    static {
        List<String> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf("direct_shoot_long_press", "direct_shoot", "single_song", "homepage_album", "draft_again", "publish_success_snack_bar", "save_draft_snack_bar", "personal_homepage_shoot");
        if (C0QME.LIZ()) {
            listMutableListOf.add("cmt_upload");
        }
        if (CommentEvaluationKeyboardExperiment.LIZ()) {
            listMutableListOf.add("cmt_evaluation_image");
        }
        listMutableListOf.add("challenge");
        LIZ = listMutableListOf;
        LIZIZ = new String[]{"upload_entrance", "multi_photo_post_add", "mv_entrance", "mv_tab_ai_upload"};
        LIZJ = new String[]{"direct_shoot", "direct_shoot_long_press", "single_song", "search_music", "prop_page", "search_prop", "prop_reuse", "challenge", "search_result", "album_upload", "diary_shoot", "text_diary", "slide_shoot", "save_draft", "draft_again", "save_draft_snack_bar", "publish_success_snack_bar"};
    }

    public static boolean LIZJ(AvAlbumModel avAlbumModel) {
        ShortVideoContext shortVideoContext;
        Creation creation;
        FlowConfig flowConfig;
        FlowAlbum flowAlbum;
        FlowControl nextFlowControl;
        AlbumComposerFlow albumComposerFlow;
        IFlowControlUIAlbum flowControlUIAlbum;
        if (avAlbumModel == null || !LIZLLL(avAlbumModel) || (shortVideoContext = avAlbumModel.b) == null || (creation = shortVideoContext.U6) == null || (flowConfig = creation.getFlowConfig()) == null || (flowAlbum = flowConfig.getFlowAlbum()) == null || (nextFlowControl = flowAlbum.getNextFlowControl()) == null || (albumComposerFlow = avAlbumModel.d5) == null || (flowControlUIAlbum = albumComposerFlow.getFlowControlUIAlbum(nextFlowControl.getUiTag())) == null) {
            return false;
        }
        return flowControlUIAlbum.isAlbumHideFirstItemIfNoPermission();
    }

    public static boolean LIZLLL(AvAlbumModel avAlbumModel) {
        Creation creation;
        FlowConfig flowConfig;
        FlowAlbum flowAlbum;
        FlowControl nextFlowControl;
        AlbumComposerFlow albumComposerFlow;
        IFlowControlUIAlbum flowControlUIAlbum;
        Intrinsics.checkNotNullParameter(avAlbumModel, "avAlbumModel");
        ShortVideoContext shortVideoContext = avAlbumModel.b;
        if (shortVideoContext != null && (creation = shortVideoContext.U6) != null && (flowConfig = creation.getFlowConfig()) != null && (flowAlbum = flowConfig.getFlowAlbum()) != null && (nextFlowControl = flowAlbum.getNextFlowControl()) != null && (albumComposerFlow = avAlbumModel.d5) != null && (flowControlUIAlbum = albumComposerFlow.getFlowControlUIAlbum(nextFlowControl.getUiTag())) != null && Intrinsics.areEqual(nextFlowControl.getEnable(), Boolean.TRUE) && flowControlUIAlbum.shouldShowAlbumFirstItemView()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJ(com.ss.android.ugc.aweme.album.model.AvAlbumModel r4) {
        /*
            java.lang.String r0 = "avAlbumModel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            int r0 = r4.a
            boolean r0 = LIZIZ(r0)
            r2 = 1
            if (r0 == 0) goto L2b
            java.lang.String[] r1 = X.C0QNH.LIZIZ
            java.lang.String r0 = r4.b4
            boolean r0 = kotlin.collections.ArraysKt.contains(r1, r0)
            if (r0 != 0) goto L2b
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r0 = r4.b
            if (r0 == 0) goto L2b
            com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct r0 = r0.LJIIIZ()
            if (r0 == 0) goto L2b
            com.ss.ugc.aweme.FlashMobInfoStruct r0 = r0.flashMobInfo
            if (r0 == 0) goto L2b
            boolean r0 = r0.isJoinMode
            if (r0 != r2) goto L2b
        L2a:
            return r2
        L2b:
            int r1 = r4.a
            r0 = 44
            if (r1 != r0) goto L53
            java.lang.String r1 = r4.d
            java.lang.String r0 = "album_page"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L53
            java.lang.String r1 = r4.d
            java.lang.String r0 = "video_shoot_page"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L53
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.property.AICreationHideCameraInAlbum.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L2a
        L53:
            com.ss.android.ugc.aweme.image.EnableNoteImageTemplateAnchorSupportShoot r0 = com.ss.android.ugc.aweme.image.EnableNoteImageTemplateAnchorSupportShoot.INSTANCE
            boolean r0 = r0.isEnable()
            r3 = 0
            if (r0 == 0) goto L86
            int r1 = r4.a
            r0 = 51
            if (r1 == r0) goto L66
            r0 = 54
            if (r1 != r0) goto L86
        L66:
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r0 = r4.b
            if (r0 == 0) goto Ldf
            com.ss.android.ugc.aweme.services.composer.common.Creation r0 = r0.U6
            if (r0 == 0) goto Ldf
            com.ss.ugc.aweme.creation.BizData r1 = r0.getBizData()
        L72:
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.services.composer.common.BizDataCompat
            if (r0 == 0) goto L86
            com.ss.android.ugc.aweme.services.composer.common.BizDataCompat r1 = (com.ss.android.ugc.aweme.services.composer.common.BizDataCompat) r1
            if (r1 == 0) goto L86
            java.lang.Boolean r1 = r1.isImageTemplateSticker()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L2a
        L86:
            int r1 = r4.a
            r0 = 55
            if (r1 == r0) goto L2a
            r0 = 56
            if (r1 == r0) goto L2a
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r0 = r4.b
            if (r0 == 0) goto La2
            com.ss.android.ugc.aweme.services.composer.common.Creation r0 = r0.U6
            if (r0 == 0) goto La2
            com.ss.ugc.aweme.creation.album.AlbumComposer r0 = r0.getAlbum()
            if (r0 == 0) goto La2
            com.ss.ugc.aweme.creation.album.AlbumCustomCellType r3 = r0.getCustomCellType()
        La2:
            com.ss.ugc.aweme.creation.album.AlbumCustomCellType r0 = com.ss.ugc.aweme.creation.album.AlbumCustomCellType.RECORD_ENTRANCE
            if (r3 == r0) goto L2a
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r0 = r4.b
            if (r0 == 0) goto Lba
            com.ss.android.ugc.aweme.services.composer.common.Creation r0 = r0.U6
            if (r0 == 0) goto Lba
            com.ss.ugc.aweme.creation.album.AlbumComposer r0 = r0.getAlbum()
            if (r0 == 0) goto Lba
            com.ss.ugc.aweme.creation.album.CustomCellConfig r0 = r0.getCustomCellConfig()
            if (r0 != 0) goto L2a
        Lba:
            int r1 = r4.a
            r0 = 57
            if (r1 == r0) goto L2a
            r0 = 58
            if (r1 == r0) goto L2a
            com.ss.android.ugc.aweme.setting.InspireTabItemUIOptimize r0 = com.ss.android.ugc.aweme.setting.InspireTabItemUIOptimize.INSTANCE
            boolean r0 = r0.enableOptimize()
            if (r0 == 0) goto Ld2
            int r1 = r4.a
            r0 = 64
            if (r1 == r0) goto L2a
        Ld2:
            boolean r0 = com.ss.android.ugc.aweme.album.settings.TemplateFollowupSupportShoot.LIZ()
            if (r0 == 0) goto Le1
            int r1 = r4.a
            r0 = 49
            if (r1 != r0) goto Le1
            return r2
        Ldf:
            r1 = r3
            goto L72
        Le1:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0QNH.LJ(com.ss.android.ugc.aweme.album.model.AvAlbumModel):boolean");
    }

    public static boolean LIZ(AlbumSearchTagModel albumSearchTagModel, int i) {
        return DefaultAlbumFlavorService.LJ().LIZIZ(new ALambdaS161S0101000_16(albumSearchTagModel, i, 3));
    }
}
