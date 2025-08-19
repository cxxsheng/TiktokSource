package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.ReplayPaidInfo;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.videoshop.context.VideoContext;
import io.reactivex.disposables.Disposable;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.07PT, reason: invalid class name */
/* loaded from: classes34.dex */
public interface C07PT {
    LifecycleOwner LIZ();

    Pair<C1876507Gm, Disposable> LIZIZ();

    Function0<Unit> LIZJ();

    Function0<C07V2> LIZLLL();

    FragmentActivity getActivityContext();

    DataCenter getDataCenter();

    Function0<Episode> getEpisode();

    Function0<ILivePlayerClient> getPlayerClient();

    ReplayPaidInfo getReplayPaidInfo();

    C07OB getRoomContext();

    VideoContext getVideoContext();
}
