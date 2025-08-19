package X;

import android.content.Context;
import com.ss.android.ugc.aweme.profile.tab.AbsTabComponent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ltx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC561820Ltx implements InterfaceC2263141DbJ {
    public AbsTabComponent LIZ;
    public int LIZIZ;
    public Context LIZJ;

    @Override // X.InterfaceC2263141DbJ
    public final boolean shouldShow() {
        InterfaceC561830Lty interfaceC561830Lty;
        AbsTabComponent absTabComponent = this.LIZ;
        if (absTabComponent == null || (interfaceC561830Lty = (InterfaceC561830Lty) absTabComponent.LIZJ(InterfaceC561830Lty.class)) == null || interfaceC561830Lty.LJJJI() != this.LIZIZ) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC2263141DbJ
    public final void setType(int i) {
        this.LIZIZ = i;
    }

    @Override // X.InterfaceC2263141DbJ
    public final void LIZIZ(AbsTabComponent component, Context context) {
        Intrinsics.checkNotNullParameter(component, "component");
        this.LIZ = component;
        this.LIZJ = context;
    }
}
