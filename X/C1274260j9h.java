package X;

import com.ss.bduploader.BDObjectInfo;
import com.ss.bduploader.BDObjectUploader;
import com.ss.bduploader.BDObjectUploaderListener;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0j9h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1274260j9h implements InterfaceC1273320j8B {
    @Override // X.InterfaceC1273320j8B
    public final void LIZ(String str, String str2, String str3, String str4, String str5, File file, final InterfaceC1274210j9c interfaceC1274210j9c) {
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        }
        if (str3 == null) {
            str3 = "";
        }
        if (str4 == null) {
            str4 = "";
        }
        if (str5 == null) {
            str5 = "";
        }
        final BDObjectUploader bDObjectUploader = new BDObjectUploader();
        bDObjectUploader.setSliceSize(5);
        bDObjectUploader.setSocketNum(5);
        bDObjectUploader.setFileRetryCount(2);
        bDObjectUploader.setSliceRetryCount(2);
        bDObjectUploader.setTopAccessKey(str2);
        bDObjectUploader.setTopSecretKey(str3);
        bDObjectUploader.setTopSessionToken(str5);
        bDObjectUploader.setSpaceName(str4);
        bDObjectUploader.setEnableHttps(1);
        bDObjectUploader.setUploadDomain(str);
        bDObjectUploader.setEnableCommitUpload(true);
        if (file != null) {
            String absolutePath = file.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            bDObjectUploader.setListener(new BDObjectUploaderListener() { // from class: X.0j9d
                @Override // com.ss.bduploader.BDObjectUploaderListener
                public final int objectUploadCheckNetState(int i, int i2) {
                    return 0;
                }

                @Override // com.ss.bduploader.BDObjectUploaderListener
                public final void onLog(int i, int i2, String str6) {
                }

                @Override // com.ss.bduploader.BDObjectUploaderListener
                public final void onNotify(int i, long j, BDObjectInfo bDObjectInfo) {
                    String str6 = "";
                    boolean z = false;
                    if (i != 6) {
                        if (i == 7) {
                            bDObjectUploader.close();
                            InterfaceC1274210j9c interfaceC1274210j9c2 = interfaceC1274210j9c;
                            if (interfaceC1274210j9c2 != null) {
                                interfaceC1274210j9c2.LIZ("", false);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    bDObjectUploader.close();
                    InterfaceC1274210j9c interfaceC1274210j9c3 = interfaceC1274210j9c;
                    if (interfaceC1274210j9c3 == null) {
                        return;
                    }
                    if (bDObjectInfo != null) {
                        z = true;
                        String str7 = bDObjectInfo.mImageTosKey;
                        if (str7 != null) {
                            str6 = str7;
                        }
                    }
                    interfaceC1274210j9c3.LIZ(str6, z);
                }
            });
            bDObjectUploader.setFilePath(1, new String[]{absolutePath});
            bDObjectUploader.start();
        }
    }
}
