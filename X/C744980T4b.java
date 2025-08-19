package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.autoretry.AutoRetryController;
import com.ss.android.ugc.aweme.beauty.BeautyInfoBuriedPoint;
import com.ss.android.ugc.aweme.scheduler.PublishService;
import com.ss.android.ugc.aweme.shortvideo.AVUploadMiscInfoStruct;
import com.ss.android.ugc.aweme.shortvideo.SynthetiseResult;
import com.ss.android.ugc.aweme.shortvideo.edit.CompileProbeResult;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoFileInfo;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import dmt.av.video.SynthesisSettingsResolverKt;
import java.io.File;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T4b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C744980T4b {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZLLL(C0T4Y fieldsCollector) {
        Intrinsics.checkNotNullParameter(fieldsCollector, "fieldsCollector");
        long[] jArrLIZJ = C749200TKh.LIZJ();
        Context context = C765500Tth.LIZIZ();
        Intrinsics.checkNotNullParameter(context, "context");
        long j = 1024;
        long jLIZ = (int) ((C0SAL.LIZ(context) / j) / j);
        long j2 = jArrLIZJ[1];
        long j3 = jArrLIZJ[2];
        fieldsCollector.LIZJ(jLIZ, "total_mem_use");
        fieldsCollector.LIZJ(j2, "app_mem_use");
        fieldsCollector.LIZJ(j3, "availble_mem");
    }

    public static void LJFF(C0T4Y fieldsCollector) {
        Intrinsics.checkNotNullParameter(fieldsCollector, "fieldsCollector");
        fieldsCollector.LJ("is_hardcode", C704590Rde.LIZIZ());
        fieldsCollector.LJ("compose_code_type", C704590Rde.LIZJ());
        fieldsCollector.LIZIZ(C704590Rde.LJIIIIZZ(), "bite_rate");
        fieldsCollector.LIZ(C704590Rde.LJIIIZ(), "video_quality");
        fieldsCollector.LIZLLL("is_hd_setting", C0TA7.LIZ());
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJI(X.C0T4Y r3, X.InterfaceC744940T3x r4) {
        /*
            java.lang.String r0 = "dataProvider"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "fieldsCollector"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            r4.wr()
            com.ss.android.ugc.aweme.shortvideo.edit.CompileProbeResult r0 = r4.LJJII()
            if (r0 == 0) goto L26
            com.ss.android.ugc.aweme.shortvideo.edit.CompileProbeResult r0 = r4.LJJII()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            com.ss.android.ugc.aweme.shortvideo.edit.CompileProbeResult$ResultStatus r0 = r0.getStatus()
            com.ss.android.ugc.aweme.shortvideo.edit.CompileProbeResult$State r1 = r0.getState()
            com.ss.android.ugc.aweme.shortvideo.edit.CompileProbeResult$State r0 = com.ss.android.ugc.aweme.shortvideo.edit.CompileProbeResult.State.SUCCESS
            if (r1 == r0) goto L2f
        L26:
            com.ss.android.ugc.aweme.shortvideo.upload.UploadSpeedInfo r1 = r4.wr()
            java.lang.String r0 = "uploadSpeedInfo"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
        L2f:
            com.ss.android.ugc.aweme.shortvideo.upload.UploadSpeedInfo r0 = r4.wr()
            long r1 = r0.getSpeed()
            java.lang.String r0 = "upload_probe_speed"
            r3.LIZJ(r1, r0)
            com.ss.android.ugc.aweme.shortvideo.upload.UploadSpeedInfo r0 = r4.wr()
            int r1 = r0.getUsedCompilerSettingGroup()
            java.lang.String r0 = "used_compiler_setting_group"
            r3.LIZ(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C744980T4b.LJI(X.0T4Y, X.0T3x):void");
    }

    public static void LIZ(C0T4Y fieldsCollector, InterfaceC744940T3x dataProvider) {
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        Intrinsics.checkNotNullParameter(fieldsCollector, "fieldsCollector");
        CompileProbeResult compileProbeResultLJJII = dataProvider.LJJII();
        if (compileProbeResultLJJII != null) {
            fieldsCollector.LIZ(compileProbeResultLJJII.getStatus().getVeCode(), "pre_code");
            fieldsCollector.LIZ(compileProbeResultLJJII.getStatus().getToolsCode(), "pre_tools_code");
            CompileProbeResult.ResultData data = compileProbeResultLJJII.getData();
            if (data != null) {
                fieldsCollector.LIZ(data.getDurationMs(), "pre_duration");
                fieldsCollector.LIZIZ(data.getOptBitrate(), "pre_bitrate");
                fieldsCollector.LIZIZ(data.getPsnr(), "pre_psnr");
                fieldsCollector.LIZ(data.getEncoderType(), "pre_encoder_type");
                fieldsCollector.LIZ(data.getEncodeWidth(), "pre_encode_width");
                fieldsCollector.LIZ(data.getEncodeHeight(), "pre_encode_height");
                fieldsCollector.LIZ(data.getMaxBitrate(), "pre_max_bitrate");
                fieldsCollector.LIZ(data.getPreset(), "pre_preset");
                fieldsCollector.LIZ(data.getSettingCrf(), "pre_crf");
                fieldsCollector.LIZ(data.getGop(), "pre_gop");
                fieldsCollector.LIZ.put("pre_qpoffset", String.valueOf(data.getQpOffset()));
                fieldsCollector.LIZIZ(data.getResultBitrate(), "pre_result_bitrate");
                fieldsCollector.LIZ(data.getOptimizeCrf(), "pre_optimize_crf");
            }
        }
    }

    public static void LIZIZ(C0T4Y fieldsCollector, SynthetiseResult compileResult) {
        int bitrate;
        String resolution;
        long duration;
        int codecType;
        Intrinsics.checkNotNullParameter(fieldsCollector, "fieldsCollector");
        Intrinsics.checkNotNullParameter(compileResult, "compileResult");
        fieldsCollector.LIZ(compileResult.synthetiseCPUEncode, "synthetise_cpu_encode");
        long j = compileResult.unableRemuxCode;
        if (j != 0) {
            fieldsCollector.LIZJ(j, "notRemuxErrorcode");
        }
        VideoFileInfo videoFileInfo = compileResult.outputVideoFileInfo;
        int fps = 0;
        if (videoFileInfo != null) {
            bitrate = videoFileInfo.getBitrate();
        } else {
            bitrate = 0;
        }
        fieldsCollector.LIZ(bitrate, "file_bitrate");
        VideoFileInfo videoFileInfo2 = compileResult.outputVideoFileInfo;
        if (videoFileInfo2 == null || (resolution = videoFileInfo2.getResolution()) == null) {
            resolution = "";
        }
        fieldsCollector.LIZLLL("resolution", resolution);
        VideoFileInfo videoFileInfo3 = compileResult.outputVideoFileInfo;
        if (videoFileInfo3 != null) {
            duration = videoFileInfo3.getDuration();
        } else {
            duration = -1;
        }
        fieldsCollector.LIZJ(duration, "file_duration_ms");
        VideoFileInfo videoFileInfo4 = compileResult.outputVideoFileInfo;
        int keyFrameCount = -1;
        if (videoFileInfo4 != null) {
            codecType = videoFileInfo4.getCodecType();
        } else {
            codecType = -1;
        }
        fieldsCollector.LIZ(codecType, "codec_type");
        VideoFileInfo videoFileInfo5 = compileResult.outputVideoFileInfo;
        if (videoFileInfo5 != null) {
            keyFrameCount = videoFileInfo5.getKeyFrameCount();
        }
        fieldsCollector.LIZ(keyFrameCount, "gop");
        VideoFileInfo videoFileInfo6 = compileResult.outputVideoFileInfo;
        if (videoFileInfo6 != null) {
            fps = videoFileInfo6.getFps();
        }
        fieldsCollector.LIZ(fps, "file_fps");
        fieldsCollector.LIZLLL("tab_name", compileResult.getTabName());
        fieldsCollector.LJ("is_fast_import", compileResult.isFastImport);
        fieldsCollector.LJ("has_subtitle", compileResult.hasSubtitle);
    }

    public static void LIZJ(C0T4Y fieldsCollector, InterfaceC744940T3x dataProvider) {
        String str;
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(fieldsCollector, "fieldsCollector");
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        if (dataProvider.rk()) {
            str = "hardcoding";
        } else {
            str = "softcoding";
        }
        fieldsCollector.LIZLLL("compose_coding", str);
        fieldsCollector.LIZLLL("filter_id_list", VideoPublishEditModel.translateNullFilter(dataProvider.Lr()));
        fieldsCollector.LIZLLL("effect_list", dataProvider.pf());
        fieldsCollector.LIZLLL("info_sticker_list", dataProvider.getInfoStickerList());
        fieldsCollector.LIZLLL("prop_list", dataProvider.LJIIJJI());
        fieldsCollector.LIZ(dataProvider.getBeautyModel().getUseBeauty(), "beautify_used");
        fieldsCollector.LIZLLL("beautify_info", BeautyInfoBuriedPoint.LJFF());
        if (dataProvider.Vm().getFilter() == 0) {
            z = true;
        } else {
            z = false;
        }
        fieldsCollector.LJ("video_edit_page_filter", z);
        if (C719710S4w.LJIIIZ(dataProvider) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        fieldsCollector.LJ("is_reencode", z2);
        long j = 1024;
        fieldsCollector.LIZJ(C0T4X.LIZ(dataProvider) / j, "file_size");
        fieldsCollector.LJ("checkFastImport", C719710S4w.LIZIZ(dataProvider));
        fieldsCollector.LIZLLL("original_resolution", dataProvider.getOriginalResolution());
        fieldsCollector.LIZ(dataProvider.ul(), "source_codec_type");
        fieldsCollector.LIZLLL("source_fps", String.valueOf(dataProvider.LJIIZILJ()));
        fieldsCollector.LIZLLL("source_resolution", dataProvider.LJII());
        InterfaceC744920T3v interfaceC744920T3vLi = dataProvider.Li();
        if (interfaceC744920T3vLi != null) {
            fieldsCollector.LIZLLL("source_file_bitrate", String.valueOf(interfaceC744920T3vLi.LJJIIZI()));
            fieldsCollector.LIZLLL("source_duration", String.valueOf(interfaceC744920T3vLi.LJJIIZ()));
            File file = new File(interfaceC744920T3vLi.LJJIII());
            if (file.isFile() && file.exists()) {
                fieldsCollector.LIZJ(file.length() / j, "source_file_size");
            }
        }
    }

    public static void LJ(C0T4Y fieldsCollector, InterfaceC744940T3x dataProvider, PublishModel publishModel, C745140T4r publishId, C0T5N clickPublishWaiter) {
        boolean z;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(fieldsCollector, "fieldsCollector");
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        Intrinsics.checkNotNullParameter(publishModel, "publishModel");
        Intrinsics.checkNotNullParameter(publishId, "publishId");
        Intrinsics.checkNotNullParameter(clickPublishWaiter, "clickPublishWaiter");
        fieldsCollector.LIZ(SynthesisSettingsResolverKt.LJFF(dataProvider), "is_hd_video");
        fieldsCollector.LJ("is_mv_theme", dataProvider.isMvThemeVideoType());
        if (dataProvider.isMvThemeVideoType()) {
            AVUploadMiscInfoStruct aVUploadMiscInfoStructOl = dataProvider.ol();
            if (aVUploadMiscInfoStructOl != null) {
                str2 = aVUploadMiscInfoStructOl.mvThemeId;
            } else {
                str2 = null;
            }
            fieldsCollector.LIZLLL("mv_id", str2);
        }
        fieldsCollector.LIZLLL("shoot_way", publishModel.getShootWay());
        fieldsCollector.LIZ(publishModel.getPublishType(), "video_type");
        fieldsCollector.LIZ(publishModel.getUploadType(), "video_upload_type");
        fieldsCollector.LJ("retry_publish", publishModel.isRetry());
        fieldsCollector.LIZLLL("publish_id", publishId.LIZ);
        fieldsCollector.LJ("is_edit_upload", publishModel.isEditPrePublish());
        fieldsCollector.LIZLLL("creation_id", publishModel.getCreationId());
        fieldsCollector.LIZ(dataProvider.kp(), "video_editor_type");
        fieldsCollector.LIZ(publishModel.getPrePublishType(), "pre_publish_type");
        fieldsCollector.LIZLLL("content_type", dataProvider.getContentType());
        fieldsCollector.LIZLLL("content_source", dataProvider.getContentSource());
        fieldsCollector.LIZ(dataProvider.LJIIZILJ(), "fps");
        fieldsCollector.LJ("is_save", dataProvider.wj());
        fieldsCollector.LJ("save_watermark", dataProvider.Qk());
        fieldsCollector.LJ("is_open_foreground", dataProvider.Gi());
        fieldsCollector.LJ("is_background_publish", dataProvider.yo());
        fieldsCollector.LJ("is_foreground_success", PublishService.e);
        fieldsCollector.LJ("is_foreground_success_model", dataProvider.Kr());
        fieldsCollector.LJ("is_multi_video", dataProvider.lj());
        fieldsCollector.LJ("is_from_draft", dataProvider.LJIJ());
        Lazy lazy = AutoRetryController.LIZ;
        if (AutoRetryController.LIZJ(publishModel.getCreationId()) != null) {
            z = true;
        } else {
            z = false;
        }
        fieldsCollector.LJ("is_republish", z);
        boolean zIsSilentPublish = dataProvider.getEditReportModel().isSilentPublish();
        String str3 = ProfileManager.VERSION;
        if (!zIsSilentPublish) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        fieldsCollector.LIZLLL("is_silent_publish", str);
        if (!dataProvider.getEditContextModel().isVideoComposerCreation()) {
            str3 = "0";
        }
        fieldsCollector.LIZLLL("is_parameterized_creation", str3);
    }
}
