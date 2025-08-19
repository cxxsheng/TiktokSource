package X;

import android.os.ParcelFileDescriptor;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.minigame.merge.appbase.service.protocol.file.FileService;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.BaseResult;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.FdEntity;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.ResultType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Bvj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2224841Bvj {
    public static final /* synthetic */ int LIZ = 0;

    public static BaseResult LIZ(BdpAppContext appContext, FdEntity.Request request) {
        ParcelFileDescriptor pfd;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(request, "request");
        FileService.FileDescriptorEntity fd = ((FileService) appContext.getService(FileService.class)).getFd(request.fd);
        if (fd != null && (pfd = fd.getPfd()) != null) {
            if (!pfd.getFileDescriptor().valid()) {
                return new BaseResult(ResultType.INVALID_FILE_DESCRIPTOR);
            }
            ((FileService) appContext.getService(FileService.class)).releaseFd(request.fd);
            return new BaseResult(ResultType.SUCCESS);
        }
        return new BaseResult(ResultType.INVALID_FILE_DESCRIPTOR);
    }
}
