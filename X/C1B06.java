package X;

import com.ss.android.ugc.aweme.miniluna.vip.view.Popup;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B06, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B06 implements C1B09 {
    public final ArrayList<C1B09> LIZ = new ArrayList<>();

    @Override // X.C1B09
    public final void LIZJ(Popup popup) {
        Intrinsics.checkNotNullParameter(popup, "popup");
        Iterator<C1B09> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZJ(popup);
        }
    }

    @Override // X.C1B09
    public final void LIZLLL(Popup popup) {
        Intrinsics.checkNotNullParameter(popup, "popup");
        Iterator<C1B09> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZLLL(popup);
        }
    }

    @Override // X.C1B09
    public final void LJII(Popup popup) {
        Intrinsics.checkNotNullParameter(popup, "popup");
        Iterator<C1B09> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LJII(popup);
        }
    }

    @Override // X.C1B09
    public final void LIZIZ(Popup popup, C1B0G c1b0g) {
        Intrinsics.checkNotNullParameter(popup, "popup");
        Iterator<C1B09> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ(popup, c1b0g);
        }
    }

    @Override // X.C1B09
    public final void LJ(Popup popup, boolean z) {
        Intrinsics.checkNotNullParameter(popup, "popup");
        Iterator<C1B09> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LJ(popup, z);
        }
    }

    @Override // X.C1B09
    public final void LIZ(Popup popup, C1B01 dismissReason) {
        Intrinsics.checkNotNullParameter(popup, "popup");
        Intrinsics.checkNotNullParameter(dismissReason, "dismissReason");
        Iterator<C1B09> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZ(popup, dismissReason);
        }
    }

    @Override // X.C1B09
    public final void LJFF(Popup popup, C1B01 dismissReason) {
        Intrinsics.checkNotNullParameter(popup, "popup");
        Intrinsics.checkNotNullParameter(dismissReason, "dismissReason");
        Iterator<C1B09> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LJFF(popup, dismissReason);
        }
    }

    @Override // X.C1B09
    public final void LJI(Popup popup, C1B01 dismissReason) {
        Intrinsics.checkNotNullParameter(popup, "popup");
        Intrinsics.checkNotNullParameter(dismissReason, "dismissReason");
        Iterator<C1B09> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LJI(popup, dismissReason);
        }
    }
}
