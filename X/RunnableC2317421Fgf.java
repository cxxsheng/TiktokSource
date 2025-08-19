package X;

import com.module.effect_resource_downloader.DownloadCallback;
import com.module.effect_resource_downloader.EffectResourceDownloader;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.IFetchResourceListener;
import com.ss.android.ugc.effectmanager.algorithm.AlgorithmModelManager;
import com.ss.android.ugc.effectmanager.algorithm.FetchResourcesListener;
import java.util.Map;

/* renamed from: X.1Fgf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public class RunnableC2317421Fgf implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String[] a;
    public final /* synthetic */ Map b;
    public final /* synthetic */ DownloadCallback c;
    public final /* synthetic */ EffectResourceDownloader d;

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.length == 1 && this.b.size() == 0) {
            this.d.mAlgorithmModelManager.fetchResourcesWithModelNames(501036, this.a, new FetchResourcesListener() { // from class: X.1Fgn
                @Override // com.ss.android.ugc.effectmanager.algorithm.FetchResourcesListener
                public final void onSuccess() {
                    this.LIZ.c.onSuccess(AlgorithmModelManager.getInstance().findResourceUri(this.LIZ.a[0]));
                }

                @Override // com.ss.android.ugc.effectmanager.algorithm.FetchResourcesListener
                public final void onFailed(Exception exc) {
                    this.LIZ.c.onFail(-1, exc.getMessage());
                }
            });
        } else {
            this.d.mDownloadableModelSupport.fetchResourcesByRequirementsAndModelNames(this.a, this.b, new IFetchResourceListener() { // from class: X.1Fgo
                @Override // com.ss.android.ugc.effectmanager.IFetchResourceListener
                public final void onFailure(Exception exc) {
                    this.LIZ.c.onFail(-1, exc.getMessage());
                }

                @Override // com.ss.android.ugc.effectmanager.IFetchResourceListener
                public final void onSuccess(long j) {
                    this.LIZ.c.onSuccess("unknown");
                }
            });
        }
    }

    public RunnableC2317421Fgf(EffectResourceDownloader effectResourceDownloader, String[] strArr, Map map, DownloadCallback downloadCallback) {
        this.d = effectResourceDownloader;
        this.a = strArr;
        this.b = map;
        this.c = downloadCallback;
    }
}
