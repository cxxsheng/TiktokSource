package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Q1b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C667760Q1b extends AbstractC667770Q1c {
    public AbstractC667770Q1c LIZIZ;
    public AbstractC667770Q1c LIZJ;

    @Override // X.AbstractC667770Q1c
    public final void LIZJ(AbstractC667770Q1c abstractC667770Q1c) {
    }

    @Override // X.AbstractC667770Q1c
    public final AbstractC667770Q1c LIZ() {
        return this.LIZIZ;
    }

    @Override // X.AbstractC667770Q1c
    public final void LIZIZ(C307220BuH event) {
        Intrinsics.checkNotNullParameter(event, "event");
        AbstractC667770Q1c abstractC667770Q1c = this.LIZIZ;
        if (abstractC667770Q1c != null) {
            abstractC667770Q1c.LIZIZ(event);
        }
    }

    public final void LIZLLL(AbstractC667770Q1c task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (this.LIZIZ == null) {
            this.LIZIZ = task;
            this.LIZJ = task;
        } else {
            AbstractC667770Q1c abstractC667770Q1c = this.LIZJ;
            if (abstractC667770Q1c != null) {
                abstractC667770Q1c.LIZJ(task);
            }
            this.LIZJ = task;
        }
    }
}
