package X;

import android.os.ParcelFileDescriptor;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.file.FileService;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.ResultType;
import com.bytedance.minigame.merge.appbase.service.protocol.file.entity.WriteEntity;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1Bvh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2224821Bvh {
    public static final /* synthetic */ int LIZ = 0;

    public static WriteEntity.Result LIZ(BdpAppContext appContext, WriteEntity.Request request) {
        int length;
        WriteEntity.Result result;
        long length2;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(request, "request");
        FileService.FileDescriptorEntity fd = ((FileService) appContext.getService(FileService.class)).getFd(request.fd);
        if (fd == null) {
            return new WriteEntity.Result(ResultType.INVALID_FILE_DESCRIPTOR);
        }
        ParcelFileDescriptor pfd = fd.getPfd();
        if (!pfd.getFileDescriptor().valid()) {
            return new WriteEntity.Result(ResultType.INVALID_FILE_DESCRIPTOR);
        }
        Object obj = request.data;
        FileService fileService = (FileService) appContext.getService(FileService.class);
        if (obj instanceof String) {
            length = ((String) obj).length();
        } else if (obj instanceof byte[]) {
            length = ((byte[]) obj).length;
        } else {
            length = 0;
        }
        if (!fileService.allocUserDirSpace(length)) {
            return new WriteEntity.Result(ResultType.OVER_SIZE);
        }
        FileService fileService2 = (FileService) appContext.getService(FileService.class);
        FileDescriptor fileDescriptor = pfd.getFileDescriptor();
        Intrinsics.checkNotNullExpressionValue(fileDescriptor, "pfd.fileDescriptor");
        if (!fileService2.isFdWritable(fileDescriptor)) {
            return new WriteEntity.Result(ResultType.BAD_FILE_DESCRIPTOR);
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(pfd.getFileDescriptor());
            Throwable th = null;
            try {
                if (StringsKt__StringsKt.contains$default((CharSequence) fd.getMode(), (CharSequence) "a", false, 2, (Object) null)) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_getChannel(fileOutputStream).position(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_getChannel(fileOutputStream).size());
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("write position: ");
                sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_getChannel(fileOutputStream).position());
                BdpLogger.i("FileService", StringBuilderCache.release(sb));
                if (obj instanceof String) {
                    fileOutputStream.write(C19819012Zl.LIZJ((String) obj, request.encoding));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("after write position: ");
                    sb2.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_getChannel(fileOutputStream).position());
                    BdpLogger.i("FileService", StringBuilderCache.release(sb2));
                    ((FileService) appContext.getService(FileService.class)).putReadPosition(request.fd, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_getChannel(fileOutputStream).position());
                    result = new WriteEntity.Result(ResultType.SUCCESS, r3.length);
                } else if (obj instanceof byte[]) {
                    Long l = request.length;
                    if (l != null) {
                        length2 = l.longValue();
                    } else {
                        length2 = ((byte[]) obj).length - request.offset;
                    }
                    fileOutputStream.write((byte[]) obj, (int) request.offset, (int) length2);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("after write position: ");
                    sb3.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_getChannel(fileOutputStream).position());
                    BdpLogger.i("FileService", StringBuilderCache.release(sb3));
                    ((FileService) appContext.getService(FileService.class)).putReadPosition(request.fd, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_getChannel(fileOutputStream).position());
                    result = new WriteEntity.Result(ResultType.SUCCESS, length2);
                } else {
                    result = new WriteEntity.Result(ResultType.FAIL);
                }
                CloseableKt.closeFinally(fileOutputStream, null);
                return result;
            } finally {
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.ba.fil.ha.CommandWriteHandler", "h", "java/lang/Exception", ProfileManager.VERSION);
            WriteEntity.Result result2 = new WriteEntity.Result(ResultType.FAIL);
            result2.setThrowable(e);
            return result2;
        }
    }
}
