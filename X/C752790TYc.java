package X;

import com.bytedance.ies.nle.editor_jni.NLEVideoEncodeSettings;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.watermark.IWaterMarkService;
import com.ss.android.ugc.aweme.shortvideo.SynthetiseResult;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.videoquality.processor.PublishStageAllSceneVideoConfigProcessor;
import com.ss.android.ugc.aweme.wavepublish.infini.compile.InfiniBaseNLECompiler;
import com.ss.android.ugc.aweme.wavepublish.infini.strategy.InfiniPublishVideoOutputSizeProcessor;
import com.ss.android.vesdk.VEWatermarkParam;
import com.ss.ugc.aweme.creative.UploadSaveModel;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TYc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C752790TYc extends InfiniBaseNLECompiler {
    public final CreationData LJIILIIL;
    public final InfiniPackData LJIILJJIL;
    public final C749440TLf LJIILL;

    @Override // com.ss.android.ugc.aweme.wavepublish.infini.compile.InfiniBaseNLECompiler
    public final NLEVideoEncodeSettings LJIIIZ(String outPutPath) {
        int saveType;
        String localTempPath;
        Object raw;
        VEWatermarkParam vEWatermarkParam;
        int i;
        Intrinsics.checkNotNullParameter(outPutPath, "outPutPath");
        C749440TLf c749440TLf = this.LJIILL;
        String strLJJIZ = C2268221DjV.LIZ().LJJIIJ().LJJIZ(this.LIZ);
        ((C1114520f03) this.LJFF.LJI()).LJJIII();
        this.LJIILL.LJIILIIL(ArraysKt___ArraysJvmKt.toTypedArray(this.LJIILL.LIZIZ()));
        int[] iArr = {this.LJIILJJIL.getSyntheticData().getWatermarkVideoWidth(), this.LJIILJJIL.getSyntheticData().getWatermarkVideoHeight()};
        UploadSaveModel saveModel = this.LJIILIIL.getPublishModel().getSaveModel();
        if (saveModel != null) {
            saveType = saveModel.getSaveType();
        } else {
            saveType = 0;
        }
        UploadSaveModel saveModel2 = this.LJIILIIL.getPublishModel().getSaveModel();
        if (saveModel2 == null || (localTempPath = saveModel2.getLocalTempPath()) == null) {
            localTempPath = "";
        }
        boolean zLIZLLL = C749400TLb.LIZLLL(saveType);
        IWaterMarkService.IWatermarkParam iWatermarkParamCreateWatermark = IExternalService.Companion.ensureReady().abilityService().waterMarkService().watermarkParamBuilderService().createWatermark(saveType, localTempPath, C2317371Fga.LJIJI.getCurrentUser(), iArr, false, "", zLIZLLL);
        if (zLIZLLL && iWatermarkParamCreateWatermark != null && (i = iArr[1] - iArr[0]) > 0) {
            iWatermarkParamCreateWatermark.setYOffset(iWatermarkParamCreateWatermark.getYOffset() + (i / 2));
        }
        if (iWatermarkParamCreateWatermark != null) {
            raw = iWatermarkParamCreateWatermark.getRaw();
        } else {
            raw = null;
        }
        if (raw instanceof VEWatermarkParam) {
            vEWatermarkParam = (VEWatermarkParam) raw;
        } else {
            vEWatermarkParam = null;
        }
        NLEVideoEncodeSettings nLEVideoEncodeSettingsLIZ = C756300Ter.LIZIZ.LIZ(new PublishStageAllSceneVideoConfigProcessor(new C1IAF(c749440TLf, strLJJIZ, false, null, vEWatermarkParam, new SynthetiseResult(), null, this.LJIIJ, this.LJIIJJI)).LIZ());
        nLEVideoEncodeSettingsLIZ.LJJLIIIJILLIZJL(false);
        return nLEVideoEncodeSettingsLIZ;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C752790TYc(CreationData creationData, InfiniPackData packData, String nleString) {
        String creationId = creationData.getEditContextModel().getCreationId();
        creationId = creationId == null ? "" : creationId;
        Intrinsics.checkNotNullParameter(packData, "packData");
        Intrinsics.checkNotNullParameter(nleString, "nleString");
        super(creationId, packData.getUuid(), nleString, false, (List) null, 120);
        this.LJIILIIL = creationData;
        this.LJIILJJIL = packData;
        this.LJIILL = new C749440TLf(creationData, packData, new InterfaceC749450TLg() { // from class: X.0TYu
            @Override // X.InterfaceC749450TLg
            public final int[] LIZIZ() {
                C752790TYc c752790TYc = this.LIZ;
                return new InfiniPublishVideoOutputSizeProcessor(c752790TYc.LJIILIIL, c752790TYc.LJIILJJIL).LIZ();
            }
        });
    }
}
