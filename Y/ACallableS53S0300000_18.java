package Y;

import X.C0TU4;
import X.C0TUA;
import bolts.TaskCompletionSource;
import com.byted.mgl.merge.local.BuildConfig;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniUploadException;
import com.ss.android.ugc.aweme.tools.extract.UploadFrameMonitorHelper;
import com.ss.android.ugc.aweme.tools.extract.infini.InfiniSlidesExtractor;
import io.reactivex.ObservableEmitter;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* loaded from: classes11.dex */
public class ACallableS53S0300000_18 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS53S0300000_18 aCallableS53S0300000_18) {
        InfiniSlidesExtractor infiniSlidesExtractor = (InfiniSlidesExtractor) aCallableS53S0300000_18.l0;
        final TaskCompletionSource taskCompletionSource = (TaskCompletionSource) aCallableS53S0300000_18.l1;
        final ObservableEmitter observableEmitter = (ObservableEmitter) aCallableS53S0300000_18.l2;
        infiniSlidesExtractor.LJI(new C0TUA() { // from class: X.0TUU
            @Override // X.C0TUA
            public final void LIZ(boolean z) {
                if (z) {
                    UploadFrameMonitorHelper.LIZJ("slides_upload_task_tag origin frames success go next", false);
                    taskCompletionSource.LIZJ(Boolean.TRUE);
                } else {
                    taskCompletionSource.LIZ();
                    UploadFrameMonitorHelper.LIZJ("slides_upload_task_tag origin frames fail", false);
                    observableEmitter.onError(new InfiniUploadException(BuildConfig.VERSION_CODE, "source file fail"));
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS53S0300000_18 aCallableS53S0300000_18) {
        final C0TU4 c0tu4 = (C0TU4) aCallableS53S0300000_18.l0;
        final Object obj = aCallableS53S0300000_18.l1;
        final TaskCompletionSource taskCompletionSource = (TaskCompletionSource) aCallableS53S0300000_18.l2;
        c0tu4.LJI(new C0TUA() { // from class: X.0TU8
            @Override // X.C0TUA
            public final void LIZ(boolean z) {
                Object obj2 = obj;
                C0TU4 c0tu42 = c0tu4;
                TaskCompletionSource taskCompletionSource2 = taskCompletionSource;
                if ((obj2 instanceof VideoPublishEditModel) && c0tu42.LIZLLL()) {
                    ((VideoPublishEditModel) obj2).extractFramesModel = c0tu42.LIZ;
                }
                if ((obj2 instanceof CreationData) && c0tu42.LIZLLL()) {
                    ((CreationData) obj2).getSafeData().setExtractFramesModel(c0tu42.LIZ);
                }
                taskCompletionSource2.LIZJ(null);
            }
        });
        return null;
    }

    public ACallableS53S0300000_18(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj2;
        this.l1 = obj3;
        this.l2 = obj;
    }
}
