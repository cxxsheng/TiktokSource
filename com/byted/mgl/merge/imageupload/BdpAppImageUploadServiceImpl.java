package com.byted.mgl.merge.imageupload;

import com.byted.mgl.merge.service.api.imageupload.BdpAppImageUploadService;
import com.byted.mgl.merge.service.api.imageupload.BdpHostImageXUploadListener;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.bduploader.BDImageXInfo;
import com.ss.bduploader.BDImageXUploader;
import com.ss.bduploader.BDImageXUploaderListener;
import java.io.File;
import java.util.Map;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes40.dex */
public final class BdpAppImageUploadServiceImpl implements BdpAppImageUploadService {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    @Override // com.byted.mgl.merge.service.api.imageupload.BdpAppImageUploadService
    public void uploadImageByImageX(final Map<String, ? extends Object> params, File picFile, final BdpHostImageXUploadListener callback) {
        String str;
        String str2;
        String str3;
        String str4;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(picFile, "picFile");
        Intrinsics.checkNotNullParameter(callback, "callback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("上传截图到imageX，入参：");
        sb.append(params);
        BdpLogger.d("BdpAppImageUploadServiceImpl", StringBuilderCache.release(sb));
        Object obj = params.get("access_key_id");
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        Object obj2 = params.get("secret_access_key");
        if (obj2 instanceof String) {
            str2 = (String) obj2;
        } else {
            str2 = null;
        }
        Object obj3 = params.get("session_token");
        if (obj3 instanceof String) {
            str3 = (String) obj3;
        } else {
            str3 = null;
        }
        Object obj4 = params.get("service_id");
        if (obj4 instanceof String) {
            str4 = (String) obj4;
        } else {
            str4 = null;
        }
        if (str != null && !StringsKt__StringsKt.isBlank(str) && str2 != null && !StringsKt__StringsKt.isBlank(str2) && str3 != null && !StringsKt__StringsKt.isBlank(str3) && str4 != null && !StringsKt__StringsKt.isBlank(str4)) {
            BDImageXUploaderListener bDImageXUploaderListener = new BDImageXUploaderListener() { // from class: com.byted.mgl.merge.imageupload.BdpAppImageUploadServiceImpl$uploadImageByImageX$uploadListener$1
                @Override // com.ss.bduploader.BDImageXUploaderListener
                public int imageXUploadCheckNetState(int i, int i2) {
                    return 0;
                }

                @Override // com.ss.bduploader.BDImageXUploaderListener
                public void onLog(int i, int i2, String str5) {
                    String str6 = str5;
                    BdpAppImageUploadServiceImpl bdpAppImageUploadServiceImpl = this.this$0;
                    long j = i2;
                    if (str6 == null) {
                        str6 = "";
                    }
                    bdpAppImageUploadServiceImpl.logImageXUploadInfo(i, j, null, str6);
                }

                @Override // com.ss.bduploader.BDImageXUploaderListener
                public void onNotify(int i, long j, BDImageXInfo bDImageXInfo) {
                    String str5;
                    if (i != 0) {
                        String str6 = "";
                        if (i != 2) {
                            if (i == 6) {
                                this.this$0.logImageXUploadInfo(i, j, bDImageXInfo, "imageX 单张图片上传完成回调");
                                BdpHostImageXUploadListener bdpHostImageXUploadListener = callback;
                                if (bDImageXInfo != null && (str5 = bDImageXInfo.mImageTosKey) != null) {
                                    str6 = str5;
                                }
                                bdpHostImageXUploadListener.onResult(true, str6, "宿主 ImageX 上传完成", params);
                                return;
                            }
                            return;
                        }
                        callback.onResult(false, "", "宿主 ImageX 上传失败", params);
                        return;
                    }
                    this.this$0.logImageXUploadInfo(i, j, bDImageXInfo, "imageX 图片上传整个流程结束回调");
                }
            };
            BDImageXUploader bDImageXUploader = new BDImageXUploader();
            bDImageXUploader.setUploadDomain("imagex.bytedanceapi.com");
            bDImageXUploader.setTopAccessKey(str);
            bDImageXUploader.setTopSecretKey(str2);
            bDImageXUploader.setTopSessionToken(str3);
            bDImageXUploader.setServiceID(str4);
            bDImageXUploader.setFilePath(1, new String[]{picFile.getPath()});
            bDImageXUploader.setFileStoreKeys(1, new String[]{FilesKt__UtilsKt.getNameWithoutExtension(picFile)});
            bDImageXUploader.setListener(bDImageXUploaderListener);
            bDImageXUploader.start();
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("宿主 ImageX 上报错误，鉴权信息获取失败。\nparams = ");
        sb2.append(params);
        callback.onResult(false, null, StringBuilderCache.release(sb2), params);
    }

    public final void logImageXUploadInfo(int i, long j, BDImageXInfo bDImageXInfo, String str) {
        String str2;
        Integer numValueOf;
        Long lValueOf;
        Long lValueOf2;
        String str3;
        Object[] objArr = new Object[2];
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('\n');
        objArr[0] = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("what = ");
        sb2.append(i);
        sb2.append(", parameter = ");
        sb2.append(j);
        sb2.append(", mImageTosKey = ");
        String str4 = null;
        if (bDImageXInfo != null) {
            str2 = bDImageXInfo.mImageTosKey;
        } else {
            str2 = null;
        }
        sb2.append(str2);
        sb2.append(", mFileIndex = ");
        if (bDImageXInfo != null) {
            numValueOf = Integer.valueOf(bDImageXInfo.mFileIndex);
        } else {
            numValueOf = null;
        }
        sb2.append(numValueOf);
        sb2.append(", mProgress = ");
        if (bDImageXInfo != null) {
            lValueOf = Long.valueOf(bDImageXInfo.mProgress);
        } else {
            lValueOf = null;
        }
        sb2.append(lValueOf);
        sb2.append(", mErrorCode = ");
        if (bDImageXInfo != null) {
            lValueOf2 = Long.valueOf(bDImageXInfo.mErrorCode);
        } else {
            lValueOf2 = null;
        }
        sb2.append(lValueOf2);
        sb2.append(", mMetaInfo = ");
        if (bDImageXInfo != null) {
            str3 = bDImageXInfo.mMetaInfo;
        } else {
            str3 = null;
        }
        sb2.append(str3);
        sb2.append(", mEncryptionMeta = ");
        if (bDImageXInfo != null) {
            str4 = bDImageXInfo.mEncryptionMeta;
        }
        sb2.append(str4);
        sb2.append('\n');
        objArr[1] = StringBuilderCache.release(sb2);
        BdpLogger.i("BdpAppImageUploadServiceImpl", objArr);
    }
}
