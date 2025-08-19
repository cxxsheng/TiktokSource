package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig;
import com.ss.android.ugc.aweme.shortvideo.UploadImageConfig;
import com.ss.android.ugc.aweme.shortvideo.UploadSettingConfig;
import com.ss.android.ugc.aweme.shortvideo.UploadVideoConfig;
import com.ss.bduploader.BDImageUploader;
import com.ss.bduploader.BDUploadUtil;
import com.ss.bduploader.BDVideoUploader;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18oz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21442218oz {
    public static final void LIZ(BDImageUploader bDImageUploader) {
        boolean zIsBOEEnable = C2268221DjV.LIZ().LJLI().isBOEEnable();
        bDImageUploader.setOpenBoe(zIsBOEEnable);
        C530450KkS c530450KkS = C530450KkS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BDImageUploader enableBoe:");
        sb.append(zIsBOEEnable);
        C1G59.LIZJ(c530450KkS, StringBuilderCache.release(sb));
    }

    public static final BDVideoUploader LJFF(UploadAuthKeyConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        int i = C1396410mKi.LIZ;
        BDVideoUploader bDVideoUploader = new BDVideoUploader();
        UploadVideoConfig uploadVideoConfig = config.a;
        BDUploadUtil.setEnableNativeLog(Boolean.FALSE);
        bDVideoUploader.setTopAccessKey(uploadVideoConfig.c.getAccessKeyId());
        bDVideoUploader.setTopSecretKey(uploadVideoConfig.c.getSecretAccessKey());
        bDVideoUploader.setRetryStatesOption(0);
        bDVideoUploader.setTopSessionToken(uploadVideoConfig.c.getSessionToken());
        bDVideoUploader.setSpaceName(uploadVideoConfig.c.getSpaceName());
        bDVideoUploader.setEnableLogCallBack(uploadVideoConfig.v);
        bDVideoUploader.setMaxFailTime(uploadVideoConfig.l);
        bDVideoUploader.setSliceSize(uploadVideoConfig.j);
        bDVideoUploader.setUploadDomain(uploadVideoConfig.d);
        bDVideoUploader.setRWTimeout(uploadVideoConfig.h);
        bDVideoUploader.setSliceReTryCount(uploadVideoConfig.i);
        bDVideoUploader.setFileRetryCount(uploadVideoConfig.k);
        bDVideoUploader.setSocketNum(config.b.s);
        bDVideoUploader.setAliveMaxFailTime(uploadVideoConfig.n);
        bDVideoUploader.setTcpOpenTimeOutMilliSec(uploadVideoConfig.q);
        bDVideoUploader.setResponseTimeOut(ABManager.getInstance().getIntValue(true, "tt_uploader_response_time_out", 31744, 0));
        bDVideoUploader.setEnableExternDNS(uploadVideoConfig.f12364m);
        C1396410mKi.LIZ(config);
        Intrinsics.checkNotNull(uploadVideoConfig);
        C21445318pU c21445318pU = new C21445318pU();
        c21445318pU.LIZIZ();
        c21445318pU.LIZ(uploadVideoConfig);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c21445318pU.LIZLLL());
        sb.append(C010D.LIZ());
        bDVideoUploader.setServerParameter(StringBuilderCache.release(sb));
        bDVideoUploader.setEnableHttps(uploadVideoConfig.g);
        boolean zIsBOEEnable = C2268221DjV.LIZ().LJLI().isBOEEnable();
        bDVideoUploader.setOpenBoe(zIsBOEEnable);
        C530450KkS c530450KkS = C530450KkS.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("BDVideoUploader enableBoe:");
        sb2.append(zIsBOEEnable);
        C1G59.LIZJ(c530450KkS, StringBuilderCache.release(sb2));
        UploadSettingConfig uploadSettingConfig = config.b;
        Intrinsics.checkNotNullExpressionValue(uploadSettingConfig, "uploadSettingConfig");
        int i2 = uploadSettingConfig.q;
        int i3 = uploadSettingConfig.r;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("mainNetworkType=");
        sb3.append(i2);
        sb3.append(", backupNetworkType=");
        sb3.append(i3);
        C1G59.LIZJ(c530450KkS, StringBuilderCache.release(sb3));
        bDVideoUploader.setNetworkType(403, i2);
        bDVideoUploader.setNetworkType(404, i3);
        if (uploadVideoConfig.s == 1) {
            bDVideoUploader.setDataTransportProtocol(2);
        } else {
            bDVideoUploader.setDataTransportProtocol(0);
        }
        if (C0TKR.LIZ()) {
            bDVideoUploader.setDiskResumeOption(1);
            return bDVideoUploader;
        }
        bDVideoUploader.setDiskResumeOption(0);
        return bDVideoUploader;
    }

    public static final void LIZJ(BDImageUploader uploader, UploadSettingConfig config) {
        Intrinsics.checkNotNullParameter(uploader, "uploader");
        Intrinsics.checkNotNullParameter(config, "config");
        int i = config.q;
        int i2 = config.r;
        C530450KkS c530450KkS = C530450KkS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mainNetworkType=");
        sb.append(i);
        sb.append(", backupNetworkType=");
        sb.append(i2);
        C1G59.LIZJ(c530450KkS, StringBuilderCache.release(sb));
        uploader.setNetworkType(403, i);
        uploader.setNetworkType(404, i2);
    }

    public static final void LIZIZ(BDImageUploader bDImageUploader, UploadImageConfig imageConfig) {
        C21445318pU c21445318pU = new C21445318pU();
        c21445318pU.LIZIZ();
        Intrinsics.checkNotNullParameter(imageConfig, "imageConfig");
        String strLJ = imageConfig.f12360m;
        if (strLJ == null || strLJ.length() == 0) {
            strLJ = C1GAI.LJ(11);
        }
        c21445318pU.LIZJ("Region", strLJ);
        String str = imageConfig.n;
        if (str != null && str.length() != 0) {
            c21445318pU.LIZJ("StoreRegion", str);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c21445318pU.LIZLLL());
        sb.append(C010D.LIZ());
        bDImageUploader.setServerParameter(StringBuilderCache.release(sb));
    }

    public static final BDImageUploader LIZLLL(UploadImageConfig imageConfig, UploadSettingConfig settingConfig) {
        Intrinsics.checkNotNullParameter(imageConfig, "imageConfig");
        Intrinsics.checkNotNullParameter(settingConfig, "settingConfig");
        C530450KkS c530450KkS = C530450KkS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GenerateBaseBDImageUploader scene:");
        sb.append("ImageGroupPreUploadTask");
        sb.append(" config:");
        sb.append(imageConfig);
        C1G59.LIZJ(c530450KkS, StringBuilderCache.release(sb));
        BDUploadUtil.setEnableNativeLog(Boolean.FALSE);
        int i = C1396410mKi.LIZ;
        BDImageUploader bDImageUploader = new BDImageUploader();
        bDImageUploader.setTopAccessKey(imageConfig.j.getAccessKeyId());
        bDImageUploader.setTopSecretKey(imageConfig.j.getSecretAccessKey());
        bDImageUploader.setTopSessionToken(imageConfig.j.getSessionToken());
        bDImageUploader.setSpaceName(imageConfig.j.getSpaceName());
        bDImageUploader.setUploadDomain(imageConfig.c);
        int i2 = 1;
        bDImageUploader.setPreUpload(true);
        if (ABManager.getInstance().getIntValue(true, "images_pre_upload_slice_size", 31744, 5242880) != -1) {
            bDImageUploader.setSliceSize(ABManager.getInstance().getIntValue(true, "images_pre_upload_slice_size", 31744, 5242880));
        }
        bDImageUploader.setPreUploadEncryptionMode(settingConfig.c);
        bDImageUploader.setScenesTag("ImageGroupPreUploadTask");
        bDImageUploader.setRWTimeout(imageConfig.e);
        bDImageUploader.setSliceRetryCount(imageConfig.h);
        int i3 = imageConfig.d;
        if (i3 > 0) {
            i2 = i3;
        }
        bDImageUploader.setFileRetryCount(i2);
        bDImageUploader.setEnableHttps(imageConfig.k);
        bDImageUploader.setSocketNum(settingConfig.s);
        LIZJ(bDImageUploader, settingConfig);
        LIZ(bDImageUploader);
        LIZIZ(bDImageUploader, imageConfig);
        return bDImageUploader;
    }

    public static final BDImageUploader LJ(UploadImageConfig imageConfig, UploadSettingConfig settingConfig, String generateScene) {
        Intrinsics.checkNotNullParameter(imageConfig, "imageConfig");
        Intrinsics.checkNotNullParameter(settingConfig, "settingConfig");
        Intrinsics.checkNotNullParameter(generateScene, "generateScene");
        C530450KkS c530450KkS = C530450KkS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GenerateBaseBDImageUploader scene:");
        sb.append(generateScene);
        sb.append(" config:");
        sb.append(imageConfig);
        C1G59.LIZJ(c530450KkS, StringBuilderCache.release(sb));
        BDUploadUtil.setEnableNativeLog(false);
        int i = C1396410mKi.LIZ;
        BDImageUploader bDImageUploader = new BDImageUploader();
        bDImageUploader.setTopAccessKey(imageConfig.j.getAccessKeyId());
        bDImageUploader.setTopSecretKey(imageConfig.j.getSecretAccessKey());
        bDImageUploader.setTopSessionToken(imageConfig.j.getSessionToken());
        bDImageUploader.setSpaceName(imageConfig.j.getSpaceName());
        bDImageUploader.setUploadDomain(imageConfig.c);
        bDImageUploader.setScenesTag(generateScene);
        bDImageUploader.setSliceSize(imageConfig.f);
        bDImageUploader.setRWTimeout(imageConfig.e);
        bDImageUploader.setSliceRetryCount(imageConfig.h);
        int i2 = imageConfig.d;
        if (i2 <= 0) {
            i2 = 1;
        }
        bDImageUploader.setFileRetryCount(i2);
        bDImageUploader.setSliceThreshold(UserPublishActiveness.INVALID_VALUE);
        bDImageUploader.setEnableHttps(imageConfig.k);
        bDImageUploader.setSocketNum(settingConfig.s);
        LIZJ(bDImageUploader, settingConfig);
        LIZ(bDImageUploader);
        LIZIZ(bDImageUploader, imageConfig);
        return bDImageUploader;
    }
}
