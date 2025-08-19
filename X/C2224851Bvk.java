package X;

import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.service.protocol.file.FileService;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.FdEntity;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.ResultType;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.StatFileEntity;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1Bvk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2224851Bvk {
    public static final /* synthetic */ int LIZ = 0;

    public static StatFileEntity.Result LIZ(BdpAppContext appContext, FdEntity.Request request) throws JSONException {
        ParcelFileDescriptor pfd;
        C2177041A1z c2177041A1z;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(request, "request");
        FileService.FileDescriptorEntity fd = ((FileService) appContext.getService(FileService.class)).getFd(request.fd);
        if (fd != null && (pfd = fd.getPfd()) != null) {
            if (!pfd.getFileDescriptor().valid()) {
                return new StatFileEntity.Result(ResultType.INVALID_FILE_DESCRIPTOR);
            }
            ResultType resultType = ResultType.SUCCESS;
            try {
                c2177041A1z = new C2177041A1z(Os.fstat(pfd.getFileDescriptor()), "");
            } catch (ErrnoException e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.ms.fil.sta48", "gfista10", "android/system/ErrnoException", ProfileManager.VERSION);
                c2177041A1z = null;
            }
            JSONObject jSONObjectLIZIZ = c2177041A1z.LIZIZ();
            Intrinsics.checkNotNullExpressionValue(jSONObjectLIZIZ, "getFileStats(pfd.fileDescriptor).toJson()");
            return new StatFileEntity.Result(resultType, jSONObjectLIZIZ);
        }
        return new StatFileEntity.Result(ResultType.INVALID_FILE_DESCRIPTOR);
    }
}
