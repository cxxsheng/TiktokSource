package X;

import com.bytedance.grecorder.base.api.IConsumer;
import com.bytedance.grecorder.base.log.RecorderLog;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0wp3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public abstract class AbstractC1799620wp3 implements IConsumer {
    public String LIZ;
    public final String LIZIZ = "android_mp4_muxer";

    @Override // com.bytedance.grecorder.base.api.IConsumer
    public final void LIZ(String str) {
        this.LIZ = str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Consumer update TrackId:");
        sb.append(this.LIZ);
        String strRelease = StringBuilderCache.release(sb);
        RecorderLog.ILogger iLogger = RecorderLog.LIZ;
        if (iLogger != null) {
            iLogger.i("ByteREC[Java]", strRelease, null);
        }
    }
}
