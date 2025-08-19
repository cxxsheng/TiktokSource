package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.wave.core.WaveException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1I47, reason: invalid class name */
/* loaded from: classes49.dex */
public abstract class C1I47 implements InterfaceC2381371I3w {
    public final C1I45<C1I47> LIZ;
    public final boolean LIZIZ;

    public C1I47() {
        throw null;
    }

    @Override // X.InterfaceC2381371I3w
    public void start() {
        LIZ("start");
    }

    @Override // X.InterfaceC2381371I3w
    public void LJFF(Object obj) {
        LIZ("cancelFinish");
    }

    @Override // X.InterfaceC2381371I3w
    public void LIZLLL(AbstractC745160T4t cause) {
        Intrinsics.checkNotNullParameter(cause, "cause");
        LIZ("cancel");
    }

    public final void LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LibScheduleError Node: call ");
        sb.append(str);
        sb.append(" on state:");
        sb.append(this);
        C2381321I3r.LIZIZ(777001, StringBuilderCache.release(sb), null);
    }

    public final void LIZIZ(String method) {
        Intrinsics.checkNotNullParameter(method, "method");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TaskRunningError Node: call ");
        sb.append(method);
        sb.append(" on state:");
        sb.append(this);
        C2381321I3r.LIZIZ(777002, StringBuilderCache.release(sb), null);
    }

    public C1I47(C1I45 c1i45, boolean z) {
        this.LIZ = c1i45;
        this.LIZIZ = z;
    }

    @Override // X.InterfaceC2381371I3w
    public void LJ(WaveException e, C0T5O happenTime) {
        Intrinsics.checkNotNullParameter(e, "e");
        Intrinsics.checkNotNullParameter(happenTime, "happenTime");
        LIZ("setFailed");
    }

    @Override // X.InterfaceC2381371I3w
    public void LJII(Object obj, boolean z, C0T5O happenTime) {
        Intrinsics.checkNotNullParameter(happenTime, "happenTime");
        LIZ("setSuccess");
    }
}
