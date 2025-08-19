package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.performance.RecordEditEnableDownloadReplaceLocalFaceModel;
import com.ss.android.ugc.aweme.shortvideo.ui.task.ITask;
import com.ss.android.ugc.effectmanager.DownloadableModelSupport;
import com.ss.android.ugc.effectmanager.algorithm.FetchResourcesListener;
import dmt.av.video.task.PrefetchEffectModelTask$mobPreFetchEffectModel$1;

/* renamed from: X.0QWh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C675880QWh implements ITask {
    public static final String[] a = {"tt_face_edit", "tt_face_extra_edit"};

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.task.ITask
    public final boolean directlyRun() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.task.ITask
    public final void run() {
        if (!((Boolean) RecordEditEnableDownloadReplaceLocalFaceModel.LIZ.getValue()).booleanValue()) {
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C1G59.LJIILJJIL(C1DWT.LIZIZ, "PreFetchEffectModel", "start preFetch");
        DownloadableModelSupport.getInstance().fetchResourcesWithModelNames(0, a, new FetchResourcesListener() { // from class: X.0QWg
            @Override // com.ss.android.ugc.effectmanager.algorithm.FetchResourcesListener
            public final void onSuccess() {
                C675880QWh c675880QWh = this.LIZ;
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                c675880QWh.getClass();
                CreativeMonitorExperiment.LJII("download_replace_local_face_model_performance", new PrefetchEffectModelTask$mobPreFetchEffectModel$1(1, jCurrentTimeMillis2, null, null));
                C1DWT c1dwt = C1DWT.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("prefetch effect model success:");
                sb.append(C675880QWh.a);
                C1G59.LJIILJJIL(c1dwt, "PreFetchEffectModel", StringBuilderCache.release(sb));
            }

            @Override // com.ss.android.ugc.effectmanager.algorithm.FetchResourcesListener
            public final void onFailed(Exception exc) {
                String message;
                C675880QWh c675880QWh = this.LIZ;
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                String name = null;
                if (exc != null) {
                    message = exc.getMessage();
                    name = exc.getClass().getName();
                } else {
                    message = null;
                }
                c675880QWh.getClass();
                CreativeMonitorExperiment.LJII("download_replace_local_face_model_performance", new PrefetchEffectModelTask$mobPreFetchEffectModel$1(0, jCurrentTimeMillis2, message, name));
                C1G59.LJIIIIZZ(C1DWT.LIZIZ, "PreFetchEffectModel", exc);
            }
        });
    }
}
