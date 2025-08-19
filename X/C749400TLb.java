package X;

import android.text.TextUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.ugc.aweme.creative.UploadSaveModel;
import java.io.File;

/* renamed from: X.0TLb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C749400TLb {
    public static boolean LIZLLL(int i) {
        return i == 2;
    }

    public static UploadSaveModel LIZJ() {
        if (!C704590Rde.LIZLLL() && !C3070010v.LIZ()) {
            Throwable th = new Throwable();
            CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
            EnsureManager.ensureNotReachHere(th, "SaveUploadVideoHelper.filterSaveModel   AVSettingsWrapper.enableSaveUploadVideo()");
            return null;
        }
        UploadSaveModel uploadSaveModel = new UploadSaveModel();
        String str = C1FEY.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        String str2 = C1FEY.LJIIL;
        sb.append(str2);
        sb.append("TG-");
        sb.append(C542850LAq.LJII(".mp4"));
        File parentFile = new File(StringBuilderCache.release(sb)).getParentFile();
        if (!parentFile.exists()) {
            parentFile.mkdirs();
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str2);
        sb2.append("TG-");
        sb2.append(C542850LAq.LJII(".mp4"));
        uploadSaveModel.setLocalTempPath(StringBuilderCache.release(sb2));
        PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
        if (privacyPermissionService.selfWaterMarkSettingExperimentIsEnabled()) {
            uploadSaveModel.setWaterMark(privacyPermissionService.isWaterMarkChecked(null));
        }
        if (C0TA3.LIZ()) {
            uploadSaveModel.setWaterMark(true);
        }
        uploadSaveModel.setSaveLocal(true);
        uploadSaveModel.setSaveType(1);
        return uploadSaveModel;
    }

    public static UploadSaveModel LIZIZ(VideoPublishEditModel videoPublishEditModel) {
        UploadSaveModel uploadSaveModel = new UploadSaveModel();
        uploadSaveModel.setLocalTempPath(C0SDR.LIZ.LJ(0, videoPublishEditModel.getEditContextModel().getCreationId()));
        File file = new File(uploadSaveModel.getLocalTempPath());
        if (!file.getParentFile().exists()) {
            file.getParentFile().mkdir();
        }
        C2317371Fga.LJIIL.getClass();
        uploadSaveModel.setSaveLocal(((Boolean) new C0TCY().LIZ()).booleanValue());
        uploadSaveModel.setSaveType(1);
        return uploadSaveModel;
    }

    public static UploadSaveModel LIZ(UploadSaveModel uploadSaveModel, int i, boolean z) {
        if (!C704590Rde.LIZLLL() && !C3070010v.LIZ()) {
            Throwable th = new Throwable();
            CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
            EnsureManager.ensureNotReachHere(th, "SaveUploadVideoHelper.filterSaveModel   AVSettingsWrapper.enableSaveUploadVideo()");
            return null;
        }
        if (uploadSaveModel == null) {
            uploadSaveModel = new UploadSaveModel();
        }
        if (TextUtils.isEmpty(uploadSaveModel.getLocalTempPath())) {
            String str = C1FEY.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C1FEY.LJIIJJI);
            sb.append("TG-");
            sb.append(C542850LAq.LJII(".mp4"));
            uploadSaveModel.setLocalTempPath(StringBuilderCache.release(sb));
        }
        if (i == 4) {
            uploadSaveModel.setWaterMark(true);
            uploadSaveModel.setSaveLocal(true);
            uploadSaveModel.setSaveType(i);
            return uploadSaveModel;
        }
        uploadSaveModel.setWaterMark(!SettingsManager.getInstance().getBooleanValue("forbid_local_watermark", false));
        uploadSaveModel.setWaterMark(!C715360Rv1.LIZ());
        PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
        if (privacyPermissionService.selfWaterMarkSettingExperimentIsEnabled()) {
            uploadSaveModel.setWaterMark(privacyPermissionService.isWaterMarkChecked(null));
        }
        if (z) {
            uploadSaveModel.setSaveType(i);
            return uploadSaveModel;
        }
        uploadSaveModel.setSaveType(1);
        return uploadSaveModel;
    }
}
