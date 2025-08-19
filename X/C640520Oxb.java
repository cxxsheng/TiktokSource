package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.utils.AVLog;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.StreamIndex;
import com.ss.bytertc.engine.live.ChorusCacheSyncError;
import com.ss.bytertc.engine.live.ChorusCacheSyncEvent;
import com.ss.bytertc.engine.live.IChorusCacheSyncObserver;
import com.ss.bytertc.engine.video.IVideoFrame;
import com.ss.bytertc.engine.video.IVideoSink;
import com.ss.bytertc.engine.video.RemoteVideoSinkConfig;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0Oxb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class C640520Oxb implements IChorusCacheSyncObserver {
    public final /* synthetic */ RunnableC641340Oyv LIZ;

    public C640520Oxb(RunnableC641340Oyv runnableC641340Oyv) {
        this.LIZ = runnableC641340Oyv;
    }

    @Override // com.ss.bytertc.engine.live.IChorusCacheSyncObserver
    public final void onSyncedUsersChanged(final int i, final String[] strArr) {
        C640690Oxs.LJFF(new Runnable() { // from class: X.0Oxa
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int i2;
                C641090OyW c641090OyW = this.c.LIZ.b;
                if (!c641090OyW.LJJLIIJ) {
                    return;
                }
                if (c641090OyW.LJJLIIIJL == null) {
                    c641090OyW.LJJLIIIJL = new HashSet();
                }
                Iterator it = ((HashSet) this.c.LIZ.b.LJJLIIIJL).iterator();
                while (true) {
                    i2 = 0;
                    if (!it.hasNext()) {
                        break;
                    }
                    String str = (String) it.next();
                    while (i2 < i && !str.equals(strArr[i2])) {
                        i2++;
                    }
                    if (i2 == i && ((ConcurrentHashMap) this.c.LIZ.b.LJIJJ).containsKey(str)) {
                        RemoteStreamKey remoteStreamKey = new RemoteStreamKey(this.c.LIZ.b.LJJLIIIJJI, str, StreamIndex.STREAM_INDEX_MAIN);
                        RemoteVideoSinkConfig remoteVideoSinkConfig = new RemoteVideoSinkConfig();
                        C641090OyW c641090OyW2 = this.c.LIZ.b;
                        remoteVideoSinkConfig.pixelFormat = c641090OyW2.LJJZ;
                        c641090OyW2.LIZJ.setRemoteVideoSink(remoteStreamKey, (IVideoSink) ((ConcurrentHashMap) c641090OyW2.LJIJJ).get(str), remoteVideoSinkConfig);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("multi_chorus_livelink setRemoteVideoSink to origin, interactId: ");
                        sb.append(str);
                        AVLog.iod("ClientImpl", StringBuilderCache.release(sb));
                    }
                }
                String strRelease = "";
                for (int i3 = 0; i3 < i; i3++) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strRelease);
                    sb2.append(strArr[i3]);
                    sb2.append(", ");
                    strRelease = StringBuilderCache.release(sb2);
                    if (!((HashSet) this.c.LIZ.b.LJJLIIIJL).contains(strArr[i3])) {
                        if (((ConcurrentHashMap) this.c.LIZ.b.LJIJJ).containsKey(strArr[i3])) {
                            RemoteStreamKey remoteStreamKey2 = new RemoteStreamKey(this.c.LIZ.b.LJJLIIIJJI, strArr[i3], StreamIndex.STREAM_INDEX_MAIN);
                            RemoteVideoSinkConfig remoteVideoSinkConfig2 = new RemoteVideoSinkConfig();
                            C641090OyW c641090OyW3 = this.c.LIZ.b;
                            remoteVideoSinkConfig2.pixelFormat = c641090OyW3.LJJZ;
                            c641090OyW3.LIZJ.setRemoteVideoSink(remoteStreamKey2, (IVideoSink) null, remoteVideoSinkConfig2);
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("multi_chorus_livelink setRemoteVideoSink to null, interactId: ");
                            sb3.append(strArr[i3]);
                            AVLog.iod("ClientImpl", StringBuilderCache.release(sb3));
                        }
                    }
                }
                ((HashSet) this.c.LIZ.b.LJJLIIIJL).clear();
                while (i2 < i) {
                    ((HashSet) this.c.LIZ.b.LJJLIIIJL).add(strArr[i2]);
                    i2++;
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("multi_chorus_livelink onSyncedUsersChanged uids: ");
                sb4.append(strRelease);
                AVLog.iod("ClientImpl", StringBuilderCache.release(sb4));
            }
        });
    }

    @Override // com.ss.bytertc.engine.live.IChorusCacheSyncObserver
    public void onSyncEvent(ChorusCacheSyncEvent chorusCacheSyncEvent, ChorusCacheSyncError chorusCacheSyncError) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("multi_chorus_livelink onSyncEvent event: ");
        sb.append(chorusCacheSyncEvent);
        sb.append(", error: ");
        sb.append(chorusCacheSyncError);
        AVLog.iod("ClientImpl", StringBuilderCache.release(sb));
    }

    @Override // com.ss.bytertc.engine.live.IChorusCacheSyncObserver
    public final void onSyncedVideoFrames(int i, String[] strArr, IVideoFrame[] iVideoFrameArr) {
        for (int i2 = 0; i2 < i; i2++) {
            iVideoFrameArr[i2].addRef();
        }
        C640690Oxs.LJFF(new RunnableC640500OxZ(this, i, strArr, iVideoFrameArr));
    }
}
