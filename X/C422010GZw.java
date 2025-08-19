package X;

import android.app.Activity;
import com.ss.android.ugc.aweme.aicreation.AICreationEffectDownloader;
import com.ss.android.ugc.aweme.property.AICreationFixAlbumShootSame;
import com.ss.android.ugc.aweme.property.AICreationMultipleStyles;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.common.DataConfigCompat;
import com.ss.android.ugc.aweme.services.external.ui.AICreationStickerInfo;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.creation.DataConfig;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import com.ss.ugc.aweme.creation.publish.Hotspot;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import com.ss.ugc.aweme.creative.RecordInspireModel;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GZw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C422010GZw extends C0GL4<Unit> {
    public static final /* synthetic */ int LJIL = 0;
    public final C418580GMr LIZIZ;
    public final ShortVideoContext LIZJ;
    public final Creation LIZLLL;
    public final AICreationStickerInfo LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;
    public final String LJIIJJI;
    public final String LJIIL;
    public final String LJIILIIL;
    public final RecordInspireModel LJIILJJIL;
    public final InteractStickerStruct LJIILL;
    public final Map<String, String> LJIILLIIL;
    public final String LJIIZILJ;
    public final String LJIJ;
    public final Map<String, String> LJIJI;
    public final Effect LJIJJ;
    public final String LJIJJLI;

    static {
        new C0GNC();
    }

    public final void LIZ() {
        Creation creation;
        Creation creationInvoke;
        AIGCUgcFusionToolsData.Flow fusionFlow;
        if (!(this.LIZ.LIZ instanceof Activity)) {
            return;
        }
        if (((Boolean) AICreationFixAlbumShootSame.LIZ.getValue()).booleanValue()) {
            AIGCUgcFusionToolsData fusionToolsData = this.LIZ.LIZJ.getFusionToolsData();
            if (fusionToolsData != null && (fusionFlow = fusionToolsData.getFusionFlow()) != null && C0GML.LIZ[fusionFlow.ordinal()] == 1) {
                creation = CreationDslKt.creation(new ALambdaS893S0100000_9(this, 503));
            } else {
                if (this.LJIJJ == null) {
                    AICreationEffectDownloader aICreationEffectDownloader = AICreationEffectDownloader.LIZ;
                    String str = this.LJIJJLI;
                    aICreationEffectDownloader.getClass();
                    AICreationEffectDownloader.LJIIJ(str);
                }
                if (AICreationMultipleStyles.LIZ()) {
                    C0G48.LIZ(null);
                    C0G48.LIZIZ(null);
                }
                creation = CreationDslKt.creation(new ALambdaS893S0100000_9(this, 506));
                Function1<Creation, Creation> function1 = this.LIZIZ.LIZJ;
                if (function1 != null && (creationInvoke = function1.invoke(creation)) != null) {
                    creation = creationInvoke;
                }
            }
        } else {
            creation = CreationDslKt.creation(new ALambdaS893S0100000_9(this, 503));
        }
        IComposerService iComposerServiceComposerService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).composerService();
        Activity activity = (Activity) this.LIZ.LIZ;
        AlbumComposer album = creation.getAlbum();
        Intrinsics.checkNotNull(album);
        iComposerServiceComposerService.startAlbum(activity, album, creation.getInfiniEditor(), creation.getPublish(), creation.getBizData(), creation.getDataConfig(), creation.getFeatureConfig(), creation.getFlowConfig(), creation.getCallback());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C422010GZw(C0GL0 commonData, C418580GMr bizData) {
        Creation creation;
        DataConfig dataConfig;
        AICreationStickerInfo aiCreationStickerInfo;
        String shootEnterFrom;
        String str;
        String str2;
        String string;
        String activityMobJson;
        String activityExtraJson;
        RecordInspireModel recordInspireModel;
        InteractStickerStruct interactStickerStructLJIIIZ;
        Map<String, String> passthoughMobParams;
        String sentenceId;
        CommerceModel commerceModel;
        Creation creation2;
        PublishComposer publish;
        Hotspot hotspot;
        String keyword;
        Creation creation3;
        PublishComposer publish2;
        Hotspot hotspot2;
        EditReportModel editReportModel;
        EditReportModel editReportModel2;
        EditReportModel editReportModel3;
        EditReportModel editReportModel4;
        EditReportModel editReportModel5;
        String shootWay;
        EditReportModel editReportModel6;
        String enterFrom;
        DataConfigCompat dataConfigCompat;
        Creation creation4;
        super(commonData);
        Intrinsics.checkNotNullParameter(commonData, "commonData");
        Intrinsics.checkNotNullParameter(bizData, "bizData");
        this.LIZIZ = bizData;
        ShortVideoContext shortVideoContext = commonData.LIZIZ;
        this.LIZJ = shortVideoContext;
        String str3 = null;
        if (shortVideoContext != null) {
            creation = shortVideoContext.U6;
        } else {
            creation = null;
        }
        this.LIZLLL = creation;
        if (shortVideoContext != null && (creation4 = shortVideoContext.U6) != null) {
            dataConfig = creation4.getDataConfig();
        } else {
            dataConfig = null;
        }
        if ((dataConfig instanceof DataConfigCompat) && (dataConfigCompat = (DataConfigCompat) dataConfig) != null) {
            aiCreationStickerInfo = dataConfigCompat.getAiCreationStickerInfo();
        } else {
            aiCreationStickerInfo = null;
        }
        this.LJ = aiCreationStickerInfo;
        this.LJFF = commonData.LIZLLL;
        ShortVideoContext shortVideoContext2 = commonData.LIZIZ;
        String str4 = "UgcFusionAlbumJumper";
        this.LJI = (shortVideoContext2 == null || (editReportModel6 = shortVideoContext2.getEditReportModel()) == null || (enterFrom = editReportModel6.getEnterFrom()) == null) ? "UgcFusionAlbumJumper" : enterFrom;
        ShortVideoContext shortVideoContext3 = commonData.LIZIZ;
        if (shortVideoContext3 != null && (editReportModel5 = shortVideoContext3.getEditReportModel()) != null && (shootWay = editReportModel5.getShootWay()) != null) {
            str4 = shootWay;
        }
        this.LJII = str4;
        ShortVideoContext shortVideoContext4 = commonData.LIZIZ;
        if (shortVideoContext4 != null && (editReportModel4 = shortVideoContext4.getEditReportModel()) != null) {
            shootEnterFrom = editReportModel4.getShootEnterFrom();
        } else {
            shootEnterFrom = null;
        }
        this.LJIIIIZZ = shootEnterFrom;
        ShortVideoContext shortVideoContext5 = commonData.LIZIZ;
        if (shortVideoContext5 != null) {
            str = shortVideoContext5.b4;
        } else {
            str = null;
        }
        this.LJIIIZ = str;
        if (shortVideoContext5 != null) {
            str2 = shortVideoContext5.d5;
        } else {
            str2 = null;
        }
        this.LJIIJ = str2;
        if (shortVideoContext5 != null) {
            string = Integer.valueOf(shortVideoContext5.X4).toString();
        } else {
            string = null;
        }
        this.LJIIJJI = string;
        ShortVideoContext shortVideoContext6 = commonData.LIZIZ;
        if (shortVideoContext6 != null && (editReportModel3 = shortVideoContext6.getEditReportModel()) != null) {
            activityMobJson = editReportModel3.getActivityMobJson();
        } else {
            activityMobJson = null;
        }
        this.LJIIL = activityMobJson;
        ShortVideoContext shortVideoContext7 = commonData.LIZIZ;
        if (shortVideoContext7 != null && (editReportModel2 = shortVideoContext7.getEditReportModel()) != null) {
            activityExtraJson = editReportModel2.getActivityExtraJson();
        } else {
            activityExtraJson = null;
        }
        this.LJIILIIL = activityExtraJson;
        ShortVideoContext shortVideoContext8 = commonData.LIZIZ;
        if (shortVideoContext8 != null) {
            recordInspireModel = shortVideoContext8.M6;
        } else {
            recordInspireModel = null;
        }
        this.LJIILJJIL = recordInspireModel;
        if (shortVideoContext8 != null) {
            interactStickerStructLJIIIZ = shortVideoContext8.LJIIIZ();
        } else {
            interactStickerStructLJIIIZ = null;
        }
        this.LJIILL = interactStickerStructLJIIIZ;
        ShortVideoContext shortVideoContext9 = commonData.LIZIZ;
        if (shortVideoContext9 != null && (editReportModel = shortVideoContext9.getEditReportModel()) != null) {
            passthoughMobParams = editReportModel.getPassthoughMobParams();
        } else {
            passthoughMobParams = null;
        }
        this.LJIILLIIL = passthoughMobParams;
        ShortVideoContext shortVideoContext10 = commonData.LIZIZ;
        if (shortVideoContext10 == null || (creation3 = shortVideoContext10.U6) == null || (publish2 = creation3.getPublish()) == null || (hotspot2 = publish2.getHotspot()) == null || (sentenceId = hotspot2.getHotspotId()) == null) {
            ShortVideoContext shortVideoContext11 = commonData.LIZIZ;
            if (shortVideoContext11 != null && (commerceModel = shortVideoContext11.L0) != null) {
                sentenceId = commerceModel.getSentenceId();
            } else {
                sentenceId = null;
            }
        }
        this.LJIIZILJ = sentenceId;
        ShortVideoContext shortVideoContext12 = commonData.LIZIZ;
        if (shortVideoContext12 != null && (creation2 = shortVideoContext12.U6) != null && (publish = creation2.getPublish()) != null && (hotspot = publish.getHotspot()) != null && (keyword = hotspot.getKeyword()) != null) {
            str3 = keyword;
        } else {
            ShortVideoContext shortVideoContext13 = commonData.LIZIZ;
            if (shortVideoContext13 != null) {
                str3 = shortVideoContext13.Z4;
            }
        }
        this.LJIJ = str3;
        this.LJIJI = commonData.LIZJ.getExtra();
        this.LJIJJ = commonData.LIZJ.getEffect();
        this.LJIJJLI = commonData.LIZJ.getEffectList();
    }
}
