package X;

import com.ss.ttvideoengine.DataLoaderHelper;
import com.ss.ttvideoengine.PreLoaderItemCallBackInfo;
import com.ss.ttvideoengine.PreloaderVidItem;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.utils.Error;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;

/* renamed from: X.1Hx7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public class C2378581Hx7 implements InterfaceC2371511Hli {
    public final WeakReference<DataLoaderHelper> LIZ;

    public C2378581Hx7(DataLoaderHelper dataLoaderHelper) {
        this.LIZ = new WeakReference<>(dataLoaderHelper);
    }

    public final void LIZ(C2378541Hx3 c2378541Hx3) throws NumberFormatException, UnsupportedEncodingException {
        DataLoaderHelper dataLoaderHelper = this.LIZ.get();
        if (dataLoaderHelper == null) {
            return;
        }
        if (c2378541Hx3.LIZJ != null && c2378541Hx3.LIZLLL() != null) {
            PreLoaderItemCallBackInfo preLoaderItemCallBackInfo = new PreLoaderItemCallBackInfo(4);
            preLoaderItemCallBackInfo.fetchVideoModel = (VideoModel) c2378541Hx3.LIZJ;
            c2378541Hx3.LIZLLL().preloadItemInfo(preLoaderItemCallBackInfo);
            PreloaderVidItem preloaderVidItem = c2378541Hx3.LJIIL;
            if (preloaderVidItem != null) {
                c2378541Hx3.LJIIIZ = preloaderVidItem.mResolution;
            }
        }
        PreloaderVidItem preloaderVidItem2 = c2378541Hx3.LJIIL;
        if (preloaderVidItem2 != null && preloaderVidItem2.getFetchEndListener() != null) {
            c2378541Hx3.LJIIL.getFetchEndListener().fetchEnd((VideoModel) c2378541Hx3.LIZJ, c2378541Hx3.LIZLLL);
            c2378541Hx3.LJIIIZ = c2378541Hx3.LJIIL.mResolution;
        }
        PreloaderVidItem preloaderVidItem3 = c2378541Hx3.LJIIL;
        if (preloaderVidItem3 != null && !preloaderVidItem3.getOnlyFetchVideoModel()) {
            dataLoaderHelper.LJIIIIZZ(c2378541Hx3);
        }
        Error error = c2378541Hx3.LIZLLL;
        if (error != null) {
            C2378571Hx6 c2378571Hx6 = dataLoaderHelper.LIZ;
            if (c2378571Hx6 != null) {
                c2378571Hx6.dataLoaderError(c2378541Hx3.LIZ, 1, error);
            }
            if (c2378541Hx3.LIZLLL() != null) {
                PreLoaderItemCallBackInfo preLoaderItemCallBackInfo2 = new PreLoaderItemCallBackInfo(3);
                preLoaderItemCallBackInfo2.preloadError = c2378541Hx3.LIZLLL;
                c2378541Hx3.LIZLLL().preloadItemInfo(preLoaderItemCallBackInfo2);
            }
        }
    }
}
