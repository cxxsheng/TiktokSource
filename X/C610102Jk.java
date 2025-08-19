package X;

import android.app.Application;
import com.ss.android.ugc.aweme.launcher.config.impl.ABMockInitConfigImpl;

/* renamed from: X.02Jk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C610102Jk {
    public static volatile C610102Jk LJ;
    public final C609902Ji LIZ = new C609202Jb<Application>() { // from class: X.02Ji
        @Override // X.C609202Jb
        public final Application LIZIZ() {
            return ABMockInitConfigImpl.LJIIIIZZ().getApplication();
        }
    };
    public final C610002Jj LIZIZ = new C609202Jb<C02EK>() { // from class: X.02Jj
        @Override // X.C609202Jb
        public final C02EK LIZIZ() {
            return C02F1.LJ();
        }
    };
    public C610502Jo LIZJ;
    public Boolean LIZLLL;

    public final InterfaceC610202Jl LIZ() {
        return LIZ().LIZJ();
    }

    public static C610102Jk LIZIZ() {
        if (LJ == null) {
            synchronized (C610102Jk.class) {
                if (LJ == null) {
                    LJ = new C610102Jk();
                }
            }
        }
        return LJ;
    }

    public final boolean LIZJ() {
        if (this.LIZLLL == null) {
            this.LIZLLL = Boolean.valueOf(LIZ().LJ());
        }
        return this.LIZLLL.booleanValue();
    }

    public final void LIZLLL(String str, String str2) {
        if (LIZ() != null) {
            LIZ().LIZLLL(str, str2);
        }
    }
}
