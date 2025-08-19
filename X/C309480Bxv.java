package X;

import Y.AObjectS146S0100000_6;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;

/* renamed from: X.0Bxv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C309480Bxv extends C0CHR {
    public final int b;
    public final boolean c;
    public final AObjectS146S0100000_6 d;

    @Override // X.C0CHV
    public final void detach() {
        C0Q7B themeManager;
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (themeManager = iInteractService.getThemeManager(this.c)) != null) {
            themeManager.LJFF(this.d, this.b);
        }
    }

    @Override // X.C0CHV
    public final void LIZIZ() {
        C0Q7B themeManager;
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (themeManager = iInteractService.getThemeManager(this.c)) != null) {
            themeManager.LJIILIIL(this.b, LIZ().getLifeCycleOwner(), this.d);
        }
    }

    public C309480Bxv() {
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ;
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ2;
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ;
        InterfaceC312270C5u value;
        C312290C5w c312290C5wLJJIII;
        InterfaceC312270C5u value2;
        C312290C5w c312290C5wLJJIII2;
        InterfaceC312270C5u value3;
        C312290C5w c312290C5wLJJIII3;
        InterfaceC312270C5u value4;
        C312290C5w c312290C5wLJJIII4;
        C0CCE value5;
        C0C5M c0c5mLJJIII;
        C0CCE value6;
        C0C5M c0c5mLJJIII2;
        C0CCE value7;
        C0C5M c0c5mLJJIII3;
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ3 = C309360Bxj.LJFF().LLIIZ();
        int i = 0;
        if ((interfaceC1702406epLLIIZ3 != null && (value7 = interfaceC1702406epLLIIZ3.getValue()) != null && (c0c5mLJJIII3 = value7.LJJIII()) != null && c0c5mLJJIII3.LIZ == 8) || 0 != 0 || (((interfaceC1702406epLLIIZ = C309360Bxj.LJFF().LLIIZ()) != null && (value6 = interfaceC1702406epLLIIZ.getValue()) != null && (c0c5mLJJIII2 = value6.LJJIII()) != null && c0c5mLJJIII2.LIZ == 12) || ((interfaceC1702406epLLIIZ2 = C309360Bxj.LJFF().LLIIZ()) != null && (value5 = interfaceC1702406epLLIIZ2.getValue()) != null && (c0c5mLJJIII = value5.LJJIII()) != null && c0c5mLJJIII.LIZ == 16))) {
            i = 3;
        } else {
            InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ2 = C309360Bxj.LJFF().LJJ();
            if ((interfaceC1702406epLJJ2 != null && (value4 = interfaceC1702406epLJJ2.getValue()) != null && (c312290C5wLJJIII4 = value4.LJJIII()) != null && c312290C5wLJJIII4.LIZ == 5) || ((interfaceC1702406epLJJ = C309360Bxj.LJFF().LJJ()) != null && (value3 = interfaceC1702406epLJJ.getValue()) != null && (c312290C5wLJJIII3 = value3.LJJIII()) != null && c312290C5wLJJIII3.LIZ == 16)) {
                i = 2;
            } else {
                InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ3 = C309360Bxj.LJFF().LJJ();
                if (interfaceC1702406epLJJ3 != null && (value = interfaceC1702406epLJJ3.getValue()) != null && (c312290C5wLJJIII = value.LJJIII()) != null && c312290C5wLJJIII.LIZ == 9) {
                    InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ4 = C309360Bxj.LJFF().LJJ();
                    i = (interfaceC1702406epLJJ4 == null || (value2 = interfaceC1702406epLJJ4.getValue()) == null || (c312290C5wLJJIII2 = value2.LJJIII()) == null || c312290C5wLJJIII2.LIZIZ != 61) ? 1 : 100;
                }
            }
        }
        this.b = i;
        this.c = C309430Bxq.LJJI();
        this.d = new AObjectS146S0100000_6(this, 33);
    }
}
