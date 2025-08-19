package X;

import android.content.Context;
import com.ss.android.ugc.aweme.base.module.player.SearchVideoPlayer;
import com.ss.android.ugc.aweme.flowfeed.utils.p;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xsc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C866750Xsc extends QViewModel {
    public static final /* synthetic */ int b = 0;
    public final Map<Integer, SearchVideoPlayer> a = new LinkedHashMap();

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        Iterator it = ((LinkedHashMap) this.a).entrySet().iterator();
        while (it.hasNext()) {
            ((SearchVideoPlayer) ((Map.Entry) it.next()).getValue()).LJII(C012O.LIZ);
        }
        ((LinkedHashMap) this.a).clear();
    }

    public final SearchVideoPlayer Zk1(QUIManager uiManager) {
        Intrinsics.checkNotNullParameter(uiManager, "uiManager");
        return (SearchVideoPlayer) ((LinkedHashMap) this.a).get(Integer.valueOf(System.identityHashCode(uiManager)));
    }

    public final SearchVideoPlayer Yk1(QUIManager uiManager, Context context, InterfaceC872300Y3t iContainerStatusProvider, KeepSurfaceTextureView videoView) {
        Intrinsics.checkNotNullParameter(uiManager, "uiManager");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(iContainerStatusProvider, "iContainerStatusProvider");
        Intrinsics.checkNotNullParameter(videoView, "videoView");
        SearchVideoPlayer searchVideoPlayer = new SearchVideoPlayer(context, iContainerStatusProvider, videoView);
        this.a.put(Integer.valueOf(System.identityHashCode(uiManager)), searchVideoPlayer);
        return searchVideoPlayer;
    }

    public final void al1(QUIManager uiManager, Context context, InterfaceC872300Y3t interfaceC872300Y3t, KeepSurfaceTextureView keepSurfaceTextureView) {
        IPlayerManager iPlayerManagerLJ;
        p pVar;
        Intrinsics.checkNotNullParameter(uiManager, "uiManager");
        Intrinsics.checkNotNullParameter(context, "context");
        if (interfaceC872300Y3t != null && keepSurfaceTextureView != null) {
            SearchVideoPlayer searchVideoPlayerZk1 = Zk1(uiManager);
            C0Y1L c0y1lLIZIZ = C0Y1L.LIZIZ();
            if (searchVideoPlayerZk1 != null) {
                iPlayerManagerLJ = searchVideoPlayerZk1.LJ();
            } else {
                iPlayerManagerLJ = null;
            }
            c0y1lLIZIZ.LIZLLL(iPlayerManagerLJ);
            if (searchVideoPlayerZk1 != null) {
                pVar = searchVideoPlayerZk1.LJIIIZ;
            } else {
                pVar = null;
            }
            C0Y1L.LIZIZ().LIZJ = -1L;
            C0Y1L.LIZIZ().LJII = true;
            if (pVar != null) {
                searchVideoPlayerZk1.LJII(false);
                pVar.LJI = null;
            }
        }
    }
}
