package com.benchmark.mediacodec;

import X.C1784050wPw;
import android.media.MediaCodec;
import android.media.MediaMuxer;
import com.bytedance.memoryx.StringBuilderCache;
import java.nio.ByteBuffer;

/* loaded from: classes30.dex */
public final class TEMediaMuxer {
    public MediaMuxer LIZ;
    public final String LIZIZ;
    public int LIZJ;
    public boolean LIZLLL;
    public MuxerStatus LJ = MuxerStatus.UNSET;

    public enum MuxerStatus {
        UNSET,
        INITED,
        STARTED,
        STOPED,
        RELEASED
    }

    public final void LIZ() {
        MuxerStatus muxerStatus = this.LJ;
        MuxerStatus muxerStatus2 = MuxerStatus.UNSET;
        if (muxerStatus != muxerStatus2 && muxerStatus != MuxerStatus.RELEASED) {
            if (!this.LIZLLL && muxerStatus != MuxerStatus.STOPED) {
                LIZIZ();
            }
            MediaMuxer mediaMuxer = this.LIZ;
            if (mediaMuxer != null) {
                mediaMuxer.release();
                this.LIZ = null;
            }
            this.LJ = muxerStatus2;
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stop mediamuxer  with invalid status ,current status is ");
        sb.append(this.LJ);
        StringBuilderCache.release(sb);
        C1784050wPw.LIZIZ("BXHwMuxer");
    }

    public final void LIZIZ() {
        if (this.LJ != MuxerStatus.STARTED) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stop mediamuxer  with invalid status ,current status is ");
            sb.append(this.LJ);
            StringBuilderCache.release(sb);
            C1784050wPw.LIZIZ("BXHwMuxer");
            return;
        }
        this.LIZLLL = true;
        MediaMuxer mediaMuxer = this.LIZ;
        if (mediaMuxer != null) {
            mediaMuxer.stop();
        }
        this.LJ = MuxerStatus.STOPED;
    }

    public TEMediaMuxer(String str) {
        this.LIZIZ = str;
    }

    public final int LIZJ(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        if (this.LJ != MuxerStatus.STARTED) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("meidamuxer is not started,current status is ");
            sb.append(this.LJ);
            StringBuilderCache.release(sb);
            C1784050wPw.LIZIZ("BXHwMuxer");
            return -607;
        }
        this.LIZ.writeSampleData(this.LIZJ, byteBuffer, bufferInfo);
        return 0;
    }
}
