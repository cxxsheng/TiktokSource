package X;

import com.bytedance.android.livesdk.asr.LogLevel;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IHl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C468180IHl implements C07VH {
    public final ConcurrentLinkedQueue<C0I0M> a = new ConcurrentLinkedQueue<>();
    public final int b = 10000;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public final void LIZJ(String tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        LogLevel logLevel = LogLevel.INFO;
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(tag);
        sb.append("] ");
        sb.append(message);
        LIZ(logLevel, StringBuilderCache.release(sb), null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(final LogLevel logLevel, final String str, final Throwable th) {
        if (this.a.size() >= this.b) {
            this.a.poll();
        }
        this.a.offer(new Object(logLevel, str, th) { // from class: X.0I0M
            public final LogLevel LIZ;
            public final String LIZIZ;
            public final long LIZJ;
            public final Throwable LIZLLL;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0I0M)) {
                    return false;
                }
                C0I0M c0i0m = (C0I0M) obj;
                return this.LIZ == c0i0m.LIZ && Intrinsics.areEqual(this.LIZIZ, c0i0m.LIZIZ) && this.LIZJ == c0i0m.LIZJ && Intrinsics.areEqual(this.LIZLLL, c0i0m.LIZLLL);
            }

            public final int hashCode() {
                int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
                long j = this.LIZJ;
                int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
                Throwable th2 = this.LIZLLL;
                return i + (th2 == null ? 0 : th2.hashCode());
            }

            /* JADX WARN: Removed duplicated region for block: B:8:0x0033  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.String toString() {
                /*
                    r4 = this;
                    java.text.SimpleDateFormat r3 = new java.text.SimpleDateFormat
                    java.lang.String r1 = "yyyy-MM-dd HH:mm:ss.SSS"
                    java.util.Locale r0 = java.util.Locale.getDefault()
                    r3.<init>(r1, r0)
                    java.util.Date r2 = new java.util.Date
                    long r0 = r4.LIZJ
                    r2.<init>(r0)
                    java.lang.String r3 = r3.format(r2)
                    java.lang.Throwable r0 = r4.LIZLLL
                    if (r0 == 0) goto L33
                    java.lang.String r2 = kotlin.ExceptionsKt__ExceptionsKt.stackTraceToString(r0)
                    if (r2 == 0) goto L33
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    r0 = 10
                    r1.append(r0)
                    r1.append(r2)
                    java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    if (r2 != 0) goto L35
                L33:
                    java.lang.String r2 = ""
                L35:
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    r0 = 91
                    r1.append(r0)
                    r1.append(r3)
                    java.lang.String r0 = "] ["
                    r1.append(r0)
                    com.bytedance.android.livesdk.asr.LogLevel r0 = r4.LIZ
                    java.lang.String r0 = r0.name()
                    r1.append(r0)
                    java.lang.String r0 = "] "
                    r1.append(r0)
                    java.lang.String r0 = r4.LIZIZ
                    r1.append(r0)
                    r1.append(r2)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0I0M.toString():java.lang.String");
            }

            {
                long jCurrentTimeMillis = System.currentTimeMillis();
                Intrinsics.checkNotNullParameter(logLevel, "level");
                Intrinsics.checkNotNullParameter(str, "message");
                this.LIZ = logLevel;
                this.LIZIZ = str;
                this.LIZJ = jCurrentTimeMillis;
                this.LIZLLL = th;
            }
        });
    }

    public final void LIZIZ(String tag, String message, Throwable th) {
        String message2;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        LogLevel logLevel = LogLevel.ERROR;
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(tag);
        sb.append("] ");
        sb.append(message);
        sb.append(' ');
        if (th != null) {
            message2 = th.getMessage();
        } else {
            message2 = null;
        }
        sb.append(message2);
        LIZ(logLevel, StringBuilderCache.release(sb), th);
    }
}
