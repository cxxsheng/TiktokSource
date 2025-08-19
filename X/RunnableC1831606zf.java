package X;

import android.os.SystemClock;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.livesdk.chatroom.progressbar.player.PlayerProgressBridge;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06zf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class RunnableC1831606zf implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ PlayerProgressBridge a;

    @Override // java.lang.Runnable
    public final void run() {
        MutableLiveData<Boolean> playing;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
        long jUptimeMillis = SystemClock.uptimeMillis();
        this.a.LJII.postAtTime(this, jUptimeMillis + (1000 - (jUptimeMillis % 1000)));
        this.a.LJI += 1000;
        IRoomEventHub iRoomEventHubLIZLLL = PlayerProgressBridge.LIZLLL();
        if (iRoomEventHubLIZLLL != null && (playing = iRoomEventHubLIZLLL.getPlaying()) != null && Intrinsics.areEqual(playing.getValue(), Boolean.TRUE)) {
            C1718006hL c1718006hL = this.a.LIZ;
            if (c1718006hL != null && (interfaceC1162204ZtZk1 = c1718006hL.Zk1()) != null && interfaceC1162204ZtZk1.getValue().booleanValue()) {
                PlayerProgressBridge playerProgressBridge = this.a;
                playerProgressBridge.LJFF = playerProgressBridge.LJI;
            } else {
                this.a.LJFF += 1000;
            }
        }
        PlayerProgressBridge playerProgressBridge2 = this.a;
        Iterator it = ((ArrayList) playerProgressBridge2.LJIJ).iterator();
        while (it.hasNext()) {
            ((InterfaceC1831706zg) it.next()).onProgressUpdate(playerProgressBridge2.LJFF, playerProgressBridge2.LJI);
        }
    }

    public RunnableC1831606zf(PlayerProgressBridge playerProgressBridge) {
        this.a = playerProgressBridge;
    }
}
