package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.refactor.queue.ImTaskQueueManager;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.refactor.queue.QueueType;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18pb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21446018pb {
    public static final C21446018pb LIZ = new C21446018pb();
    public static final Map<String, RunnableC21445918pa> LIZIZ = new LinkedHashMap();
    public static final Map<String, RunnableC21446218pd> LIZJ = new LinkedHashMap();

    public static String LIZIZ(String str) throws Throwable {
        if (!C1900090zR6.LJIILL(str)) {
            String strLJIIJ = C1900090zR6.LJIIJ(C1740710vI2.LIZJ(), str);
            if (TextUtils.isEmpty(strLJIIJ)) {
                return String.valueOf(System.currentTimeMillis());
            }
            String strLIZIZ = C0IF4.LIZIZ(strLJIIJ);
            if (strLIZIZ == null) {
                Intrinsics.checkNotNull(strLJIIJ);
                return strLJIIJ;
            }
            return strLIZIZ;
        }
        String strLIZIZ2 = C0IF4.LIZIZ(str);
        if (strLIZIZ2 != null) {
            return strLIZIZ2;
        }
        return str;
    }

    public final synchronized void LIZ(String rawVideoPath, StoryVideoContent content, boolean z, InterfaceC21446318pe callback) {
        int i;
        Intrinsics.checkNotNullParameter(rawVideoPath, "rawVideoPath");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String strLIZIZ = LIZIZ(rawVideoPath);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("compileUpload ");
        sb.append(rawVideoPath);
        IMLog.LIZIZ("VideoCompileUploadHelper", StringBuilderCache.release(sb));
        Map<String, RunnableC21446218pd> map = LIZJ;
        RunnableC21446218pd runnableC21446218pd = (RunnableC21446218pd) ((LinkedHashMap) map).get(strLIZIZ);
        if (runnableC21446218pd == null) {
            IMLog.LIZIZ("VideoCompileUploadHelper", "compileUpload new runnable");
            RunnableC21446218pd runnableC21446218pd2 = new RunnableC21446218pd(strLIZIZ, rawVideoPath, content, z);
            if (!runnableC21446218pd2.d.contains(callback)) {
                runnableC21446218pd2.d.add(callback);
            }
            ConcurrentHashMap<QueueType, CopyOnWriteArrayList<Runnable>> concurrentHashMap = ImTaskQueueManager.LIZ;
            ImTaskQueueManager.LIZ(QueueType.QUEUE_ALL_SCENE, runnableC21446218pd2);
            map.put(strLIZIZ, runnableC21446218pd2);
            i = 0;
        } else {
            IMLog.LIZIZ("VideoCompileUploadHelper", "compileUpload use old");
            if (!runnableC21446218pd.d.contains(callback)) {
                runnableC21446218pd.d.add(callback);
            }
            i = 1;
        }
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJIL(i, "is_repeat");
        C1866710yZG.LJFF("im_video_compile_upload_runnable", c1849320y7D.builder());
    }

    public final synchronized void LIZJ(String imageLocalPath, String originVideoLocalPath, String uploadVideoLocalPath, boolean z, boolean z2, InterfaceC21446318pe callback) {
        int i;
        Intrinsics.checkNotNullParameter(imageLocalPath, "imageLocalPath");
        Intrinsics.checkNotNullParameter(originVideoLocalPath, "originVideoLocalPath");
        Intrinsics.checkNotNullParameter(uploadVideoLocalPath, "uploadVideoLocalPath");
        Intrinsics.checkNotNullParameter(callback, "callback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("uploadVideo:");
        sb.append(imageLocalPath);
        sb.append(' ');
        sb.append(originVideoLocalPath);
        sb.append(' ');
        sb.append(uploadVideoLocalPath);
        IMLog.LIZIZ("VideoCompileUploadHelper", StringBuilderCache.release(sb));
        String strLIZIZ = LIZIZ(uploadVideoLocalPath);
        Map<String, RunnableC21445918pa> map = LIZIZ;
        RunnableC21445918pa runnableC21445918pa = (RunnableC21445918pa) ((LinkedHashMap) map).get(strLIZIZ);
        if (runnableC21445918pa == null) {
            IMLog.LIZIZ("VideoCompileUploadHelper", "uploadVideo new runnable");
            RunnableC21445918pa runnableC21445918pa2 = new RunnableC21445918pa(strLIZIZ, imageLocalPath, originVideoLocalPath, z, uploadVideoLocalPath, z2);
            runnableC21445918pa2.LIZ(callback);
            ConcurrentHashMap<QueueType, CopyOnWriteArrayList<Runnable>> concurrentHashMap = ImTaskQueueManager.LIZ;
            ImTaskQueueManager.LIZ(QueueType.QUEUE_ALL_SCENE, runnableC21445918pa2);
            map.put(strLIZIZ, runnableC21445918pa2);
            i = 0;
        } else {
            IMLog.LIZIZ("VideoCompileUploadHelper", "uploadVideo use old");
            runnableC21445918pa.LIZ(callback);
            i = 1;
        }
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJIL(i, "is_repeat");
        C1866710yZG.LJFF("im_video_upload_runnable", c1849320y7D.builder());
    }
}
