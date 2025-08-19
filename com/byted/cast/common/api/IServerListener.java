package com.byted.cast.common.api;

import com.byted.cast.common.Logger;
import com.byted.cast.common.sink.CastInfo;
import com.byted.cast.common.sink.ClientInfo;
import com.byted.cast.common.sink.ServerInfo;
import com.byted.cast.common.sink.Statistics;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes43.dex */
public interface IServerListener {
    void onAudioFrame(byte[] bArr, int i, int i2, int i3, int i4, long j);

    void onAuthSDK(int i, int i2);

    void onCast(int i, CastInfo castInfo);

    void onConnect(int i, ClientInfo clientInfo);

    void onDisconnect(int i, ClientInfo clientInfo);

    void onError(int i, int i2, int i3);

    void onSinkLatencyStat(int i, String str, String str2);

    void onSinkStuckStat(int i, String str, String str2);

    void onStart(int i);

    void onStart(int i, ServerInfo serverInfo);

    boolean onStartMirrorAuthorization();

    void onStartRecorder(int i);

    void onStatistics(Statistics statistics);

    void onStop(int i);

    void onStopRecorder(int i);

    /* renamed from: com.byted.cast.common.api.IServerListener$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static void $default$onAudioFrame(IServerListener iServerListener, byte[] bArr, int i, int i2, int i3, int i4, long j) {
        }

        public static void $default$onCast(IServerListener iServerListener, int i, CastInfo castInfo) {
        }

        public static void $default$onSinkLatencyStat(IServerListener iServerListener, int i, String str, String str2) {
        }

        public static void $default$onSinkStuckStat(IServerListener iServerListener, int i, String str, String str2) {
        }

        public static void $default$onStart(IServerListener iServerListener, int i) {
        }

        public static void $default$onStart(IServerListener iServerListener, int i, ServerInfo serverInfo) {
        }

        public static boolean $default$onStartMirrorAuthorization(IServerListener iServerListener) {
            Logger.d("onStartMirrorAuthorization");
            return true;
        }

        public static void $default$onStatistics(IServerListener iServerListener, Statistics statistics) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onStatistics:");
            sb.append(statistics.nx);
            Logger.d(StringBuilderCache.release(sb));
        }

        public static void $default$onAuthSDK(IServerListener iServerListener, int i, int i2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("on authSDK id:");
            sb.append(i);
            sb.append(",status:");
            sb.append(i2);
            Logger.d("ServerListener", StringBuilderCache.release(sb));
        }

        public static void $default$onConnect(IServerListener iServerListener, int i, ClientInfo clientInfo) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("on connect id:");
            sb.append(i);
            sb.append(",info:");
            sb.append(clientInfo);
            Logger.d("ServerListener", StringBuilderCache.release(sb));
        }

        public static void $default$onDisconnect(IServerListener iServerListener, int i, ClientInfo clientInfo) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("on disconnect id:");
            sb.append(i);
            sb.append(",info:");
            sb.append(clientInfo);
            Logger.d("ServerListener", StringBuilderCache.release(sb));
        }
    }
}
