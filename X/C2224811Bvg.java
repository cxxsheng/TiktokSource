package X;

import android.os.ParcelFileDescriptor;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.file.FileService;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.ReadEntity;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.ResultType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Bvg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2224811Bvg {
    public static final /* synthetic */ int LIZ = 0;

    public static ReadEntity.Result LIZ(BdpAppContext appContext, ReadEntity.Request request) {
        long readPosition;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(request, "request");
        FileService.FileDescriptorEntity fd = ((FileService) appContext.getService(FileService.class)).getFd(request.fd);
        if (fd == null) {
            return new ReadEntity.Result(ResultType.INVALID_FILE_DESCRIPTOR);
        }
        ParcelFileDescriptor pfd = fd.getPfd();
        if (!pfd.getFileDescriptor().valid()) {
            return new ReadEntity.Result(ResultType.INVALID_FILE_DESCRIPTOR);
        }
        FileService fileService = (FileService) appContext.getService(FileService.class);
        FileDescriptor fileDescriptor = pfd.getFileDescriptor();
        Intrinsics.checkNotNullExpressionValue(fileDescriptor, "pfd.fileDescriptor");
        if (!fileService.isFdReadable(fileDescriptor)) {
            return new ReadEntity.Result(ResultType.BAD_FILE_DESCRIPTOR);
        }
        try {
            FileChannel channel = new FileInputStream(pfd.getFileDescriptor()).getChannel();
            Throwable th = null;
            try {
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate((int) request.length);
                Long l = request.position;
                if (l != null) {
                    if (l.longValue() < 0) {
                        readPosition = 0;
                    } else {
                        readPosition = request.position.longValue();
                    }
                } else {
                    readPosition = ((FileService) appContext.getService(FileService.class)).getReadPosition(request.fd);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("read position: ");
                sb.append(readPosition);
                BdpLogger.i("FileService", StringBuilderCache.release(sb));
                int i = channel.read(byteBufferAllocate, readPosition);
                Long l2 = request.position;
                if (l2 == null || l2.longValue() <= 0) {
                    ((FileService) appContext.getService(FileService.class)).putReadPosition(request.fd, readPosition + i);
                }
                byte[] bArrArray = byteBufferAllocate.array();
                Intrinsics.checkNotNullExpressionValue(bArrArray, "buffer.array()");
                ReadEntity.Result result = new ReadEntity.Result(ResultType.SUCCESS, i, bArrArray);
                CloseableKt.closeFinally(channel, null);
                return result;
            } finally {
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.ba.fil.ha.CommandReadHandler", "h", "java/lang/Exception", ProfileManager.VERSION);
            ReadEntity.Result result2 = new ReadEntity.Result(ResultType.FAIL);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return result2;
        }
    }
}
