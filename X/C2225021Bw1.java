package X;

import android.system.ErrnoException;
import android.system.Os;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.service.protocol.file.FileService;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.BaseResult;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.ResultType;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.TruncateEntity;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.base.path.MglPathUtil;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Bw1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2225021Bw1 {
    @JvmStatic
    public static final BaseResult LIZ(BdpAppContext appContext, TruncateEntity.Request request) throws IOException, ErrnoException {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(request, "request");
        String str = request.filePath;
        PathService pathService = (PathService) appContext.getService(PathService.class);
        if (TextUtils.isEmpty(str)) {
            return new BaseResult(ResultType.PARAM_ERROR);
        }
        if (!MglPathUtil.LIZIZ(str)) {
            return new BaseResult(ResultType.WRITE_PERMISSION_DENIED);
        }
        File finalCanonicalFile = IOUtils.getFinalCanonicalFile(pathService.toRealPath(str));
        if (finalCanonicalFile == null) {
            return new BaseResult(ResultType.FAIL);
        }
        if (!pathService.isWritable(finalCanonicalFile)) {
            return new BaseResult(ResultType.WRITE_PERMISSION_DENIED);
        }
        if (!finalCanonicalFile.exists()) {
            return new BaseResult(ResultType.NO_SUCH_FILE);
        }
        if (!finalCanonicalFile.isFile()) {
            return new BaseResult(ResultType.NOT_FILE);
        }
        try {
            if (finalCanonicalFile.length() < request.length && !((FileService) appContext.getService(FileService.class)).allocUserDirSpace(request.length - finalCanonicalFile.length())) {
                return new BaseResult(ResultType.OVER_SIZE);
            }
            long j = request.length;
            if (j < 0) {
                j = 0;
            }
            FileOutputStream fileOutputStream = new FileOutputStream(finalCanonicalFile, true);
            Os.ftruncate(fileOutputStream.getFD(), j);
            fileOutputStream.close();
            return new BaseResult(ResultType.SUCCESS);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.ba.fil.ha.com358", "h", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("CommandTruncateHandler", e);
            BaseResult baseResult = new BaseResult(ResultType.FAIL);
            baseResult.setThrowable(e);
            return baseResult;
        }
    }
}
