package X;

import Y.AObjectS319S0100000_28;
import Y.AObjectS507S0100000_28;
import android.text.TextUtils;
import com.byted.mgl.merge.local.BuildConfig;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.qrcode.view.LoadingDialog;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.services.external.IInfoService;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.services.external.ui.StickerDownloadConfig;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.ugc.aweme.commerce.CommerceModel;
import java.util.UUID;

/* renamed from: X.0kzm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1344990kzm extends SimpleServiceLoadCallback {
    public final /* synthetic */ String LIZ;
    public final /* synthetic */ String LIZIZ;
    public final /* synthetic */ int LIZJ;
    public final /* synthetic */ Integer LIZLLL;
    public final /* synthetic */ C1345010kzo LJ;

    public final String LIZ() {
        RecordConfig recordConfig = this.LJ.LJFF;
        if (recordConfig != null && !TextUtils.isEmpty(recordConfig.getEnterFrom())) {
            return this.LJ.LJFF.getEnterFrom();
        }
        return this.LJ.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback, com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
    public final void onFailed() {
        LoadingDialog loadingDialog = this.LJ.LIZ;
        if (loadingDialog != null) {
            C0X1W.LIZ(loadingDialog);
        }
        C1345050kzs c1345050kzs = this.LJ.LJI;
        if (c1345050kzs != null) {
            c1345050kzs.onFinish(2006);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback, com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
    public final void onOK() {
        LoadingDialog loadingDialog = this.LJ.LIZ;
        if (loadingDialog != null) {
            C0X1W.LIZ(loadingDialog);
        }
        C1345050kzs c1345050kzs = this.LJ.LJI;
        if (c1345050kzs != null) {
            c1345050kzs.onFinish(2006);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
    public final void onLoad(AsyncAVService asyncAVService, long j) {
        RecordConfig.Builder builder;
        String string;
        MusicModel musicModelConvertToMusicModel;
        String shootPreviousPage;
        int i;
        RecordConfig recordConfig = this.LJ.LJFF;
        if (recordConfig != null) {
            builder = new RecordConfig.Builder(recordConfig);
        } else {
            builder = new RecordConfig.Builder();
        }
        builder.enterFrom(LIZ());
        RecordConfig recordConfig2 = this.LJ.LJFF;
        if (recordConfig2 != null && !TextUtils.isEmpty(recordConfig2.getCreationId())) {
            string = this.LJ.LJFF.getCreationId();
        } else {
            string = UUID.randomUUID().toString();
        }
        builder.creationId(string);
        builder.newSelectedMethod(this.LJ.LJII);
        builder.shootWay(this.LIZ);
        builder.shootEnterFrom(LIZ());
        Music music = this.LJ.LJIIJ;
        if (music == null) {
            musicModelConvertToMusicModel = null;
        } else {
            musicModelConvertToMusicModel = music.convertToMusicModel();
        }
        builder.musicModel(musicModelConvertToMusicModel);
        builder.shootEnterFrom(LIZ());
        builder.contentSource("upload");
        RecordConfig recordConfig3 = this.LJ.LJFF;
        String str = "";
        if (recordConfig3 != null && !TextUtils.isEmpty(recordConfig3.getShootPreviousPage())) {
            shootPreviousPage = this.LJ.LJFF.getShootPreviousPage();
        } else {
            this.LJ.getClass();
            shootPreviousPage = "";
        }
        builder.shootPreviousPage(shootPreviousPage);
        RecordConfig recordConfig4 = this.LJ.LJFF;
        if (recordConfig4 != null) {
            builder.enterMethod(recordConfig4.getEnterMethod());
            if (this.LJ.LJFF.getActivityVideoType() != null) {
                builder.activityVideoType(this.LJ.LJFF.getActivityVideoType().intValue());
            }
            if (this.LJ.LJFF.getActivityExtraJsonContent() != null) {
                builder.activityExtraJsonContent(this.LJ.LJFF.getActivityExtraJsonContent());
            }
            builder.activityMobContent(this.LJ.LJFF.getActivityMobJsonContent());
            builder.mvPageStyle(this.LJ.LJFF.getMvTemplateStyleType());
            builder.mvShowCollectBtn(this.LJ.LJFF.getMvShowCollectBtn());
            builder.editPageButtonStyle(this.LJ.LJFF.getEditPageButtonStyle());
            CommerceModel commerceModel = this.LJ.LJFF.getCommerceModel();
            if ((TextUtils.equals(this.LIZ, "task_platform") || this.LJ.LJFF.getStarAtlasConfig() != null) && commerceModel != null) {
                builder.commerceModel(commerceModel);
            }
            if (!TextUtils.isEmpty(this.LJ.LJFF.getLastGroupId())) {
                builder.lastGroupId(this.LJ.LJFF.getLastGroupId());
            }
            if (!TextUtils.isEmpty(this.LJ.LJFF.getChallengeId())) {
                builder.challengeId(this.LJ.LJFF.getChallengeId());
            }
            if (!TextUtils.isEmpty(this.LJ.LJFF.getChallengeIds())) {
                builder.challengeIds(this.LJ.LJFF.getChallengeIds());
            }
            if (this.LJ.LJFF.getPresentAlbum() != null) {
                builder.mvPresentAlbum(this.LJ.LJFF.getPresentAlbum());
            }
            if (!TextUtils.isEmpty(this.LJ.LJFF.getPreferedPickBtnTitle())) {
                builder.preferedPickBtnTitle(this.LJ.LJFF.getPreferedPickBtnTitle());
            }
        }
        String str2 = this.LIZIZ;
        this.LJ.getClass();
        IInfoService iInfoServiceInfoService = IExternalService.Companion.getOrDefault().infoService();
        if (iInfoServiceInfoService != null) {
            String region = iInfoServiceInfoService.getRegion(6);
            if (!TextUtils.isEmpty(region)) {
                str = region;
            }
        }
        StickerDownloadConfig stickerDownloadConfig = new StickerDownloadConfig(str2, str, C1280850jKK.LIZLLL.LIZIZ());
        stickerDownloadConfig.setType(Integer.valueOf(this.LIZJ));
        Integer num = this.LIZLLL;
        if (num != null && num.intValue() != 1) {
            stickerDownloadConfig.setTemplateSource(this.LIZLLL);
        }
        int i2 = this.LJ.LJ;
        if (i2 != 1) {
            if (i2 != 8) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            if (i2 != 6) {
                                i = BuildConfig.VERSION_CODE;
                            } else {
                                i = 10006;
                            }
                        } else {
                            i = 10005;
                        }
                    } else {
                        i = 10004;
                    }
                } else {
                    i = 10003;
                }
            } else {
                i = 10007;
            }
        } else {
            i = 10001;
        }
        stickerDownloadConfig.setEnterFromType(i);
        stickerDownloadConfig.setOnFail(new AObjectS319S0100000_28(this, 7));
        stickerDownloadConfig.setOnSuccess(new AObjectS507S0100000_28(this, 14));
        asyncAVService.uiService().recordService().startRecordMV(this.LJ.LIZIZ, builder.build(), stickerDownloadConfig);
    }

    public C1344990kzm(C1345010kzo c1345010kzo, String str, String str2, int i, Integer num) {
        this.LJ = c1345010kzo;
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = i;
        this.LIZLLL = num;
    }
}
