package X;

import com.bytedance.wave.core.WaveNet;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.publish.UtilFunsKt;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackStickerData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackSyntheticData;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.wavepublish.cloudcompile.InfiniCloudCompileManager;
import com.ss.ugc.aweme.creative.PublishSafeModel;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TZS, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TZS implements C0TQJ {
    public final C0TTS LIZ;
    public final C744950T3y LIZIZ;
    public final C0T50 LIZJ;
    public WaveNet LIZLLL;
    public PublishCallback LJ;
    public final C0T6I LJFF;
    public final C0T5N LJI;
    public InfiniCloudCompileManager LJII;
    public final InfiniPackData LJIIIIZZ;

    @Override // X.C0TQJ
    public final void LIZIZ(C351801Ib info) {
        Intrinsics.checkNotNullParameter(info, "info");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0050  */
    /* JADX WARN: Type inference failed for: r0v317, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v322, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL() {
        /*
            Method dump skipped, instructions count: 2255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0TZS.LIZLLL():void");
    }

    @Override // X.C0TQJ
    public final void reStart() {
        C740490SuS c740490SuS = C740490SuS.LIZIZ;
        C1G59.LJIILJJIL(c740490SuS, "InfiniSingleVideoPublisher", "InfiniSingleVideoPublisher restart");
        WaveNet waveNet = this.LIZLLL;
        if (waveNet == null) {
            Intrinsics.throwUninitializedPropertyAccessException("net");
            waveNet = null;
        }
        if (waveNet.LIZJ() instanceof C1I4N) {
            C1G59.LJIILJJIL(c740490SuS, "InfiniSingleVideoPublisher", "InfiniSingleVideoPublisher restart and reinit");
            LIZLLL();
        }
        LJFF();
    }

    public final void LJFF() {
        InfiniPackSyntheticData syntheticData;
        InfiniPackData infiniPackData;
        InfiniPackStickerData stickerData;
        InfoStickerModel infoStickerModel;
        InfiniPackData infiniPackData2;
        InfiniPackStickerData stickerData2;
        WaveNet waveNet = null;
        if (this.LIZ.LIZIZ.getPrePublishType() == 0) {
            C0TTS c0tts = this.LIZ;
            WaveNet waveNet2 = this.LIZLLL;
            if (waveNet2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("net");
                waveNet2 = null;
            }
            C0TKQ.LIZJ(c0tts, String.valueOf(waveNet2.hashCode()));
            C744950T3y c744950T3y = this.LIZIZ;
            BaseShortVideoContext editModel = this.LIZ.LIZIZ.getEditModel();
            Intrinsics.checkNotNull(editModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.infini.CreationData");
            CreationData creationData = (CreationData) editModel;
            CreationData creationData2 = this.LIZIZ.LIZ;
            String encodedAudioOutputFile = creationData2.getSafeData().getEncodedAudioOutputFile();
            if (encodedAudioOutputFile == null || encodedAudioOutputFile.length() <= 0) {
                encodedAudioOutputFile = null;
            }
            creationData.getSafeData().setEncodedAudioOutputFile(encodedAudioOutputFile);
            InfiniPackData infiniPackData3 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData2.getEditorData().getPackData());
            if (infiniPackData3 != null && (stickerData = infiniPackData3.getStickerData()) != null && (infoStickerModel = stickerData.getInfoStickerModel()) != null && (infiniPackData2 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData())) != null && (stickerData2 = infiniPackData2.getStickerData()) != null) {
                stickerData2.setInfoStickerModel(infoStickerModel);
            }
            InfiniPackData infiniPackData4 = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData2.getEditorData().getPackData());
            if (infiniPackData4 != null && (syntheticData = infiniPackData4.getSyntheticData()) != null && (infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData())) != null) {
                infiniPackData.setSyntheticData(syntheticData);
            }
            PublishSafeModel publishSafeModel = creationData.getPublishSafeModel();
            Intrinsics.checkNotNullExpressionValue(publishSafeModel, "getPublishSafeModel(...)");
            PublishSafeModel publishSafeModel2 = creationData2.getPublishSafeModel();
            Intrinsics.checkNotNullExpressionValue(publishSafeModel2, "getPublishSafeModel(...)");
            UtilFunsKt.LIZ(publishSafeModel, publishSafeModel2);
            creationData.getEditReportModel().setVideoQualityParams(creationData2.getEditReportModel().getVideoQualityParams());
            c744950T3y.getClass();
            c744950T3y.LIZ = creationData;
            C0T50 c0t50 = this.LIZJ;
            PublishModel publishModel = this.LIZ.LIZIZ;
            c0t50.getClass();
            Intrinsics.checkNotNullParameter(publishModel, "<set-?>");
            c0t50.LIZ = publishModel;
            C0T6I c0t6i = this.LJFF;
            C0TQH c0tqh = this.LIZ.LIZ;
            c0t6i.getClass();
            Intrinsics.checkNotNullParameter(c0tqh, "<set-?>");
            c0t6i.LIZ = c0tqh;
            this.LJI.LIZJ();
        }
        WaveNet waveNet3 = this.LIZLLL;
        if (waveNet3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("net");
        } else {
            waveNet = waveNet3;
        }
        waveNet.LJII();
    }

    @Override // X.C0TQJ
    public final void LIZJ(PublishCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1G59.LJIILJJIL(C740490SuS.LIZIZ, "InfiniSingleVideoPublisher", "InfiniPublisher start");
        this.LJ = callback;
        LIZLLL();
        LJFF();
    }

    @Override // X.C0TQJ
    public final void LIZ(C745200T4x cancelInfo) {
        Intrinsics.checkNotNullParameter(cancelInfo, "cancelInfo");
        InfiniCloudCompileManager infiniCloudCompileManager = this.LJII;
        WaveNet waveNet = null;
        if (infiniCloudCompileManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cloudCompileManager");
            infiniCloudCompileManager = null;
        }
        infiniCloudCompileManager.LJIIIIZZ();
        WaveNet waveNet2 = this.LIZLLL;
        if (waveNet2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("net");
        } else {
            waveNet = waveNet2;
        }
        waveNet.LIZIZ(cancelInfo);
    }

    public final void LJ(CreationData creationData) {
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
        if (infiniPackData == null) {
            infiniPackData = this.LJIIIIZZ;
        }
        Intrinsics.checkNotNull(infiniPackData);
        String creationId = creationData.getEditContextModel().getCreationId();
        Intrinsics.checkNotNull(creationId);
        C0TZA.LIZIZ(infiniPackData, creationId);
    }

    public C0TZS(C0TTS record, C744950T3y creationDataContainer, C0T50 publishModelContainer) {
        Intrinsics.checkNotNullParameter(record, "record");
        Intrinsics.checkNotNullParameter(creationDataContainer, "creationDataContainer");
        Intrinsics.checkNotNullParameter(publishModelContainer, "publishModelContainer");
        this.LIZ = record;
        this.LIZIZ = creationDataContainer;
        this.LIZJ = publishModelContainer;
        this.LJFF = new C0T6I(record.LIZ);
        this.LJI = new C0T5N();
        this.LJIIIIZZ = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationDataContainer.LIZ.getEditorData().getPackData());
    }
}
