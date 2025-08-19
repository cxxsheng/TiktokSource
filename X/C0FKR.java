package X;

import androidx.compose.ui.node.LayoutNode;

/* renamed from: X.0FKR, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FKR {
    public final C392780FLl LIZ = new C392780FLl();
    public final C392780FLl LIZIZ = new C392780FLl();

    public final boolean LIZIZ() {
        boolean z;
        if (this.LIZIZ.LIZJ() && this.LIZ.LIZJ()) {
            z = true;
        } else {
            z = false;
        }
        return !z;
    }

    public final void LIZ(LayoutNode layoutNode, boolean z) {
        if (z) {
            this.LIZ.LIZ(layoutNode);
        } else {
            if (this.LIZ.LIZIZ(layoutNode)) {
                return;
            }
            this.LIZIZ.LIZ(layoutNode);
        }
    }
}
