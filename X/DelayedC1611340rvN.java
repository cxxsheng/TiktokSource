package X;

import com.ss.ugc.live.sdk.message.interfaces.ILogger;
import com.ss.ugc.live.sdk.message.stream.IStreamMessage;
import java.util.concurrent.Delayed;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0rvN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class DelayedC1611340rvN implements Delayed {
    public final IStreamMessage a;
    public final long b;
    public volatile long c;
    public volatile long d;
    public final long e;
    public final ILogger f;

    @Override // java.lang.Comparable
    public final int compareTo(Delayed delayed) {
        return Long.compare(this.b, ((DelayedC1611340rvN) delayed).b);
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit timeUnit) {
        long jConvert;
        if (this.a.getDelayMode() == IStreamMessage.DelayMode.SEI_DIFF) {
            jConvert = timeUnit.convert(this.a.getTargetSei() - this.d, TimeUnit.MILLISECONDS);
        } else {
            jConvert = timeUnit.convert(((this.b + this.c) - this.e) - C667850Q1k.LIZ(), TimeUnit.MILLISECONDS);
        }
        this.f.log("StreamMessageDelayWrap", String.format("getDelay for %s[%d] = %d", this.a.getMessageMethod(), Long.valueOf(this.a.getMessageId()), Long.valueOf(jConvert)));
        return jConvert;
    }

    public DelayedC1611340rvN(IStreamMessage iStreamMessage, long j, ILogger iLogger) {
        this(iStreamMessage, j, C667850Q1k.LIZ(), iLogger);
    }

    public DelayedC1611340rvN(IStreamMessage iStreamMessage, long j, long j2, ILogger iLogger) {
        this.a = iStreamMessage;
        this.c = j;
        this.b = j2;
        this.e = iStreamMessage.getServerDelay();
        this.f = iLogger;
    }
}
