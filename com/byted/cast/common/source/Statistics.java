package com.byted.cast.common.source;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes17.dex */
public class Statistics {
    public NetworkStatistics nx = new NetworkStatistics();
    public CodecStatistics cx = new CodecStatistics();
    public AudioTxStatistics atx = new AudioTxStatistics();
    public VideoTxStatistics vtx = new VideoTxStatistics();

    public static class CodecStatistics {
        public float videoEncodeElapse;

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CodecStatistics{, videoEncodeElapse=");
            sb.append(this.videoEncodeElapse);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }
    }

    public static class AudioTxStatistics {
        public float bitrate;
        public long totalBytes;

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AudioTxStatistics{, bitrate=");
            sb.append(this.bitrate);
            sb.append(", totalBytes=");
            sb.append(this.totalBytes);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }
    }

    public static class NetworkStatistics {
        public float lossRate;
        public int rtt;

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("NetworkStatistics{, rtt=");
            sb.append(this.rtt);
            sb.append(", lossRate=");
            sb.append(this.lossRate);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }
    }

    public static class VideoTxStatistics {
        public float bitrate;
        public float fps;
        public int height;
        public long totalBytes;
        public int width;

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("VideoTxStatistics{, width=");
            sb.append(this.width);
            sb.append(", height=");
            sb.append(this.height);
            sb.append(", fps=");
            sb.append(this.fps);
            sb.append(", bitrate=");
            sb.append(this.bitrate);
            sb.append(", totalBytes=");
            sb.append(this.totalBytes);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Statistics{nx=");
        sb.append(this.nx);
        sb.append(", cx=");
        sb.append(this.cx);
        sb.append(", atx=");
        sb.append(this.atx);
        sb.append(", vtx=");
        sb.append(this.vtx);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
