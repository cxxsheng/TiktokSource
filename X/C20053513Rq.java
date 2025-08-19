package X;

import Y.ARunnableS20S1300000_40;
import Y.ARunnableS90S0300000_40;
import com.ss.android.ugc.aweme.video.preload.enginepreloader.EnginePreloader;
import com.ss.android.ugc.playerkit.cache.ICacheManager;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.ttvideoengine.DataLoaderHelper;
import com.ss.ttvideoengine.IPreLoaderItemCallBackListener;
import com.ss.ttvideoengine.PreLoaderItemCallBackInfo;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.13Rq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final /* synthetic */ class C20053513Rq implements IPreLoaderItemCallBackListener {
    public final /* synthetic */ EnginePreloader LIZ;
    public final /* synthetic */ C20052813Rj LIZIZ;
    public final /* synthetic */ String LIZJ;

    public /* synthetic */ C20053513Rq(EnginePreloader enginePreloader, C20052813Rj c20052813Rj, String str) {
        this.LIZ = enginePreloader;
        this.LIZIZ = c20052813Rj;
        this.LIZJ = str;
    }

    @Override // com.ss.ttvideoengine.IPreLoaderItemCallBackListener
    public final void preloadItemInfo(PreLoaderItemCallBackInfo preLoaderItemCallBackInfo) {
        EnginePreloader enginePreloader = this.LIZ;
        C20052813Rj c20052813Rj = this.LIZIZ;
        String str = this.LIZJ;
        int i = EnginePreloader.LJJIIJZLJL;
        enginePreloader.getClass();
        if (preLoaderItemCallBackInfo != null) {
            if (c20052813Rj != null) {
                if (!((CopyOnWriteArrayList) enginePreloader.LJ).isEmpty() && PlayerSettingCenter.INSTANCE.getSC_PRELOAD_MODEL_SET_CALLBACK()) {
                    C20059413Tx.LJ.post(new ARunnableS90S0300000_40(enginePreloader, preLoaderItemCallBackInfo, c20052813Rj, 3));
                }
                if (!((CopyOnWriteArrayList) enginePreloader.LJFF).isEmpty()) {
                    C20059413Tx.LJ.post(new ARunnableS20S1300000_40(enginePreloader, c20052813Rj, str, preLoaderItemCallBackInfo, 1));
                }
            }
            DataLoaderHelper.DataLoaderTaskProgressInfo dataLoaderTaskProgressInfo = preLoaderItemCallBackInfo.preloadDataInfo;
            if (dataLoaderTaskProgressInfo != null) {
                C20044713Og.LIZ().LIZ(dataLoaderTaskProgressInfo.mKey, dataLoaderTaskProgressInfo.mMediaSize, dataLoaderTaskProgressInfo.mCacheSizeFromZero, ICacheManager.CacheFrom.PreloadCallback);
            }
        }
    }
}
