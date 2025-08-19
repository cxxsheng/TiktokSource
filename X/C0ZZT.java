package X;

import android.content.Context;
import android.view.View;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.bytedance.android.livesdk.player.LivePlayerService;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IPlayerLogger;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerScene;
import com.bytedance.android.livesdkapi.view.IRenderView;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZZT, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZZT implements C0ZZU {
    public static final C0ZZT LIZ = new C0ZZT();
    public static final CopyOnWriteArraySet<C0ZZU> LIZIZ = new CopyOnWriteArraySet<>();

    @Override // X.C0ZZU
    public final void onPausePlay(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        Iterator<C0ZZU> it = LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().onPausePlay(id);
        }
    }

    @Override // X.C0ZZU
    public final void onPlayStop(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        Iterator<C0ZZU> it = LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().onPlayStop(id);
        }
    }

    @Override // X.C0ZZU
    public final void onResumePlay(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        Iterator<C0ZZU> it = LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().onResumePlay(id);
        }
    }

    @Override // X.C0ZZU
    public final void LIZ(String id, boolean z) {
        Lifecycle.State currentState;
        ComponentActivity componentActivity;
        Lifecycle lifecycle;
        View selfView;
        Intrinsics.checkNotNullParameter(id, "id");
        for (ILivePlayerClient iLivePlayerClient : LivePlayerService.INSTANCE.getPlayingPlayer$live_player_impl_release()) {
            IRenderView renderView = iLivePlayerClient.getRenderView();
            Context context = null;
            if (renderView != null && (selfView = renderView.getSelfView()) != null) {
                context = selfView.getContext();
            }
            if (!(context instanceof FragmentActivity) || (componentActivity = (ComponentActivity) context) == null || (lifecycle = componentActivity.getLifecycle()) == null || (currentState = lifecycle.getCurrentState()) == null) {
                currentState = Lifecycle.State.RESUMED;
            }
            if (currentState.compareTo(Lifecycle.State.RESUMED) < 0 && !z) {
                C0ZP4 c0zp4 = iLivePlayerClient.context().LIZJ;
                LivePlayerScene.LIZ.getClass();
                if (Intrinsics.areEqual(c0zp4, LivePlayerScene.LIZIZ)) {
                    IPlayerLogger iPlayerLoggerLogger = iLivePlayerClient.logger();
                    if (iPlayerLoggerLogger != null) {
                        iPlayerLoggerLogger.logPlayerClient("mute player on ttvideoengine player play start", null, true, "");
                    }
                    iLivePlayerClient.mute("TTVideoEnginePlayerListener.onPlayStart");
                }
            }
        }
        Iterator<C0ZZU> it = LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZ(id, z);
        }
    }
}
