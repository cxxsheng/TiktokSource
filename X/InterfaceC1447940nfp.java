package X;

import android.content.Intent;
import android.os.Bundle;
import com.bytedance.android.live.broadcast.bgbroadcast.BgBroadcastServiceImpl;
import com.bytedance.android.live.broadcast.bgbroadcast.game.mirror.BgBrowseMirrorFragment;
import com.bytedance.android.live.broadcast.bgbroadcast.game.mirror.BgMirrorFragment;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import io.reactivex.Observable;

/* renamed from: X.0nfp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public interface InterfaceC1447940nfp {
    void LIZ(long j);

    void LIZIZ(Intent intent);

    Intent LIZJ();

    Observable<C1449230nhu<Room>> checkGameRoomState();

    BgBroadcastServiceImpl createBgBroadcastBinder();

    C1450730nkK createBgBroadcastFragment(C0QK2 c0qk2, Bundle bundle);

    BgBrowseMirrorFragment createBgBrowseFragment(Bundle bundle);

    BgMirrorFragment createBgMirrorFragment(Bundle bundle);
}
