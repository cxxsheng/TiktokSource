package X;

import com.bytedance.android.livesdk.interactivity.api.publicscreen.topcontainer.ConflictStrategy;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.PSTopContainer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rZD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1597600rZD<T> implements InterfaceC1597630rZG {
    public final String LIZ;
    public final InterfaceC1597740rZR LIZIZ;
    public final long LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final long LJI;
    public final ConflictStrategy LJII;
    public final ConflictStrategy LJIIIIZZ;
    public final ConflictStrategy LJIIIZ;
    public final boolean LJIIJ;
    public final C2430809Xr LJIIJJI;
    public final T LJIIL;

    @Override // X.InterfaceC1597630rZG
    public C2430809Xr LIZJ() {
        return this.LJIIJJI;
    }

    @Override // X.InterfaceC1597630rZG
    public final long LIZLLL() {
        return this.LJI;
    }

    @Override // X.InterfaceC1597630rZG
    public final ConflictStrategy LJ() {
        return this.LJII;
    }

    @Override // X.InterfaceC1597630rZG
    public final boolean LJFF() {
        return this.LJIIJ;
    }

    @Override // X.InterfaceC1597630rZG
    public final ConflictStrategy LJIIIIZZ() {
        return this.LJIIIZ;
    }

    @Override // X.InterfaceC1597630rZG
    public final long LJIIJ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1597630rZG
    public final ConflictStrategy LJIIJJI() {
        return this.LJIIIIZZ;
    }

    @Override // X.InterfaceC1597630rZG
    public final int LJIILIIL() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC1597630rZG
    public final int getDelayTime() {
        return this.LJ;
    }

    @Override // X.InterfaceC1597630rZG
    public final int getDuration() {
        return this.LJFF;
    }

    @Override // X.InterfaceC1597630rZG
    public final String getId() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1597630rZG
    public final InterfaceC1597740rZR getType() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1597630rZG
    public boolean LJI(InterfaceC1597630rZG view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return true;
    }

    public final void LJIILJJIL(InterfaceC1597590rZC container) {
        Intrinsics.checkNotNullParameter(container, "container");
        if (this.LJI <= 0 && this.LJFF <= 0) {
            container.LJ(this);
        }
    }

    @Override // X.InterfaceC1597630rZG
    public void LJIIIZ(PSTopContainer container, InterfaceC1597630rZG view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(container, "container");
    }

    public AbstractC1597600rZD(String id, InterfaceC1597740rZR type, long j, int i, int i2, int i3, long j2, ConflictStrategy priorityLowerStrategy, ConflictStrategy priorityEqualStrategy, ConflictStrategy priorityHigherStrategy, boolean z, C2430809Xr c2430809Xr, T data) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(priorityLowerStrategy, "priorityLowerStrategy");
        Intrinsics.checkNotNullParameter(priorityEqualStrategy, "priorityEqualStrategy");
        Intrinsics.checkNotNullParameter(priorityHigherStrategy, "priorityHigherStrategy");
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = id;
        this.LIZIZ = type;
        this.LIZJ = j;
        this.LIZLLL = i;
        this.LJ = i2;
        this.LJFF = i3;
        this.LJI = j2;
        this.LJII = priorityLowerStrategy;
        this.LJIIIIZZ = priorityEqualStrategy;
        this.LJIIIZ = priorityHigherStrategy;
        this.LJIIJ = z;
        this.LJIIJJI = c2430809Xr;
        this.LJIIL = data;
    }

    public /* synthetic */ AbstractC1597600rZD(String str, InterfaceC1597740rZR interfaceC1597740rZR, long j, int i, int i2, int i3, long j2, ConflictStrategy conflictStrategy, ConflictStrategy conflictStrategy2, ConflictStrategy conflictStrategy3, boolean z, C2430809Xr c2430809Xr, Object obj, int i4) {
        this(str, interfaceC1597740rZR, j, i, i2, i3, j2, (i4 & 128) != 0 ? ConflictStrategy.DISCARD : conflictStrategy, (i4 & 256) != 0 ? ConflictStrategy.QUEUE : conflictStrategy2, (i4 & 512) != 0 ? ConflictStrategy.INTERRUPT : conflictStrategy3, (i4 & 1024) != 0 ? false : z, (i4 & 2048) != 0 ? null : c2430809Xr, obj);
    }
}
