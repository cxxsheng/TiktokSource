package X;

import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.LinkedHashSet;
import java.util.Set;

/* renamed from: X.0dPu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1053670dPu implements InterfaceC1052840dOZ {
    public final InterfaceC1052840dOZ a;
    public Boolean b;
    public final Set<String> c = new LinkedHashSet();
    public boolean d;

    @Override // X.InterfaceC1052840dOZ
    public final void h() {
        this.b = null;
    }

    @Override // X.InterfaceC1052840dOZ
    public final boolean LLIL() {
        InterfaceC1052840dOZ interfaceC1052840dOZ = this.a;
        if (interfaceC1052840dOZ == null || !interfaceC1052840dOZ.LLIL()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1052840dOZ
    public final void seek(float f) {
        InterfaceC1052840dOZ interfaceC1052840dOZ = this.a;
        if (interfaceC1052840dOZ != null) {
            interfaceC1052840dOZ.seek(f);
        }
    }

    public C1053670dPu(InterfaceC1052840dOZ interfaceC1052840dOZ) {
        this.a = interfaceC1052840dOZ;
    }

    @Override // X.InterfaceC1052840dOZ
    public final boolean LLILLIZIL(C1053950dQM c1053950dQM) {
        if (this.c.size() > 0) {
            Set<String> set = this.c;
            String str = c1053950dQM.LIZIZ;
            if (str == null) {
                str = "default_scene";
            }
            set.remove(str);
            if (this.c.size() == 0 && this.d) {
                EventBusWrapper.post(new C1054040dQV(new C1972007hD(1, c1053950dQM.LIZ)));
                InterfaceC1052840dOZ interfaceC1052840dOZ = this.a;
                if (interfaceC1052840dOZ == null) {
                    return true;
                }
                return interfaceC1052840dOZ.LLILLIZIL(c1053950dQM);
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC1052840dOZ
    public final boolean B(C1053950dQM c1053950dQM) {
        Boolean boolValueOf;
        EventBusWrapper.post(new C1054040dQV(new C1972007hD(2, c1053950dQM.LIZ)));
        if (this.c.size() == 0) {
            this.d = LLIL();
        }
        InterfaceC1052840dOZ interfaceC1052840dOZ = this.a;
        if (interfaceC1052840dOZ != null) {
            boolValueOf = Boolean.valueOf(interfaceC1052840dOZ.B(c1053950dQM));
        } else {
            boolValueOf = null;
        }
        this.b = boolValueOf;
        Set<String> set = this.c;
        String str = c1053950dQM.LIZIZ;
        if (str == null) {
            str = "default_scene";
        }
        set.add(str);
        Boolean bool = this.b;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }
}
