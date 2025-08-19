package Y;

import X.C0TVY;
import X.C0TVZ;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniOriginFramesUploader;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.tools.extract.UploadFrameMonitorHelper;
import com.ss.android.ugc.aweme.tools.extract.upload.VideoFramesUploadService;
import io.reactivex.ObservableEmitter;

/* loaded from: classes11.dex */
public class AContinuationS185S0300000_18 implements Continuation {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            default:
                return null;
        }
    }

    public static final Object then$0(AContinuationS185S0300000_18 aContinuationS185S0300000_18, Task task) {
        return task.continueWithTask(new AContinuationS304S0200000_18((InfiniOriginFramesUploader) aContinuationS185S0300000_18.l0, (CreationData) aContinuationS185S0300000_18.l1, 2)).continueWithTask(new AContinuationS304S0200000_18((InfiniOriginFramesUploader) aContinuationS185S0300000_18.l0, (CreationData) aContinuationS185S0300000_18.l1, 3)).continueWith(new AContinuationS298S0200000_9((CreationData) aContinuationS185S0300000_18.l1, (ObservableEmitter) aContinuationS185S0300000_18.l2, 3));
    }

    public static final Object then$1(AContinuationS185S0300000_18 aContinuationS185S0300000_18, Task task) {
        VideoFramesUploadService videoFramesUploadService = (VideoFramesUploadService) aContinuationS185S0300000_18.l0;
        C0TVY c0tvy = (C0TVY) aContinuationS185S0300000_18.l1;
        C0TVZ c0tvz = (C0TVZ) aContinuationS185S0300000_18.l2;
        videoFramesUploadService.getClass();
        if (task.isFaulted()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PublishOpt ");
            sb.append("VideoFramesUploadService");
            sb.append(" failed api:");
            sb.append(task.getError().getMessage());
            UploadFrameMonitorHelper.LIZJ(StringBuilderCache.release(sb), true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(task.getError());
            return null;
        }
        c0tvy.LJ(c0tvz.LIZ);
        VideoFramesUploadService.LJIIIIZZ(c0tvz, "remove after upload frame");
        UploadFrameMonitorHelper.LIZJ("PublishOpt OriginFramesUploader uploadFrames task is finished", false);
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AContinuationS185S0300000_18(Object obj, InfiniOriginFramesUploader infiniOriginFramesUploader, CreationData creationData, ObservableEmitter<InfiniPackData> observableEmitter) {
        this.$t = observableEmitter;
        this.l0 = obj;
        this.l1 = infiniOriginFramesUploader;
        this.l2 = creationData;
    }
}
