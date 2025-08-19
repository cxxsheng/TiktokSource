package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.brotli.Brotli;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.ReadCompressedFileEntity;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.ResultType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.base.path.MglPathUtil;
import com.minigame.merge.miniapp.pkg.PkgSources;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Bvz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2225001Bvz {
    public static final /* synthetic */ int LIZ = 0;

    public static ReadCompressedFileEntity.Result LIZ(BdpAppContext appContext, ReadCompressedFileEntity.Request request) {
        String canonicalPath;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(request, "request");
        if (!MglPathUtil.LIZIZ(request.filePath)) {
            return new ReadCompressedFileEntity.Result(ResultType.READ_PERMISSION_DENIED);
        }
        if (MglPathUtil.LIZJ(request.filePath)) {
            String realPath = ((PathService) appContext.getService(PathService.class)).toRealPath(request.filePath);
            File finalCanonicalFile = IOUtils.getFinalCanonicalFile(realPath);
            if (finalCanonicalFile == null) {
                return new ReadCompressedFileEntity.Result(ResultType.FAIL);
            }
            if (!((PathService) appContext.getService(PathService.class)).isReadable(finalCanonicalFile)) {
                return new ReadCompressedFileEntity.Result(ResultType.READ_PERMISSION_DENIED);
            }
            if (!finalCanonicalFile.exists()) {
                return new ReadCompressedFileEntity.Result(ResultType.NO_SUCH_FILE);
            }
            if (!finalCanonicalFile.isFile()) {
                return new ReadCompressedFileEntity.Result(ResultType.NOT_FILE);
            }
            return LIZIZ(realPath, request.compressionAlgorithm, null);
        }
        PkgSources pkgSources = (PkgSources) appContext.getService(PkgSources.class);
        File finalCanonicalFile2 = IOUtils.getFinalCanonicalFile(request.filePath);
        if (finalCanonicalFile2 == null || (canonicalPath = finalCanonicalFile2.getCanonicalPath()) == null) {
            canonicalPath = "";
        }
        byte[] bArrSyncLoadPkgFileDao = pkgSources.syncLoadPkgFileDao(canonicalPath);
        if (bArrSyncLoadPkgFileDao == null) {
            if (pkgSources.syncCheckDirectoryOfPkg(request.filePath)) {
                return new ReadCompressedFileEntity.Result(ResultType.NOT_FILE);
            }
            return new ReadCompressedFileEntity.Result(ResultType.NO_SUCH_FILE);
        }
        return LIZIZ(null, request.compressionAlgorithm, bArrSyncLoadPkgFileDao);
    }

    public static ReadCompressedFileEntity.Result LIZIZ(String str, String str2, byte[] bArr) {
        boolean z;
        if (Intrinsics.areEqual(str2, "br")) {
            if (str != null && str.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                try {
                    InputStream inputStreamDecompress = Brotli.decompress(new FileInputStream(str));
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    Throwable th = null;
                    try {
                        byte[] bArr2 = new byte[8192];
                        while (true) {
                            int i = inputStreamDecompress.read(bArr2);
                            if (i == -1) {
                                break;
                            }
                            byteArrayOutputStream.write(bArr2, 0, i);
                        }
                        byte[] bytes = byteArrayOutputStream.toByteArray();
                        CloseableKt.closeFinally(byteArrayOutputStream, null);
                        Intrinsics.checkNotNullExpressionValue(bytes, "bytes");
                        if (bytes.length == 0) {
                            return new ReadCompressedFileEntity.Result(ResultType.FAIL);
                        }
                        return new ReadCompressedFileEntity.Result(ResultType.SUCCESS, bytes);
                    } finally {
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.mi.me.m.ba.fil.ha.CommandReadCompressedFileHandler", "readCompressedFile", "java/lang/Exception", ProfileManager.VERSION);
                    return new ReadCompressedFileEntity.Result(ResultType.FAIL);
                }
            } else {
                if (bArr != null) {
                    try {
                        byte[] bArrDecompress = Brotli.decompress(bArr);
                        if (bArrDecompress.length == 0) {
                            return new ReadCompressedFileEntity.Result(ResultType.FAIL);
                        }
                        return new ReadCompressedFileEntity.Result(ResultType.SUCCESS, bArrDecompress);
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.mi.me.m.ba.fil.ha.CommandReadCompressedFileHandler", "readCompressedFile", "java/lang/Exception", ProfileManager.VERSION);
                        return new ReadCompressedFileEntity.Result(ResultType.FAIL);
                    }
                }
                return new ReadCompressedFileEntity.Result(ResultType.FAIL);
            }
        } else {
            return new ReadCompressedFileEntity.Result(ResultType.FAIL);
        }
    }
}
