package X;

import Y.AObjectS160S0100000_22;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.livepullstream.api.apm.APMEvent;
import com.bytedance.android.live.livepullstream.api.apm.APMEventCreator;
import com.bytedance.android.live.room.apm.IBlackScreenMonitor;
import com.bytedance.android.live.room.apm.ILiveRoomAPMTraceMonitor;
import com.bytedance.android.livesdk.chatroom.room.LiveZygoteEventHub;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZyU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C921350ZyU implements ILiveRoomAPMTraceMonitor {
    public final LifecycleOwner LIZ;
    public final ILivePlayerClient LIZIZ;
    public HashMap<String, CopyOnWriteArrayList<APMEvent>> LIZJ;
    public Boolean LIZLLL = Boolean.FALSE;

    @Override // com.bytedance.android.live.room.apm.ILiveRoomAPMTraceMonitor
    public final Object getEventHashMap() {
        return this.LIZJ;
    }

    @Override // com.bytedance.android.live.room.apm.ILiveRoomAPMTraceMonitor
    public final void addSingleEvent(String key, String msg) {
        CopyOnWriteArrayList<APMEvent> copyOnWriteArrayList;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(msg, "msg");
        HashMap<String, CopyOnWriteArrayList<APMEvent>> map = this.LIZJ;
        boolean z = false;
        if (map != null && map.containsKey(key)) {
            z = true;
        }
        if (!z) {
            HashMap<String, CopyOnWriteArrayList<APMEvent>> map2 = this.LIZJ;
            if (map2 != null) {
                CopyOnWriteArrayList<APMEvent> copyOnWriteArrayList2 = new CopyOnWriteArrayList<>();
                APMEvent.Level level = APMEvent.Level.I;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(key);
                sb.append(": ");
                sb.append(msg);
                copyOnWriteArrayList2.add(APMEventCreator.create(level, StringBuilderCache.release(sb)));
                map2.put(key, copyOnWriteArrayList2);
                return;
            }
            return;
        }
        HashMap<String, CopyOnWriteArrayList<APMEvent>> map3 = this.LIZJ;
        if (map3 == null || (copyOnWriteArrayList = map3.get(key)) == null) {
            return;
        }
        APMEvent.Level level2 = APMEvent.Level.I;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(key);
        sb2.append(": ");
        sb2.append(msg);
        copyOnWriteArrayList.add(APMEventCreator.create(level2, StringBuilderCache.release(sb2)));
    }

    public C921350ZyU(LifecycleOwner lifecycleOwner, LiveZygoteEventHub liveZygoteEventHub, ILivePlayerClient iLivePlayerClient, IBlackScreenMonitor iBlackScreenMonitor) {
        int iHashCode;
        IBlackScreenMonitor.BlackEventHub blackEventHub;
        MutableLiveData<String> detected;
        IRoomEventHub eventHub;
        MutableLiveData<String> mutableLiveData;
        this.LIZ = lifecycleOwner;
        this.LIZIZ = iLivePlayerClient;
        if (lifecycleOwner != null) {
            HashMap<String, CopyOnWriteArrayList<APMEvent>> map = new HashMap<>(4);
            CopyOnWriteArrayList<APMEvent> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            APMEvent.Level level = APMEvent.Level.I;
            copyOnWriteArrayList.add(APMEventCreator.create(level, "event_name", "black_screen"));
            map.put("black_screen", copyOnWriteArrayList);
            CopyOnWriteArrayList<APMEvent> copyOnWriteArrayList2 = new CopyOnWriteArrayList<>();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("player@");
            if (iLivePlayerClient != null) {
                iHashCode = iLivePlayerClient.hashCode();
            } else {
                iHashCode = 0;
            }
            sb.append(iHashCode);
            copyOnWriteArrayList2.add(APMEventCreator.create(level, "event_name", StringBuilderCache.release(sb)));
            map.put("player", copyOnWriteArrayList2);
            this.LIZJ = map;
            if (liveZygoteEventHub != null && (mutableLiveData = liveZygoteEventHub.LJJIIZI) != null) {
                mutableLiveData.observe(lifecycleOwner, new AObjectS160S0100000_22(this, 79));
            }
            if (iLivePlayerClient != null && (eventHub = iLivePlayerClient.getEventHub()) != null) {
                MutableLiveData<Boolean> playing = eventHub.getPlaying();
                if (playing != null) {
                    playing.observe(lifecycleOwner, new AObjectS160S0100000_22(this, 80));
                }
                MutableLiveData<Boolean> stopped = eventHub.getStopped();
                if (stopped != null) {
                    stopped.observe(lifecycleOwner, new AObjectS160S0100000_22(this, 81));
                }
                MutableLiveData<Boolean> released = eventHub.getReleased();
                if (released != null) {
                    released.observe(lifecycleOwner, new AObjectS160S0100000_22(this, 82));
                }
                MutableLiveData<Boolean> firstFrame = eventHub.getFirstFrame();
                if (firstFrame != null) {
                    firstFrame.observe(lifecycleOwner, new AObjectS160S0100000_22(this, 83));
                }
                MutableLiveData<Boolean> playerMute = eventHub.getPlayerMute();
                if (playerMute != null) {
                    playerMute.observe(lifecycleOwner, new AObjectS160S0100000_22(this, 84));
                }
                MutableLiveData<String> playerMediaError = eventHub.getPlayerMediaError();
                if (playerMediaError != null) {
                    playerMediaError.observe(lifecycleOwner, new AObjectS160S0100000_22(this, 85));
                }
                MutableLiveData<Boolean> startPullStream = eventHub.getStartPullStream();
                if (startPullStream != null) {
                    startPullStream.observe(lifecycleOwner, new AObjectS160S0100000_22(this, 86));
                }
                MutableLiveData<IRenderView> bindRenderView = eventHub.getBindRenderView();
                if (bindRenderView != null) {
                    bindRenderView.observe(lifecycleOwner, new AObjectS160S0100000_22(this, 87));
                }
                MutableLiveData<Boolean> surfaceReady = eventHub.getSurfaceReady();
                if (surfaceReady != null) {
                    surfaceReady.observe(lifecycleOwner, new AObjectS160S0100000_22(this, 88));
                }
            }
            Object eventHub2 = iBlackScreenMonitor != null ? iBlackScreenMonitor.getEventHub() : null;
            if ((eventHub2 instanceof IBlackScreenMonitor.BlackEventHub) && (blackEventHub = (IBlackScreenMonitor.BlackEventHub) eventHub2) != null && (detected = blackEventHub.getDetected()) != null) {
                detected.observe(lifecycleOwner, new AObjectS160S0100000_22(this, 89));
            }
        }
    }
}
