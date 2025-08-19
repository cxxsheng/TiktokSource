package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.aigc.upload.UploadException;
import com.ss.android.ugc.aweme.property.AICreationLoraUploadShortLength;
import com.ss.android.ugc.aweme.shortvideo.STSAuthConfig;
import com.ss.android.ugc.aweme.shortvideo.UploadAIGCConfig;
import com.ss.bduploader.BDImageXInfo;
import com.ss.bduploader.BDImageXUploader;
import com.ss.bduploader.BDImageXUploaderListener;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Knz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C532640Knz {
    public BDImageXUploader LIZ;

    public final void LIZ() {
        BDImageXUploader bDImageXUploader = this.LIZ;
        if (bDImageXUploader != null) {
            bDImageXUploader.close();
        }
        BDImageXUploader bDImageXUploader2 = this.LIZ;
        if (bDImageXUploader2 != null) {
            bDImageXUploader2.setListener(null);
        }
        this.LIZ = null;
    }

    public final void LIZIZ(List<String> filePathList, UploadAIGCConfig uploadConfig, final InterfaceC532660Ko1 listener) {
        Intrinsics.checkNotNullParameter(filePathList, "filePathList");
        Intrinsics.checkNotNullParameter(uploadConfig, "uploadConfig");
        Intrinsics.checkNotNullParameter(listener, "listener");
        ArrayList arrayList = (ArrayList) filePathList;
        if (arrayList.isEmpty()) {
            listener.LJ(new UploadException(2, "file not found!", null));
            return;
        }
        try {
            this.LIZ = new BDImageXUploader();
            boolean zIsBOEEnable = C2268221DjV.LIZ().LJLI().isBOEEnable();
            if (uploadConfig.getAuthorization2() == null) {
                return;
            }
            BDImageXUploader bDImageXUploader = this.LIZ;
            if (bDImageXUploader != null) {
                bDImageXUploader.setUploadDomain(uploadConfig.getImageHostName());
                STSAuthConfig authorization2 = uploadConfig.getAuthorization2();
                Intrinsics.checkNotNull(authorization2);
                bDImageXUploader.setTopAccessKey(authorization2.getAccessKeyId());
                STSAuthConfig authorization22 = uploadConfig.getAuthorization2();
                Intrinsics.checkNotNull(authorization22);
                bDImageXUploader.setTopSecretKey(authorization22.getSecretAccessKey());
                STSAuthConfig authorization23 = uploadConfig.getAuthorization2();
                Intrinsics.checkNotNull(authorization23);
                bDImageXUploader.setTopSessionToken(authorization23.getSessionToken());
                bDImageXUploader.setServiceID("hv477ye453");
                bDImageXUploader.setFilePath(arrayList.size(), (String[]) filePathList.toArray(new String[0]));
                bDImageXUploader.setOpenBoe(zIsBOEEnable);
                bDImageXUploader.setMaxConcurrentFileNum(((Number) AICreationLoraUploadShortLength.LJ.getValue()).intValue());
                bDImageXUploader.setFileRetryCount(1);
                if (((Boolean) AICreationLoraUploadShortLength.LJFF.getValue()).booleanValue()) {
                    bDImageXUploader.setEnableCommitUpload(0);
                }
                int size = arrayList.size();
                final String[] strArr = new String[size];
                for (int i = 0; i < size; i++) {
                    strArr[i] = "";
                }
                bDImageXUploader.setListener(new BDImageXUploaderListener() { // from class: X.0Ko0
                    @Override // com.ss.bduploader.BDImageXUploaderListener
                    public final int imageXUploadCheckNetState(int i2, int i3) {
                        return 1;
                    }

                    @Override // com.ss.bduploader.BDImageXUploaderListener
                    public final void onLog(int i2, int i3, String str) {
                    }

                    @Override // com.ss.bduploader.BDImageXUploaderListener
                    public final void onNotify(int i2, long j, BDImageXInfo bDImageXInfo) {
                        int i3;
                        Long lValueOf;
                        if (i2 != 0) {
                            if (i2 != 1) {
                                if (i2 != 2) {
                                    int i4 = -1;
                                    if (i2 != 6) {
                                        if (i2 == 7) {
                                            InterfaceC532660Ko1 interfaceC532660Ko1 = listener;
                                            if (bDImageXInfo != null) {
                                                i4 = bDImageXInfo.mFileIndex;
                                                lValueOf = Long.valueOf(bDImageXInfo.mErrorCode);
                                            } else {
                                                lValueOf = null;
                                            }
                                            interfaceC532660Ko1.LIZLLL(i4, lValueOf);
                                            return;
                                        }
                                        return;
                                    }
                                    if (bDImageXInfo == null || bDImageXInfo.mFileIndex <= -1) {
                                        return;
                                    }
                                    String mImageTosKey = bDImageXInfo.mImageTosKey;
                                    Intrinsics.checkNotNullExpressionValue(mImageTosKey, "mImageTosKey");
                                    if (!(!StringsKt__StringsKt.isBlank(mImageTosKey))) {
                                        return;
                                    }
                                    listener.LIZIZ(bDImageXInfo.mFileIndex, bDImageXInfo.mImageTosKey);
                                    String[] strArr2 = strArr;
                                    int i5 = bDImageXInfo.mFileIndex;
                                    String mImageTosKey2 = bDImageXInfo.mImageTosKey;
                                    Intrinsics.checkNotNullExpressionValue(mImageTosKey2, "mImageTosKey");
                                    strArr2[i5] = mImageTosKey2;
                                    return;
                                }
                                this.LIZ();
                                if (bDImageXInfo != null) {
                                    i3 = (int) bDImageXInfo.mErrorCode;
                                } else {
                                    i3 = 0;
                                }
                                listener.LJ(new UploadException(Integer.valueOf(i3), "BDImageXUploader onfail is called!", null));
                                return;
                            }
                            listener.LIZ();
                            return;
                        }
                        this.LIZ();
                        listener.LIZJ(ArraysKt___ArraysKt.toList(strArr));
                    }
                });
            }
            BDImageXUploader bDImageXUploader2 = this.LIZ;
            if (bDImageXUploader2 != null) {
                bDImageXUploader2.start();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.aig.up.aic14", "up", "java/lang/Throwable", ProfileManager.VERSION);
            listener.LJ(new UploadException(3, "init BDImageXUploader failed!", null));
        }
    }
}
