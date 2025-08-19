package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.groot.GrootStickerModel;
import com.ss.android.ugc.aweme.shortvideo.edit.CompileProbeResult;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.AudioEffectParam;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideEffectMusicModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideImageTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniAudioEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackSyntheticData;
import com.ss.android.ugc.aweme.shortvideo.infini.infini.subtitle.InfiniSubtitlesTemplateData;
import com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider.InfiniCreationDataProvider;
import com.ss.android.ugc.aweme.shortvideo.subtitle.LanguageData;
import com.ss.android.ugc.aweme.shortvideo.subtitle.UtteranceWithWords;
import com.ss.android.ugc.aweme.shortvideo.upload.UploadSpeedInfo;
import com.ss.android.ugc.aweme.sticker.data.GrootDetailInfoStruct;
import com.ss.android.ugc.aweme.sticker.data.GrootModelResultStruct;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import com.ss.ugc.aweme.creative.FilterModel;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TJz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C749120TJz extends InfiniCreationDataProvider {
    public final InfiniPackData LJIIIIZZ;

    @Override // com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider.InfiniCreationDataProvider, X.InterfaceC744940T3x
    public final int kp() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider.InfiniCreationDataProvider, X.InterfaceC744940T3x
    public final String Hj() {
        return this.LJIIIIZZ.getOriginalResolutionMulti();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider.InfiniCreationDataProvider, X.InterfaceC744940T3x
    public final boolean LJJIJ() {
        return InfiniPackDataReviewerExtKt.LJJL(this.LJIIIIZZ);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider.InfiniCreationDataProvider, X.InterfaceC744940T3x
    public final boolean Sl() {
        return InfiniPackDataReviewerExtKt.LJIILL(this.LJIIIIZZ);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider.InfiniCreationDataProvider, X.InterfaceC744940T3x
    public final boolean bm() {
        return C748080TFz.LJIILIIL(this.LIZ, false);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider.InfiniCreationDataProvider, X.InterfaceC744940T3x
    public final String cn() {
        return super.cn();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider.InfiniCreationDataProvider, X.InterfaceC744940T3x
    public final String getNleData() {
        return this.LJIIIIZZ.getNleString();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider.InfiniCreationDataProvider, X.InterfaceC744940T3x
    public final String getOriginalResolution() {
        return this.LJIIIIZZ.getOriginResolution();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider.InfiniCreationDataProvider, X.InterfaceC744940T3x
    public final boolean sf() {
        return InfiniPackDataReviewerExtKt.LJJJLL(this.LJIIIIZZ);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider.InfiniCreationDataProvider, X.InterfaceC744940T3x
    public final boolean ur() {
        return this.LJIIIIZZ.hasOriginalSoundFile();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider.InfiniCreationDataProvider, X.InterfaceC744940T3x
    public final InfoStickerModel LJJIIZI() {
        return this.LJIIIIZZ.getStickerData().getInfoStickerModel();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider.InfiniCreationDataProvider, X.InterfaceC744940T3x
    public final boolean Nk() {
        return this.LJIIIIZZ.getEditedData().isTrimmed();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider.InfiniCreationDataProvider, X.InterfaceC744940T3x
    public final SlideGenericTemplateModel cj() {
        InfiniEditEffectData editPageEffectData = this.LJIIIIZZ.getEditPageEffectData();
        if (editPageEffectData != null) {
            return editPageEffectData.getSlideGenericTemplateModel();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider.InfiniCreationDataProvider, X.InterfaceC744940T3x
    public final SlideImageTemplateModel cr() {
        InfiniEditEffectData editPageEffectData = this.LJIIIIZZ.getEditPageEffectData();
        if (editPageEffectData != null) {
            return editPageEffectData.getSlideImageTemplateModel();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider.InfiniCreationDataProvider, X.InterfaceC744940T3x
    public final SlideEffectMusicModel es() {
        InfiniEditEffectData editPageEffectData = this.LJIIIIZZ.getEditPageEffectData();
        if (editPageEffectData != null) {
            return editPageEffectData.getSlideEffectMusicModel();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider.InfiniCreationDataProvider, X.InterfaceC744940T3x
    public final int ls() {
        return this.LJIIIIZZ.getOriginDataList().size();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider.InfiniCreationDataProvider, X.InterfaceC744940T3x
    public final GrootModelResultStruct<GrootDetailInfoStruct> ps() {
        return this.LJIIIIZZ.getStickerData().getGrootModelResultStructFromSmartScan();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider.InfiniCreationDataProvider, X.InterfaceC744940T3x
    public final boolean rk() {
        return this.LJIIIIZZ.getSyntheticData().isSyntheticHardEncode();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider.InfiniCreationDataProvider, X.InterfaceC744940T3x
    public final boolean Jk() {
        if (this.LJIIIIZZ.getAiImageExpandData().getStatus() == 1 || C749640TLz.LIZJ(C749640TLz.LIZIZ(this.LJIIIIZZ))) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider.InfiniCreationDataProvider, X.InterfaceC744940T3x
    public final String LJJIII() {
        return ((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) this.LJIIIIZZ.getOriginDataList())).getDraftDirFilePath();
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider.InfiniCreationDataProvider, X.InterfaceC744940T3x
    public final InterfaceC744920T3v Li() {
        if (this.LJIIIIZZ.getOriginDataList().isEmpty()) {
            return null;
        }
        return new C0TK0(this);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider.InfiniCreationDataProvider, X.InterfaceC744940T3x
    public final String Uo() {
        if (CreationReviewerExtKt.g(this.LIZ)) {
            return C0TGL.LIZJ(this.LJIIIIZZ).getOutputPath();
        }
        return "";
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider.InfiniCreationDataProvider, X.InterfaceC744940T3x
    public final FilterModel Vm() {
        FilterModel filterModel = this.LJIIIIZZ.getFilterModel();
        if (filterModel == null) {
            return new FilterModel(null, null, null, null, 0, null, null, null, null);
        }
        return filterModel;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider.InfiniCreationDataProvider, X.InterfaceC744940T3x
    public final Map<String, Object> Vp() {
        Map<String, Object> metadataMap = this.LJIIIIZZ.getSyntheticData().getMetadataMap();
        if (metadataMap == null) {
            return new LinkedHashMap();
        }
        return metadataMap;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider.InfiniCreationDataProvider, X.InterfaceC744940T3x
    public final String aj() {
        String selectVoiceTab;
        InfiniAudioEffectData audioEffectData = this.LJIIIIZZ.getAudioEffectData();
        if (audioEffectData == null || (selectVoiceTab = audioEffectData.getSelectVoiceTab()) == null) {
            return "";
        }
        return selectVoiceTab;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider.InfiniCreationDataProvider, X.InterfaceC744940T3x
    public final boolean fl() {
        if (!InfiniPackDataReviewerExtKt.LJJII(this.LJIIIIZZ) && !CreationReviewerExtKt.LLFZ(this.LIZ)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider.InfiniCreationDataProvider, X.InterfaceC744940T3x
    public final String getUploadId() {
        String uploadId;
        InfiniAudioEffectData audioEffectData = this.LJIIIIZZ.getAudioEffectData();
        if (audioEffectData == null || (uploadId = audioEffectData.getUploadId()) == null) {
            return "";
        }
        return uploadId;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider.InfiniCreationDataProvider, X.InterfaceC744940T3x
    public final GrootStickerModel jf() {
        GrootStickerModel grootStickerModel = this.LJIIIIZZ.getStickerData().getGrootStickerModel();
        if (grootStickerModel != null) {
            if (grootStickerModel.getGrootModelResultStruct() == null) {
                grootStickerModel.setGrootModelResultStruct(new GrootModelResultStruct<>());
            }
            return grootStickerModel;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider.InfiniCreationDataProvider, X.InterfaceC744940T3x
    public final boolean Sq() {
        if (this.LJIIIIZZ.getMode() == InfiniPackMode.MULTI && (!this.LIZ.getTodoData().getMusicSyncMusicList().isEmpty()) && Intrinsics.areEqual(CreationReviewerExtKt.LJJIL(this.LIZ), "sound_sync")) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider.InfiniCreationDataProvider, X.InterfaceC744940T3x
    public final boolean Fp() {
        String currentSlotsType;
        String currentLanguage;
        InfiniSubtitlesTemplateData subtitlesTemplate;
        ArrayList<UtteranceWithWords> subtitleList;
        LanguageData languageData;
        InfiniSubtitlesTemplateData subtitlesTemplate2 = this.LJIIIIZZ.getSubtitlesTemplate();
        Boolean boolValueOf = null;
        if (subtitlesTemplate2 != null) {
            currentSlotsType = subtitlesTemplate2.getCurrentSlotsType();
        } else {
            currentSlotsType = null;
        }
        InfiniSubtitlesTemplateData subtitlesTemplate3 = this.LJIIIIZZ.getSubtitlesTemplate();
        if (subtitlesTemplate3 != null && (languageData = subtitlesTemplate3.getLanguageData(currentSlotsType)) != null) {
            currentLanguage = languageData.getCurrentLanguage();
        } else {
            currentLanguage = null;
        }
        InfoStickerModel infoStickerModelLJJIIZI = LJJIIZI();
        if (infoStickerModelLJJIIZI != null) {
            boolValueOf = Boolean.valueOf(infoStickerModelLJJIIZI.hasSubtitle());
        }
        if (C759160TjT.LIZLLL(boolValueOf) || (currentLanguage != null && (subtitlesTemplate = this.LJIIIIZZ.getSubtitlesTemplate()) != null && (subtitleList = subtitlesTemplate.getSubtitleList(currentSlotsType, currentLanguage)) != null && (!subtitleList.isEmpty()))) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider.InfiniCreationDataProvider, X.InterfaceC744940T3x
    public final AudioEffectParam getVeAudioEffectParam() {
        AudioEffectParam audioEffectParam = new AudioEffectParam("", 0, 0, "", "", 0, 0, null, null, 0, "", "");
        InfiniAudioEffectData audioEffectData = this.LJIIIIZZ.getAudioEffectData();
        if (audioEffectData != null) {
            String uploadId = audioEffectData.getUploadId();
            String str = "";
            if (uploadId == null) {
                uploadId = "";
            }
            audioEffectParam.setUploadId(uploadId);
            String effectPath = audioEffectData.getEffectPath();
            if (effectPath == null) {
                effectPath = "";
            }
            audioEffectParam.setEffectPath(effectPath);
            String effectTag = audioEffectData.getEffectTag();
            if (effectTag == null) {
                effectTag = "";
            }
            audioEffectParam.setEffectTag(effectTag);
            String voiceConversionAudioPath = audioEffectData.getVoiceConversionAudioPath();
            if (voiceConversionAudioPath != null) {
                str = voiceConversionAudioPath;
            }
            audioEffectParam.setVoiceConversionAudioPath(str);
        }
        return audioEffectParam;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider.InfiniCreationDataProvider, X.InterfaceC744940T3x
    public final void setNleData(String str) {
        this.LJIIIIZZ.setNleString(str);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider.InfiniCreationDataProvider, X.InterfaceC744940T3x
    public final void Ni(Map<String, Object> map) {
        if (map != null) {
            InfiniPackSyntheticData syntheticData = this.LJIIIIZZ.getSyntheticData();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(map);
            syntheticData.setMetadataMap(linkedHashMap);
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider.InfiniCreationDataProvider, X.InterfaceC744940T3x
    public final void ym(EventMapBuilder uploadParam) {
        Intrinsics.checkNotNullParameter(uploadParam, "uploadParam");
        CompileProbeResult compileProbeResult = this.LJIIIIZZ.getSyntheticData().getCompileProbeResult();
        if (compileProbeResult == null || compileProbeResult.getStatus().getState() != CompileProbeResult.State.SUCCESS) {
            UploadSpeedInfo uploadSpeedInfo = this.LIZ.getPublishMobData().getUploadSpeedInfo();
            Intrinsics.checkNotNullParameter(uploadSpeedInfo, "uploadSpeedInfo");
        }
        uploadParam.appendParam("upload_probe_speed", this.LIZ.getPublishMobData().getUploadSpeedInfo().getSpeed());
        String smartCompileResult = this.LJIIIIZZ.getSyntheticData().getSmartCompileResult();
        if (smartCompileResult == null) {
            smartCompileResult = "";
        }
        uploadParam.appendParam("model_enc_result", smartCompileResult);
        uploadParam.appendParam("used_compiler_setting_group", this.LIZ.getPublishMobData().getUploadSpeedInfo().getUsedCompilerSettingGroup());
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider.InfiniCreationDataProvider, X.InterfaceC744940T3x
    public final void op(EventMapBuilder uploadParam) {
        Intrinsics.checkNotNullParameter(uploadParam, "uploadParam");
        CompileProbeResult compileProbeResult = this.LJIIIIZZ.getSyntheticData().getCompileProbeResult();
        if (compileProbeResult != null) {
            uploadParam.appendParam("pre_code", compileProbeResult.getStatus().getVeCode());
            uploadParam.appendParam("pre_tools_code", compileProbeResult.getStatus().getToolsCode());
            CompileProbeResult.ResultData data = compileProbeResult.getData();
            if (data != null) {
                uploadParam.appendParam("pre_duration", data.getDurationMs());
                uploadParam.appendParam("pre_bitrate", Float.valueOf(data.getOptBitrate()));
                uploadParam.appendParam("pre_psnr", Float.valueOf(data.getPsnr()));
                uploadParam.appendParam("pre_encoder_type", data.getEncoderType());
                uploadParam.appendParam("pre_encode_width", data.getEncodeWidth());
                uploadParam.appendParam("pre_encode_height", data.getEncodeHeight());
                uploadParam.appendParam("pre_max_bitrate", data.getMaxBitrate());
                uploadParam.appendParam("pre_preset", data.getPreset());
                uploadParam.appendParam("pre_crf", data.getSettingCrf());
                uploadParam.appendParam("pre_gop", data.getGop());
                uploadParam.appendParam("pre_qpoffset", Double.valueOf(data.getQpOffset()));
                uploadParam.appendParam("pre_result_bitrate", Float.valueOf(data.getResultBitrate()));
                uploadParam.appendParam("pre_optimize_crf", data.getOptimizeCrf());
                uploadParam.appendParam("hw_opt_bitrate_set_result", Float.valueOf(data.getSetHWOptBitrateResult()));
                uploadParam.appendParam("pre_bitrate_status", Float.valueOf(data.getPreBitrateStatus()));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C749120TJz(CreationData creationData, InfiniPackData packData) {
        super(creationData);
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(packData, "packData");
        this.LJIIIIZZ = packData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C749120TJz(CreationData creationData, int i) {
        super(creationData);
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        this.LJIIIIZZ = creationData.getEditorData().getPackData().get(i);
    }
}
