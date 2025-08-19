package X;

import com.bytedance.applog.priority.PriorityCallback;
import com.bytedance.applog.priority.original.Engine;
import com.bytedance.applog.priority.original.Model$PriorityName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19ma, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21682119ma {
    public final Engine LIZ;
    public final C21682519me LIZIZ;
    public final Model$PriorityName LIZJ;
    public final long LIZLLL;
    public final long LJ;
    public final int LJFF;
    public final long LJI;
    public final PriorityCallback LJII;

    public C21682119ma(Engine engine, C21682519me version, Model$PriorityName priorityName, long j, long j2, int i, long j3, PriorityCallback callback) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(priorityName, "priorityName");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = engine;
        this.LIZIZ = version;
        this.LIZJ = priorityName;
        this.LIZLLL = j;
        this.LJ = j2;
        this.LJFF = i;
        this.LJI = j3;
        this.LJII = callback;
    }
}
