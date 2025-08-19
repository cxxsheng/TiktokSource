package X;

import com.bytedance.live.livelink.kmp.api.base.video.NodeType;
import com.bytedance.live.livelink.kmp.api.base.video.Status;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P1T, reason: invalid class name */
/* loaded from: classes8.dex */
public abstract class C0P1T implements C0P1W {
    public final InterfaceC642470P1u a;
    public final NodeType b;
    public Status c;
    public final CopyOnWriteArraySet<C0P1W> d;
    public final CopyOnWriteArraySet<C0P1W> e;

    @Override // X.C0P1W
    public /* synthetic */ void LIZJ(C0P0K c0p0k) {
        C0P1U.LIZJ(this, c0p0k);
    }

    @Override // X.C0P1W
    public /* synthetic */ void init() {
        C0P1U.LIZ(this);
    }

    @Override // X.C0P1W
    public /* synthetic */ void pause() {
        C0P1U.LIZIZ(this);
    }

    @Override // X.C0P1W
    public /* synthetic */ void release() {
        C0P1U.LIZLLL(this);
    }

    @Override // X.C0P1W
    public /* synthetic */ void resume() {
        C0P1U.LJ(this);
    }

    @Override // X.C0P1W
    public /* synthetic */ void start() {
        C0P1U.LJFF(this);
    }

    @Override // X.C0P1W
    public /* synthetic */ void stop() {
        C0P1U.LJI(this);
    }

    @Override // X.C0P1W
    public final CopyOnWriteArraySet<C0P1W> LIZ() {
        return this.e;
    }

    @Override // X.C0P1W
    public final CopyOnWriteArraySet<C0P1W> LIZIZ() {
        return this.d;
    }

    @Override // X.C0P1W
    public final Status getStatus() {
        return this.c;
    }

    @Override // X.C0P1W
    public final NodeType getType() {
        return this.b;
    }

    @Override // X.C0P1W
    public final void LIZLLL(Status status) {
        Intrinsics.checkNotNullParameter(status, "<set-?>");
        this.c = status;
    }

    public C0P1T(InterfaceC642470P1u linkService) {
        Intrinsics.checkNotNullParameter(linkService, "linkService");
        this.a = linkService;
        this.b = NodeType.CONSUMER;
        this.c = Status.UNDEFINED;
        new LinkedHashMap();
        this.d = new CopyOnWriteArraySet<>();
        this.e = new CopyOnWriteArraySet<>();
    }
}
