package X;

import com.bytedance.libcore.datastore.GenUploadInfoRes;
import com.bytedance.libcore.network.IFileApi;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0j9W, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1274150j9W {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(File file, C1273280j87 listener) {
        C1274250j9g c1274250j9gLIZ;
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(listener, "listener");
        InterfaceC1272780j7J interfaceC1272780j7J = C1272790j7K.LIZ;
        if (interfaceC1272780j7J == null) {
            c1274250j9gLIZ = null;
        } else {
            c1274250j9gLIZ = interfaceC1272780j7J.LIZ();
        }
        IFileApi.LIZ.getClass();
        GenUploadInfoRes genUploadInfoResLIZ = IFileApi.Companion.LIZ(8, "");
        if (genUploadInfoResLIZ != null && genUploadInfoResLIZ.getCode() == 200 && c1274250j9gLIZ != null) {
            c1274250j9gLIZ.LIZ(genUploadInfoResLIZ.getDomain(), genUploadInfoResLIZ.getAccessKey(), genUploadInfoResLIZ.getSecretKey(), genUploadInfoResLIZ.getSpaceName(), genUploadInfoResLIZ.getSession(), file, listener);
        }
    }
}
