package X;

import android.content.Context;
import com.bytedance.android.live.revenue.core.scope.LivePlayScope;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView;
import kotlin.Pair;

/* renamed from: X.0ZKU, reason: invalid class name */
/* loaded from: classes16.dex */
public interface C0ZKU {
    void LIZ(AbsLivePlayerView absLivePlayerView);

    boolean LIZIZ();

    void LIZJ();

    void LIZLLL(AbsLivePlayerView absLivePlayerView);

    void LJ();

    void LJFF(C0ZP8 c0zp8, IRoom iRoom, Pair<Integer, Integer> pair);

    boolean LJI(Context context, String str, LiveMode liveMode, boolean z, IRoom iRoom, Pair<Integer, Integer> pair);

    Pair<Integer, Integer> LJII();

    void LJJIII(LivePlayScope livePlayScope);
}
