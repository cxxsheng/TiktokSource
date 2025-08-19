package X;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CyI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C335190CyI {
    public AbstractC335230CyM LIZ;
    public AbstractC335230CyM LIZIZ;

    public final void LIZJ() {
        AbstractC335230CyM abstractC335230CyM = this.LIZ;
        if (abstractC335230CyM != null) {
            abstractC335230CyM.LIZ();
        }
    }

    public final void LIZ(final Function1 action) {
        Intrinsics.checkNotNullParameter(action, "action");
        AbstractC335230CyM abstractC335230CyM = new AbstractC335230CyM() { // from class: X.0CyJ
            @Override // X.AbstractC335230CyM
            public final void LIZ() {
                action.invoke(this);
                LIZIZ(true);
            }
        };
        if (this.LIZ == null) {
            this.LIZ = abstractC335230CyM;
        } else {
            AbstractC335230CyM abstractC335230CyM2 = this.LIZIZ;
            if (abstractC335230CyM2 != null) {
                abstractC335230CyM2.LIZ = abstractC335230CyM;
            }
        }
        this.LIZIZ = abstractC335230CyM;
    }

    public final void LIZIZ(final Function1 action) {
        Intrinsics.checkNotNullParameter(action, "action");
        AbstractC335230CyM abstractC335230CyM = new AbstractC335230CyM() { // from class: X.0CyK
            @Override // X.AbstractC335230CyM
            public final void LIZ() {
                action.invoke(this);
            }
        };
        if (this.LIZ == null) {
            this.LIZ = abstractC335230CyM;
        } else {
            AbstractC335230CyM abstractC335230CyM2 = this.LIZIZ;
            if (abstractC335230CyM2 != null) {
                abstractC335230CyM2.LIZ = abstractC335230CyM;
            }
        }
        this.LIZIZ = abstractC335230CyM;
    }
}
