package X;

import com.bytedance.applog.priority.original.Model$EventType;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19mX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21681819mX {
    public long LIZ;
    public final int LIZIZ;
    public final long LIZJ;
    public final Model$EventType LIZLLL;
    public final boolean LJ;
    public final String LJFF;
    public final String LJI;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("id=");
        sb.append(this.LIZ);
        sb.append("|g=");
        sb.append(this.LIZIZ);
        sb.append("|n=");
        sb.append(this.LJI);
        sb.append('|');
        sb.append(this.LJFF);
        return StringBuilderCache.release(sb);
    }

    public C21681819mX(long j, int i, long j2, Model$EventType eventType, boolean z, String monitorId, String eventName) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(monitorId, "monitorId");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.LIZ = j;
        this.LIZIZ = i;
        this.LIZJ = j2;
        this.LIZLLL = eventType;
        this.LJ = z;
        this.LJFF = monitorId;
        this.LJI = eventName;
    }
}
