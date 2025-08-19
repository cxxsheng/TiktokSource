package X;

import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.BizDataSchemaCompat;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.YuandanBizData;
import com.ss.android.ugc.aweme.services.composer.editor.MvThemeComposer;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.shortvideo.editmodel.MvThemeCreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.tools.infini.launch.AnnualMemoryPackComposer2NLEModel;
import com.ss.android.ugc.aweme.tools.infini.launch.CutSamePackCompose2NLEModel;
import com.ss.android.ugc.aweme.tools.infini.launch.DefaultPackComposer2NLEModel;
import com.ss.android.ugc.aweme.tools.infini.launch.MVPackComposer2NLEModel;
import com.ss.android.ugc.aweme.tools.infini.launch.PixelPlasticPackComposer2NLEModel;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticModel;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tlf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C760520Tlf {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(InterfaceC718340Rzp interfaceC718340Rzp, CreationData creationData) {
        if ((interfaceC718340Rzp instanceof PixelPlasticPackComposer2NLEModel) && creationData != null && CreationReviewerExtKt.LLLILZJ(creationData)) {
            IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).generalPostService().dismissProgressLoading();
        }
    }

    public static NLEModel LIZ(PackComposer composer, Pair surfaceSize, CreationData creationData, InfiniPackData data) {
        InterfaceC718340Rzp defaultPackComposer2NLEModel;
        PixelPlasticModel pixelPlasticModel;
        MvThemeCreationData mvThemeCreationData;
        MvThemeCreationData mvThemeCreationData2;
        BizDataSchemaCompat bizDataSchemaCompat;
        YuandanBizData yuanDanConfig;
        Integer memoryType;
        Creation creation;
        Intrinsics.checkNotNullParameter(composer, "composer");
        Intrinsics.checkNotNullParameter(surfaceSize, "surfaceSize");
        Intrinsics.checkNotNullParameter(data, "data");
        C760440TlX.LIZIZ = false;
        if (creationData != null && creationData.isCoverEditPage()) {
            defaultPackComposer2NLEModel = new DefaultPackComposer2NLEModel();
        } else {
            BizData bizData = null;
            if (creationData != null && (creation = creationData.getCreation()) != null) {
                bizData = creation.getBizData();
            }
            if ((bizData instanceof BizDataSchemaCompat) && (bizDataSchemaCompat = (BizDataSchemaCompat) bizData) != null && (yuanDanConfig = bizDataSchemaCompat.getYuanDanConfig()) != null && (memoryType = yuanDanConfig.getMemoryType()) != null && memoryType.intValue() == 1) {
                defaultPackComposer2NLEModel = new AnnualMemoryPackComposer2NLEModel();
            } else {
                MvThemeComposer mvThemeComposer = composer.getMvThemeComposer();
                if (mvThemeComposer != null && (mvThemeCreationData2 = mvThemeComposer.getMvThemeCreationData()) != null && mvThemeCreationData2.getMvCutSameData() != null) {
                    defaultPackComposer2NLEModel = new CutSamePackCompose2NLEModel();
                } else {
                    MvThemeComposer mvThemeComposer2 = composer.getMvThemeComposer();
                    if (mvThemeComposer2 != null && (mvThemeCreationData = mvThemeComposer2.getMvThemeCreationData()) != null && mvThemeCreationData.getMvCreateVideoData() != null) {
                        defaultPackComposer2NLEModel = new MVPackComposer2NLEModel();
                    } else if (creationData != null && (pixelPlasticModel = creationData.getPixelPlasticModel()) != null && pixelPlasticModel.getSdkModel() != null && !creationData.fromDraft()) {
                        defaultPackComposer2NLEModel = new PixelPlasticPackComposer2NLEModel();
                    } else if (C760180Tl7.LIZIZ(composer).isLive()) {
                        defaultPackComposer2NLEModel = new C760530Tlg();
                    } else {
                        defaultPackComposer2NLEModel = new DefaultPackComposer2NLEModel();
                    }
                }
            }
        }
        NLEModel nLEModelLIZ = defaultPackComposer2NLEModel.LIZ(composer, surfaceSize, creationData, data);
        LIZIZ(defaultPackComposer2NLEModel, creationData);
        return nLEModelLIZ;
    }
}
