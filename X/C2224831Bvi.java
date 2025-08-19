package X;

import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.service.protocol.file.FileService;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.BaseResult;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.FTruncateEntity;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.ResultType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Bvi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2224831Bvi {
    public static final /* synthetic */ int LIZ = 0;

    public static BaseResult LIZ(BdpAppContext appContext, FTruncateEntity.Request request) throws ErrnoException {
        ParcelFileDescriptor pfd;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(request, "request");
        FileService.FileDescriptorEntity fd = ((FileService) appContext.getService(FileService.class)).getFd(request.fd);
        if (fd != null && (pfd = fd.getPfd()) != null) {
            if (!pfd.getFileDescriptor().valid()) {
                return new BaseResult(ResultType.INVALID_FILE_DESCRIPTOR);
            }
            FileService fileService = (FileService) appContext.getService(FileService.class);
            FileDescriptor fileDescriptor = pfd.getFileDescriptor();
            Intrinsics.checkNotNullExpressionValue(fileDescriptor, "pfd.fileDescriptor");
            if (!fileService.isFdWritable(fileDescriptor)) {
                return new BaseResult(ResultType.BAD_FILE_DESCRIPTOR);
            }
            try {
                if (!((FileService) appContext.getService(FileService.class)).allocUserDirSpace(request.length - Os.fstat(pfd.getFileDescriptor()).st_size)) {
                    return new BaseResult(ResultType.OVER_SIZE);
                }
                Os.ftruncate(pfd.getFileDescriptor(), request.length);
                ((FileService) appContext.getService(FileService.class)).putReadPosition(request.fd, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_getChannel(new FileOutputStream(pfd.getFileDescriptor())).size());
                return new BaseResult(ResultType.SUCCESS);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.ba.fil.ha.CommandFtruncateHandler", "h", "java/lang/Exception", ProfileManager.VERSION);
                BaseResult baseResult = new BaseResult(ResultType.FAIL);
                baseResult.setThrowable(e);
                return baseResult;
            }
        }
        return new BaseResult(ResultType.INVALID_FILE_DESCRIPTOR);
    }
}
