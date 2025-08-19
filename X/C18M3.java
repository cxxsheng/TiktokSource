package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostMediaDependV2;
import com.ss.bduploader.BDImageXInfo;
import com.ss.bduploader.BDImageXUploader;
import com.ss.bduploader.BDImageXUploaderListener;
import com.ss.bduploader.BDVideoInfo;
import com.ss.bduploader.BDVideoUploader;
import com.ss.bduploader.BDVideoUploaderListener;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.18M3, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18M3 extends C523010KWi implements IHostMediaDependV2 {
    public BDImageXUploader LIZ;
    public BDVideoUploader LIZIZ;

    @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostMediaDependV2
    public final void closeImageXUpload() {
        BDImageXUploader bDImageXUploader = this.LIZ;
        if (bDImageXUploader != null) {
            bDImageXUploader.close();
        }
    }

    @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostMediaDependV2
    public final void closeVideoUpload() {
        BDVideoUploader bDVideoUploader = this.LIZIZ;
        if (bDVideoUploader != null) {
            bDVideoUploader.close();
        }
    }

    @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostMediaDependV2
    public final void startVideoUpload(Context context, C18H3 params, C18MB extra, final C18M9 callback) {
        Number sliceSize;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final BDVideoUploader bDVideoUploader = new BDVideoUploader();
        bDVideoUploader.setPathName(extra.LIZIZ());
        bDVideoUploader.setUploadDomain(params.getAuthConfig().getHostName());
        bDVideoUploader.setTopAccessKey(params.getAuthConfig().getAccessKeyId());
        bDVideoUploader.setTopSecretKey(params.getAuthConfig().getSecretAccessKey());
        bDVideoUploader.setTopSessionToken(params.getAuthConfig().getSessionToken());
        bDVideoUploader.setSpaceName(params.getAuthConfig().getSpaceName());
        C18H8 uploadConfig = params.getUploadConfig();
        Number socketNum = null;
        if (uploadConfig != null && uploadConfig.getSliceSize() != null) {
            C18H8 uploadConfig2 = params.getUploadConfig();
            if (uploadConfig2 != null) {
                sliceSize = uploadConfig2.getSliceSize();
            } else {
                sliceSize = null;
            }
            Intrinsics.checkNotNull(sliceSize);
            bDVideoUploader.setSliceSize(sliceSize.intValue());
        } else {
            bDVideoUploader.setSliceSize(524288);
        }
        C18H8 uploadConfig3 = params.getUploadConfig();
        if (uploadConfig3 != null && uploadConfig3.getSocketNum() != null) {
            C18H8 uploadConfig4 = params.getUploadConfig();
            if (uploadConfig4 != null) {
                socketNum = uploadConfig4.getSocketNum();
            }
            Intrinsics.checkNotNull(socketNum);
            bDVideoUploader.setSocketNum(socketNum.intValue());
        } else {
            bDVideoUploader.setSocketNum(2);
        }
        bDVideoUploader.setSliceReTryCount(3);
        bDVideoUploader.setFileRetryCount(3);
        bDVideoUploader.setTraceId(extra.LIZ());
        Boolean boolIsBoeEnable = extra.isBoeEnable();
        if (boolIsBoeEnable != null) {
            bDVideoUploader.setOpenBoe(boolIsBoeEnable.booleanValue());
        }
        this.LIZIZ = bDVideoUploader;
        Intrinsics.checkNotNull(bDVideoUploader);
        bDVideoUploader.setListener(new BDVideoUploaderListener(callback, bDVideoUploader) { // from class: X.18M6
            public final C18M9 LIZ;
            public final BDVideoUploader LIZIZ;

            @Override // com.ss.bduploader.BDVideoUploaderListener
            public final String getStringFromExtern(int i) {
                return "";
            }

            @Override // com.ss.bduploader.BDVideoUploaderListener
            public final void onLog(int i, int i2, String str) {
            }

            @Override // com.ss.bduploader.BDVideoUploaderListener
            public final void onUploadVideoStage(int i, long j) {
            }

            @Override // com.ss.bduploader.BDVideoUploaderListener
            public final int videoUploadCheckNetState(int i, int i2) {
                return 0;
            }

            {
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(bDVideoUploader, "uploader");
                this.LIZ = callback;
                this.LIZIZ = bDVideoUploader;
            }

            @Override // com.ss.bduploader.BDVideoUploaderListener
            public final void onNotify(int i, long j, BDVideoInfo bDVideoInfo) {
                C18H4 c18h4 = new C18H4(bDVideoInfo);
                try {
                    if (i != 0) {
                        if (i != 1) {
                            if (i != 2) {
                                if (i == 3) {
                                    this.LIZ.LIZLLL(c18h4);
                                    this.LIZIZ.close();
                                    return;
                                }
                                return;
                            }
                            this.LIZ.LIZIZ(c18h4);
                            this.LIZIZ.close();
                            return;
                        }
                        this.LIZ.LIZ(j);
                        return;
                    }
                    this.LIZ.LJ(c18h4);
                    this.LIZIZ.close();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xb.dep.ru.xup1", "ono", "java/lang/Exception", ProfileManager.VERSION);
                    this.LIZ.LIZJ(e, c18h4);
                    this.LIZIZ.close();
                }
            }
        });
        BDVideoUploader bDVideoUploader2 = this.LIZIZ;
        if (bDVideoUploader2 != null) {
            bDVideoUploader2.start();
        }
    }

    @Override // com.bytedance.sdk.xbridge.cn.runtime.depend.IHostMediaDependV2
    public final void startImageXUpload(Context context, C18H6 params, C18HH extra, final C18M8 callback) {
        Number socketNum;
        Number option;
        Number option2;
        String publicKey;
        Number socketNum2;
        Number sliceSize;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final BDImageXUploader bDImageXUploader = new BDImageXUploader();
        bDImageXUploader.setFilePath(extra.LIZIZ().size(), (String[]) extra.LIZIZ().toArray(new String[0]));
        bDImageXUploader.setUploadDomain(params.getAuthConfig().getHostName());
        bDImageXUploader.setTopAccessKey(params.getAuthConfig().getAccessKeyId());
        bDImageXUploader.setTopSecretKey(params.getAuthConfig().getSecretAccessKey());
        bDImageXUploader.setTopSessionToken(params.getAuthConfig().getSessionToken());
        bDImageXUploader.setServiceID(params.getAuthConfig().getServiceId());
        C18H7 uploadConfig = params.getUploadConfig();
        String aesKey = null;
        if (uploadConfig != null && uploadConfig.getSliceSize() != null) {
            C18H7 uploadConfig2 = params.getUploadConfig();
            if (uploadConfig2 != null) {
                sliceSize = uploadConfig2.getSliceSize();
            } else {
                sliceSize = null;
            }
            Intrinsics.checkNotNull(sliceSize);
            bDImageXUploader.setSliceSize(sliceSize.intValue());
        } else {
            bDImageXUploader.setSliceSize(524288);
        }
        C18H7 uploadConfig3 = params.getUploadConfig();
        if (uploadConfig3 != null) {
            socketNum = uploadConfig3.getSocketNum();
        } else {
            socketNum = null;
        }
        if (socketNum != null) {
            C18H7 uploadConfig4 = params.getUploadConfig();
            if (uploadConfig4 != null) {
                socketNum2 = uploadConfig4.getSocketNum();
            } else {
                socketNum2 = null;
            }
            Intrinsics.checkNotNull(socketNum2);
            bDImageXUploader.setSocketNum(socketNum2.intValue());
        } else {
            bDImageXUploader.setSocketNum(2);
        }
        if (StringsKt__StringsJVMKt.equals$default(params.getMainNetworkType(), "ttnet", false, 2, null)) {
            bDImageXUploader.setNetworkType(403, 1);
            bDImageXUploader.setNetworkType(404, 0);
        } else if (StringsKt__StringsJVMKt.equals$default(params.getMainNetworkType(), "builtIn", false, 2, null)) {
            bDImageXUploader.setNetworkType(403, 0);
            bDImageXUploader.setNetworkType(404, 1);
        }
        C18H5 encryptionConfig = params.getEncryptionConfig();
        if (encryptionConfig != null && (option = encryptionConfig.getOption()) != null && Intrinsics.compare(option.intValue(), 0) == 1) {
            C18H5 encryptionConfig2 = params.getEncryptionConfig();
            if (encryptionConfig2 != null) {
                option2 = encryptionConfig2.getOption();
            } else {
                option2 = null;
            }
            Intrinsics.checkNotNull(option2);
            bDImageXUploader.setEnableEnd2EndEncryption(option2.intValue());
            C18H5 encryptionConfig3 = params.getEncryptionConfig();
            if (encryptionConfig3 != null && encryptionConfig3.getPublicKey() != null) {
                C18H5 encryptionConfig4 = params.getEncryptionConfig();
                if (encryptionConfig4 != null) {
                    publicKey = encryptionConfig4.getPublicKey();
                } else {
                    publicKey = null;
                }
                bDImageXUploader.setEnd2EndEncryptionPublicKey(publicKey);
            }
            C18H5 encryptionConfig5 = params.getEncryptionConfig();
            if (encryptionConfig5 != null && encryptionConfig5.getAesKey() != null) {
                C18H5 encryptionConfig6 = params.getEncryptionConfig();
                if (encryptionConfig6 != null) {
                    aesKey = encryptionConfig6.getAesKey();
                }
                bDImageXUploader.setEnd2EndEncryptionAESKey(aesKey);
            }
        }
        bDImageXUploader.setSliceRetryCount(3);
        bDImageXUploader.setFileRetryCount(3);
        bDImageXUploader.setTraceId(extra.LIZ());
        Boolean boolIsBoeEnable = extra.isBoeEnable();
        if (boolIsBoeEnable != null) {
            bDImageXUploader.setOpenBoe(boolIsBoeEnable.booleanValue());
        }
        this.LIZ = bDImageXUploader;
        Intrinsics.checkNotNull(bDImageXUploader);
        bDImageXUploader.setListener(new BDImageXUploaderListener(callback, bDImageXUploader) { // from class: X.18M5
            public final C18M8 LIZ;
            public final BDImageXUploader LIZIZ;

            @Override // com.ss.bduploader.BDImageXUploaderListener
            public final int imageXUploadCheckNetState(int i, int i2) {
                return 0;
            }

            @Override // com.ss.bduploader.BDImageXUploaderListener
            public final void onLog(int i, int i2, String str) {
            }

            {
                Intrinsics.checkNotNullParameter(callback, "callback");
                Intrinsics.checkNotNullParameter(bDImageXUploader, "uploader");
                this.LIZ = callback;
                this.LIZIZ = bDImageXUploader;
            }

            @Override // com.ss.bduploader.BDImageXUploaderListener
            public final void onNotify(int i, long j, BDImageXInfo bDImageXInfo) {
                Long lValueOf;
                Integer numValueOf;
                Long lValueOf2;
                String str;
                Long lValueOf3;
                String str2;
                C21299418Gv c21299418Gv = new C21299418Gv(bDImageXInfo, new C531010KlM(bDImageXInfo));
                String str3 = null;
                try {
                    if (i != 0) {
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    if (i != 6) {
                                        if (i != 7) {
                                            return;
                                        }
                                    } else {
                                        this.LIZ.LIZLLL(c21299418Gv);
                                        return;
                                    }
                                } else {
                                    C18M8 c18m8 = this.LIZ;
                                    if (bDImageXInfo != null) {
                                        lValueOf3 = Long.valueOf(bDImageXInfo.mErrorCode);
                                        str2 = bDImageXInfo.mMetaInfo;
                                    } else {
                                        lValueOf3 = null;
                                        str2 = null;
                                    }
                                    c18m8.LIZ(lValueOf3, str2);
                                    this.LIZIZ.close();
                                    return;
                                }
                            }
                            C18M8 c18m82 = this.LIZ;
                            if (bDImageXInfo != null) {
                                lValueOf2 = Long.valueOf(bDImageXInfo.mErrorCode);
                                str = bDImageXInfo.mMetaInfo;
                            } else {
                                lValueOf2 = null;
                                str = null;
                            }
                            c18m82.LJ(lValueOf2, str);
                            this.LIZIZ.close();
                            return;
                        }
                        C18M8 c18m83 = this.LIZ;
                        if (bDImageXInfo != null) {
                            numValueOf = Integer.valueOf(bDImageXInfo.mFileIndex);
                        } else {
                            numValueOf = null;
                        }
                        c18m83.LIZIZ(j, numValueOf);
                        return;
                    }
                    this.LIZ.onComplete();
                    this.LIZIZ.close();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xb.dep.ru.xup", "ono", "java/lang/Exception", ProfileManager.VERSION);
                    C18M8 c18m84 = this.LIZ;
                    if (bDImageXInfo != null) {
                        lValueOf = Long.valueOf(bDImageXInfo.mErrorCode);
                        str3 = bDImageXInfo.mMetaInfo;
                    } else {
                        lValueOf = null;
                    }
                    c18m84.LIZJ(e, lValueOf, str3);
                    this.LIZIZ.close();
                }
            }
        });
        BDImageXUploader bDImageXUploader2 = this.LIZ;
        if (bDImageXUploader2 != null) {
            bDImageXUploader2.start();
        }
    }
}
