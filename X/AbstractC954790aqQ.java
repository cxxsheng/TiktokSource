package X;

import android.view.View;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aqQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public abstract class AbstractC954790aqQ implements InterfaceC955240ar9 {
    public InterfaceC954800aqR LIZ;

    @Override // X.InterfaceC955240ar9
    public boolean LIZIZ() {
        return true;
    }

    @Override // X.InterfaceC955240ar9
    public void LIZJ() {
    }

    @Override // X.InterfaceC955240ar9
    public void LJ(InterfaceC954800aqR interfaceC954800aqR) {
    }

    @Override // X.InterfaceC955240ar9
    public final void LJII(Object obj) {
    }

    public void LJIIIZ() {
        InterfaceC954800aqR interfaceC954800aqR = this.LIZ;
        if (interfaceC954800aqR != null) {
            interfaceC954800aqR.removeAllViews();
        }
    }

    @Override // X.InterfaceC955240ar9
    public void LJFF(NewProfileUser user) {
        Intrinsics.checkNotNullParameter(user, "user");
    }

    public final <T extends View> T LJIIJ(int i) {
        InterfaceC954800aqR interfaceC954800aqR = this.LIZ;
        if (interfaceC954800aqR != null) {
            return (T) interfaceC954800aqR.findViewById(i);
        }
        return null;
    }
}
