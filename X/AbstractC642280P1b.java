package X;

import com.bytedance.live.livelink.kmp.api.base.video.NodeType;
import com.bytedance.live.livelink.kmp.api.base.video.Status;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P1b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC642280P1b implements C0P1W {
    public final InterfaceC642470P1u a;
    public final NodeType b;
    public Status c;
    public final CopyOnWriteArraySet<C0P1W> d;
    public final CopyOnWriteArraySet<C0P1W> e;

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

    public AbstractC642280P1b(InterfaceC642470P1u linkService) {
        Intrinsics.checkNotNullParameter(linkService, "linkService");
        this.a = linkService;
        this.b = NodeType.PROCESSOR;
        this.c = Status.UNDEFINED;
        new LinkedHashMap();
        this.d = new CopyOnWriteArraySet<>();
        this.e = new CopyOnWriteArraySet<>();
    }
}
