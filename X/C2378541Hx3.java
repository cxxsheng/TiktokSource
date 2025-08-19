package X;

import android.text.TextUtils;
import com.ss.ttvideoengine.IPreLoaderItemCallBackListener;
import com.ss.ttvideoengine.PreLoaderItemCallBackInfo;
import com.ss.ttvideoengine.PreloaderURLItem;
import com.ss.ttvideoengine.PreloaderVidItem;
import com.ss.ttvideoengine.PreloaderVideoModelItem;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.fetcher.VideoInfoFetcher;
import com.ss.ttvideoengine.model.IVideoModel;
import com.ss.ttvideoengine.source.Source;
import com.ss.ttvideoengine.utils.Error;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.1Hx3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public class C2378541Hx3 {
    public String LIZ;
    public String LIZIZ;
    public IVideoModel LIZJ;
    public Error LIZLLL;
    public long LJ;
    public float LJFF;
    public long LJI;
    public long LJII;
    public int LJIIIIZZ;
    public VideoInfoFetcher LJIIJ;
    public InterfaceC2371511Hli LJIIJJI;
    public PreloaderVidItem LJIIL;
    public String LJIILIIL;
    public PreloaderVideoModelItem LJIILL;
    public PreloaderURLItem LJIILLIIL;
    public boolean LJIIZILJ;
    public String LJIJ;
    public String LJIJI;
    public boolean LJIJJLI;
    public Resolution LJIIIZ = Resolution.Undefine;
    public String LJIILJJIL = "";
    public int LJIJJ = -1;
    public final List<C2378591Hx8> LJIL = new CopyOnWriteArrayList();

    public final void LIZJ() {
        C470280IPn c470280IPn;
        InterfaceC470380IPx interfaceC470380IPx;
        VideoInfoFetcher videoInfoFetcher = this.LJIIJ;
        if (videoInfoFetcher != null) {
            videoInfoFetcher.cancel();
        }
        PreloaderURLItem preloaderURLItem = this.LJIILLIIL;
        if (preloaderURLItem != null && (c470280IPn = preloaderURLItem.mAdapter) != null && (interfaceC470380IPx = c470280IPn.LIZIZ) != null && interfaceC470380IPx.type() == Source.Type.DIRECT_URL_SOURCE) {
            c470280IPn.LIZIZ.getClass();
        }
    }

    public final IPreLoaderItemCallBackListener LIZLLL() {
        PreloaderURLItem preloaderURLItem = this.LJIILLIIL;
        if (preloaderURLItem != null && preloaderURLItem.getCallBackListener() != null) {
            return this.LJIILLIIL.getCallBackListener();
        }
        PreloaderVidItem preloaderVidItem = this.LJIIL;
        if (preloaderVidItem != null) {
            return preloaderVidItem.getCallBackListener();
        }
        PreloaderVideoModelItem preloaderVideoModelItem = this.LJIILL;
        if (preloaderVideoModelItem != null) {
            return preloaderVideoModelItem.getCallBackListener();
        }
        return null;
    }

    public final void LIZ(int i) {
        if (LIZLLL() != null) {
            PreLoaderItemCallBackInfo preLoaderItemCallBackInfo = new PreLoaderItemCallBackInfo(3);
            preLoaderItemCallBackInfo.preloadError = new Error("kTTVideoErrorDomainDataLoaderPreload", i);
            LIZLLL().preloadItemInfo(preLoaderItemCallBackInfo);
        }
    }

    public final C2378591Hx8 LIZIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        C2378591Hx8 c2378591Hx8LJ = LJ(str);
        if (c2378591Hx8LJ == null) {
            C2378591Hx8 c2378591Hx8 = new C2378591Hx8();
            c2378591Hx8.LIZ = str;
            ((CopyOnWriteArrayList) this.LJIL).add(c2378591Hx8);
            return c2378591Hx8;
        }
        return c2378591Hx8LJ;
    }

    public final C2378591Hx8 LJ(String str) {
        if (((CopyOnWriteArrayList) this.LJIL).size() > 0) {
            for (int i = 0; i < ((CopyOnWriteArrayList) this.LJIL).size(); i++) {
                C2378591Hx8 c2378591Hx8 = (C2378591Hx8) ((CopyOnWriteArrayList) this.LJIL).get(i);
                if (c2378591Hx8.LIZ.equals(str)) {
                    return c2378591Hx8;
                }
            }
        }
        return null;
    }
}
