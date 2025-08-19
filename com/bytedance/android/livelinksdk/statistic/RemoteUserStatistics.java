package com.bytedance.android.livelinksdk.statistic;

import X.C640640Oxn;
import com.ss.bytertc.engine.type.AudioVolumeInfo;
import com.ss.bytertc.engine.type.RemoteAudioStats;
import com.ss.bytertc.engine.type.RemoteStreamStats;
import com.ss.bytertc.engine.type.RemoteVideoStats;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes8.dex */
public class RemoteUserStatistics extends HashMap<String, C640640Oxn> {
    public synchronized Map<String, C640640Oxn> getStatisticResult() {
        HashMap map;
        long j;
        int i;
        map = new HashMap();
        long jCurrentTimeMillis = System.currentTimeMillis();
        for (Map.Entry<String, C640640Oxn> entry : entrySet()) {
            String key = entry.getKey();
            C640640Oxn value = entry.getValue();
            long j2 = value.LJIIIIZZ;
            if (j2 != 0 && jCurrentTimeMillis > j2) {
                j = jCurrentTimeMillis - j2;
            } else {
                j = 0;
            }
            if (j <= 0) {
                i = 0;
            } else {
                i = (int) ((value.LJIIIZ * 1000.0d) / j);
            }
            value.LIZJ = i;
            map.put(key, value.clone());
            value.LIZ = 0;
            value.LIZIZ = 0;
            value.LIZJ = 0;
            value.LIZLLL = 0;
            value.LJ = 0;
            value.LJFF = 0;
            value.LJI = 0;
            value.LJII = 0;
            value.LJIIIIZZ = jCurrentTimeMillis;
            value.LJIIIZ = 0;
        }
        return map;
    }

    public synchronized void addUser(String str) {
        super.put(str, new C640640Oxn(this));
    }

    public synchronized void removeUser(String str) {
        super.remove(str);
    }

    public synchronized void onRemoteVideoRendered(String str) {
        C640640Oxn c640640Oxn = get(str);
        if (c640640Oxn != null) {
            c640640Oxn.LJIIIZ++;
        }
    }

    public synchronized void onRemoteAudioStats(RemoteStreamStats remoteStreamStats) {
        if (remoteStreamStats != null) {
            C640640Oxn c640640Oxn = get(remoteStreamStats.uid);
            if (c640640Oxn != null) {
                RemoteAudioStats remoteAudioStats = remoteStreamStats.audioStats;
                c640640Oxn.LJ = (int) remoteAudioStats.receivedKBitrate;
                c640640Oxn.LJFF = (int) remoteAudioStats.e2eDelay;
                c640640Oxn.LJI = (int) (remoteAudioStats.audioLossRate * 100.0f);
            }
        }
    }

    public synchronized void onRemoteVideoStats(RemoteStreamStats remoteStreamStats) {
        if (remoteStreamStats != null) {
            C640640Oxn c640640Oxn = get(remoteStreamStats.uid);
            if (c640640Oxn != null) {
                RemoteVideoStats remoteVideoStats = remoteStreamStats.videoStats;
                c640640Oxn.LIZ = (int) remoteVideoStats.receivedKBitrate;
                c640640Oxn.LIZIZ = remoteVideoStats.decoderOutputFrameRate;
                c640640Oxn.LIZLLL = (int) (remoteVideoStats.videoLossRate * 100.0f);
            }
        }
    }

    public synchronized void onAudioVolumeIndication(AudioVolumeInfo[] audioVolumeInfoArr, int i) {
        if (audioVolumeInfoArr != null) {
            for (AudioVolumeInfo audioVolumeInfo : audioVolumeInfoArr) {
                C640640Oxn c640640Oxn = get(audioVolumeInfo.uid);
                if (c640640Oxn != null) {
                    c640640Oxn.LJII = audioVolumeInfo.linearVolume;
                }
            }
        }
    }

    public synchronized void onRemoteAudioTransportStats(String str, int i, int i2, int i3) {
    }

    public synchronized void onRemoteVideoTransportStats(String str, int i, int i2, int i3) {
    }
}
